package X;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.asve.recorder.effect.composer.VERecorderComposer;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceDetectInfo;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceInfo;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VECherEffectParam;
import com.ss.android.vesdk.VEEffectFilterTime;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VETouchPointer;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import com.ss.android.vesdk.faceinfo.VESkeleton;
import com.ss.android.vesdk.faceinfo.VESkeletonInfo;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.u2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762050vqS implements IEffectController, InterfaceC1762070vqU {
    public final VERecorder LIZ;
    public final Function0<Boolean> LIZIZ;
    public final InterfaceC1764460vuL LIZJ;
    public final InterfaceC1762070vqU LIZLLL;
    public final List<InterfaceC698210RKe> LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public final List<MessageCenter.Listener> LJII;
    public final C1762390vr0 LJIIIIZZ;
    public final C1762320vqt LJIIIZ;
    public int LJIIJ;

    @Override // X.InterfaceC1762070vqU
    public final int LJIIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        return this.LIZLLL.LJIIJ(nodePaths);
    }

    @Override // X.InterfaceC1762070vqU
    public final int LJIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        return this.LIZLLL.LJIJ(nodePaths);
    }

    @Override // X.InterfaceC1762070vqU
    public final void LJJII(C1762470vr8 composerOperation) {
        Intrinsics.checkNotNullParameter(composerOperation, "composerOperation");
        this.LIZLLL.LJJII(composerOperation);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIZ() {
        this.LJFF = false;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJIL(Function1<? super C1763080vs7, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJZI(boolean z) {
    }

    @Override // X.InterfaceC1762070vqU
    public final int[][] LJJJLIIL(String[] nodePaths, String[] nodeKeys) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        return this.LIZLLL.LJJJLIIL(nodePaths, nodeKeys);
    }

    @Override // X.InterfaceC1762070vqU
    public final void LJJL() {
        this.LIZLLL.LJJL();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void batchAddNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.batchAddNodes(nodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void batchRemoveNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.batchRemoveNodes(nodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final InterfaceC1773750w9K beginComposerTransition() {
        return this.LIZLLL.beginComposerTransition();
    }

    @Override // X.InterfaceC1762070vqU
    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        return this.LIZLLL.checkComposerNodeExclusion(nodePath, nodeKey);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void enableComposerMode(boolean z) {
        this.LIZLLL.enableComposerMode(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void forceResetNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.forceResetNodes(nodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final List<ComposerInfo> getNodesByType(int i) {
        return this.LIZLLL.getNodesByType(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void removeNodes(List<ComposerInfo> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.removeNodes(nodes);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void replaceNodes(List<ComposerInfo> oldNodes, List<ComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(oldNodes, "oldNodes");
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        this.LIZLLL.replaceNodes(oldNodes, newNodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void replaceNodesByType(List<ComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        this.LIZLLL.replaceNodesByType(newNodes, i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final void setNodesByType(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZLLL.setNodesByType(nodes, i);
    }

    @Override // X.InterfaceC1762070vqU
    public final int updateComposerNode(String nodePath, String str, float f) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        return this.LIZLLL.updateComposerNode(nodePath, "Filter_intensity", f);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController, X.InterfaceC1762070vqU
    public final int updateMultiComposerNodes(int i, String[] nodePaths, String[] nodeKeys, float[] values) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        Intrinsics.checkNotNullParameter(values, "values");
        return this.LIZLLL.updateMultiComposerNodes(i, nodePaths, nodeKeys, values);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJI() {
        this.LIZ.LIZIZ.unRegSkeletonDetectCallback();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLI() {
        this.LIZ.LIZIZ.resetEffectFrameCostStatistics();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZ() {
        this.LIZ.LIZIZ.handleEffectAudioPlay(false);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJIIIZ() {
        return this.LIZ.LIZIZ.setSlamFace(null);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIJI() {
        this.LIZ.LIZIZ.slamNotifyHideKeyBoard(true);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJ() {
        this.LIZ.LIZIZ.setEffectBgmEnable(true);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final C702790Rak LJJIJIIJI() {
        return this.LIZ.LIZIZ.getEffectFrameCostStatistics();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final C697890RIy LJJJJIZL() {
        return this.LIZ.LIZIZ.getEffectStickerLagInfo();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJJL() {
        this.LIZ.LIZIZ.resetEffectETData(0);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJZ() {
        this.LIZ.LIZIZ.setForceAlgorithmExecuteCount(3);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final long getEffectHandler() {
        return this.LIZ.LIZIZ.getEffectHandler();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final VEPreloadNodesResult getMemoryPreloadEffectsInfo() {
        return this.LIZ.LIZLLL().getPreloadNodesResult();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final InterfaceC699400ROt getVideoController() {
        return this.LIZ.LIZIZ.getVideoController();
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJLIJ() {
        if (!this.LJI) {
            VERecorder vERecorder = this.LIZ;
            vERecorder.LIZIZ.regFaceInfoCallback(this.LJIIIZ);
            this.LJI = true;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIZI() {
        synchronized (this.LJII) {
            if (!((ArrayList) this.LJII).isEmpty()) {
                ((ArrayList) this.LJII).clear();
                if (this.LJFF) {
                    this.LIZ.LIZIZ.setEffectMessageListener(null);
                    this.LJFF = false;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJJJL() {
        if (this.LIZ.LJI().getVideoRes().width == 1080) {
            CukaieManifest.LJFF().i("ResolutionUni Open Real EffectSuperResolution");
            VERecorder vERecorder = this.LIZ;
            vERecorder.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableEffectSuperResolution... enable: ");
            sb.append(true);
            C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb));
            return vERecorder.LIZIZ.enableEffectSuperResolution(true, true);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJIJIL() throws JSONException {
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        C1755910vgY c1755910vgY = new C1755910vgY();
        c1755910vgY.LIZ(0.0f, "iesve_verecorder_set_bigeyes_smallface_level");
        c1755910vgY.LIZIZ(1, "old");
        C1763960vtX.LIZJ("iesve_verecorder_set_bigeyes_smallface", 1, c1755910vgY);
        vERecorder.LIZIZ.setFaceReshape("", 0.0f, 0.0f);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("strResPath", "");
            jSONObject.put("fEyeIntensity", String.valueOf(0.0f));
            jSONObject.put("fCheekIntensity", String.valueOf(0.0f));
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 0);
            C1765520vw3.onEvent("vesdk_event_recorder_face_reshape", jSONObject, "business");
            return 0;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "setFaceReshape", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIJJI(boolean z) {
        this.LIZ.LIZIZ.setEffectSlamEnable(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIJZLJL(double d) {
        this.LIZ.LIZIZ.setVideoBgSpeed(d);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJIIJIL(boolean z) {
        this.LIZ.LIZIZ.setBgmMute(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJZ(String str) {
        this.LIZ.LIZIZ.setMusicNodes(str);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJLZIJ(IStickerRequestCallback iStickerRequestCallback) {
        this.LIZ.LIZIZ.setStickerRequestCallback(iStickerRequestCallback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJJIZ(boolean z) {
        this.LIZ.LIZIZ.setLargeMattingModelEnable(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJLJLI(boolean z) {
        this.LIZ.LIZIZ.setHandDetectLowpowerEnable(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void enable34To916RatioForEffectRender(boolean z) {
        this.LIZ.LIZIZ.enable34To916RatioForEffectRender(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void enableEffect(boolean z) {
        this.LIZ.LIZJ(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void pauseEffectAudio(boolean z) {
        this.LIZ.LIZIZ.pauseEffectAudio(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJI(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LIZIZ.handleEffectAudioPlay(true);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILL(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.LIZ.LIZIZ.slamSetLanguage(language);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIZILJ(float f) {
        this.LIZ.LIZIZ.slamProcessRotationEvent(f, 6.0f);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJIJJLI(VEEffectFilterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.LIZIZ.switchEffect(param);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJI(C0RKR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJ).remove(callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIJL(C0ROI landmarkListener) {
        Intrinsics.checkNotNullParameter(landmarkListener, "landmarkListener");
        this.LIZ.LIZIZ.addLandMarkDetectListener(landmarkListener);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJ(C0ROI landmarkListener) {
        Intrinsics.checkNotNullParameter(landmarkListener, "landmarkListener");
        this.LIZ.LIZIZ.removeLandMarkDetectListener(landmarkListener);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJ(C705010ReK callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZIZ.registerCherEffectParamCallback(callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final String LJJJJJ(int i) {
        return this.LIZ.LIZIZ.getEffectETData(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJJI(InterfaceC698210RKe callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJ).add(callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int cancelMemoryPreloadEffects(List<? extends VEPreloadNodeParam> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return this.LIZ.LIZLLL().cancelPreloadNodes(nodes);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int exportResource(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.LIZ.LIZIZ.exportResource(path);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final VEEffectFilterTime getEffectFilterTime(long j) {
        return this.LIZ.LIZLLL().getEffectFilterTime(j);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int setModelDownloadInterface(InterfaceC1761720vpv modelDownload) {
        Intrinsics.checkNotNullParameter(modelDownload, "modelDownload");
        this.LIZ.LIZLLL = modelDownload;
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIII(final C1392840mEx callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.regSkeletonDetectCallback(new InterfaceC1762970vrw() { // from class: X.0vtt
            @Override // X.InterfaceC1762970vrw
            public final void LIZ(VESkeletonInfo vESkeletonInfo) {
                VESkeleton[] info;
                C802102y0[] c802102y0Arr = null;
                if (vESkeletonInfo != null && (info = vESkeletonInfo.getInfo()) != null) {
                    if (info.length != 0) {
                        int length = info.length;
                        c802102y0Arr = new C802102y0[length];
                        for (int i = 0; i < length; i++) {
                            c802102y0Arr[i] = new C802102y0(info[i].getID());
                        }
                    }
                }
                callBack.LIZ(c802102y0Arr);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIIJ(final C0ROA callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.slamGetTextParagraphContent(new InterfaceC1761460vpV() { // from class: X.0RUi
            @Override // X.InterfaceC1761460vpV
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1761460vpV
            public final void onContentResult(String[] strArr) {
                callback.onResult(strArr);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJLL(final C700760RTz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.slamGetTextLimitCount(new InterfaceC1761460vpV() { // from class: X.0RU1
            @Override // X.InterfaceC1761460vpV
            public final void onContentResult(String[] strArr) {
            }

            @Override // X.InterfaceC1761460vpV
            public final void LIZ(int i) {
                callback.onResult(i);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final float getFilterIntensity(String filterPath) {
        Intrinsics.checkNotNullParameter(filterPath, "filterPath");
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        if (TextUtils.isEmpty(filterPath)) {
            return -1.0f;
        }
        return vERecorder.LIZIZ.getFilterIntensity(filterPath);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setARCoreParam(VEARCoreParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1762960vrv c1762960vrv = this.LIZ.LIZIZ.LIZ;
        if (c1762960vrv != null) {
            c1762960vrv.setARCoreParam(param);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIFFI(MessageCenter.Listener messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        synchronized (this.LJII) {
            ((ArrayList) this.LJII).remove(messageListener);
            if (this.LJFF && ((ArrayList) this.LJII).isEmpty()) {
                this.LIZ.LIZIZ.setEffectMessageListener(null);
                this.LJFF = false;
            }
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJL(MessageCenter.Listener messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        synchronized (this.LJII) {
            if (!((ArrayList) this.LJII).contains(messageListener)) {
                ((ArrayList) this.LJII).add(messageListener);
            }
            if (!this.LJFF && (!((ArrayList) this.LJII).isEmpty())) {
                this.LJFF = true;
                this.LIZ.LIZIZ.setEffectMessageListener(this.LJIIIIZZ);
            }
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void removeVeBlurTrackWithIndex(int i) {
        if (i != -1) {
            this.LIZ.LIZLLL().removeTrackFilter(i);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" => VEBlur # , removeVeBlurTrackWithIndex, ratioIndex is ");
            sb.append(i);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJ(float f) throws JSONException {
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        C1755910vgY c1755910vgY = new C1755910vgY();
        c1755910vgY.LIZ(f, "iesve_verecorder_set_beauty_level");
        c1755910vgY.LIZIZ(1, "old");
        C1763960vtX.LIZJ("iesve_verecorder_set_beauty_level", 1, c1755910vgY);
        int beautyFaceIntensity = vERecorder.LIZIZ.setBeautyFaceIntensity(f, 0.35f);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fSmoothIntensity", String.valueOf(f));
            jSONObject.put("fBrightenIntensity", String.valueOf(f));
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, beautyFaceIntensity);
            C1765520vw3.onEvent("vesdk_event_recorder_beauty_face_intensity", jSONObject, "business");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "setBeautyFaceIntensity", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setFilter(java.lang.String r9) throws org.json.JSONException {
        /*
            r8 = this;
            com.ss.android.vesdk.VERecorder r7 = r8.LIZ
            r7.getClass()
            java.lang.String r4 = "setFilter"
            X.0vgY r6 = new X.0vgY
            r6.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            r2 = 1
            if (r0 != 0) goto L40
            java.lang.String r0 = java.io.File.separator
            java.lang.String[] r1 = r9.split(r0)
            int r0 = r1.length
            if (r0 <= 0) goto L40
            int r0 = r1.length
            int r0 = r0 - r2
            r5 = r1[r0]
        L20:
            r0 = 0
            float r1 = java.lang.Math.max(r0, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = java.lang.Math.min(r0, r1)
            java.lang.String r0 = "iesve_verecorder_set_filter_click_idfilter_id"
            r6.LIZJ(r0, r5)
            java.lang.String r0 = "old"
            r6.LIZIZ(r2, r0)
            java.lang.String r0 = "iesve_verecorder_set_filter_click"
            X.C1763960vtX.LIZJ(r0, r2, r6)
            com.ss.android.vesdk.TERecorder r0 = r7.LIZIZ
            r0.setFilter(r9, r3, r2)
            goto L43
        L40:
            java.lang.String r5 = ""
            goto L20
        L43:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L6a
            r2.<init>()     // Catch: org.json.JSONException -> L6a
            java.lang.String r0 = "filterId"
            r2.put(r0, r5)     // Catch: org.json.JSONException -> L6a
            java.lang.String r1 = "intensity"
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: org.json.JSONException -> L6a
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L6a
            java.lang.String r0 = "tag"
            r2.put(r0, r4)     // Catch: org.json.JSONException -> L6a
            java.lang.String r1 = "resultCode"
            r0 = 0
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L6a
            java.lang.String r1 = "vesdk_event_recorder_single_filter"
            java.lang.String r0 = "business"
            X.C1765520vw3.onEvent(r1, r2, r0)     // Catch: org.json.JSONException -> L6a
            return
        L6a:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "1"
            java.lang.String r0 = "c.s.a.ve.VERecorder"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r4, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1762050vqS.setFilter(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJII(String str, String str2) {
        this.LIZ.LIZIZ.setRenderCacheTexture(str, str2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIIIZZ(float f, float f2) {
        this.LIZ.LIZIZ.processTouchEvent(f, f2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIIL(float f, float f2) {
        this.LIZ.LIZIZ.slamProcessDoubleClickEvent(f, f2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILIIL(float f, float f2) {
        this.LIZ.LIZIZ.slamProcessScaleEvent(f, f2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void enableFastCVProcess(int i, boolean z) {
        this.LIZ.LIZIZ.enableFastCVProcess(i, z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void processTouchEvent(float f, float f2) {
        this.LIZ.LIZIZ.processTouchEvent(f, f2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJ(double[] wRbs, double d) {
        Intrinsics.checkNotNullParameter(wRbs, "wRbs");
        this.LIZ.LIZIZ.slamProcessIngestOri(wRbs, d);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJJJLL(List<String> keys, List<? extends VEFrame> list) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return this.LIZ.LIZIZ.animateImagesToPreview(keys, list, false);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setLensParams(VEBaseRecorderLensParams param, VERecorder.VERecorderLensCallback vERecorderLensCallback) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.setLensParams(param, vERecorderLensCallback);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIL(VEFrame veFrame, VEGetFrameSettings settings) {
        Intrinsics.checkNotNullParameter(veFrame, "veFrame");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZ.LIZIZ.renderFrame(veFrame, settings);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIL(int i, boolean z) {
        long j;
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        C1763920vtT.LIZ(j, "te_lens_adaptive_sharpen");
        vERecorder.LIZIZ.enableLensProcess(i, z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJIZ(String resourcePath, Map<Integer, Float> intensityDict) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(intensityDict, "intensityDict");
        this.LIZ.LIZIZ.setReshapeParam(resourcePath, intensityDict);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJJJI(List<String> keys, List<String> imagePaths) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        return this.LIZ.LIZIZ.animateImagePathsToPreview(keys, imagePaths);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final boolean LJJLIIIJILLIZJL(VETouchPointer touchPointer, int i) {
        Intrinsics.checkNotNullParameter(touchPointer, "touchPointer");
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        if (touchPointer.getEvent() != null && i >= 0) {
            return vERecorder.LIZIZ.processTouchEvent(touchPointer, i);
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final Object getFrameByConfig(String str, Continuation<? super VEFrame> continuation) {
        C1762930vrs c1762930vrs = new C1762930vrs();
        c1762930vrs.LIZIZ = str;
        c1762930vrs.LIZ = 1;
        return this.LIZ.LIZIZ.getFrameByConfig(c1762930vrs);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void setRenderCacheString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.LIZIZ.setRenderCacheString(key, value);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int updateMemoryPreloadEffects(List<? extends VEPreloadNodeParam> nodes, VEPreloadContext context) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZLLL().updatePreloadNodes(nodes, context);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIJ(int i, String strBeautyFaceRes) throws JSONException {
        Intrinsics.checkNotNullParameter(strBeautyFaceRes, "strBeautyFaceRes");
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        C1755910vgY c1755910vgY = new C1755910vgY();
        c1755910vgY.LIZIZ(i, "iesve_verecorder_set_beauty_algorithm");
        c1755910vgY.LIZIZ(1, "old");
        C1763960vtX.LIZJ("iesve_verecorder_set_beauty_algorithm", 1, c1755910vgY);
        vERecorder.LIZIZ.setBeautyFace(i, strBeautyFaceRes);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("beautyFaceType", String.valueOf(i));
            jSONObject.put("strBeautyFaceRes", strBeautyFaceRes);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 0);
            C1765520vw3.onEvent("vesdk_event_recorder_beauty_face", jSONObject, "business");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "setBeautyFace", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b6(float r10, java.lang.String r11) throws org.json.JSONException {
        /*
            r9 = this;
            com.ss.android.vesdk.VERecorder r8 = r9.LIZ
            r8.getClass()
            java.lang.String r4 = "setFilterNew"
            X.0vgY r7 = new X.0vgY
            r7.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r6 = 1
            if (r0 != 0) goto L46
            java.lang.String r0 = java.io.File.separator
            java.lang.String[] r1 = r11.split(r0)
            int r0 = r1.length
            if (r0 <= 0) goto L46
            int r0 = r1.length
            int r0 = r0 - r6
            r5 = r1[r0]
        L20:
            r2 = 0
            float r1 = java.lang.Math.max(r10, r2)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = java.lang.Math.min(r0, r1)
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 >= 0) goto L31
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
        L31:
            java.lang.String r0 = "iesve_verecorder_set_filter_click_idfilter_id"
            r7.LIZJ(r0, r5)
            java.lang.String r0 = "old"
            r7.LIZIZ(r6, r0)
            java.lang.String r0 = "iesve_verecorder_set_filter_click"
            X.C1763960vtX.LIZJ(r0, r6, r7)
            com.ss.android.vesdk.TERecorder r0 = r8.LIZIZ
            r0.setFilterNew(r11, r3)
            goto L49
        L46:
            java.lang.String r5 = ""
            goto L20
        L49:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L70
            r2.<init>()     // Catch: org.json.JSONException -> L70
            java.lang.String r0 = "filterId"
            r2.put(r0, r5)     // Catch: org.json.JSONException -> L70
            java.lang.String r1 = "intensity"
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: org.json.JSONException -> L70
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L70
            java.lang.String r0 = "tag"
            r2.put(r0, r4)     // Catch: org.json.JSONException -> L70
            java.lang.String r1 = "resultCode"
            r0 = 0
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L70
            java.lang.String r1 = "vesdk_event_recorder_single_filter"
            java.lang.String r0 = "business"
            X.C1765520vw3.onEvent(r1, r2, r0)     // Catch: org.json.JSONException -> L70
            return
        L70:
            r3 = move-exception
            java.lang.String r2 = "c.s.a.ve.VERecorder"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r4, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1762050vqS.b6(float, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIL(String str, String str2, String str3) {
        this.LIZ.LIZIZ.setCustomVideoBg(str, str2, str3);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJLIIIJLLLLLLLZ(String[] strArr, double[] dArr, boolean[] zArr) {
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.recoverCherEffect(new VECherEffectParam(strArr, dArr, zArr));
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int animateImageToPreview(String key, String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        VERecorder vERecorder = this.LIZ;
        Intrinsics.checkNotNullParameter(vERecorder, "<this>");
        return vERecorder.LIZIZ.animateImageToPreview(key, imagePath, z);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJJJJLI(String str, float f, float f2) {
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExternalFaceMakeupOpacity: path ");
        sb.append(str);
        sb.append(", male ");
        sb.append(f);
        sb.append(", female ");
        sb.append(f2);
        C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb));
        vERecorder.LIZIZ.setExternalFaceMakeupOpacity(str, f, f2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int LJJLIIIIJ(String strRes, float f, float f2) throws JSONException {
        Intrinsics.checkNotNullParameter(strRes, "strRes");
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        C1755910vgY c1755910vgY = new C1755910vgY();
        c1755910vgY.LIZ(f, "iesve_verecorder_set_lipstick_and_blusher_level");
        c1755910vgY.LIZIZ(1, "old");
        C1763960vtX.LIZJ("iesve_verecorder_set_lipstick_and_blusher_level", 1, c1755910vgY);
        int faceMakeUp = vERecorder.LIZIZ.setFaceMakeUp(strRes, f, f2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("strResPath", strRes);
            jSONObject.put("fLipstickIntensity", String.valueOf(f));
            jSONObject.put("fBlusherIntensity", String.valueOf(f));
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, faceMakeUp);
            C1765520vw3.onEvent("vesdk_event_recorder_face_make_up_intensity", jSONObject, "business");
            return faceMakeUp;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "setFaceMakeUp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return faceMakeUp;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJ(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ.LIZIZ.slamDeviceConfig(z, z2, z3, z4);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILLIIL(float f, float f2, int i, int i2) {
        this.LIZ.LIZIZ.slamProcessTouchEventByType(i, f, f2, i2);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZIZ(double d, double d2, double d3, double d4) {
        this.LIZ.LIZIZ.slamProcessIngestGra(d, d2, d3, d4);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZLLL(double d, double d2, double d3, double d4) {
        this.LIZ.LIZIZ.slamProcessIngestGyr(d, d2, d3, d4);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJFF(double d, double d2, double d3, double d4) {
        this.LIZ.LIZIZ.slamProcessIngestAcc(d, d2, d3, d4);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIJJ(int i, int i2, String str, String arg3) {
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        this.LIZ.LIZIZ.slamSetInputText(str, i, i2, arg3);
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LIZJ(int i, long j, long j2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZIZ.sendEffectMsg(i, j, j2, msg);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vr0] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0vqt] */
    public C1762050vqS(VERecorder recoder, Function0 interceptCallback, InterfaceC1764460vuL recorderContext, VERecorderComposer actualComposer) {
        Intrinsics.checkNotNullParameter(recoder, "recoder");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(actualComposer, "actualComposer");
        this.LIZ = recoder;
        this.LIZIZ = interceptCallback;
        this.LIZJ = recorderContext;
        this.LIZLLL = actualComposer;
        this.LJ = new ArrayList();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new MessageCenter.Listener() { // from class: X.0vr0
            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                if (this.a.LIZIZ.invoke().booleanValue() || ((ArrayList) this.a.LJII).isEmpty()) {
                    return;
                }
                Iterator it = new ArrayList(this.a.LJII).iterator();
                while (it.hasNext()) {
                    MessageCenter.Listener listener = (MessageCenter.Listener) it.next();
                    if (listener != null) {
                        listener.onMessageReceived(i, i2, i3, str);
                    }
                }
            }
        };
        this.LJIIIZ = new InterfaceC1762840vrj() { // from class: X.0vqt
            @Override // X.InterfaceC1762840vrj
            public final void LIZ(VEFaceAttributeInfo vEFaceAttributeInfo, VEFaceDetectInfo vEFaceDetectInfo) {
                ASSimpleFaceInfo[] aSSimpleFaceInfoArr;
                if (this.LIZ.LIZIZ.invoke().booleanValue()) {
                    return;
                }
                for (InterfaceC698210RKe interfaceC698210RKe : CollectionsKt___CollectionsKt.toList(this.LIZ.LJ)) {
                    ASSimpleFaceDetectInfo[] aSSimpleFaceDetectInfoArrLIZ = null;
                    if (vEFaceAttributeInfo != null) {
                        aSSimpleFaceInfoArr = (ASSimpleFaceInfo[]) u2.LIZIZ(vEFaceAttributeInfo).toArray(new ASSimpleFaceInfo[0]);
                    } else {
                        aSSimpleFaceInfoArr = null;
                    }
                    if (vEFaceDetectInfo != null) {
                        aSSimpleFaceDetectInfoArrLIZ = u2.LIZ(vEFaceDetectInfo);
                    }
                    interfaceC698210RKe.LIZ(aSSimpleFaceInfoArr, aSSimpleFaceDetectInfoArrLIZ);
                }
            }
        };
        this.LJI = false;
        if (!recorderContext.LJJII().invoke().booleanValue() && !recorderContext.LJJIJIIJI()) {
            LJJIJLIJ();
        }
        this.LJIIJ = -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final int addVeBlurTrackWithCameraIndex(Integer num, int i, int i2, final Function0<Unit> function0) {
        if (this.LJIIJ != -1) {
            this.LIZ.LIZLLL().removeTrackFilter(this.LJIIJ);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" => VEBlur # , remove blur, ratioIndex is ");
            sb.append(this.LJIIJ);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            this.LJIIJ = -1;
        }
        VEBlurFilterParam vEBlurFilterParam = new VEBlurFilterParam();
        vEBlurFilterParam.intensity = 3.0f;
        vEBlurFilterParam.height = i2;
        vEBlurFilterParam.width = i;
        if (num != null) {
            vEBlurFilterParam.lastFacing = num.intValue();
        }
        vEBlurFilterParam.callback = new InterfaceC1763570vsu() { // from class: X.0vrg
            @Override // X.InterfaceC1763570vsu
            public final void LIZ() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(function0, (Function0<Boolean>) 230));
            }
        };
        int iAddTrackFilter = this.LIZ.LIZLLL().addTrackFilter(0, 0, vEBlurFilterParam, 0, 1000);
        this.LJIIJ = iAddTrackFilter;
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" => VEBlur # , add blur, ratioIndex is ");
        sb2.append(this.LJIIJ);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        return iAddTrackFilter;
    }

    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    public final void LJIILJJIL(float f, float f2, float f3, float f4, float f5) {
        this.LIZ.LIZIZ.slamProcessPanEvent(f, f2, f3, f4, f5);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.ss.android.ugc.asve.recorder.effect.IEffectController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setFilter(java.lang.String r14, java.lang.String r15, float r16, float r17, float r18) throws org.json.JSONException {
        /*
            r13 = this;
            r11 = r17
            com.ss.android.vesdk.VERecorder r4 = r13.LIZ
            r4.getClass()
            X.0vgY r3 = new X.0vgY
            r3.<init>()
            r8 = r14
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r2 = 1
            java.lang.String r5 = ""
            if (r0 != 0) goto L6f
            java.lang.String r0 = java.io.File.separator
            java.lang.String[] r1 = r8.split(r0)
            int r0 = r1.length
            if (r0 <= 0) goto L6f
            int r0 = r1.length
            int r0 = r0 - r2
            r6 = r1[r0]
        L23:
            r9 = r15
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L37
            java.lang.String r0 = java.io.File.separator
            java.lang.String[] r1 = r9.split(r0)
            int r0 = r1.length
            if (r0 <= 0) goto L37
            int r0 = r1.length
            int r0 = r0 - r2
            r5 = r1[r0]
        L37:
            r7 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r0 <= 0) goto L3f
            r11 = 1065353216(0x3f800000, float:1.0)
        L3f:
            int r0 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r0 > 0) goto L45
            r7 = r18
        L45:
            r1 = 0
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 >= 0) goto L4e
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
        L4e:
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 < 0) goto L53
            r12 = r7
        L53:
            java.lang.String r0 = "iesve_verecorder_set_filter_slide_left_id"
            r3.LIZJ(r0, r6)
            java.lang.String r0 = "iesve_verecorder_set_filter_slide_right_id"
            r3.LIZJ(r0, r5)
            java.lang.String r0 = "old"
            r3.LIZIZ(r2, r0)
            java.lang.String r0 = "iesve_verecorder_set_filter_slide"
            X.C1763960vtX.LIZJ(r0, r2, r3)
            com.ss.android.vesdk.TERecorder r7 = r4.LIZIZ
            r10 = r16
            r7.setFilterNew(r8, r9, r10, r11, r12)
            return
        L6f:
            r6 = r5
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1762050vqS.setFilter(java.lang.String, java.lang.String, float, float, float):void");
    }
}
