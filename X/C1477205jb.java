package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1477205jb implements InterfaceC926570a6u, InterfaceC2209471BSs {
    public static final /* synthetic */ int r = 0;
    public final Context a;
    public final int b;
    public final String c;
    public final InterfaceC13396055z d;
    public Aweme e;
    public Room f;
    public boolean g;
    public final View h;
    public final View i;
    public final AppCompatImageView j;
    public final TextView k;
    public final LottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f1187m;
    public final View n;
    public final ViewGroup o;
    public final ValueAnimator p;
    public final C1477405jd q;

    public final void LIZ() {
        View view;
        if (this.g && (view = this.i) != null && view.getVisibility() == 0 && !this.p.isStarted()) {
            this.p.start();
        }
    }

    @Override // X.InterfaceC926570a6u
    public final void LLLILZ() {
        ValueAnimator valueAnimator;
        if (!this.g) {
            return;
        }
        ValueAnimator valueAnimator2 = this.p;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.p) != null) {
            valueAnimator.cancel();
        }
        this.h.setVisibility(4);
        View view = this.i;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public final boolean LIZIZ() {
        boolean z;
        String aid;
        String authorUid;
        String aid2;
        String authorUid2;
        List<ImageUrlStruct> list;
        Aweme aweme;
        AwemeStatus status;
        if (C16EO.LJJJJJL(this.e)) {
            return false;
        }
        if (!this.g) {
            LottieAnimationView lottieAnimationView = this.l;
            if (lottieAnimationView != null) {
                lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.055y
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        InterfaceC13396055z interfaceC13396055z = this.a.d;
                        if (interfaceC13396055z != null) {
                            interfaceC13396055z.LJLJL();
                        }
                    }
                });
            }
            View view = this.i;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3278));
            }
            View view2 = this.i;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, new View.OnLongClickListener() { // from class: X.050o
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view3);
                        }
                        OperateMonitor.onLongClick(view3, ViewOnLongClickListenerC13255050o.class.getName());
                        return LIZ(this, view3);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC13255050o viewOnLongClickListenerC13255050o, View view3) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC13255050o.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.del.decorator.NearbyVHDislikeImpl$initDislikeGuide$3", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_delegate_decorator_NearbyVHDislikeImpl$initDislikeGuide$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC13255050o.getClass();
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            View view3 = this.f1187m;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3279));
            }
            View view4 = this.f1187m;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view4, new View.OnLongClickListener() { // from class: X.055x
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view5) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view5);
                        }
                        OperateMonitor.onLongClick(view5, ViewOnLongClickListenerC13394055x.class.getName());
                        return LIZ(this, view5);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC13394055x viewOnLongClickListenerC13394055x, View view5) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC13394055x.toString());
                                sb.append(',');
                                if (view5 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.del.decorator.NearbyVHDislikeImpl$initDislikeGuide$5", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_delegate_decorator_NearbyVHDislikeImpl$initDislikeGuide$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        InterfaceC13396055z interfaceC13396055z = viewOnLongClickListenerC13394055x.a.d;
                        if (interfaceC13396055z != null) {
                            interfaceC13396055z.LJLJL();
                        }
                        Boolean boolValueOf = Boolean.valueOf(viewOnLongClickListenerC13394055x.a.LIZIZ());
                        if (boolValueOf != null) {
                            return boolValueOf.booleanValue();
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            AppCompatImageView appCompatImageView = this.j;
            if (appCompatImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 3280));
            }
            this.g = true;
        }
        this.h.setVisibility(0);
        Aweme aweme2 = this.e;
        if (aweme2 == null) {
            return false;
        }
        if (aweme2.getStatus() != null && (aweme = this.e) != null && (status = aweme.getStatus()) != null && status.isDelete()) {
            DmtToast.makeNeutralToast(this.h.getContext(), R.string.__res_0x7f11b6e3).show();
            return false;
        }
        Aweme aweme3 = this.e;
        if (aweme3 != null && !aweme3.isLive()) {
            z = true;
        } else {
            z = false;
        }
        Object objValueOf = null;
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
            Aweme aweme4 = this.e;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            Aweme aweme5 = this.e;
            if (aweme5 != null) {
                authorUid2 = aweme5.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid2);
            eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
            if (C21629519e6.LJJJIL(this.e)) {
                Aweme aweme6 = this.e;
                if (aweme6 != null && (list = aweme6.images) != null) {
                    objValueOf = Integer.valueOf(list.size());
                }
                eventMapBuilderNewBuilder.appendParam("pic_cnt", objValueOf);
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(this.b, this.e)));
            eventMapBuilderNewBuilder.appendParam("enter_method", "cover");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("click_trans_layer", mapBuilder);
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from_merge", this.c);
            Aweme aweme7 = this.e;
            if (aweme7 != null) {
                aid = aweme7.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", aid);
            eventMapBuilderNewBuilder2.appendParam("content_type", "live");
            Aweme aweme8 = this.e;
            if (aweme8 != null) {
                authorUid = aweme8.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder2.appendParam("anchor_id", authorUid);
            Room room = this.f;
            if (room != null) {
                objValueOf = Long.valueOf(room.getId());
            }
            eventMapBuilderNewBuilder2.appendParam("room_id", objValueOf);
            eventMapBuilderNewBuilder2.appendParam("action_type", "click");
            eventMapBuilderNewBuilder2.appendParam("enter_method", "live_cover");
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C1002310c54.LIZJ("livesdk_click_trans_layer", mapBuilder2);
        }
        View view5 = this.i;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        View view6 = this.i;
        if (view6 != null) {
            view6.setAlpha(0.0f);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 32));
        valueAnimatorOfFloat.start();
        Keva.getRepo("nearby").storeBoolean("nearby_dislike_guide_shown", true);
        return true;
    }

    @Override // X.InterfaceC926570a6u
    public final void LLJZ(Room roomStruct) {
        Intrinsics.checkNotNullParameter(roomStruct, "roomStruct");
        this.f = roomStruct;
    }

    @Override // X.InterfaceC926570a6u
    public final void U0(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.e = aweme;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.05jd] */
    public C1477205jb(C1477505je builder) throws Throwable {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Context context = builder.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = builder.LIZIZ;
        String str = builder.LIZJ;
        InterfaceC13396055z interfaceC13396055z = builder.LIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
        this.c = str;
        this.d = interfaceC13396055z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2985, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wbo);
        this.j = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mvr);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._151_res_0x7f0ab6c8);
        this.l = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ken);
        this.f1187m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.keq);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ek_res_0x7f0ab8c1);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pg0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 33));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.05jc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.i;
                if (view != null) {
                    view.setVisibility(4);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.i;
                if (view != null) {
                    view.setVisibility(4);
                }
            }
        });
        valueAnimatorOfFloat.setDuration(100L);
        this.p = valueAnimatorOfFloat;
        this.q = new RecyclerView.OnItemTouchListener() { // from class: X.05jd
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView p0, MotionEvent p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView p0, MotionEvent p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                if (p1.getAction() == 0) {
                    this.a.LIZ();
                    return false;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        LIZ();
    }
}
