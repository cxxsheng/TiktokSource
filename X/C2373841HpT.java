package X;

import com.android.dex.DexIndexOverflowException;
import com.android.dex.util.ExceptionWithContext;
import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.zip.Adler32;

/* renamed from: X.1HpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373841HpT {
    public final C2373751HpK LIZ;
    public final MixedItemSection LIZIZ;
    public final MixedItemSection LIZJ;
    public final MixedItemSection LIZLLL;
    public final MixedItemSection LJ;
    public final C2373951Hpe LJFF;
    public final C2373871HpW LJI;
    public final C2373931Hpc LJII;
    public final C2373971Hpg LJIIIIZZ;
    public final C2373991Hpi LJIIIZ;
    public final C2373861HpV LJIIJ;
    public final MixedItemSection LJIIJJI;
    public final C2374041Hpn LJIIL;
    public final C2374011Hpk LJIILIIL;
    public final MixedItemSection LJIILJJIL;
    public final C2374411HqO LJIILL;
    public final AbstractC2373941Hpd[] LJIILLIIL;
    public int LJIIZILJ;

    public final byte[] LIZIZ() throws NoSuchAlgorithmException, DigestException {
        boolean z;
        ExceptionWithContext exceptionWithContext;
        this.LJIIJ.LIZLLL();
        this.LJIIJJI.LIZLLL();
        this.LIZIZ.LIZLLL();
        boolean z2 = true;
        if (this.LIZ.LIZ >= 26) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.LJIIL.LIZLLL();
        }
        this.LJIILJJIL.LIZLLL();
        if (this.LIZ.LIZ < 26) {
            z2 = false;
        }
        if (z2) {
            this.LJIILIIL.LIZLLL();
        }
        this.LJIIIZ.LIZLLL();
        this.LJIIIIZZ.LIZLLL();
        this.LJII.LIZLLL();
        this.LIZJ.LIZLLL();
        this.LJI.LIZLLL();
        this.LJFF.LIZLLL();
        this.LJ.LIZLLL();
        LIZLLL();
        int length = this.LJIILLIIL.length;
        int iLJII = 0;
        for (int i = 0; i < length; i++) {
            AbstractC2373941Hpd abstractC2373941Hpd = this.LJIILLIIL[i];
            if ((abstractC2373941Hpd != this.LJIIL && abstractC2373941Hpd != this.LJIILIIL) || !abstractC2373941Hpd.LIZJ().isEmpty()) {
                if (iLJII >= 0) {
                    if (abstractC2373941Hpd.LIZLLL < 0) {
                        int i2 = abstractC2373941Hpd.LIZJ - 1;
                        int i3 = (~i2) & (iLJII + i2);
                        abstractC2373941Hpd.LIZLLL = i3;
                        if (i3 >= iLJII) {
                            try {
                                MixedItemSection mixedItemSection = this.LIZLLL;
                                if (abstractC2373941Hpd == mixedItemSection) {
                                    C2373901HpZ.LJIIL(this.LJIILLIIL, mixedItemSection);
                                    this.LIZLLL.LIZLLL();
                                }
                                if (abstractC2373941Hpd instanceof MixedItemSection) {
                                    ((MixedItemSection) abstractC2373941Hpd).LJIIL();
                                }
                                iLJII = abstractC2373941Hpd.LJII() + i3;
                            } catch (RuntimeException e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("...while writing section ");
                                sb.append(i);
                                throw ExceptionWithContext.withContext(e, StringBuilderCache.release(sb));
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("bogus placement for section ");
                            sb2.append(i);
                            throw new RuntimeException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        throw new RuntimeException("fileOffset already set");
                    }
                } else {
                    abstractC2373941Hpd.getClass();
                    throw new IllegalArgumentException("fileOffset < 0");
                }
            }
        }
        this.LJIIZILJ = iLJII;
        byte[] bArr = new byte[iLJII];
        C2373391Hok c2373391Hok = new C2373391Hok(bArr, false);
        for (int i4 = 0; i4 < length; i4++) {
            try {
                AbstractC2373941Hpd abstractC2373941Hpd2 = this.LJIILLIIL[i4];
                if ((abstractC2373941Hpd2 != this.LJIIL && abstractC2373941Hpd2 != this.LJIILIIL) || !abstractC2373941Hpd2.LIZJ().isEmpty()) {
                    int iLIZIZ = abstractC2373941Hpd2.LIZIZ() - c2373391Hok.LIZJ;
                    if (iLIZIZ >= 0) {
                        c2373391Hok.LJIILJJIL(iLIZIZ);
                        abstractC2373941Hpd2.LJIIIIZZ(c2373391Hok);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("excess write of ");
                        sb3.append(-iLIZIZ);
                        throw new ExceptionWithContext(StringBuilderCache.release(sb3));
                    }
                }
            } catch (RuntimeException e2) {
                if (e2 instanceof ExceptionWithContext) {
                    exceptionWithContext = (ExceptionWithContext) e2;
                } else {
                    exceptionWithContext = new ExceptionWithContext(e2);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("...while writing section ");
                sb4.append(i4);
                exceptionWithContext.addContext(StringBuilderCache.release(sb4));
                throw exceptionWithContext;
            }
        }
        int i5 = c2373391Hok.LIZJ;
        if (i5 == this.LJIIZILJ) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(bArr, 32, i5 - 32);
                try {
                    int iDigest = messageDigest.digest(bArr, 12, 20);
                    if (iDigest == 20) {
                        int i6 = c2373391Hok.LIZJ;
                        Adler32 adler32 = new Adler32();
                        adler32.update(bArr, 12, i6 - 12);
                        int value = (int) adler32.getValue();
                        bArr[8] = (byte) value;
                        bArr[9] = (byte) (value >> 8);
                        bArr[10] = (byte) (value >> 16);
                        bArr[11] = (byte) (value >> 24);
                        return c2373391Hok.LIZIZ;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("unexpected digest write: ");
                    sb5.append(iDigest);
                    sb5.append(" bytes");
                    throw new RuntimeException(StringBuilderCache.release(sb5));
                } catch (DigestException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (NoSuchAlgorithmException e4) {
                throw new RuntimeException(e4);
            }
        }
        throw new RuntimeException("foreshortened write");
    }

    public final void LIZ(AbstractC2372861Hnt abstractC2372861Hnt) {
        if (abstractC2372861Hnt != null) {
            if (abstractC2372861Hnt instanceof C2372681Hnb) {
                this.LJFF.LJIIL((C2372681Hnb) abstractC2372861Hnt);
                return;
            }
            if (abstractC2372861Hnt instanceof C2372771Hnk) {
                this.LJI.LJIILIIL((C2372771Hnk) abstractC2372861Hnt);
                return;
            }
            if (abstractC2372861Hnt instanceof AbstractC2372791Hnm) {
                this.LJIIIZ.LJIIL((AbstractC2372791Hnm) abstractC2372861Hnt);
                return;
            }
            if (abstractC2372861Hnt instanceof C2372821Hnp) {
                this.LJIIIIZZ.LJIIL((C2372821Hnp) abstractC2372861Hnt);
                return;
            }
            if (abstractC2372861Hnt instanceof C2372831Hnq) {
                this.LJIIIIZZ.LJIIL(((C2372831Hnq) abstractC2372861Hnt).LJFF());
                return;
            } else if (abstractC2372861Hnt instanceof C2372701Hnd) {
                this.LJII.LJIIL(null);
                return;
            } else {
                if (!(abstractC2372861Hnt instanceof C2374511HqY)) {
                    return;
                }
                this.LJIILIIL.LJIIJJI((C2374511HqY) abstractC2372861Hnt);
                return;
            }
        }
        throw new NullPointerException("cst == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [X.1HqO] */
    public C2373841HpT(C2373751HpK c2373751HpK) {
        boolean z;
        this.LIZ = c2373751HpK;
        ?? r25 = new AbstractC2374021Hpl(this) { // from class: X.1HqO
            public final List<C2373851HpU> LJFF;

            @Override // X.AbstractC2374021Hpl
            public final void LJIIJ() {
            }

            @Override // X.AbstractC2373941Hpd
            public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
                return this.LJFF;
            }

            {
                super(null, this, 4);
                AbstractC2374371HqK abstractC2374371HqK = new AbstractC2374371HqK() { // from class: X.1HpU
                    @Override // X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT) {
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final int LIZLLL() {
                        return 112;
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return ItemType.TYPE_HEADER_ITEM;
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
                        String str;
                        int iLIZIZ;
                        int iLIZIZ2;
                        int iLIZIZ3;
                        int iLIZIZ4;
                        int iLIZIZ5;
                        int iLIZIZ6 = c2373841HpT.LIZLLL.LIZIZ();
                        MixedItemSection mixedItemSection = c2373841HpT.LIZIZ;
                        MixedItemSection mixedItemSection2 = c2373841HpT.LIZLLL;
                        int iLIZIZ7 = mixedItemSection.LIZIZ();
                        int iLIZIZ8 = mixedItemSection2.LIZIZ();
                        mixedItemSection2.LJFF();
                        int i = (iLIZIZ8 + mixedItemSection2.LJIIIIZZ) - iLIZIZ7;
                        int i2 = c2373841HpT.LIZ.LIZ;
                        if (i2 >= 28) {
                            str = "039";
                        } else if (i2 >= 26) {
                            str = "038";
                        } else if (i2 >= 24) {
                            str = "037";
                        } else {
                            str = "035";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dex\n");
                        sb.append(str);
                        sb.append("\u0000");
                        String strRelease = StringBuilderCache.release(sb);
                        if (c2373391Hok.LIZLLL()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("magic: ");
                            sb2.append(new C2372681Hnb(strRelease).LJFF());
                            c2373391Hok.LIZIZ(8, StringBuilderCache.release(sb2));
                            c2373391Hok.LIZIZ(4, "checksum");
                            c2373391Hok.LIZIZ(20, "signature");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("file_size:       ");
                            int i3 = c2373841HpT.LJIIZILJ;
                            if (i3 >= 0) {
                                sb3.append(C2374501HqX.LJ(i3));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb3));
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("header_size:     ");
                                sb4.append(C2374501HqX.LJ(112));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb4));
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("endian_tag:      ");
                                sb5.append(C2374501HqX.LJ(305419896));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb5));
                                c2373391Hok.LIZIZ(4, "link_size:       0");
                                c2373391Hok.LIZIZ(4, "link_off:        0");
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("map_off:         ");
                                sb6.append(C2374501HqX.LJ(iLIZIZ6));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb6));
                            } else {
                                throw new RuntimeException("file size not yet known");
                            }
                        }
                        int iLIZIZ9 = 0;
                        int i4 = 0;
                        do {
                            c2373391Hok.LJIIIZ(strRelease.charAt(i4));
                            i4++;
                        } while (i4 < 8);
                        c2373391Hok.LJIILJJIL(24);
                        int i5 = c2373841HpT.LJIIZILJ;
                        if (i5 >= 0) {
                            c2373391Hok.LJIIJ(i5);
                            c2373391Hok.LJIIJ(112);
                            c2373391Hok.LJIIJ(305419896);
                            c2373391Hok.LJIILJJIL(8);
                            c2373391Hok.LJIIJ(iLIZIZ6);
                            C2373951Hpe c2373951Hpe = c2373841HpT.LJFF;
                            c2373951Hpe.LJFF();
                            int size = c2373951Hpe.LJFF.size();
                            if (size == 0) {
                                iLIZIZ = 0;
                            } else {
                                iLIZIZ = c2373951Hpe.LIZIZ();
                            }
                            if (c2373391Hok.LIZLLL()) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("string_ids_size: ");
                                sb7.append(C2374501HqX.LJ(size));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb7));
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("string_ids_off:  ");
                                sb8.append(C2374501HqX.LJ(iLIZIZ));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb8));
                            }
                            c2373391Hok.LJIIJ(size);
                            c2373391Hok.LJIIJ(iLIZIZ);
                            C2373871HpW c2373871HpW = c2373841HpT.LJI;
                            c2373871HpW.LJFF();
                            int size2 = c2373871HpW.LJFF.size();
                            if (size2 == 0) {
                                iLIZIZ2 = 0;
                            } else {
                                iLIZIZ2 = c2373871HpW.LIZIZ();
                            }
                            if (size2 <= 65536) {
                                if (c2373391Hok.LIZLLL()) {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("type_ids_size:   ");
                                    sb9.append(C2374501HqX.LJ(size2));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb9));
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append("type_ids_off:    ");
                                    sb10.append(C2374501HqX.LJ(iLIZIZ2));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb10));
                                }
                                c2373391Hok.LJIIJ(size2);
                                c2373391Hok.LJIIJ(iLIZIZ2);
                                C2373931Hpc c2373931Hpc = c2373841HpT.LJII;
                                c2373931Hpc.LJFF();
                                int size3 = c2373931Hpc.LJFF.size();
                                if (size3 == 0) {
                                    iLIZIZ3 = 0;
                                } else {
                                    iLIZIZ3 = c2373931Hpc.LIZIZ();
                                    if (size3 > 65536) {
                                        throw new UnsupportedOperationException("too many proto ids");
                                    }
                                }
                                if (c2373391Hok.LIZLLL()) {
                                    StringBuilder sb11 = StringBuilderCache.get();
                                    sb11.append("proto_ids_size:  ");
                                    sb11.append(C2374501HqX.LJ(size3));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb11));
                                    StringBuilder sb12 = StringBuilderCache.get();
                                    sb12.append("proto_ids_off:   ");
                                    sb12.append(C2374501HqX.LJ(iLIZIZ3));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb12));
                                }
                                c2373391Hok.LJIIJ(size3);
                                c2373391Hok.LJIIJ(iLIZIZ3);
                                C2373971Hpg c2373971Hpg = c2373841HpT.LJIIIIZZ;
                                c2373971Hpg.LJFF();
                                int size4 = c2373971Hpg.LJFF.size();
                                if (size4 == 0) {
                                    iLIZIZ4 = 0;
                                } else {
                                    iLIZIZ4 = c2373971Hpg.LIZIZ();
                                }
                                if (c2373391Hok.LIZLLL()) {
                                    StringBuilder sb13 = StringBuilderCache.get();
                                    sb13.append("field_ids_size:  ");
                                    sb13.append(C2374501HqX.LJ(size4));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb13));
                                    StringBuilder sb14 = StringBuilderCache.get();
                                    sb14.append("field_ids_off:   ");
                                    sb14.append(C2374501HqX.LJ(iLIZIZ4));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb14));
                                }
                                c2373391Hok.LJIIJ(size4);
                                c2373391Hok.LJIIJ(iLIZIZ4);
                                C2373991Hpi c2373991Hpi = c2373841HpT.LJIIIZ;
                                c2373991Hpi.LJFF();
                                int size5 = c2373991Hpi.LJFF.size();
                                if (size5 == 0) {
                                    iLIZIZ5 = 0;
                                } else {
                                    iLIZIZ5 = c2373991Hpi.LIZIZ();
                                }
                                if (c2373391Hok.LIZLLL()) {
                                    StringBuilder sb15 = StringBuilderCache.get();
                                    sb15.append("method_ids_size: ");
                                    sb15.append(C2374501HqX.LJ(size5));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb15));
                                    StringBuilder sb16 = StringBuilderCache.get();
                                    sb16.append("method_ids_off:  ");
                                    sb16.append(C2374501HqX.LJ(iLIZIZ5));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb16));
                                }
                                c2373391Hok.LJIIJ(size5);
                                c2373391Hok.LJIIJ(iLIZIZ5);
                                C2373861HpV c2373861HpV = c2373841HpT.LJIIJ;
                                c2373861HpV.LJFF();
                                int size6 = c2373861HpV.LJFF.size();
                                if (size6 != 0) {
                                    iLIZIZ9 = c2373861HpV.LIZIZ();
                                }
                                if (c2373391Hok.LIZLLL()) {
                                    StringBuilder sb17 = StringBuilderCache.get();
                                    sb17.append("class_defs_size: ");
                                    sb17.append(C2374501HqX.LJ(size6));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb17));
                                    StringBuilder sb18 = StringBuilderCache.get();
                                    sb18.append("class_defs_off:  ");
                                    sb18.append(C2374501HqX.LJ(iLIZIZ9));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb18));
                                }
                                c2373391Hok.LJIIJ(size6);
                                c2373391Hok.LJIIJ(iLIZIZ9);
                                if (c2373391Hok.LIZLLL()) {
                                    StringBuilder sb19 = StringBuilderCache.get();
                                    sb19.append("data_size:       ");
                                    sb19.append(C2374501HqX.LJ(i));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb19));
                                    StringBuilder sb20 = StringBuilderCache.get();
                                    sb20.append("data_off:        ");
                                    sb20.append(C2374501HqX.LJ(iLIZIZ7));
                                    c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb20));
                                }
                                c2373391Hok.LJIIJ(i);
                                c2373391Hok.LJIIJ(iLIZIZ7);
                                return;
                            }
                            throw new DexIndexOverflowException(String.format("Too many type identifiers to fit in one dex file: %1$d; max is %2$d.%nYou may try using multi-dex. If multi-dex is enabled then the list of classes for the main dex list is too large.", Integer.valueOf(c2373871HpW.LIZJ().size()), Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)));
                        }
                        throw new RuntimeException("file size not yet known");
                    }
                };
                abstractC2374371HqK.LJII(0);
                this.LJFF = Collections.singletonList(abstractC2374371HqK);
            }
        };
        this.LJIILL = r25;
        MixedItemSection.SortType sortType = MixedItemSection.SortType.NONE;
        MixedItemSection mixedItemSection = new MixedItemSection(null, this, 4, sortType);
        this.LIZJ = mixedItemSection;
        MixedItemSection.SortType sortType2 = MixedItemSection.SortType.TYPE;
        MixedItemSection mixedItemSection2 = new MixedItemSection("word_data", this, 4, sortType2);
        this.LIZIZ = mixedItemSection2;
        MixedItemSection mixedItemSection3 = new MixedItemSection("string_data", this, 1, MixedItemSection.SortType.INSTANCE);
        this.LJ = mixedItemSection3;
        MixedItemSection mixedItemSection4 = new MixedItemSection(null, this, 1, sortType);
        this.LJIIJJI = mixedItemSection4;
        MixedItemSection mixedItemSection5 = new MixedItemSection("byte_data", this, 1, sortType2);
        this.LJIILJJIL = mixedItemSection5;
        C2373951Hpe c2373951Hpe = new C2373951Hpe(this);
        this.LJFF = c2373951Hpe;
        C2373871HpW c2373871HpW = new C2373871HpW(this);
        this.LJI = c2373871HpW;
        C2373931Hpc c2373931Hpc = new C2373931Hpc(this);
        this.LJII = c2373931Hpc;
        C2373971Hpg c2373971Hpg = new C2373971Hpg(this);
        this.LJIIIIZZ = c2373971Hpg;
        C2373991Hpi c2373991Hpi = new C2373991Hpi(this);
        this.LJIIIZ = c2373991Hpi;
        C2373861HpV c2373861HpV = new C2373861HpV(this);
        this.LJIIJ = c2373861HpV;
        MixedItemSection mixedItemSection6 = new MixedItemSection("map", this, 4, sortType);
        this.LIZLLL = mixedItemSection6;
        if (c2373751HpK.LIZ >= 26) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C2374041Hpn c2374041Hpn = new C2374041Hpn(this);
            this.LJIIL = c2374041Hpn;
            C2374011Hpk c2374011Hpk = new C2374011Hpk(this);
            this.LJIILIIL = c2374011Hpk;
            this.LJIILLIIL = new AbstractC2373941Hpd[]{r25, c2373951Hpe, c2373871HpW, c2373931Hpc, c2373971Hpg, c2373991Hpi, c2373861HpV, c2374041Hpn, c2374011Hpk, mixedItemSection2, mixedItemSection, mixedItemSection3, mixedItemSection5, mixedItemSection4, mixedItemSection6};
        } else {
            this.LJIIL = null;
            this.LJIILIIL = null;
            this.LJIILLIIL = new AbstractC2373941Hpd[]{r25, c2373951Hpe, c2373871HpW, c2373931Hpc, c2373971Hpg, c2373991Hpi, c2373861HpV, mixedItemSection2, mixedItemSection, mixedItemSection3, mixedItemSection5, mixedItemSection4, mixedItemSection6};
        }
        this.LJIIZILJ = -1;
    }
}
