package com.bytedance.android.ad.rewarded.draw;

import X.C21421718lg;
import X.C21452118qa;
import X.C21452418qd;
import X.C21454118qu;
import X.C21455518r8;
import X.C21458518rc;
import X.C412480Fzf;
import Y.ARunnableS349S0100000_13;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.draw.DrawAdLoadMoreDispatcher;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.excitingvideo.exception.RequestException;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class DrawAdLoadMoreDispatcher extends ViewPager2.OnPageChangeCallback {
    public final ViewPager2 a;
    public final View b;
    public final VideoCacheModel c;
    public final LifecycleOwner d;
    public final AtomicBoolean e;
    public final AtomicInteger f;
    public final AtomicBoolean g;
    public boolean h;
    public boolean i;
    public int j;
    public Animator k;

    public final void hideLoading() {
        int i = this.j;
        if (i != 3 && i != 0) {
            Animator animator = this.k;
            if (animator != null) {
                animator.cancel();
            }
            ViewPager2 view = this.a;
            Intrinsics.checkNotNullParameter(view, "view");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(view, \"translati…\", view.translationY, 0f)");
            objectAnimatorOfFloat.setDuration(500L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0LdF
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    this.a.j = 3;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    this.a.b.setVisibility(4);
                    this.a.j = 0;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    this.a.b.setVisibility(4);
                    this.a.j = 0;
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.i = z;
    }

    @DebugMetadata(c = "com.bytedance.android.ad.rewarded.draw.DrawAdLoadMoreDispatcher$onPageSelected$1", f = "DrawAdLoadMoreDispatcher.kt", i = {}, l = {115, 125}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.rewarded.draw.DrawAdLoadMoreDispatcher$onPageSelected$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DrawAdLoadMoreDispatcher.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.android.ad.rewarded.draw.DrawAdLoadMoreDispatcher$onPageSelected$1$1", f = "DrawAdLoadMoreDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.ad.rewarded.draw.DrawAdLoadMoreDispatcher$onPageSelected$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C00621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C21452418qd $loadMoreResult;
            public int label;
            public final /* synthetic */ DrawAdLoadMoreDispatcher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00621(DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher, C21452418qd c21452418qd, Continuation<? super C00621> continuation) {
                super(2, continuation);
                this.this$0 = drawAdLoadMoreDispatcher;
                this.$loadMoreResult = c21452418qd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00621(this.this$0, this.$loadMoreResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int itemCount;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecyclerView.Adapter adapter = this.this$0.a.getAdapter();
                    if (adapter != null) {
                        RecyclerView.Adapter adapter2 = this.this$0.a.getAdapter();
                        if (adapter2 != null) {
                            itemCount = adapter2.getItemCount();
                        } else {
                            itemCount = 0;
                        }
                        adapter.notifyItemRangeInserted(itemCount, this.$loadMoreResult.LIZ.size());
                    }
                    this.this$0.hideLoading();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            int iLJFF;
            boolean z2;
            boolean z3;
            C21455518r8 c21455518r8LIZJ;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                } catch (RequestException.LoadMoreException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.dra3.DrawAdLoadMoreDispatcher$onPageSelected$1", "invokeSuspend", "com/ss/android/excitingvideo/exception/RequestException$LoadMoreException", ProfileManager.VERSION);
                    DrawAdLoadMoreDispatcher.this.e.set(false);
                    DrawAdLoadMoreDispatcher.this.LIZIZ(false, true);
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            DrawAdLoadMoreDispatcher.this.g.set(false);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (DrawAdLoadMoreDispatcher.this.g.get()) {
                        return Unit.INSTANCE;
                    }
                    DrawAdLoadMoreDispatcher.this.g.set(true);
                    DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher = DrawAdLoadMoreDispatcher.this;
                    this.label = 1;
                    obj = drawAdLoadMoreDispatcher.LIZJ(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                C21452418qd c21452418qd = (C21452418qd) obj;
                DrawAdLoadMoreDispatcher.this.c.appendVideoAdList(c21452418qd.LIZ);
                DrawAdLoadMoreDispatcher.this.c.getPreSendCount().addAndGet(c21452418qd.LIZJ);
                if (!c21452418qd.LIZ.get(0).getIsFallbackAd()) {
                    z = true;
                } else {
                    z = false;
                }
                int i2 = DrawAdLoadMoreDispatcher.this.c.getPreSendCount().get();
                BDARSettingsModel bDARSettingsModel = BDARSettingsManager.INSTANCE.get();
                if (bDARSettingsModel != null && (c21455518r8LIZJ = bDARSettingsModel.LIZJ()) != null) {
                    iLJFF = c21455518r8LIZJ.LJFF();
                } else {
                    iLJFF = 20;
                }
                if (i2 < iLJFF) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                AtomicBoolean atomicBoolean = DrawAdLoadMoreDispatcher.this.e;
                if (c21452418qd.LIZIZ && z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                atomicBoolean.set(z3);
                DrawAdLoadMoreDispatcher.this.LIZIZ(true, true);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00621 c00621 = new C00621(DrawAdLoadMoreDispatcher.this, c21452418qd, null);
                this.label = 2;
                if (BuildersKt.withContext(main, c00621, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                DrawAdLoadMoreDispatcher.this.g.set(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                DrawAdLoadMoreDispatcher.this.g.set(false);
                throw th;
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        int itemCount;
        int iLJII;
        C21455518r8 c21455518r8LIZJ;
        Integer numValueOf;
        super.onPageSelected(i);
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        int itemCount2 = 0;
        boolean z = true;
        if (iAppContextDepend != null && iAppContextDepend.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current page position = ");
            sb.append(i);
            sb.append(", ad_index = ");
            BaseAd baseAd = (BaseAd) CollectionsKt___CollectionsKt.getOrNull(this.c.getVideoAdList(), i);
            if (baseAd != null) {
                numValueOf = Integer.valueOf(baseAd.getAdIndex());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            C21421718lg.LIZ(0, R.color.__res_0x7f0616f6, 12.0f, message);
        }
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i != itemCount - 1) {
            z = false;
        }
        this.h = z;
        if (!z) {
            hideLoading();
        }
        RecyclerView.Adapter adapter2 = this.a.getAdapter();
        if (adapter2 != null) {
            itemCount2 = adapter2.getItemCount();
        }
        BDARSettingsModel bDARSettingsModel = BDARSettingsManager.INSTANCE.get();
        if (bDARSettingsModel != null && (c21455518r8LIZJ = bDARSettingsModel.LIZJ()) != null) {
            iLJII = c21455518r8LIZJ.LJII();
        } else {
            iLJII = 3;
        }
        if (i < itemCount2 - iLJII || !this.e.get()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final Object LIZJ(Continuation<? super C21452418qd> continuation) {
        ExcitingAdParamsModel adParamsModel;
        int iMin;
        int iLJFF;
        C21455518r8 c21455518r8LIZJ;
        C21455518r8 c21455518r8LIZJ2;
        C21455518r8 c21455518r8LIZJ3;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        VideoAd videoAd = this.c.getVideoAd();
        if (videoAd != null && (adParamsModel = videoAd.getAdParamsModel()) != null) {
            ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
            builder.setAdFrom(adParamsModel.getAdFrom());
            builder.setCreatorId(adParamsModel.getCreatorId());
            builder.setRitIdentity(adParamsModel.getRitIdentity());
            builder.setBannerType(adParamsModel.getBannerType());
            builder.setRewardInfo(adParamsModel.getRewardInfo());
            builder.setRewardExtra(adParamsModel.getRewardExtra());
            builder.setRewardVideo(true);
            builder.setTaskParams(adParamsModel.getTaskParams());
            builder.setCustomerEventExtra(adParamsModel.getCustomerEventExtra());
            builder.setBusinessExtraData(adParamsModel.getBusinessExtraData());
            builder.setTaskKey(adParamsModel.getTaskKey());
            builder.setCreatorScene("4");
            int i = this.c.getPreSendCount().get();
            BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
            BDARSettingsModel bDARSettingsModel = bDARSettingsManager.get();
            if (bDARSettingsModel != null && (c21455518r8LIZJ3 = bDARSettingsModel.LIZJ()) != null) {
                iMin = c21455518r8LIZJ3.LIZLLL();
            } else {
                iMin = 4;
            }
            BDARSettingsModel bDARSettingsModel2 = bDARSettingsManager.get();
            if (bDARSettingsModel2 != null && (c21455518r8LIZJ2 = bDARSettingsModel2.LIZJ()) != null) {
                iLJFF = c21455518r8LIZJ2.LJFF();
            } else {
                iLJFF = 20;
            }
            BDARSettingsModel bDARSettingsModel3 = bDARSettingsManager.get();
            if (bDARSettingsModel3 != null && (c21455518r8LIZJ = bDARSettingsModel3.LIZJ()) != null && c21455518r8LIZJ.LIZ()) {
                iMin = Math.min(iMin, iLJFF - i);
            }
            builder.setRequestDataCount(iMin);
            final ExcitingAdParamsModel loadMoreParams = builder.build();
            Intrinsics.checkNotNullExpressionValue(loadMoreParams, "loadMoreParams");
            final C21452118qa c21452118qa = new C21452118qa(new BaseRequestModel(loadMoreParams), new C412480Fzf(this.c.getPreSendCount().get(), this.c.getDrawContextTrace()));
            c21452118qa.setAdRequestListener(new IAdRequestListener() { // from class: X.18qZ
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
                @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                public final void success(List<BaseAd> list, Response response) throws JSONException {
                    ?? EmptyList;
                    String httpBody;
                    boolean zLIZIZ;
                    C412470Fze c412470FzeLIZ;
                    if (list != null) {
                        EmptyList = new ArrayList();
                        for (BaseAd baseAd : list) {
                            if ((baseAd instanceof VideoAd) && baseAd != null) {
                                EmptyList.add(baseAd);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Gson gson = GsonUtil.INSTANCE.getGson();
                    if (response != null) {
                        httpBody = response.getHttpBody();
                    } else {
                        httpBody = null;
                    }
                    C21451818qX c21451818qX = (C21451818qX) GsonUtilKt.LIZ(gson, httpBody, C21451818qX.class);
                    if (c21451818qX != null && (c412470FzeLIZ = c21451818qX.LIZ()) != null) {
                        zLIZIZ = c412470FzeLIZ.LIZIZ();
                    } else {
                        zLIZIZ = true;
                    }
                    if (EmptyList.isEmpty()) {
                        CancellableContinuation<C21452418qd> cancellableContinuation = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(new RequestException.LoadMoreException(4, "服务端没有返回广告"));
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                        ExcitingSdkMonitorUtils.monitorAdRequestError(c21452118qa, 4, "服务端没有返回广告", null, 1, false);
                        return;
                    }
                    CancellableContinuation<C21452418qd> cancellableContinuation2 = cancellableContinuationImpl;
                    C21452418qd c21452418qd = new C21452418qd(EmptyList, zLIZIZ, c21452118qa.LIZIZ);
                    Result.m1866constructorimpl(c21452418qd);
                    cancellableContinuation2.resumeWith(c21452418qd);
                    C21451418qT.LIZ(c21452118qa, loadMoreParams, list, null, response);
                }

                @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                public final void error(int i2, String str, JSONObject jSONObject, Response response) throws JSONException {
                    CancellableContinuation<C21452418qd> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(new RequestException.LoadMoreException(i2, str));
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                    ExcitingSdkMonitorUtils.monitorAdRequestError(c21452118qa, i2, str, null, 1, false);
                }
            });
            c21452118qa.execute();
        } else {
            Object objCreateFailure = ResultKt.createFailure(new RequestException.LoadMoreException(14, "Draw流广告load more请求参数为空"));
            Result.m1866constructorimpl(objCreateFailure);
            cancellableContinuationImpl.resumeWith(objCreateFailure);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void LIZIZ(boolean z, boolean z2) {
        int adIndex;
        BaseAd baseAd = (BaseAd) CollectionsKt___CollectionsKt.lastOrNull((List) this.c.getVideoAdList());
        if (baseAd != null) {
            adIndex = baseAd.getAdIndex();
        } else {
            adIndex = 0;
        }
        C21458518rc.LIZ.onReceiveEvent(new C21454118qu(z, this.e.get(), adIndex, z2, this.c.getVideoAdList().size()));
        this.f.set(adIndex);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        super.onPageScrolled(i, f, i2);
        if (this.h && this.i && i2 == 0 && this.g.get() && this.j == 0) {
            int measuredHeight = this.b.getMeasuredHeight();
            ViewPager2 view = this.a;
            Intrinsics.checkNotNullParameter(view, "view");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -measuredHeight);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(view, \"translati…, 0f, -loadingViewHeight)");
            objectAnimatorOfFloat.setDuration(500L);
            this.k = objectAnimatorOfFloat;
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0LdE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher = this.a;
                    drawAdLoadMoreDispatcher.k = null;
                    drawAdLoadMoreDispatcher.j = 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.a.b.setVisibility(0);
                    this.a.j = 1;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher = this.a;
                    drawAdLoadMoreDispatcher.k = null;
                    drawAdLoadMoreDispatcher.j = 2;
                    TimonTransmit.android_view_View_postDelayed(drawAdLoadMoreDispatcher.a, new ARunnableS349S0100000_13(drawAdLoadMoreDispatcher, 0), 1000L);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    public DrawAdLoadMoreDispatcher(ViewPager2 mViewPager, View loadingView, VideoCacheModel videoCacheModel, LifecycleOwner lifecycle) {
        boolean z;
        VideoAd videoAd;
        Intrinsics.checkNotNullParameter(mViewPager, "mViewPager");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = mViewPager;
        this.b = loadingView;
        this.c = videoCacheModel;
        this.d = lifecycle;
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.e = atomicBoolean;
        this.f = new AtomicInteger(0);
        this.g = new AtomicBoolean(false);
        if (videoCacheModel.getDrawHasMore() && ((videoAd = videoCacheModel.getVideoAd()) == null || !videoAd.getIsFallbackAd())) {
            z = true;
        } else {
            z = false;
        }
        atomicBoolean.set(z);
        LIZIZ(true, false);
    }
}
