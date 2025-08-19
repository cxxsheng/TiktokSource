package com.bytedance.android.livesdk.chatroom.end.vip;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.end.vip.repos.RestartLiveStateRepository;
import com.bytedance.android.livesdk.chatroom.end.vip.repos.VipStateRepository;
import com.bytedance.android.livesdk.chatroom.end.vip.utils.EndRoomMessageType;
import com.bytedance.android.livesdk.chatroom.end.vip.view.CountDownProgressView;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.VipLiveEndData;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS496S0000000_43;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class VipLiveEndService {
    public Function1<? super String, Unit> LIZ;
    public View LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public CountDownProgressView LJ;
    public final BehaviorSubject<Boolean> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public VipLiveEndData LJIIJ;
    public final CompositeDisposable LJIIJJI;

    public final void LIZIZ() {
        Object parent;
        View view;
        TextView textView = this.LIZJ;
        if (textView != null) {
            parent = textView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        this.LJIIJJI.clear();
        ((RestartLiveStateRepository) this.LJII.getValue()).dispose();
        ((VipStateRepository) this.LJIIIIZZ.getValue()).dispose();
        this.LIZ = null;
    }

    public VipLiveEndService() {
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJFF = behaviorSubjectCreateDefault;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(53));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(63));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(379));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(62));
        this.LJIIJJI = new CompositeDisposable();
    }

    public final LiveEndPageData LIZ(EndingPageGuideCardInfo endingPageGuideCardInfo) {
        VipLiveEndData vipLiveEndData;
        String str;
        View view = null;
        if (endingPageGuideCardInfo == null || (vipLiveEndData = endingPageGuideCardInfo.getVipLiveEndData()) == null) {
            return null;
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[2];
        boolean zBooleanValue = false;
        pairArr[0] = TuplesKt.to("anchor_id", vipLiveEndData.getAnchorId());
        if (Intrinsics.areEqual(vipLiveEndData.isVip(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("vip_status", str);
        middlewareLiveLoggerInst.sendLog("livesdk_livevip_stream_wait_page_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        ExternalMessageInject externalMessageInjectLIZIZ = ExternalMessageInject.LIZIZ();
        EndRoomMessageType.Companion.getClass();
        externalMessageInjectLIZIZ.LIZJ(EndRoomMessageType.injectInfoList);
        this.LIZ = endingPageGuideCardInfo.getUpdateTitle();
        LiveEndPageData liveEndPageData = new LiveEndPageData();
        liveEndPageData.setOnHideFragmentCallback(new VipLiveEndService$getDynamicComponent$liveEndPageData$1$1(this));
        liveEndPageData.setOnShowFragmentCallback(new VipLiveEndService$getDynamicComponent$liveEndPageData$1$2(this));
        liveEndPageData.setOnUnloadCallback(new VipLiveEndService$getDynamicComponent$liveEndPageData$1$3(this));
        liveEndPageData.setTopView("name");
        liveEndPageData.setHideViews(CollectionsKt__CollectionsKt.arrayListOf("subscription", "appointment_v2", "open_push"));
        liveEndPageData.setMargins(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 34, 0, 0}));
        View viewInflate = LayoutInflater.from((Context) this.LJIIIZ.getValue()).inflate(R.layout.__res_0x7f0d4343, (ViewGroup) null);
        if (viewInflate != null) {
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.slj);
            this.LJ = (CountDownProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e9w);
            this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4ux_res_0x7f0ac7f4);
            this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4u1_res_0x7f0ac7f8);
            View view2 = this.LIZIZ;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 107));
            }
            Boolean boolIsVip = vipLiveEndData.isVip();
            if (boolIsVip != null) {
                zBooleanValue = boolIsVip.booleanValue();
            }
            BehaviorSubject behaviorSubjectLIZ = ((RestartLiveStateRepository) this.LJII.getValue()).LIZ(vipLiveEndData.getRoomID(), vipLiveEndData.getNewRoomID());
            BehaviorSubject behaviorSubjectLIZ2 = ((VipStateRepository) this.LJIIIIZZ.getValue()).LIZ(zBooleanValue);
            BehaviorSubject<Boolean> behaviorSubject = this.LJFF;
            final AFLambdaS496S0000000_43 aFLambdaS496S0000000_43 = AFLambdaS496S0000000_43.get$arr$(3);
            Observable observableCombineLatest = Observable.combineLatest(behaviorSubjectLIZ, behaviorSubjectLIZ2, behaviorSubject, new Function3(aFLambdaS496S0000000_43) { // from class: X.181s
                public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS496S0000000_43, "function");
                    this.LIZ = aFLambdaS496S0000000_43;
                }

                @Override // io.reactivex.functions.Function3
                public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                    return this.LIZ.invoke(obj, obj2, obj3);
                }
            });
            final ALambdaS925S0100000_41 aLambdaS925S0100000_41 = new ALambdaS925S0100000_41(this, 5);
            Observable observableDistinctUntilChanged = observableCombineLatest.filter(new Predicate(aLambdaS925S0100000_41) { // from class: X.14vE
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS925S0100000_41, "function");
                    this.a = aLambdaS925S0100000_41;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).distinctUntilChanged();
            Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "distinctUntilChanged(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableDistinctUntilChanged).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 277), 6), new AConsumerS128S0100000_41((Function1) AFLambdaS354S0000000_2.get$arr$(40), 6)), this.LJIIJJI);
            view = viewInflate;
        }
        liveEndPageData.setContent(view);
        this.LJIIJ = vipLiveEndData;
        return liveEndPageData;
    }
}
