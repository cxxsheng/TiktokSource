package com.byted.cast.render.parser;

import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.render.utils.Logger;
import com.byted.cast.render.utils.NALBitstream;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class golomb {
    public int nStartBit;

    /* renamed from: com.byted.cast.render.parser.golomb$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId;

        static {
            int[] iArr = new int[CodecId.values().length];
            $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId = iArr;
            try {
                iArr[CodecId.H264.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId[CodecId.H265.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void skip_bits(int i) {
        this.nStartBit += i;
    }

    public int read_se(byte[] bArr) {
        int i = read_ue(bArr);
        if ((i & 1) != 0) {
            return (i + 1) / 2;
        }
        return -(i / 2);
    }

    public int read_ue(byte[] bArr) {
        int i;
        int i2 = 0;
        while (true) {
            i = this.nStartBit;
            if (i >= bArr.length * 8 || (bArr[i / 8] & (128 >> (i % 8))) != 0) {
                break;
            }
            i2++;
            this.nStartBit = i + 1;
        }
        this.nStartBit = i + 1;
        return ((1 << i2) - 1) + read_u(i2, bArr);
    }

    public SPS ParseH264(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        this.nStartBit = 0;
        SPS sps = new SPS();
        skip_bits(32);
        skip_bits(1);
        skip_bits(2);
        if (read_u(5, bArr) == 7) {
            sps.profile_idc = read_u(8, bArr);
            skip_bits(8);
            sps.level_idc = read_u(8, bArr);
            read_ue(bArr);
            int i7 = sps.profile_idc;
            if (i7 != 100 && i7 != 110 && i7 != 122 && i7 != 244 && i7 != 44 && i7 != 83 && i7 != 86 && i7 != 118 && i7 != 128 && i7 != 138 && i7 != 144) {
                sps.chroma_format_idc = 1;
                sps.bit_depth_chroma = 8;
                sps.bit_depth_luma = 8;
            } else {
                int i8 = read_ue(bArr);
                sps.chroma_format_idc = i8;
                if (i8 == 3) {
                    skip_bits(1);
                } else if (i8 > 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" chroma_format_idc=");
                    sb.append(sps.chroma_format_idc);
                    Logger.e("golomb", StringBuilderCache.release(sb));
                    return sps;
                }
                read_ue(bArr);
                read_ue(bArr);
                skip_bits(1);
                if (read_u(1, bArr) == 1) {
                    if (sps.chroma_format_idc != 3) {
                        i = 8;
                    } else {
                        i = 12;
                    }
                    int i9 = 0;
                    do {
                        if (read_u(1, bArr) == 1) {
                            int i10 = 0;
                            int i11 = 8;
                            int i12 = 8;
                            while (true) {
                                if (i9 < 6) {
                                    i2 = 16;
                                } else {
                                    i2 = 64;
                                }
                                if (i10 >= i2) {
                                    break;
                                }
                                if (i11 != 0 && (i11 = ((read_se(bArr) + i12) + 256) % 256) != 0) {
                                    i12 = i11;
                                }
                                i10++;
                            }
                        }
                        i9++;
                    } while (i9 < i);
                }
            }
            read_ue(bArr);
            int i13 = read_ue(bArr);
            sps.pic_order_cnt_type = i13;
            if (i13 == 0) {
                read_ue(bArr);
            } else if (i13 == 1) {
                Integer numValueOf = Integer.valueOf(read_ue(bArr));
                for (int i14 = 0; i14 < numValueOf.intValue(); i14++) {
                    read_se(bArr);
                }
            } else if (i13 != 2) {
                Logger.e("golomb", " pic_order_cnt_type=" + sps.pic_order_cnt_type);
                return sps;
            }
            read_ue(bArr);
            skip_bits(1);
            sps.mb_width = read_ue(bArr) + 1;
            sps.mb_height = read_ue(bArr) + 1;
            sps.frame_mbs_only_flag = read_u(1, bArr);
            Logger.d("golomb", " mb_width=" + sps.mb_width + "  mb_height=" + sps.mb_height);
            if (sps.frame_mbs_only_flag == 0) {
                skip_bits(1);
            }
            skip_bits(1);
            int _uVar = read_u(1, bArr);
            sps.crop = _uVar;
            if (_uVar != 0) {
                int i15 = read_ue(bArr);
                int i16 = read_ue(bArr);
                int i17 = read_ue(bArr);
                int i18 = read_ue(bArr);
                int i19 = sps.mb_width * 16;
                int i20 = sps.mb_height * 16;
                int i21 = sps.chroma_format_idc;
                if (i21 == 1) {
                    i3 = 1;
                } else {
                    i3 = 0;
                    if (i21 == 1 || i21 == 2) {
                    }
                    int i22 = 1 << i6;
                    int i23 = (2 - sps.frame_mbs_only_flag) << i3;
                    i4 = 536870911 / i22;
                    if (i15 > i4 && i16 <= i4 && i17 <= (i5 = 536870911 / i23) && i18 <= i5 && (i15 + i16) * i22 < i19 && (i17 + i18) * i23 < i20) {
                        sps.crop_left = i15 * i22;
                        sps.crop_right = i16 * i22;
                        sps.crop_top = i17 * i23;
                        sps.crop_bottom = i18 * i23;
                    } else {
                        Logger.e("golomb", " overrun crop");
                        return sps;
                    }
                }
                i6 = 1;
                int i222 = 1 << i6;
                int i232 = (2 - sps.frame_mbs_only_flag) << i3;
                i4 = 536870911 / i222;
                if (i15 > i4) {
                }
                Logger.e("golomb", " overrun crop");
                return sps;
            }
            sps.crop_left = 0;
            sps.crop_right = 0;
            sps.crop_top = 0;
            sps.crop_bottom = 0;
        } else {
            Logger.e("golomb", " ......369");
        }
        sps.width = ((sps.mb_width * 16) - sps.crop_left) - sps.crop_right;
        sps.height = ((sps.mb_height * 16) - sps.crop_top) - sps.crop_bottom;
        sps.bVaild = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" w=");
        sb2.append(sps.width);
        sb2.append(" h=");
        sb2.append(sps.height);
        Logger.i("golomb", StringBuilderCache.release(sb2));
        return sps;
    }

    public int read_u(int i, byte[] bArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 <<= 1;
            int i4 = this.nStartBit;
            if ((bArr[i4 / 8] & (128 >> (i4 % 8))) != 0) {
                i2++;
            }
            this.nStartBit = i4 + 1;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0064, code lost:
    
        if ((r7[r5] & 126) == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006a, code lost:
    
        return ParseSequenceParameterSet(r7, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byted.cast.render.parser.SPS Parse(byte[] r7, com.byted.cast.mediacommon.render.parameters.CodecId r8) {
        /*
            r6 = this;
            int[] r1 = com.byted.cast.render.parser.golomb.AnonymousClass1.$SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId
            int r0 = r8.ordinal()
            r1 = r1[r0]
            r2 = 4
            r3 = 1
            if (r1 == r3) goto L71
            r0 = 2
            if (r1 != r0) goto L18
            r0 = r7[r2]
            r1 = r0 & 126(0x7e, float:1.77E-43)
            int r1 = r1 >> r3
            r0 = 32
            if (r1 == r0) goto L1e
        L18:
            com.byted.cast.render.parser.SPS r0 = new com.byted.cast.render.parser.SPS
            r0.<init>()
            return r0
        L1e:
            int r0 = r7.length
            if (r2 >= r0) goto L18
            r0 = r7[r2]
            if (r0 != 0) goto L6e
            int r0 = r2 + 1
            r0 = r7[r0]
            if (r0 != 0) goto L6e
            int r0 = r2 + 2
            r0 = r7[r0]
            if (r0 != 0) goto L6e
            int r0 = r2 + 3
            r0 = r7[r0]
            if (r0 != r3) goto L6e
            if (r2 == 0) goto L18
            int r5 = r2 + 4
            r0 = r7[r5]
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 >> r3
            r4 = 33
            if (r0 != r4) goto L18
            r1 = r5
        L45:
            int r0 = r7.length
            if (r1 >= r0) goto L60
            r0 = r7[r1]
            if (r0 != 0) goto L6b
            int r0 = r1 + 1
            r0 = r7[r0]
            if (r0 != 0) goto L6b
            int r0 = r1 + 2
            r0 = r7[r0]
            if (r0 != 0) goto L6b
            int r0 = r1 + 3
            r0 = r7[r0]
            if (r0 != r3) goto L6b
            if (r1 != 0) goto L66
        L60:
            r0 = r7[r5]
            r0 = r0 & 126(0x7e, float:1.77E-43)
            if (r0 != r4) goto L18
        L66:
            com.byted.cast.render.parser.SPS r0 = r6.ParseSequenceParameterSet(r7, r2)
            return r0
        L6b:
            int r1 = r1 + 1
            goto L45
        L6e:
            int r2 = r2 + 1
            goto L1e
        L71:
            r0 = r7[r2]
            r1 = r0 & 31
            r0 = 7
            if (r1 != r0) goto L18
        L78:
            int r0 = r7.length
            if (r2 >= r0) goto L18
            r0 = r7[r2]
            if (r0 != 0) goto L98
            int r0 = r2 + 1
            r0 = r7[r0]
            if (r0 != 0) goto L98
            int r0 = r2 + 2
            r0 = r7[r0]
            if (r0 != 0) goto L98
            int r0 = r2 + 3
            r0 = r7[r0]
            if (r0 != r3) goto L98
            if (r2 == 0) goto L18
            com.byted.cast.render.parser.SPS r0 = r6.ParseH264(r7)
            return r0
        L98:
            int r2 = r2 + 1
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.render.parser.golomb.Parse(byte[], com.byted.cast.mediacommon.render.parameters.CodecId):com.byted.cast.render.parser.SPS");
    }

    public SPS ParseSequenceParameterSet(byte[] bArr, int i) {
        SPS sps = new SPS();
        if (bArr.length < 20) {
            Logger.e("golomb", "ParseSequenceParameterSet data.length<20");
            return sps;
        }
        NALBitstream nALBitstream = new NALBitstream(bArr, i);
        nALBitstream.GetWord(32);
        nALBitstream.GetWord(16);
        nALBitstream.GetWord(4);
        int iGetWord = nALBitstream.GetWord(3);
        if (iGetWord > 6) {
            Logger.e("golomb", "sps_max_sub_layers_minus1>6");
            return sps;
        }
        nALBitstream.GetWord(1);
        nALBitstream.GetWord(2);
        nALBitstream.GetWord(1);
        sps.profile_idc = nALBitstream.GetWord(5);
        nALBitstream.GetWord(32);
        nALBitstream.GetWord(1);
        nALBitstream.GetWord(1);
        nALBitstream.GetWord(1);
        nALBitstream.GetWord(1);
        nALBitstream.GetWord(44);
        sps.level_idc = nALBitstream.GetWord(8);
        byte[] bArr2 = new byte[6];
        byte[] bArr3 = new byte[6];
        int i2 = 0;
        for (int i3 = 0; i3 < iGetWord; i3++) {
            bArr2[i3] = (byte) nALBitstream.GetWord(1);
            bArr3[i3] = (byte) nALBitstream.GetWord(1);
        }
        if (iGetWord > 0) {
            int i4 = iGetWord;
            do {
                nALBitstream.GetWord(2);
                i4++;
            } while (i4 < 8);
            do {
                if (bArr2[i2] != 0) {
                    nALBitstream.GetWord(2);
                    nALBitstream.GetWord(1);
                    nALBitstream.GetWord(5);
                    nALBitstream.GetWord(32);
                    nALBitstream.GetWord(1);
                    nALBitstream.GetWord(1);
                    nALBitstream.GetWord(1);
                    nALBitstream.GetWord(1);
                    nALBitstream.GetWord(44);
                }
                if (bArr3[i2] != 0) {
                    nALBitstream.GetWord(8);
                }
                i2++;
            } while (i2 < iGetWord);
        }
        int iGetUE = nALBitstream.GetUE();
        if (iGetUE > 15) {
            Logger.e("golomb", "sps_seq_parameter_set_id>15");
            return sps;
        }
        int iGetUE2 = nALBitstream.GetUE();
        if (iGetUE > 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sps_seq_parameter_set_id>3   ");
            sb.append(iGetUE);
            Logger.e("golomb", StringBuilderCache.release(sb));
            return sps;
        }
        if (iGetUE2 == 3) {
            nALBitstream.GetWord(1);
        }
        sps.width = nALBitstream.GetUE();
        sps.height = nALBitstream.GetUE();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("width=");
        sb2.append(sps.width);
        sb2.append(" height=");
        sb2.append(sps.height);
        Logger.i("golomb", StringBuilderCache.release(sb2));
        if (nALBitstream.GetWord(1) != 0) {
            nALBitstream.GetUE();
            nALBitstream.GetUE();
            nALBitstream.GetUE();
            nALBitstream.GetUE();
        }
        if (nALBitstream.GetUE() != nALBitstream.GetUE()) {
            Logger.e("golomb", "bit_depth_luma_minus8 != bit_depth_chroma_minus8");
            return sps;
        }
        sps.bVaild = true;
        return sps;
    }
}
