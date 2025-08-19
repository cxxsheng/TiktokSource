package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.InfoStickerFetcher;
import com.ss.android.ugc.aweme.tools.infini.core.nle.EffectHandleOldFallback;
import com.ss.android.ugc.aweme.videoquality.processor.PublishStageAllSceneVideoConfigProcessor;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishVideoOutputSizeProcessor;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TYX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYX extends InfiniBaseNLECompiler {
    public static final /* synthetic */ int LJIJJ = 0;
    public final InfiniPackData LJIILIIL;
    public final CreationData LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public VEWatermarkParam LJIJ;
    public final C749440TLf LJIJI;

    /* JADX WARN: Removed duplicated region for block: B:42:0x0128  */
    @kotlin.Deprecated(message = "Use InfiniPackRemuxHelper#shouldRecode Instead")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TYX.LJIILJJIL():boolean");
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final void LJFF(C756310Tes nleEditor) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        InfiniPackSyntheticData syntheticData = this.LJIILIIL.getSyntheticData();
        boolean z3 = false;
        if (syntheticData.getExportSizeType() == 0 && !syntheticData.getUseCanvasSize()) {
            z = true;
        } else {
            z = false;
        }
        if (syntheticData.getExportSizeType() != 0 && syntheticData.getExportSizeType() != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            float canvasHeightOnSurface = syntheticData.getCanvasHeightOnSurface() / syntheticData.getOriginalHeightOnSurface();
            Iterator<BaseStickerParams> it = new InfoStickerFetcher().LIZJ(LJIIJ()).iterator();
            while (it.hasNext()) {
                BaseStickerParams next = it.next();
                NLETrackSlot slot = next.getSlot();
                if (slot != null) {
                    slot.LJJIZ(C713950Rsk.LIZIZ(((next.getY() - 0.5f) * canvasHeightOnSurface) + 0.5f));
                    slot.LJJIJIIJI(slot.LJII() * canvasHeightOnSurface);
                    z3 = true;
                }
            }
            if (z3) {
                nleEditor.LIZJ();
                nleEditor.LJFF();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final NLEVideoEncodeSettings LJIIIZ(String outPutPath) {
        boolean z;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorEffect effect;
        Integer effectHookFps;
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        SynthetiseResult synthetiseResult = new SynthetiseResult();
        synthetiseResult.setSyntheticStartMs(System.currentTimeMillis());
        synthetiseResult.draftHardEncode = this.LJIJI.LIZ.getShootModel().getHardEncode();
        synthetiseResult.outputFile = outPutPath;
        synthetiseResult.needRecode = LJIILJJIL();
        synthetiseResult.flags |= 1;
        synthetiseResult.isEnableFpsSet = C0TRK.LIZ();
        synthetiseResult.editPreviewTimeCount = InfiniPackDataReviewerExtKt.LIZLLL(this.LJIILIIL);
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SynthetiseTask.initResult outputFile=");
        sb.append(synthetiseResult.outputFile);
        sb.append(" videoFile.size=");
        sb.append(new File(synthetiseResult.outputFile).length());
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        synthetiseResult.setTabName(CreationReviewerExtKt.LJLJJL(this.LJIJI.LIZ));
        synthetiseResult.segmentCount = this.LJIJI.LIZIZ.getOriginDataList().size();
        synthetiseResult.isFastImport = InfiniPackDataReviewerExtKt.LJJJJIZL(this.LJIILIIL);
        synthetiseResult.fastImportResolution = C02D8.LIZ();
        synthetiseResult.hasSubtitle = InfiniPackDataReviewerExtKt.LJJIII(this.LJIJI.LIZIZ);
        String draftDirFilePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LJIILIIL.getOriginDataList())).getDraftDirFilePath();
        if (!new File(draftDirFilePath).exists()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("synthetiseResult file exists=false");
            sb2.append(draftDirFilePath);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("synthetiseResult=");
        sb3.append(synthetiseResult);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb3));
        ((C1114520f03) this.LJFF.LJI()).LJJIII();
        if (!LJIILJJIL() && !C0TK2.LIZ(this.LJIILJJIL, this.LJIILIIL)) {
            z = false;
        } else {
            z = true;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("VECompiler.shouldRecode isForbidSkipReEncode:");
        sb4.append(z);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb4));
        InterfaceC744940T3x dataProvider = new C0TEP(null, this.LJIILJJIL).LIZIZ(0);
        this.LJIILJJIL.getPublishMobData().setUploadSpeedInfo(UploadSpeedProbe.LIZIZ());
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        C1G59.LJIILIIL(c0ghi, "SmartCompile_new enable_smart_compile_new ab close");
        C749440TLf c749440TLf = this.LJIJI;
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        String creationId = this.LJIILJJIL.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        VEVideoEncodeSettings vEVideoEncodeSettingsLIZ = new PublishStageAllSceneVideoConfigProcessor(new C1IAF(c749440TLf, interfaceC753170TZoLJJIIJ.LJJIZ(creationId), z, null, this.LJIJ, synthetiseResult, null, this.LJIIJ, this.LJIIJJI)).LIZ();
        FeatureConfig featureConfig = this.LJIILJJIL.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (effect = feature.getEffect()) != null && (effectHookFps = effect.getEffectHookFps()) != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("InfiniSingleVideoPackCompiler.generateSettingForVideo effectHookFps:");
            sb5.append(effectHookFps);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb5));
            vEVideoEncodeSettingsLIZ.setFps(effectHookFps.intValue());
        }
        VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettingsLIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting != null) {
            this.LJIILIIL.getSyntheticData().setSyntheticHardEncode(videoCompileEncodeSetting.useHWEncoder);
        }
        vEVideoEncodeSettingsLIZ.setEnableUploadDirectly(this.LJIILL);
        vEVideoEncodeSettingsLIZ.setEnableCopyWithMetadata(this.LJIILLIIL);
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        InterfaceC744940T3x interfaceC744940T3xLIZIZ = new C0TEQ(this.LJIILJJIL).LIZIZ(0);
        C705060ReP.LIZ();
        VideoQualityWatchDog.LJJIFFI(interfaceC744940T3xLIZIZ, vEVideoEncodeSettingsLIZ);
        NLEVideoEncodeSettings nLEVideoEncodeSettingsLIZ = C756300Ter.LIZIZ.LIZ(vEVideoEncodeSettingsLIZ);
        nLEVideoEncodeSettingsLIZ.LJJLIIIIJ(this.LJIIZILJ);
        C749540TLp c749540TLp = C749540TLp.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("compile ==> path[");
        sb6.append(outPutPath);
        sb6.append("] optimizedCompile  width:height[");
        sb6.append(nLEVideoEncodeSettingsLIZ.LJJIJIIJI().getFirst());
        sb6.append(" x ");
        sb6.append(nLEVideoEncodeSettingsLIZ.LJJIJIIJI().getSecond());
        sb6.append("}]");
        C1G59.LIZJ(c749540TLp, StringBuilderCache.release(sb6));
        return nLEVideoEncodeSettingsLIZ;
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler, X.C0TXW
    public final void LIZ(String outPutPath, final INLEListenerCompile iNLEListenerCompile) {
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        C749540TLp c749540TLp = C749540TLp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compile ==> path[");
        sb.append(outPutPath);
        sb.append("] go super.compile");
        C1G59.LIZJ(c749540TLp, StringBuilderCache.release(sb));
        if (((Boolean) EffectHandleOldFallback.LIZ.getValue()).booleanValue() && InfiniPackDataReviewerExtKt.LJJIL(this.LJIILIIL)) {
            iNLEListenerCompile = new INLEListenerCompile() { // from class: X.0TcM
                public boolean LIZ = true;

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileDone() {
                    INLEListenerCompile iNLEListenerCompile2 = iNLEListenerCompile;
                    if (iNLEListenerCompile2 != null) {
                        iNLEListenerCompile2.onCompileDone();
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileProgress(float f) throws JSONException {
                    INLEListenerCompile iNLEListenerCompile2 = iNLEListenerCompile;
                    if (iNLEListenerCompile2 != null) {
                        iNLEListenerCompile2.onCompileProgress(f);
                    }
                    if (this.LIZ) {
                        this.LIZ = false;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("interface", "messageExchange");
                        jSONObject.put("stickerName", "AIGCCreation");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status", "AIGCScene");
                        jSONObject2.put(Scene.SCENE_SERVICE, "compile");
                        jSONObject.put("data", jSONObject2);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        boolean zLJJJJJ = InfiniPackDataReviewerExtKt.LJJJJJ(this.LJIILIIL);
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendEffectMsg::msg=");
                        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        sb2.append(" isGlobal=");
                        sb2.append(zLJJJJJ);
                        C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb2));
                        ((C1114520f03) this.LJFF.LJI()).LJJIIZI(41, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 41L, 10001L, zLJJJJJ);
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileError(int i, int i2, float f, String str) {
                    INLEListenerCompile iNLEListenerCompile2 = iNLEListenerCompile;
                    if (iNLEListenerCompile2 != null) {
                        iNLEListenerCompile2.onCompileError(i, i2, f, str);
                    }
                }
            };
        }
        super.LIZ(outPutPath, iNLEListenerCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0TYX(String creationId, InfiniPackData packData, CreationData creationData, SynthetiseResult synthetiseResult, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(synthetiseResult, "synthetiseResult");
        String uuid = packData.getUuid();
        String nleString = packData.getNleString();
        Intrinsics.checkNotNull(nleString);
        super(creationId, uuid, nleString, z, creationData.getEditorData().getPackData(), 80);
        this.LJIILIIL = packData;
        this.LJIILJJIL = creationData;
        this.LJIILL = z2;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = z4;
        this.LJIJI = new C749440TLf(creationData, packData, new InterfaceC749450TLg() { // from class: X.0TYv
            @Override // X.InterfaceC749450TLg
            public final int[] LIZIZ() {
                C0TYX c0tyx = this.LIZ;
                return new InfiniPublishVideoOutputSizeProcessor(c0tyx.LJIILJJIL, c0tyx.LJIILIIL).LIZ();
            }
        });
    }
}
