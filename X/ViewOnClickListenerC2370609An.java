package X;

import X.C10W6;
import X.ViewOnClickListenerC2370609An;
import Y.AConsumerS92S0100000_4;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.avatar.request.IAvatarDiggApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ViewOnClickListenerC2370609An implements View.OnClickListener {
    public final ImageView a;
    public final User b;
    public final View c;
    public final Function1<Boolean, Unit> d;
    public boolean e;
    public boolean f;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2370609An.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(final ViewOnClickListenerC2370609An viewOnClickListenerC2370609An, View view) {
        String simpleName;
        int i;
        String str;
        if (!viewOnClickListenerC2370609An.e) {
            final int i2 = !viewOnClickListenerC2370609An.f ? 1 : 0;
            viewOnClickListenerC2370609An.a.animate().scaleX(0.01f).scaleY(0.01f).setDuration(100L).withStartAction(new Runnable() { // from class: com.ss.android.ugc.aweme.profile.ui.avatar.listener.DiggClickListener$onDiggClicked$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String uri;
                    String uid;
                    String secUid;
                    ViewOnClickListenerC2370609An viewOnClickListenerC2370609An2 = this.a;
                    viewOnClickListenerC2370609An2.e = true;
                    UrlModel urlModelLIZ = C10W6.LIZ(viewOnClickListenerC2370609An2.b);
                    String str2 = "";
                    if (urlModelLIZ == null || (uri = urlModelLIZ.getUri()) == null) {
                        uri = "";
                    }
                    User user = this.a.b;
                    if (user == null || (uid = user.getUid()) == null) {
                        uid = "";
                    }
                    User user2 = this.a.b;
                    if (user2 != null && (secUid = user2.getSecUid()) != null) {
                        str2 = secUid;
                    }
                    int i3 = i2;
                    IAvatarDiggApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IAvatarDiggApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    ((IAvatarDiggApi) objCreate).fetchAvatarDiggResponse(uri, uid, str2, i3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS110S0101000_4(i2, this.a, 7), 38), new AConsumerS92S0100000_4((Function1) new ALambdaS110S0101000_4(this.a, i2, 8), 38));
                }
            }).withEndAction(new Runnable() { // from class: X.09Ao
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    ViewOnClickListenerC2370609An viewOnClickListenerC2370609An2 = this.a;
                    ImageView imageView = viewOnClickListenerC2370609An2.a;
                    if (viewOnClickListenerC2370609An2.f) {
                        i3 = R.drawable.__res_0x7f084fa3;
                    } else {
                        i3 = R.drawable.__res_0x7f084fa2;
                    }
                    imageView.setImageResource(i3);
                    ViewPropertyAnimator duration = this.a.a.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L);
                    final ViewOnClickListenerC2370609An viewOnClickListenerC2370609An3 = this.a;
                    duration.withEndAction(new Runnable() { // from class: X.09Ap
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewOnClickListenerC2370609An viewOnClickListenerC2370609An4 = viewOnClickListenerC2370609An3;
                            boolean z = !viewOnClickListenerC2370609An4.f;
                            viewOnClickListenerC2370609An4.f = z;
                            viewOnClickListenerC2370609An4.d.invoke(Boolean.valueOf(z));
                        }
                    }).start();
                }
            }).start();
            User user = viewOnClickListenerC2370609An.b;
            if (user != null) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                eventMapBuilder.appendParam("to_user_id", uid);
                if (C19315810an.LJFF(user)) {
                    i = 0;
                } else if (C19315810an.LIZIZ(user)) {
                    i = 1;
                } else if (C19315810an.LIZJ(user)) {
                    i = 2;
                } else {
                    i = -1;
                }
                eventMapBuilder.appendParam("relation_tag", i);
                if (i2 == 1) {
                    eventMapBuilder.appendParam("enter_method", "click_like");
                } else {
                    if (i2 != 1) {
                        str = "like_avatar_cancel";
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "mobDiggAvatar", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;I)V", "0");
                }
                str = "like_avatar";
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "mobDiggAvatar", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;I)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC2370609An.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ava.lis2.DiggClickListener", "com_ss_android_ugc_aweme_profile_ui_avatar_listener_DiggClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnClickListenerC2370609An(ImageView icon, boolean z, User user, View container, Function1<? super Boolean, Unit> diggStateChangedAction) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(diggStateChangedAction, "diggStateChangedAction");
        this.a = icon;
        this.b = user;
        this.c = container;
        this.d = diggStateChangedAction;
        this.f = z;
    }
}
