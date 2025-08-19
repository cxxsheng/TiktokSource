package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video;

import X.C1681040tjn;
import X.C1878740ysf;
import X.C2277641Dyh;
import X.C2277661Dyj;
import X.C2277931DzA;
import X.C409190FuM;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import X.InterfaceC20091213cZ;
import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes46.dex */
public final class FormatLiveVideoContentPlayerUI extends RipsUI<FormatLiveVideoContentPlayerLogic, C1878740ysf> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public HSImageView bottomImageView;
    public int currentBgType;
    public String currentBgUri;
    public Job currentJob;
    public final ReadOnlyProperty errorLogic$delegate;
    public final Lazy formatRoomContext$delegate;
    public FrameLayout innerVideoContainerFrameLayout;
    public boolean isFirstLoad;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty loggerServiceLogic$delegate;
    public final Mutex mutex;
    public HSImageView topImageView;
    public FrameLayout videoContainerFrameLayout;
    public int videoHeight;
    public int videoWidth;

    @DebugMetadata(c = "com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI", f = "FormatLiveVideoContentPlayerUI.kt", i = {0, 0, 0, 1, 2, 2, 3, 3, 4}, l = {163, 168, 179, 186, 189}, m = "handleImageLoadAndAnimation", n = {"this", "uri", "switchType", "this", "this", "uri", "this", "uri", "this"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0"})
    /* renamed from: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI$handleImageLoadAndAnimation$1, reason: invalid class name */
    /* loaded from: classes32.dex */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FormatLiveVideoContentPlayerUI.this.handleImageLoadAndAnimation(null, 0, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b8f;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    private final FormatLiveLogServiceLogic getLoggerServiceLogic() {
        return (FormatLiveLogServiceLogic) this.loggerServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final void cancelCurrentJob() {
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = null;
    }

    public final FormatLiveErrorLogic getErrorLogic() {
        return (FormatLiveErrorLogic) this.errorLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1878740ysf initialState() {
        return new C1878740ysf(0);
    }

    private final void resetTopImageView() {
        HSImageView hSImageView = this.topImageView;
        if (hSImageView != null) {
            hSImageView.setAlpha(0.0f);
        }
        HSImageView hSImageView2 = this.topImageView;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(4);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveVideoContentPlayerUI.class, "errorLogic", "getErrorLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveErrorLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveVideoContentPlayerUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveVideoContentPlayerUI.class, "loggerServiceLogic", "getLoggerServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void loadImageToBottom(String str) {
        if (str == null) {
            return;
        }
        ImageUtil.LJ(this.bottomImageView, new ImageModel(str, CollectionsKt__CollectionsJVMKt.listOf(str)), 0);
    }

    private final SwitchType getSwitchType(int i) {
        int i2 = this.currentBgType;
        if (i2 == -1 && i == 3) {
            return SwitchType.FROM_NONE_TO_IMAGE;
        }
        if (i2 == 2) {
            if (i == 3) {
                return SwitchType.FROM_VIDEO_TO_IMAGE;
            }
        } else if (i2 == 3) {
            if (i == 3) {
                return SwitchType.FROM_IMAGE_TO_IMAGE;
            }
        } else if (i2 == -1 && i == 2) {
            return SwitchType.FROM_NONE_TO_VIDEO;
        }
        return SwitchType.UKNOWN;
    }

    public final void initParams(Bundle extraParam) {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        String string = extraParam.getString("video_width");
        if (string != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 9;
        }
        this.videoWidth = iIntValue;
        String string2 = extraParam.getString("video_height");
        if (string2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string2)) != null) {
            iIntValue2 = intOrNull.intValue();
        } else {
            iIntValue2 = 16;
        }
        this.videoHeight = iIntValue2;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.videoContainerFrameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._4hg_res_0x7f0ac5d7);
        this.bottomImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.blo);
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.blp);
        this.topImageView = hSImageView;
        if (hSImageView != null) {
            hSImageView.setVisibility(4);
        }
        HSImageView hSImageView2 = this.topImageView;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.0f);
        }
        return viewOnCreateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoContentPlayerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.isFirstLoad = true;
        this.errorLogic$delegate = getInjectionAware().LJI(this, FormatLiveErrorLogic.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.loggerServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 52));
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.currentBgType = -1;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View view) {
        Bundle bundle;
        InterfaceC1702306eo<Bundle> interfaceC1702306eoLl1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || (interfaceC1702306eoLl1 = formatRoomContext.ll1()) == null || (bundle = interfaceC1702306eoLl1.getValue()) == null) {
            bundle = new Bundle();
        }
        initParams(bundle);
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        Context context = view.getContext();
        FrameLayout frameLayout = this.videoContainerFrameLayout;
        int i = this.videoWidth;
        int i2 = this.videoHeight;
        c1681040tjn.getClass();
        final FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context, frameLayout, i, i2, 0);
        this.innerVideoContainerFrameLayout = frameLayoutLIZ;
        getLogic().bindHost(new InterfaceC20091213cZ() { // from class: X.1DzN
            @Override // X.InterfaceC20091213cZ
            public final /* synthetic */ Surface getSurface() {
                return null;
            }

            @Override // X.InterfaceC20091213cZ
            public final boolean isUseTextureViewDirectly() {
                return true;
            }

            @Override // X.InterfaceC20091213cZ
            public final /* synthetic */ boolean useForSharePlayer() {
                return false;
            }

            @Override // X.InterfaceC20091213cZ
            public final FrameLayout getPlayViewContainer() {
                return frameLayoutLIZ;
            }
        });
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS174S0100000_37(this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0086 A[Catch: all -> 0x0109, TryCatch #0 {all -> 0x0109, blocks: (B:2:0x0000, B:4:0x0009, B:6:0x000f, B:8:0x0017, B:12:0x0020, B:14:0x0028, B:16:0x002e, B:17:0x0034, B:21:0x0042, B:26:0x004d, B:28:0x0053, B:29:0x0057, B:34:0x0065, B:36:0x006b, B:38:0x0071, B:40:0x0079, B:41:0x007d, B:62:0x00bf, B:64:0x00c5, B:66:0x00cb, B:68:0x00d3, B:69:0x00d7, B:70:0x00db, B:72:0x00e1, B:73:0x0102, B:45:0x0086, B:46:0x008f, B:48:0x0097, B:53:0x00a2, B:55:0x00a8, B:57:0x00ae, B:59:0x00b4, B:60:0x00b8), top: B:79:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobBackgroundShow(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI.mobBackgroundShow(java.lang.String):void");
    }

    public final C409190FuM findImageMediaByUrl(List<C2277661Dyj> list, String targetUrl) {
        String string;
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2277641Dyh c2277641DyhLIZ = ((C2277661Dyj) obj).LIZ();
                if (c2277641DyhLIZ != null) {
                    String strLIZIZ = c2277641DyhLIZ.LIZIZ();
                    if (strLIZIZ != null) {
                        string = StringsKt__StringsKt.trim((CharSequence) strLIZIZ).toString();
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, StringsKt__StringsKt.trim((CharSequence) targetUrl).toString())) {
                        return new C409190FuM(i, c2277641DyhLIZ.LIZLLL());
                    }
                }
                i = i2;
            }
        }
        return new C409190FuM(-1, null);
    }

    public final Object startFadeInAnimation(HSImageView hSImageView, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (hSImageView == null) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            cancellableContinuationImpl.resumeWith(boolBoxBoolean);
        } else {
            hSImageView.setVisibility(0);
            hSImageView.setAlpha(0.0f);
            hSImageView.animate().alpha(1.0f).setInterpolator(new LinearInterpolator()).setDuration(500L).withEndAction(new Runnable() { // from class: X.091Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!cancellableContinuationImpl.isCancelled()) {
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Boolean bool = Boolean.TRUE;
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            }).start();
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS492S0200000_19(hSImageView, (HSImageView) cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 1));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleImageLoadAndAnimation(java.lang.String r13, int r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI.handleImageLoadAndAnimation(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
