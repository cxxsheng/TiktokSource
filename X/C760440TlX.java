package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ClipCreateParams;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasTrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0TlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760440TlX {
    public static final C760440TlX LIZ = new C760440TlX();
    public static boolean LIZIZ;

    public static boolean LJI(int i) {
        return i > 0 && ((((float) i) / 90.0f) + ((float) 1)) % ((float) 2) == 0.0f;
    }

    public static Pair LJ(NLECanvasClip nLECanvasClip) {
        ClipCropDecoration clipCropDecoration = (ClipCropDecoration) nLECanvasClip.getDecoration(ClipCropDecoration.class);
        if (clipCropDecoration != null) {
            return TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(nLECanvasClip.getResourceWidth() * clipCropDecoration.getCroppedWidthRatio())), Integer.valueOf(MathKt__MathJVMKt.roundToInt(nLECanvasClip.getResourceHeight() * clipCropDecoration.getCroppedHeightRatio())));
        }
        return TuplesKt.to(Integer.valueOf(nLECanvasClip.getResourceWidth()), Integer.valueOf(nLECanvasClip.getResourceHeight()));
    }

    public static boolean LJFF(PackComposer packComposer) {
        float originWidth;
        int originHeight;
        Intrinsics.checkNotNullParameter(packComposer, "packComposer");
        if (!Intrinsics.areEqual(packComposer.isForce9to16Mode(), Boolean.TRUE)) {
            List<ClipComposer> clips = packComposer.getClips();
            if ((clips instanceof Collection) && clips.isEmpty()) {
                return true;
            }
            for (ClipComposer clipComposer : clips) {
                boolean zLJI = LJI(clipComposer.getOriginRotation());
                RatioUtils ratioUtils = RatioUtils.INSTANCE;
                if (zLJI) {
                    originWidth = clipComposer.getOriginHeight();
                    originHeight = clipComposer.getOriginWidth();
                } else {
                    originWidth = clipComposer.getOriginWidth();
                    originHeight = clipComposer.getOriginHeight();
                }
                if (!ratioUtils.is9to16(originWidth / originHeight)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static Pair LJII(Pair pair, Pair pair2) {
        if (((Number) pair.getFirst()).intValue() != 0 && ((Number) pair.getSecond()).intValue() != 0) {
            return pair;
        }
        return pair2;
    }

    public static Pair LJIIIIZZ(boolean z, Pair pair) {
        if (z) {
            return TuplesKt.to(pair.getSecond(), pair.getFirst());
        }
        return TuplesKt.to(pair.getFirst(), pair.getSecond());
    }

    public static List LIZ(List clips, Pair surfaceSize, boolean z, InterfaceC761150Tmg interfaceC761150Tmg) {
        NLECanvasClip nLECanvasClipLIZ;
        String fileUrl;
        Pair<Integer, Integer> canvasSize;
        int i;
        ClipCreateParams c767060TwD;
        String fileUri;
        Intrinsics.checkNotNullParameter(clips, "clips");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stage:[buildClips] clips.size:");
        sb.append(clips.size());
        toolsLogger.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(clips, 10));
        Iterator it = clips.iterator();
        while (true) {
            int i2 = 0;
            if (it.hasNext()) {
                ClipComposer clipComposer = (ClipComposer) it.next();
                InfiniResourceMode type = clipComposer.getType();
                InfiniResourceMode infiniResourceMode = InfiniResourceMode.VIDEO;
                if (type == infiniResourceMode) {
                    if (clipComposer.getType() == infiniResourceMode) {
                        boolean zLJI = LJI(clipComposer.getOriginRotation());
                        Pair<Integer, Integer> canvasSize2 = clipComposer.getCanvasSize();
                        if (canvasSize2 == null) {
                            canvasSize2 = LJII(LJIIIIZZ(zLJI, TuplesKt.to(Integer.valueOf(clipComposer.getOriginWidth()), Integer.valueOf(clipComposer.getOriginHeight()))), surfaceSize);
                        }
                        ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stage:[clipComposer->video] composer.canvasSize:");
                        sb2.append(clipComposer.getCanvasSize());
                        sb2.append(" needSwapWH:");
                        sb2.append(zLJI);
                        sb2.append(" width:");
                        sb2.append(clipComposer.getOriginWidth());
                        sb2.append(" height:");
                        sb2.append(clipComposer.getOriginHeight());
                        sb2.append("renderRotate:");
                        sb2.append(clipComposer.getRenderRotate());
                        toolsLogger2.LIZ(c1776250wDM2, StringBuilderCache.release(sb2));
                        String fileUrl2 = clipComposer.getFileUrl();
                        if (fileUrl2 != null && fileUrl2.length() != 0) {
                            fileUri = clipComposer.getFileUrl();
                        } else {
                            fileUri = clipComposer.getFileUri();
                        }
                        c767060TwD = new C767050TwC(fileUri, clipComposer.getDuration(), clipComposer.getStartTime(), clipComposer.getEndTime(), canvasSize2, surfaceSize, clipComposer.getOriginBitrate(), clipComposer.getOriginFps(), clipComposer.getOriginCodeId(), clipComposer.getFileUri(), z, clipComposer.getBackground(), clipComposer.getRenderScale(), clipComposer.getRenderTransform(), clipComposer.getRenderMirror(), clipComposer.getRenderRotate(), clipComposer.getRenderAnimPath(), clipComposer.getRenderAnimJsonParams(), clipComposer.getInitVolume(), clipComposer.getClipCropLeftTopPoint(), clipComposer.getClipCropRightBottomPoint(), clipComposer.getCanvasBorderWidth(), clipComposer.getCanvasBorderColor(), clipComposer.getEndTransition(), clipComposer.getStartTimeInTrack(), clipComposer.getEndTimeInTrack(), clipComposer.getClipAnimationInfo(), clipComposer.getClipAnimationStartEndTime(), clipComposer.getEnable(), 1024);
                    } else {
                        throw new IllegalArgumentException("unsupported composer type");
                    }
                } else {
                    InfiniResourceMode type2 = clipComposer.getType();
                    InfiniResourceMode infiniResourceMode2 = InfiniResourceMode.IMAGE;
                    if (type2 == infiniResourceMode2) {
                        if (clipComposer.getType() == infiniResourceMode2) {
                            boolean zLJI2 = LJI(clipComposer.getOriginRotation());
                            ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                            C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("stage:[clipComposer->image] composer.canvasSize:");
                            sb3.append(clipComposer.getCanvasSize());
                            sb3.append(" needSwapWH:");
                            sb3.append(zLJI2);
                            sb3.append(" width:");
                            sb3.append(clipComposer.getOriginWidth());
                            sb3.append(" height:");
                            sb3.append(clipComposer.getOriginHeight());
                            sb3.append("originRotation:");
                            sb3.append(clipComposer.getOriginRotation());
                            toolsLogger3.LIZ(c1776250wDM3, StringBuilderCache.release(sb3));
                            if (LIZIZ && clipComposer.getRgbaBufferPath() != null && clipComposer.getRgbaWidth() != -1 && clipComposer.getRgbaHeight() != -1) {
                                fileUrl = clipComposer.getRgbaBufferPath();
                                Intrinsics.checkNotNull(fileUrl);
                                canvasSize = clipComposer.getCanvasSize();
                                if (canvasSize == null) {
                                    canvasSize = LJII(LJIIIIZZ(zLJI2, TuplesKt.to(Integer.valueOf(clipComposer.getRgbaWidth()), Integer.valueOf(clipComposer.getRgbaHeight()))), surfaceSize);
                                }
                                i = 2;
                            } else {
                                fileUrl = clipComposer.getFileUrl();
                                canvasSize = clipComposer.getCanvasSize();
                                if (canvasSize == null) {
                                    canvasSize = LJII(LJIIIIZZ(zLJI2, TuplesKt.to(Integer.valueOf(clipComposer.getOriginWidth()), Integer.valueOf(clipComposer.getOriginHeight()))), surfaceSize);
                                }
                                i = 1;
                            }
                            c767060TwD = new C767060TwD(fileUrl, clipComposer.getFileUrl(), i, canvasSize, surfaceSize, clipComposer.getDuration(), clipComposer.getStartTime(), clipComposer.getEndTime(), clipComposer.getFileUri(), z, clipComposer.getOriginRotation(), clipComposer.getBackground(), clipComposer.getRenderScale(), clipComposer.getRenderTransform(), clipComposer.getRenderMirror(), clipComposer.getRenderRotate(), clipComposer.getRenderAnimPath(), clipComposer.getRenderAnimJsonParams(), clipComposer.getClipCropLeftTopPoint(), clipComposer.getClipCropRightBottomPoint(), clipComposer.getCanvasBorderWidth(), clipComposer.getCanvasBorderColor(), clipComposer.getEndTransition(), clipComposer.getStartTimeInTrack(), clipComposer.getEndTimeInTrack(), clipComposer.getClipAnimationInfo(), clipComposer.getClipAnimationStartEndTime(), clipComposer.getEnable(), 1048576);
                        } else {
                            throw new IllegalArgumentException("unsupported composer type");
                        }
                    } else {
                        throw new IllegalArgumentException("unsupported composer type");
                    }
                }
                arrayList.add(c767060TwD);
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ClipCreateParams clipCreateParams = (ClipCreateParams) it2.next();
                    if (clipCreateParams instanceof C767050TwC) {
                        nLECanvasClipLIZ = C767040TwB.LIZ((C767050TwC) clipCreateParams);
                    } else if (clipCreateParams instanceof C767060TwD) {
                        nLECanvasClipLIZ = C767030TwA.LIZ((C767060TwD) clipCreateParams);
                    } else {
                        throw new IllegalArgumentException("unsupported composer type");
                    }
                    arrayList2.add(nLECanvasClipLIZ);
                }
                if (interfaceC761150Tmg != null) {
                    List<ClipTrimDecoration> listLIZ = interfaceC761150Tmg.LIZ(arrayList, arrayList2);
                    if (listLIZ.size() == arrayList2.size()) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ((CanvasClip) next).addDecoration(listLIZ.get(i2));
                            i2 = i3;
                        }
                    }
                }
                return arrayList2;
            }
        }
    }

    public final InfiniTrackModel LIZIZ(PackComposer packComposer, Pair surfaceSize, InterfaceC762500Tor interfaceC762500Tor, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(packComposer, "packComposer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        boolean zLJFF = LJFF(packComposer);
        return LIZLLL(this, LIZ(packComposer.getClips(), surfaceSize, zLJFF, new C761160Tmh()), surfaceSize, zLJFF, Intrinsics.areEqual(packComposer.isCanvasEqualRenderCanvas(), Boolean.TRUE), null, interfaceC762500Tor, z2, 48);
    }

    public static InfiniTrackModel LIZLLL(C760440TlX c760440TlX, List clips, Pair surfaceSize, boolean z, boolean z2, String str, InterfaceC762500Tor interfaceC762500Tor, boolean z3, int i) {
        boolean z4;
        int iIntValue;
        int iIntValue2;
        PreviewRenderInfo previewRenderInfoLIZ;
        String externalTrackName = str;
        boolean z5 = false;
        if ((i & 16) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i & 32) != 0) {
            externalTrackName = "";
        }
        InterfaceC762500Tor c762420Toj = null;
        if ((i & 128) == 0) {
            c762420Toj = interfaceC762500Tor;
        }
        if ((i & 512) == 0) {
            z5 = z3;
        }
        c760440TlX.getClass();
        Intrinsics.checkNotNullParameter(clips, "clips");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(externalTrackName, "externalTrackName");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(clips);
        NLECanvasTrack nLECanvasTrack = new NLECanvasTrack(arrayList, "");
        List<CanvasClip> listMo982getClipList = nLECanvasTrack.mo982getClipList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMo982getClipList, 10));
        Iterator<T> it = listMo982getClipList.iterator();
        while (it.hasNext()) {
            NLECanvasClip nLECanvasClip = (NLECanvasClip) it.next();
            arrayList2.add(TuplesKt.to(Float.valueOf(((Number) LJ(nLECanvasClip).getFirst()).intValue()), Float.valueOf(((Number) LJ(nLECanvasClip).getSecond()).intValue())));
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: X.02BG
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Pair pair2 = (Pair) t2;
                Pair pair3 = (Pair) t3;
                return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((Number) pair2.getFirst()).floatValue() / ((Number) pair2.getSecond()).floatValue()), Float.valueOf(((Number) pair3.getFirst()).floatValue() / ((Number) pair3.getSecond()).floatValue()));
            }
        }));
        if (pair != null) {
            iIntValue = (int) ((Number) pair.getFirst()).floatValue();
            iIntValue2 = (int) ((Number) pair.getSecond()).floatValue();
        } else {
            iIntValue = ((Number) surfaceSize.getFirst()).intValue();
            iIntValue2 = ((Number) surfaceSize.getSecond()).intValue();
        }
        if (z5) {
            if (c762420Toj != null) {
                C762070ToA c762070ToA = C761400Tn5.LIZ;
                previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniMainTrackModelCreateFactory.buildTrackModel.useStrategy", C761230Tmo.LIZ(RenderBuz.MAIN_TRACK, RenderOp.ADD), new C762170ToK(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), surfaceSize, 4), !z2, 16), c762420Toj);
                return new InfiniTrackModel(nLECanvasTrack, previewRenderInfoLIZ, z4, externalTrackName, MainTrackMode.NORMAL);
            }
        } else {
            if (c762420Toj == null) {
            }
            C762070ToA c762070ToA2 = C761400Tn5.LIZ;
            previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniMainTrackModelCreateFactory.buildTrackModel", C761230Tmo.LIZ(RenderBuz.MAIN_TRACK, RenderOp.ADD), new C762170ToK(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), surfaceSize, 4), !z2, true), c762420Toj);
            return new InfiniTrackModel(nLECanvasTrack, previewRenderInfoLIZ, z4, externalTrackName, MainTrackMode.NORMAL);
        }
        c762420Toj = new C762420Toj(z);
        C762070ToA c762070ToA22 = C761400Tn5.LIZ;
        previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniMainTrackModelCreateFactory.buildTrackModel", C761230Tmo.LIZ(RenderBuz.MAIN_TRACK, RenderOp.ADD), new C762170ToK(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), surfaceSize, 4), !z2, true), c762420Toj);
        return new InfiniTrackModel(nLECanvasTrack, previewRenderInfoLIZ, z4, externalTrackName, MainTrackMode.NORMAL);
    }
}
