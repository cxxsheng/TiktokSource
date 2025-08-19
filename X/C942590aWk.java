package X;

import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS2S1410000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0aWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942590aWk implements ByteXGenericLifecycleObserver {
    public final InterfaceC942600aWl a;
    public final Lazy b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ((CompositeDisposable) this.b.getValue()).clear();
    }

    public C942590aWk(LifecycleOwner lifecycleOwner, C942630aWo c942630aWo) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = c942630aWo;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(987));
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void LIZ(User user, C923160a1P builder) {
        Disposable disposableSubscribe;
        C921610Zyu c921610Zyu;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(builder, "builder");
        AbstractC922680a0d abstractC922680a0d = builder.LIZIZ;
        if ((abstractC922680a0d instanceof C921610Zyu) && (c921610Zyu = (C921610Zyu) abstractC922680a0d) != null) {
            c921610Zyu.LJIJJ = user;
        }
        String secUid = user.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = user.roomId;
        if (!UserIdCompat.Companion.isValidUid(user.getUid()) && TextUtils.isEmpty(secUid)) {
            InterfaceC942600aWl interfaceC942600aWl = this.a;
            if (interfaceC942600aWl != null) {
                interfaceC942600aWl.LIZIZ();
            }
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(builder);
            InterfaceC942600aWl interfaceC942600aWl2 = this.a;
            if (interfaceC942600aWl2 != null) {
                interfaceC942600aWl2.onFinish();
                return;
            }
            return;
        }
        Single<Long> singleQueryRoomId = LiveOuterService.LLLLLLIL().getLive().queryRoomId(user.getUid(), secUid);
        if (singleQueryRoomId == null || (disposableSubscribe = singleQueryRoomId.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS2S1410000_22(longRef, this, (InterfaceC923220a1V) builder, true, user, secUid, 3), 246), new AConsumerS109S0100000_22((Function1) new ALambdaS2S1410000_22(this, (InterfaceC923220a1V) builder, true, longRef, user, secUid, 4), 246))) == null) {
            return;
        }
        ((CompositeDisposable) this.b.getValue()).add(disposableSubscribe);
    }

    public final void LIZIZ(InterfaceC923220a1V interfaceC923220a1V, boolean z, long j, String str, String str2) {
        Bundle bundle;
        Bundle bundle2;
        AbstractC922680a0d abstractC922680a0d;
        Bundle bundle3;
        String string;
        if (j == 0 && z) {
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof Context) || currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "aweme://user/profile/");
            if (smartRouteBuildRoute != null) {
                if (str != null) {
                    smartRouteBuildRoute.withParam("uid", str);
                }
                if (StringExtKt.isNotNullOrEmpty(str2)) {
                    smartRouteBuildRoute.withParam("sec_user_id", str2);
                }
                if ((interfaceC923220a1V instanceof C923160a1P) && (abstractC922680a0d = ((C923160a1P) interfaceC923220a1V).LIZIZ) != null && (bundle3 = abstractC922680a0d.LJII) != null && (string = bundle3.getString("ecom_live_params")) != null) {
                    smartRouteBuildRoute.withParam("ecom_share_track_params", string);
                }
                smartRouteBuildRoute.open();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(currentActivity, C817760Vvn.LJFF(R.string.__res_0x7f118106), 0));
            InterfaceC942600aWl interfaceC942600aWl = this.a;
            if (interfaceC942600aWl != null) {
                interfaceC942600aWl.onFinish();
            }
            if ((interfaceC923220a1V instanceof C923160a1P) && (bundle2 = ((C923160a1P) interfaceC923220a1V).LIZIZ.LJII) != null && bundle2.containsKey("announcement_id")) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "share_picture");
                eventMapBuilderNewBuilder.appendParam("enter_method", "announce_card");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.story.live.LiveJumpService", "com.ss.android.ugc.aweme.story.live.LiveJumpService", "logEnterProfile", "(Lcom/ss/android/ugc/aweme/live/combine/roomenter/IBuilder;)V", "0");
                return;
            }
            return;
        }
        boolean z2 = interfaceC923220a1V instanceof C923160a1P;
        if (z2) {
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ((C923160a1P) interfaceC923220a1V);
        }
        InterfaceC942600aWl interfaceC942600aWl2 = this.a;
        if (interfaceC942600aWl2 != null) {
            interfaceC942600aWl2.onFinish();
        }
        if (!z2 || (bundle = ((C923160a1P) interfaceC923220a1V).LIZIZ.LJII) == null || !bundle.containsKey("announcement_id")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from_merge", "share_picture");
        eventMapBuilderNewBuilder2.appendParam("enter_method", "announce_card");
        eventMapBuilderNewBuilder2.appendParam("anchor_id", str);
        eventMapBuilderNewBuilder2.appendParam("room_id", j);
        eventMapBuilderNewBuilder2.appendParam("action_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.story.live.LiveJumpService", "com.ss.android.ugc.aweme.story.live.LiveJumpService", "logAnnounceLiveShow", "(Lcom/ss/android/ugc/aweme/live/combine/roomenter/IBuilder;JLjava/lang/String;)V", "0");
    }
}
