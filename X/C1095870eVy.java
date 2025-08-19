package X;

import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentEmojiSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEEditor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095870eVy {
    public final DefaultNLEIdVEIndexMapper LIZ;
    public VEEditor LIZIZ;
    public NLEModel LIZJ;
    public C1096650eXE LIZLLL;
    public SurfaceView LJ;

    public final VEEditor LIZLLL() {
        VEEditor vEEditor = this.LIZIZ;
        if (vEEditor != null) {
            return vEEditor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
        return null;
    }

    public C1095870eVy(DefaultNLEIdVEIndexMapper indexMapper) {
        Intrinsics.checkNotNullParameter(indexMapper, "indexMapper");
        this.LIZ = indexMapper;
    }

    public final float LIZJ(NLETrack nLETrack) {
        float width;
        NLEModel nLEModel = this.LIZJ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        float fLJJJJLI = nLEModel.LJJJJLI();
        if (this.LJ == null) {
            width = 1.0f;
        } else {
            width = r2.getWidth() / r2.getHeight();
        }
        return nLETrack.LJJJLIIL(fLJJJJLI, width);
    }

    public final void LIZIZ(NLETrackSlot slot) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(slot, "slot");
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = slot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
        Integer numLJIIJ = defaultNLEIdVEIndexMapper.LJIIJ(uuid);
        if (numLJIIJ == null) {
            iIntValue = 0;
        } else {
            iIntValue = numLJIIJ.intValue();
        }
        int iRemoveInfoSticker = LIZLLL().removeInfoSticker(iIntValue);
        TransmitHandler transmitHandler = C1098040eZT.a;
        C1098040eZT.LIZIZ(iRemoveInfoSticker, "NLEMediaJ", Intrinsics.stringPlus("incrementRemoveInfoSticker, ret=", Integer.valueOf(iRemoveInfoSticker)));
        if (iRemoveInfoSticker >= 0) {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
            String uuid2 = slot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
            defaultNLEIdVEIndexMapper2.LJIJJLI(null, uuid2);
        }
    }

    public final void LIZ(NLETrack track, NLETrackSlot slot, NLETrackSlot nLETrackSlot) {
        int iAddInfoSticker;
        String strLJ;
        int iAddInfoStickerWithBuffer;
        float fLIZJ;
        float fLIZLLL;
        int iAddTextStickerWithInitInfo;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        JSONObject jSONObject;
        Object obj;
        int iAddEmojiSticker;
        String strLJ2;
        int iAddInfoSticker2;
        String strLJIIJ;
        NLEResourceNode nLEResourceNodeLJIIJ;
        String strLJ3;
        String strLJ4;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentImageSticker nLESegmentImageStickerLJIIIZ = NLESegmentImageSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
        NLEModel nLEModel = null;
        String strLJIILL = null;
        int iIntValue = -1;
        if (nLESegmentImageStickerLJIIIZ == null) {
            NLESegmentInfoSticker nLESegmentInfoStickerLJIIIZ = NLESegmentInfoSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
            boolean zLIZLLL = false;
            if (nLESegmentInfoStickerLJIIIZ == null) {
                NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
                if (nLESegmentTextStickerLJIIIZ == null) {
                    NLESegment nLESegmentLJJLIIIJILLIZJL2 = slot.LJJLIIIJILLIZJL();
                    long jNLESegmentEmojiSticker_dynamicCast = NLEEditorJniJNI.NLESegmentEmojiSticker_dynamicCast(NLENode.getCPtr(nLESegmentLJJLIIIJILLIZJL2), nLESegmentLJJLIIIJILLIZJL2);
                    if (jNLESegmentEmojiSticker_dynamicCast == 0) {
                        NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ = NLESegmentSubtitleSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
                        if (nLESegmentSubtitleStickerLJIIIZ != null && (strLJ2 = nLESegmentSubtitleStickerLJIIIZ.LJIIJJI().LJ()) != null) {
                            ArrayList<String> arrayListLJ = nLESegmentSubtitleStickerLJIIIZ.LJ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJ, "segment.infoStringList");
                            Object[] array = arrayListLJ.toArray(new String[0]);
                            if (array != null) {
                                String[] strArr = (String[]) array;
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
                                String uuid = slot.getUUID();
                                Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                                Integer numLJIIJ = defaultNLEIdVEIndexMapper.LJIIJ(uuid);
                                if (numLJIIJ == null || (iAddInfoSticker2 = numLJIIJ.intValue()) < 0) {
                                    if (strArr.length == 0) {
                                        iAddInfoSticker2 = LIZLLL().addInfoSticker(strLJ2, null);
                                    } else {
                                        iAddInfoSticker2 = LIZLLL().addInfoSticker(strLJ2, strArr);
                                    }
                                }
                                TransmitHandler transmitHandler = C1098040eZT.a;
                                C1098040eZT.LIZIZ(iAddInfoSticker2, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSubtitleSticker Ret: ", Integer.valueOf(iAddInfoSticker2)));
                                if (iAddInfoSticker2 < 0) {
                                    C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSubtitleSticker error from ve, Path: ", strLJ2));
                                }
                                NLEResourceNode nLEResourceNodeLJIIL = nLESegmentSubtitleStickerLJIIIZ.LJIIL();
                                if (nLEResourceNodeLJIIL != null && (strLJ4 = nLEResourceNodeLJIIL.LJ()) != null) {
                                    LIZLLL().setSrtInfo(iAddInfoSticker2, C724860SOr.LIZ(slot.LJIIJJI()), strLJ4);
                                }
                                NLEStyText nLEStyTextLJIILIIL = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                                if (nLEStyTextLJIILIIL != null && (nLEResourceNodeLJIIJ = nLEStyTextLJIILIIL.LJIIJ()) != null && (strLJ3 = nLEResourceNodeLJIIJ.LJ()) != null) {
                                    LIZLLL().setSrtFont(iAddInfoSticker2, strLJ3);
                                }
                                NLEStyText nLEStyTextLJIILIIL2 = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                                if (nLEStyTextLJIILIIL2 != null) {
                                    LIZLLL().setSrtColor(iAddInfoSticker2, (int) nLEStyTextLJIILIIL2.LJIJ());
                                }
                                if (nLESegmentSubtitleStickerLJIIIZ.LJIILJJIL() && (strLJIIJ = nLESegmentSubtitleStickerLJIIIZ.LJIIJ()) != null && strLJIIJ.length() > 0) {
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
                                    String strLJIIJ2 = nLESegmentSubtitleStickerLJIIIZ.LJIIJ();
                                    Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "segment.connectedAudioSlotUUID");
                                    Integer numLJII = defaultNLEIdVEIndexMapper2.LJII(strLJIIJ2);
                                    if (numLJII != null) {
                                        iIntValue = numLJII.intValue();
                                    }
                                    VEEditor vEEditorLIZLLL = LIZLLL();
                                    int iLIZ = C724860SOr.LIZ(slot.LJIIJJI());
                                    int iLIZ2 = C724860SOr.LIZ(nLESegmentSubtitleStickerLJIIIZ.getTimeClipStart());
                                    int iLIZ3 = C724860SOr.LIZ(nLESegmentSubtitleStickerLJIIIZ.getTimeClipEnd());
                                    NLEStyStickerAnim nLEStyStickerAnimLIZIZ = nLESegmentSubtitleStickerLJIIIZ.LIZIZ();
                                    if (nLEStyStickerAnimLIZIZ != null) {
                                        zLIZLLL = nLEStyStickerAnimLIZIZ.LIZLLL();
                                    }
                                    C1098040eZT.LIZIZ(iAddInfoSticker2, "NLEMediaJ", "addOrUpdateSubtitleSticker srtAudioInfoRes: " + vEEditorLIZLLL.setSrtAudioInfo(iAddInfoSticker2, iIntValue, iLIZ, iLIZ2, iLIZ3, zLIZLLL) + ", audioIndex: " + iIntValue);
                                }
                                LJ(track, iAddInfoSticker2, slot, nLETrackSlot, nLESegmentSubtitleStickerLJIIIZ);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                        return;
                    }
                    NLESegmentEmojiSticker nLESegmentEmojiSticker = new NLESegmentEmojiSticker(jNLESegmentEmojiSticker_dynamicCast, true);
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper3 = this.LIZ;
                    String uuid2 = slot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                    Integer numLJIIJ2 = defaultNLEIdVEIndexMapper3.LJIIJ(uuid2);
                    if (numLJIIJ2 == null || (iAddEmojiSticker = numLJIIJ2.intValue()) < 0) {
                        iAddEmojiSticker = LIZLLL().addEmojiSticker(nLESegmentEmojiSticker.LJIIIZ());
                    }
                    TransmitHandler transmitHandler2 = C1098040eZT.a;
                    C1098040eZT.LIZIZ(iAddEmojiSticker, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateEmojiSticker Ret: ", Integer.valueOf(iAddEmojiSticker)));
                    if (iAddEmojiSticker < 0) {
                        C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateEmojiSticker error from ve, Path: ", nLESegmentEmojiSticker.LJIIIZ()));
                    }
                    LJ(track, iAddEmojiSticker, slot, nLETrackSlot, nLESegmentEmojiSticker);
                    return;
                }
                String strLJIILL2 = nLESegmentTextStickerLJIIIZ.LJIILL();
                if (strLJIILL2 != null) {
                    try {
                        jSONObject = new JSONObject(strLJIILL2);
                        obj = jSONObject.get("fontPath");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.nlemediajava.h.NLEStickerHelper", "aoruslotesti", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    if (obj != null) {
                        String strLIZ = C1122590fD4.LIZ((String) obj);
                        if (strLIZ != null) {
                            jSONObject.put("fontPath", strLIZ);
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "effectJson.toString()");
                        strLJIILL2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper4 = this.LIZ;
                        String uuid3 = slot.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                        Integer numLJIIJ3 = defaultNLEIdVEIndexMapper4.LJIIJ(uuid3);
                        if (numLJIIJ3 != null && (iAddTextStickerWithInitInfo = numLJIIJ3.intValue()) >= 0) {
                            if (nLETrackSlot == null) {
                                nLESegmentLJJLIIIJILLIZJL = null;
                            } else {
                                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
                            }
                            NLESegmentTextSticker nLESegmentTextStickerLJIIIZ2 = NLESegmentTextSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
                            if (nLESegmentTextStickerLJIIIZ2 != null) {
                                strLJIILL = nLESegmentTextStickerLJIIIZ2.LJIILL();
                            }
                            if (!Intrinsics.areEqual(strLJIILL2, strLJIILL)) {
                                LIZLLL().updateTextSticker(iAddTextStickerWithInitInfo, strLJIILL2);
                            }
                        } else {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            float alpha = nLESegmentTextStickerLJIIIZ.getAlpha();
                            NLEModel nLEModel2 = this.LIZJ;
                            if (nLEModel2 != null) {
                                nLEModel = nLEModel2;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("nleModel");
                            }
                            NLEMatrix nLEMatrixLJJL = nLEModel.LJJL(slot);
                            if (nLEMatrixLJJL == null) {
                                fLIZJ = 0.0f;
                                fLIZLLL = 0.0f;
                            } else {
                                fLIZJ = nLEMatrixLJJL.LIZJ();
                                fLIZLLL = nLEMatrixLJJL.LIZLLL();
                            }
                            slot.LJIIJ();
                            LIZJ(track);
                            float fLJIIIZ = slot.LJIIIZ();
                            jSONObject3.put("pos_x", Float.valueOf(fLIZJ));
                            jSONObject3.put("pos_y", Float.valueOf(fLIZLLL));
                            jSONObject3.put("rotate", Float.valueOf(fLJIIIZ));
                            jSONObject3.put("alpha", Float.valueOf(alpha));
                            jSONObject2.put("info_sticker_default_params", jSONObject3);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "jsonObject.toString()");
                            iAddTextStickerWithInitInfo = LIZLLL().addTextStickerWithInitInfo(strLJIILL2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        }
                        TransmitHandler transmitHandler3 = C1098040eZT.a;
                        C1098040eZT.LIZIZ(iAddTextStickerWithInitInfo, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotTextSticker Ret: ", Integer.valueOf(iAddTextStickerWithInitInfo)));
                        if (iAddTextStickerWithInitInfo < 0) {
                            C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotTextSticker error from ve, Path: ", strLJIILL2));
                        }
                        LJ(track, iAddTextStickerWithInitInfo, slot, nLETrackSlot, nLESegmentTextStickerLJIIIZ);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                return;
            }
            if (!nLESegmentInfoStickerLJIIIZ.LJIIJ()) {
                strLJ = nLESegmentInfoStickerLJIIIZ.LJIIJJI().LJ();
                if (strLJ == null) {
                    return;
                }
            } else {
                strLJ = "";
            }
            ArrayList<String> arrayListLJ2 = nLESegmentInfoStickerLJIIIZ.LJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJ2, "segment.infoStringList");
            Object[] array2 = arrayListLJ2.toArray(new String[0]);
            if (array2 != null) {
                String[] strArr2 = (String[]) array2;
                TransmitHandler transmitHandler4 = C1098040eZT.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resPath = ");
                sb.append(strLJ);
                sb.append(",params = ");
                sb.append(strArr2);
                C1098040eZT.LIZLLL("NLEMediaJ", StringBuilderCache.release(sb));
                if (strLJ.length() == 0) {
                    return;
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper5 = this.LIZ;
                String uuid4 = slot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
                Integer numLJIIJ4 = defaultNLEIdVEIndexMapper5.LJIIJ(uuid4);
                if (numLJIIJ4 == null || (iAddInfoStickerWithBuffer = numLJIIJ4.intValue()) < 0) {
                    if (!nLESegmentInfoStickerLJIIIZ.LJIIJ()) {
                        if (strArr2.length == 0) {
                            iAddInfoStickerWithBuffer = LIZLLL().addInfoSticker(strLJ, null);
                        } else {
                            iAddInfoStickerWithBuffer = LIZLLL().addInfoSticker(strLJ, strArr2);
                        }
                    } else {
                        iAddInfoStickerWithBuffer = LIZLLL().addInfoStickerWithBuffer();
                    }
                }
                C1098040eZT.LIZIZ(iAddInfoStickerWithBuffer, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotInfoSticker Ret: ", Integer.valueOf(iAddInfoStickerWithBuffer)));
                if (iAddInfoStickerWithBuffer < 0) {
                    C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotInfoSticker error from ve, Ptah: ", strLJ));
                }
                LJ(track, iAddInfoStickerWithBuffer, slot, nLETrackSlot, nLESegmentInfoStickerLJIIIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        String strLJ5 = nLESegmentImageStickerLJIIIZ.LJIIJ().LJ();
        if (strLJ5 != null) {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper6 = this.LIZ;
            String uuid5 = slot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
            Integer numLJIIJ5 = defaultNLEIdVEIndexMapper6.LJIIJ(uuid5);
            if (numLJIIJ5 == null || (iAddInfoSticker = numLJIIJ5.intValue()) < 0) {
                if (slot.LJIJI() && slot.LJIJ() && (slot.LJJ() || slot.LJJI())) {
                    iAddInfoSticker = LIZLLL().addImageSticker(strLJ5, slot.LJIIL(), slot.LJIILIIL(), slot.LJIIIIZZ(), slot.LJII());
                } else {
                    iAddInfoSticker = LIZLLL().addInfoSticker(strLJ5, null);
                }
            }
            TransmitHandler transmitHandler5 = C1098040eZT.a;
            C1098040eZT.LIZIZ(iAddInfoSticker, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateImageSticker Ret: ", Integer.valueOf(iAddInfoSticker)));
            if (iAddInfoSticker < 0) {
                C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateImageSticker error from ve, path: ", strLJ5));
            }
            LJ(track, iAddInfoSticker, slot, nLETrackSlot, nLESegmentImageStickerLJIIIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0242 A[PHI: r7
      0x0242: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String) binds: [B:143:0x0240, B:126:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x032b A[PHI: r5 r6
      0x032b: PHI (r5v3 java.nio.ByteBuffer) = (r5v1 java.nio.ByteBuffer), (r5v4 java.nio.ByteBuffer) binds: [B:183:0x0302, B:173:0x02ec] A[DONT_GENERATE, DONT_INLINE]
      0x032b: PHI (r6v5 java.io.RandomAccessFile) = (r6v4 java.io.RandomAccessFile), (r6v6 java.io.RandomAccessFile) binds: [B:183:0x0302, B:173:0x02ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.ies.nle.editor_jni.NLETrack r22, int r23, com.bytedance.ies.nle.editor_jni.NLETrackSlot r24, com.bytedance.ies.nle.editor_jni.NLETrackSlot r25, com.bytedance.ies.nle.editor_jni.NLESegmentSticker r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1095870eVy.LJ(com.bytedance.ies.nle.editor_jni.NLETrack, int, com.bytedance.ies.nle.editor_jni.NLETrackSlot, com.bytedance.ies.nle.editor_jni.NLETrackSlot, com.bytedance.ies.nle.editor_jni.NLESegmentSticker):void");
    }
}
