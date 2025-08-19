package X;

import android.os.Handler;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.DuetData;
import com.ss.ugc.aweme.ImSocialEffectModel;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0RQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699820RQj extends C0RQ2 {
    public final AppCompatActivity b;
    public final ShortVideoContext c;
    public final LifecycleOwner d;
    public final InterfaceC692890Qzs e;
    public final InterfaceC697230RGk f;
    public final InterfaceC687550QrG g;
    public boolean h;
    public Effect i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.C0RQ2
    public final void LJ() {
        this.i = null;
        if (this.h) {
            C1G59.LIZJ(C970550bFq.LIZIZ, "IMSocialDuetEffectHandler remove BGV");
            this.c.b.u = null;
            LJIIIZ(this.b, null, null, null);
            LJIIIIZZ(0L);
            this.h = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            r3 = this;
            kotlin.Lazy r0 = r3.k
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel r0 = (com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel) r0
            boolean r0 = r0.isSocialEffect()
            if (r0 == 0) goto L3c
            kotlin.Lazy r0 = r3.k
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel r0 = (com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel) r0
            com.ss.ugc.aweme.ImSocialEffectModel r0 = r0.getImSocialEffectModel()
            if (r0 == 0) goto L3d
            com.ss.ugc.aweme.DuetData r0 = r0.getCurDuetData()
            if (r0 == 0) goto L3d
            boolean r1 = r0.isFollow()
            r0 = 1
            if (r1 != r0) goto L3d
        L29:
            java.lang.String r2 = "im_shoot"
            if (r0 == 0) goto L3f
            X.0QrG r0 = r3.g
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r0.l0()
            com.ss.android.ugc.asve.recorder.effect.IEffectController r1 = r0.getEffectController()
            java.lang.String r0 = "follow"
            r1.setRenderCacheString(r2, r0)
        L3c:
            return
        L3d:
            r0 = 0
            goto L29
        L3f:
            X.0QrG r0 = r3.g
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r0.l0()
            com.ss.android.ugc.asve.recorder.effect.IEffectController r1 = r0.getEffectController()
            java.lang.String r0 = "initiative"
            r1.setRenderCacheString(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C699820RQj.LJIIJ():void");
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        if (effect != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            return C699860RQn.LJIILL(effect.getSdkExtra(), "im_social_effect");
        }
        return false;
    }

    public final void LJIIIIZZ(long j) {
        long jCoerceAtLeast;
        long jLIZJ = C694460R5t.LIZJ(this.c);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        String str = this.c.b.D;
        if (aVMusic != null && !C1020003s3.LIZIZ(str)) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(jLIZJ, C2268221DjV.LIZ().LJIILLIIL().getMusicService().resolveMusicDuration(aVMusic, str));
        } else {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jLIZJ, j);
        }
        if (j > 0) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(jCoerceAtLeast, j);
        }
        long jCoerceAtMost = jCoerceAtLeast - this.c.b.i;
        if (j > 0) {
            jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(jCoerceAtMost, j);
        }
        ShortVideoContext shortVideoContext = this.c;
        long j2 = shortVideoContext.b.i + jCoerceAtMost;
        shortVideoContext.LJJLJ(j2);
        C970550bFq c970550bFq = C970550bFq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeShootDuration：maxDuration=");
        sb.append(j2);
        C1G59.LJIILIIL(c970550bFq, StringBuilderCache.release(sb));
        this.e.uv0(new C692560QzL(j2));
        this.g.l0().getMediaController().LJJIJIIJI(j2);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Integer numValueOf;
        String sdkExtra;
        JSONObject jSONObjectOptJSONObject;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IEffectController effectController;
        String string;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.i = session.LIZ;
        InterfaceC687550QrG interfaceC687550QrG = this.g;
        if (interfaceC687550QrG != null && (iCaptureSessionProtoServiceL0 = interfaceC687550QrG.l0()) != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
            ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) this.l.getValue();
            if (imSocialEffectModel == null || (string = Boolean.valueOf(imSocialEffectModel.isGroupChat()).toString()) == null) {
                string = "false";
            }
            effectController.setRenderCacheString("im_shoot_from_group_chat", string);
        }
        Effect effect = this.i;
        final String strOptString = "java/lang/Throwable";
        String effectId = null;
        if (effect != null && !C1020003s3.LIZIZ(effect.getSdkExtra())) {
            try {
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(effect.getSdkExtra()).optJSONObject("im_social_effect");
                if (jSONObjectOptJSONObject2 != null && (numValueOf = Integer.valueOf(jSONObjectOptJSONObject2.optInt("duet_type", 0))) != null) {
                    if (numValueOf.intValue() == 1) {
                        LJIIJ();
                        ImSocialEffectModel imSocialEffectModel2 = ((InfiniIMShareModel) this.k.getValue()).getImSocialEffectModel();
                        if (imSocialEffectModel2 != null) {
                            Effect effect2 = this.i;
                            if (effect2 != null) {
                                effectId = effect2.getEffectId();
                            }
                            DuetData duetData = imSocialEffectModel2.getDuetData(effectId);
                            if (duetData != null) {
                                final String mediaPath = duetData.getMediaPath();
                                if (mediaPath == null) {
                                    mediaPath = "";
                                }
                                if (!C1020003s3.LIZIZ(mediaPath) && C1898770zOy.LIZ(mediaPath, false).exists()) {
                                    C970550bFq c970550bFq = C970550bFq.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("duet media source ready, path: ");
                                    sb.append(mediaPath);
                                    C1G59.LJIILIIL(c970550bFq, StringBuilderCache.release(sb));
                                    Effect effect3 = session.LIZ;
                                    if (effect3 != null && (sdkExtra = effect3.getSdkExtra()) != null && sdkExtra.length() != 0) {
                                        try {
                                            JSONObject jSONObjectOptJSONObject3 = new JSONObject(effect3.getSdkExtra()).optJSONObject("im_social_effect");
                                            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("duet_info")) != null) {
                                                strOptString = jSONObjectOptJSONObject.optString("imgK");
                                                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                                                    int type = duetData.getType();
                                                    if (type != 0) {
                                                        if (type == 1) {
                                                            ((Handler) this.j.getValue()).post(new Runnable() { // from class: X.0RQk
                                                                public CallbackRunnable _d_p;

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    C699820RQj c699820RQj = this.a;
                                                                    String str = mediaPath;
                                                                    String str2 = strOptString;
                                                                    if (Intrinsics.areEqual(c699820RQj.e.he0().getValue(), Boolean.FALSE)) {
                                                                        C700060RRh.LIZ(c699820RQj.f);
                                                                        return;
                                                                    }
                                                                    VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str);
                                                                    if (videoFileInfo != null) {
                                                                        int i = videoFileInfo.duration;
                                                                        if (i <= 0) {
                                                                            return;
                                                                        }
                                                                        long j = i;
                                                                        c699820RQj.c.b.u = new BackgroundVideo(str, str, j, false, 0L, UUID.randomUUID().toString());
                                                                        c699820RQj.LJIIIIZZ(j);
                                                                        C970550bFq c970550bFq2 = C970550bFq.LIZIZ;
                                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                                        sb2.append("IMSocialDuetEffectHandler set video BGV, videoPath: ");
                                                                        sb2.append(str);
                                                                        C1G59.LIZJ(c970550bFq2, StringBuilderCache.release(sb2));
                                                                        c699820RQj.LJIIIZ(c699820RQj.b, str2, str, str);
                                                                        c699820RQj.h = true;
                                                                        return;
                                                                    }
                                                                    C970550bFq c970550bFq3 = C970550bFq.LIZIZ;
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("IMSocialDuetEffectHandler, getVideoInfo fail, videoPath: ");
                                                                    sb3.append(str);
                                                                    C1G59.LJI(c970550bFq3, StringBuilderCache.release(sb3));
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    ((Handler) this.j.getValue()).post(new Runnable() { // from class: X.0RQi
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            IEffectController.DefaultImpls.animateImageToPreview$default(this.a.g.l0().getEffectController(), strOptString, mediaPath, false, 4, null);
                                                            this.a.h = true;
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ha.IMSocialDuetEffectHandler", "parseDuetImgK", strOptString, ProfileManager.VERSION);
                                            Object objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                            if (thM1869exceptionOrNullimpl != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                                            }
                                        }
                                    }
                                    C1G59.LJI(C970550bFq.LIZIZ, "duet imgK is empty");
                                    return;
                                }
                                C970550bFq c970550bFq2 = C970550bFq.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("duet media source is invalid, path: ");
                                sb2.append(mediaPath);
                                C1G59.LJI(c970550bFq2, StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.ha.IMSocialDuetEffectHandler", "isIMDuetEffect", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                Result.m1869exceptionOrNullimpl(objCreateFailure2);
            }
        }
    }

    public final void LJIIIZ(AppCompatActivity appCompatActivity, String str, String str2, String str3) {
        if (Intrinsics.areEqual(this.e.he0().getValue(), Boolean.TRUE)) {
            this.g.l0().getEffectController().LJJLIL(str, str2, str3);
        }
    }

    public C699820RQj(AppCompatActivity activity, ShortVideoContext shortVideoContext, LifecycleOwner lifecycleOwner, InterfaceC692890Qzs recordControlApi, RecordStickerLogicComponent stickerModule, InterfaceC687550QrG cameraApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        this.b = activity;
        this.c = shortVideoContext;
        this.d = lifecycleOwner;
        this.e = recordControlApi;
        this.f = stickerModule;
        this.g = cameraApi;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 826));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 825));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 824));
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0RQl
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.LJIIJ();
            }
        });
    }
}
