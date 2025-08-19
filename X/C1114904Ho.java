package X;

import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.ARunnableS341S0100000_2;
import Y.AUListenerS1S0100001_2;
import Y.AUListenerS209S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.MultiSceneInnerDrawPreloadConfig;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1114904Ho extends AbstractC1132304Og<C04L0> implements Observer<KVData> {
    public final MultiSceneEnterRoomStatisticsUtils b = new MultiSceneEnterRoomStatisticsUtils();
    public ViewGroup c;
    public ImageView d;
    public FrameLayout e;
    public HSImageView f;
    public HSImageView g;
    public View h;
    public ViewGroup i;
    public ViewGroup.LayoutParams j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f1176m;
    public C04IZ n;
    public C1116204Ib o;
    public C1116504Ie p;
    public C04IW q;

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomDataConst_live_room_link_context";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C04L0();
    }

    public final boolean LJIIZILJ() {
        if (C1713006gX.LIZLLL().LJ().isRecording() && C1713006gX.LIZLLL().LJ().LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib c1116204Ib) {
        this.n = new C04IZ();
        this.o = c1116204Ib;
        this.p = C04IU.LJFF(c1116204Ib);
        this.q = C04IU.LIZJ(c1116204Ib);
        C04IU.LJI(c1116204Ib);
        c1116204Ib.LIZJ(C04KW.class, this.n);
    }

    public final void LJIILLIIL(String str) {
        View view = this.h;
        if (view != null && this.i != null && view.getParent() == this.f1176m) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[smoothEnterRoom] remove view back to feed from ");
            sb.append(str);
            ALogger.d("LinkRoomBusiness", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.f1176m, this.h);
            this.i.addView(this.h, this.j);
            this.h = null;
            this.i = null;
            this.j = null;
        }
        ((C04KW) this.o.LIZ(C04KW.class)).ui1(this.p);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[layoutLoad] set pre load manager null ");
        sb2.append(((C04MS) this.o.LJII).U3().getCurRoom());
        ALogger.d("LinkRoomBusiness", StringBuilderCache.release(sb2));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib c1116204Ib) {
        int i;
        String string = c1116204Ib.LIZLLL.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE");
        C04IW c04iw = (C04IW) c1116204Ib.LIZIZ("RoomDataConst_live_room_common_context");
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils = this.b;
        long jLongValue = c1116204Ib.LJIILIIL.longValue();
        if ("type_slide".equals(string)) {
            i = 2;
        } else {
            i = 1;
        }
        c1116204Ib.LIZJ.longValue();
        multiSceneEnterRoomStatisticsUtils.LJIIL(jLongValue, i, c04iw.LJFF);
        ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).Rz().fm1().setValue(this.b);
        C04IZ c04iz = this.n;
        FrameLayout frameLayout = this.e;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2 = this.b;
        c04iz.getClass();
        if (MultiSceneInnerDrawPreloadConfig.INSTANCE.isInnerDrawPreload()) {
            Room room = (Room) BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "multi_scene_pre_load_room_binder");
            if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).isMultiLinkScene(room)) {
                C908910ZeQ c908910ZeQ = new C908910ZeQ(frameLayout, multiSceneEnterRoomStatisticsUtils2, c04iw.LJI);
                c04iz.a = c908910ZeQ;
                c908910ZeQ.LIZ(room);
                ALogger.d("InteractPreloadService", "[layoutLoad] init pre load manager");
            }
        }
        if (!this.q.LJIIIZ) {
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(C1119804Jl.class, new AConsumerS90S0100000_2(this, 106));
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(C1483580obJ.class, new AConsumerS90S0100000_2(this, 107));
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(LiveEvent.class, new AConsumerS90S0100000_2(this, 108));
        }
        c1116204Ib.LJ("cmd_interact_state_change", this);
        c1116204Ib.LJ("data_media_introduction_showing", this);
        c1116204Ib.LJ("cmd_pk_state_change", this);
        c1116204Ib.LJ("cmd_multi_state_change", this);
        c1116204Ib.LJ("cmd_video_talkroom_state_change", this);
        c1116204Ib.LJ("data_adjust_widget_to_pk_mode", this);
        c1116204Ib.LJ("cmd_equal_talkroom_state_change", this);
        c1116204Ib.LJ("cmd_multi_enter_room_remove_view_mock", this);
        c1116204Ib.LJ("cmd_multi_enter_room_lynx_micseat_remove_view_mock", this);
    }

    public void onEvent(C1483580obJ c1483580obJ) {
        boolean z;
        int iLIZJ;
        int iLIZJ2;
        InterfaceC1117404In interfaceC1117404In = this.q.LJII;
        if (interfaceC1117404In != null) {
            interfaceC1117404In.e1(c1483580obJ.LIZIZ);
        }
        if (!LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
            boolean zIsEnableLandscapeChat = LandscapePublicScreenUtils.isEnableLandscapeChat(this.o.LJIJ);
            int statusBarHeight = 0;
            if (this.o.LJIJ != null && UserIdCompat.CC.compareEqual(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr(), this.o.LJIJ.getOwnerUserIdString())) {
                z = true;
            } else {
                z = false;
            }
            boolean zLJ = true ^ OrientationUtils.LJ(this.q.LIZLLL.LJII());
            C1116204Ib c1116204Ib = this.o;
            Context context = c1116204Ib.LJIIJ;
            if (!zLJ && LandscapePublicScreenUtils.isSpiltMode(z, c1116204Ib.LJIJ) && zIsEnableLandscapeChat && context != null) {
                if (c1483580obJ.LIZIZ) {
                    Pair pair = (Pair) this.o.LJIIZILJ.get("data_video_size_pair", (String) new Pair(0, 0));
                    if (((Integer) pair.getFirst()).intValue() > 0 && ((Integer) pair.getSecond()).intValue() > 0) {
                        iLIZJ = C1621630sBy.LJJI() - ((int) ((C1621630sBy.LJIL() - (c1483580obJ.LIZ + C1621630sBy.LIZJ(48.0f))) * (((Integer) pair.getFirst()).intValue() / ((Integer) pair.getSecond()).intValue())));
                        if (DigHoleScreenUtil.LIZIZ(context, zLJ, ((Boolean) this.o.LJIIZILJ.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue())) {
                            iLIZJ -= C1621630sBy.LJJII();
                        }
                    } else {
                        iLIZJ = C1621630sBy.LIZJ(498.0f);
                    }
                    iLIZJ2 = c1483580obJ.LIZ + C1621630sBy.LIZJ(48.0f);
                } else {
                    iLIZJ = C1621630sBy.LIZJ(200.0f);
                    iLIZJ2 = 0;
                }
                if (DigHoleScreenUtil.LIZIZ(context, zLJ, ((Boolean) this.o.LJIIZILJ.get("data_is_anchor")).booleanValue())) {
                    statusBarHeight = UIUtils.getStatusBarHeight(context);
                }
                UIUtils.updateLayoutMargin(this.p.LIZJ.getPlayerView(), statusBarHeight, -3, iLIZJ, iLIZJ2);
            }
        }
    }

    public void onEvent(C1119804Jl c1119804Jl) {
        boolean z;
        final int i;
        boolean z2;
        boolean z3;
        final int i2;
        boolean z4;
        if (LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
            boolean z5 = !c1119804Jl.LIZ;
            boolean z6 = c1119804Jl.LIZIZ;
            C1116204Ib c1116204Ib = this.o;
            Context context = c1116204Ib.LJIIJ;
            if (context != null) {
                if (c1116204Ib.LJIJ != null && ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr() == this.o.LJIJ.getOwnerUserIdString()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                final float fLIZJ = C1621630sBy.LIZJ(200.0f);
                final float statusBarHeight = UIUtils.getStatusBarHeight(context);
                if (DigHoleScreenUtil.LIZ(context)) {
                    i2 = (int) statusBarHeight;
                } else {
                    i2 = 0;
                }
                MatchRoomLandScapeAnimUtil.LIZ.getClass();
                boolean z7 = MatchRoomLandScapeAnimUtil.LIZIZ;
                if (MatchRoomLandScapeAnimUtil.LIZLLL != 0 && z7) {
                    return;
                }
                if (z5) {
                    if (!LandscapePublicScreenUtils.isSpiltMode(z3, this.o.LJIJ)) {
                        return;
                    }
                    if (!z6) {
                        this.p.LIZJ.getPlayerView().setPadding((int) statusBarHeight, 0, i2, 0);
                        return;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(fLIZJ, i2).setDuration(500L);
                    duration.addUpdateListener(new AUListenerS1S0100001_2(this, statusBarHeight, 5));
                    TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.04JI
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            this.c.p.LIZJ.getPlayerView().setPadding((int) statusBarHeight, 0, i2, 0);
                            this.c.getClass();
                        }
                    });
                    duration.start();
                    return;
                }
                boolean zIsEnableLandscapeChat = LandscapePublicScreenUtils.isEnableLandscapeChat(this.o.LJIJ);
                DataCenter dataCenter = this.o.LJIIZILJ;
                if (dataCenter != null && ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!LandscapePublicScreenUtils.isSpiltMode(z3, this.o.LJIJ) || !zIsEnableLandscapeChat || z4 || LJIIZILJ()) {
                    return;
                }
                if (!z6) {
                    this.p.LIZJ.getPlayerView().setPadding((int) statusBarHeight, 0, (int) fLIZJ, 0);
                    return;
                }
                ValueAnimator duration2 = ValueAnimator.ofFloat(i2, fLIZJ).setDuration(500L);
                duration2.addUpdateListener(new AUListenerS1S0100001_2(this, statusBarHeight, 6));
                TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.04JJ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        this.c.p.LIZJ.getPlayerView().setPadding((int) statusBarHeight, 0, (int) fLIZJ, 0);
                        this.c.getClass();
                    }
                });
                duration2.start();
                return;
            }
            return;
        }
        boolean z8 = !c1119804Jl.LIZ;
        boolean z9 = c1119804Jl.LIZIZ;
        C1116204Ib c1116204Ib2 = this.o;
        Context context2 = c1116204Ib2.LJIIJ;
        if (context2 == null) {
            return;
        }
        if (c1116204Ib2.LJIJ != null && ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr() == this.o.LJIJ.getOwnerUserIdString()) {
            z = true;
        } else {
            z = false;
        }
        final float fLIZJ2 = C1621630sBy.LIZJ(200.0f);
        float statusBarHeight2 = UIUtils.getStatusBarHeight(context2);
        if (DigHoleScreenUtil.LIZ(context2)) {
            i = (int) statusBarHeight2;
        } else {
            i = 0;
        }
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        boolean z10 = MatchRoomLandScapeAnimUtil.LIZIZ;
        if (MatchRoomLandScapeAnimUtil.LIZLLL != 0 && z10) {
            return;
        }
        if (z8) {
            if (!LandscapePublicScreenUtils.isSpiltMode(z, this.o.LJIJ)) {
                return;
            }
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.LIZJ.getPlayerView().getLayoutParams();
            if (!z9) {
                marginLayoutParams.rightMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p.LIZJ.getPlayerView(), marginLayoutParams);
                return;
            } else {
                ValueAnimator duration3 = ValueAnimator.ofFloat(fLIZJ2, i).setDuration(500L);
                duration3.addUpdateListener(new AUListenerS209S0200000_2(this, marginLayoutParams, 17));
                TimonTransmit.android_animation_Animator_addListener(duration3, new AnimatorListenerAdapter() { // from class: X.04J4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        marginLayoutParams.rightMargin = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c.p.LIZJ.getPlayerView(), marginLayoutParams);
                        this.c.getClass();
                    }
                });
                duration3.start();
                return;
            }
        }
        boolean zIsEnableLandscapeChat2 = LandscapePublicScreenUtils.isEnableLandscapeChat(this.o.LJIJ);
        DataCenter dataCenter2 = this.o.LJIIZILJ;
        if (dataCenter2 != null && ((Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!LandscapePublicScreenUtils.isSpiltMode(z, this.o.LJIJ) || !zIsEnableLandscapeChat2 || z2 || LJIIZILJ()) {
            return;
        }
        final ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.p.LIZJ.getPlayerView().getLayoutParams();
        if (!z9) {
            marginLayoutParams2.rightMargin = (int) fLIZJ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p.LIZJ.getPlayerView(), marginLayoutParams2);
        } else {
            ValueAnimator duration4 = ValueAnimator.ofFloat(i, fLIZJ2).setDuration(500L);
            duration4.addUpdateListener(new AUListenerS209S0200000_2(this, marginLayoutParams2, 18));
            TimonTransmit.android_animation_Animator_addListener(duration4, new AnimatorListenerAdapter() { // from class: X.04Iz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    marginLayoutParams2.rightMargin = (int) fLIZJ2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c.p.LIZJ.getPlayerView(), marginLayoutParams2);
                    this.c.getClass();
                }
            });
            duration4.start();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114904Ho.onChanged(java.lang.Object):void");
    }

    public static void LJIILL(Bundle bundle, String str) {
        if (C04LW.LIZ.getValue().booleanValue()) {
            IBinder iBinderLIZ = C445490HSe.LIZ(bundle, str);
            if (iBinderLIZ instanceof BinderC280170Ark) {
                ((BinderC280170Ark) iBinderLIZ).a = null;
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        c1116204Ib.LJIIZILJ.lambda$put$1("is_auto_link_mic", c1116204Ib.LIZLLL.getString("auto_link_mic", null));
        if (!C04NS.LIZ.getValue().booleanValue()) {
            c1116204Ib.LJ("cmd_audience_add_pk_background", this);
        }
        if (LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LJI()) {
            this.o.LJIIZILJ.lambda$put$1("not_multi_video_feed", Boolean.valueOf(c1116204Ib.LIZLLL.getBoolean("not_multi_video_feed", false)));
            int i = c1116204Ib.LIZLLL.getInt("feed_live_enter_sei_version", 0);
            int i2 = c1116204Ib.LIZLLL.getInt("feed_live_enter_ui_layout", 0);
            if (i > 0) {
                this.o.LJIIZILJ.lambda$put$1("feed_live_enter_sei_version", Integer.valueOf(i));
            }
            if (i2 > 0) {
                this.o.LJIIZILJ.lambda$put$1("feed_live_enter_ui_layout", Integer.valueOf(i2));
            }
            Object objLIZ = BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "feed_live_seat_list_model");
            if (objLIZ != null) {
                this.o.LJIIZILJ.lambda$put$1("feed_live_seat_list_model", objLIZ);
            }
            if (c1116204Ib.LIZLLL.getInt("sei_sub_scene", 0) != 0) {
                this.o.LJIIZILJ.lambda$put$1("feed_live_enter_sei_sub_scene", Integer.valueOf(c1116204Ib.LIZLLL.getInt("sei_sub_scene", 0)));
            }
            Object objLIZ2 = BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "audio_ktv_sei_model");
            if (objLIZ2 != null) {
                this.o.LJIIZILJ.lambda$put$1("audio_ktv_sei_model", objLIZ2);
            }
            Object objLIZ3 = BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "audio_ktv_video_state_sei_data");
            if (objLIZ3 != null) {
                this.o.LJIIZILJ.lambda$put$1("audio_ktv_video_state_sei_data", objLIZ3);
            }
            Object objLIZ4 = BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "audio_ktv_sei_parse_result_data");
            if (objLIZ4 != null) {
                this.o.LJIIZILJ.lambda$put$1("audio_ktv_sei_parse_result_data", objLIZ4);
            }
            if (c1116204Ib.LIZLLL.getString("audio_ktv_current_sing_user_id", "") != "") {
                this.o.LJIIZILJ.lambda$put$1("audio_ktv_current_sing_user_id", c1116204Ib.LIZLLL.getString("audio_ktv_current_sing_user_id", ""));
            }
            Object objLIZ5 = BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "video_ktv_sei_model");
            if (objLIZ5 != null) {
                this.o.LJIIZILJ.lambda$put$1("video_ktv_sei_model", objLIZ5);
            }
            if (c1116204Ib.LIZLLL.getString("video_ktv_current_sing_user_id", "") != "") {
                this.o.LJIIZILJ.lambda$put$1("video_ktv_current_sing_user_id", c1116204Ib.LIZLLL.getString("video_ktv_current_sing_user_id", ""));
            }
            Object objLIZ6 = BinderC280170Ark.LIZ(c1116204Ib.LIZLLL, "feed_live_ktv_component_stub");
            if (objLIZ6 != null) {
                this.o.LJIIZILJ.lambda$put$1("live_ktv_comp_feed_view", objLIZ6);
            }
            LJIILL(c1116204Ib.LIZLLL, "feed_live_ktv_component_stub");
        }
        boolean z = c1116204Ib.LJ.getBoolean("live.intent.extra.EXTRA_LIVE_IS_QUICK_INVITE", false);
        this.o.LJIIZILJ.lambda$put$1("data_link_mic_is_quick_invite", Boolean.valueOf(z));
        this.o.LJIIZILJ.lambda$put$1("data_enter_room_is_quick_invite", Boolean.valueOf(z));
        c1116204Ib.LJ.remove("live.intent.extra.EXTRA_LIVE_IS_QUICK_INVITE");
        if (ServiceManager.getService(IKtvService.class) != null) {
            ((IKtvService) ServiceManager.getService(IKtvService.class)).saveEnterRoomType(c1116204Ib.LIZLLL.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", ""));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01d9  */
    @Override // X.AbstractC1132304Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C1116204Ib r21, X.C04JD r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114904Ho.LJII(X.04Ib, X.04JD):void");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) throws Resources.NotFoundException {
        Object value;
        Object value2;
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
            this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.l2_);
            this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.b5k);
            this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.o1y);
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.o1x);
            this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.vbn);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.vbo);
            this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.l1y);
            this.f1176m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.l1z);
            ((InterfaceC1119404Jh) context.LIZ(InterfaceC1119404Jh.class)).Rz().il1().setValue(new WeakReference<>(this.c));
            this.o.LJ("cmd_multi_leave_room_show_view_mock", new AObjectS142S0100000_2(this, 113));
            Bundle bundle = context.LIZLLL;
            View view = (View) BinderC280170Ark.LIZ(bundle, "feed_live_view_stub");
            String string = bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE");
            if (view != null && "type_no_feed".equals(string)) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    this.h = view;
                    ViewGroup viewGroup = (ViewGroup) parent;
                    this.i = viewGroup;
                    this.j = view.getLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    this.f1176m.addView(view);
                    this.q.LJFF = System.currentTimeMillis();
                    LIVE_PLAYER_SMOOTH_ENTER_ROOM live_player_smooth_enter_room = LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE;
                    if (live_player_smooth_enter_room.getValue() != null) {
                        this.o.LJJI.add(Observable.timer(live_player_smooth_enter_room.getValue().LIZJ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(this, 109)));
                    }
                    if (!LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE() && C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                        ViewGroup.LayoutParams layoutParams = this.f1176m.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C1621630sBy.LJJII();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f1176m, layoutParams);
                        }
                        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = C1621630sBy.LJJII();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
                        }
                    }
                }
            }
            Bundle bundle2 = context.LIZLLL;
            if (C668970Q5s.LJJJJ().LJFF()) {
                View view2 = (View) BinderC280170Ark.LIZ(bundle2, "feed_live_view_stub");
                HashMap map = (HashMap) BinderC280170Ark.LIZ(bundle2, "feed_live_link_seat_reuse_ui_property");
                View view3 = null;
                if (map != null) {
                    value = null;
                    value2 = null;
                    for (Map.Entry entry : map.entrySet()) {
                        if (((String) entry.getKey()).equals("recyclerview") && (entry.getValue() instanceof View)) {
                            view3 = (View) entry.getValue();
                        }
                        if (((String) entry.getKey()).equals("adapterWrapper")) {
                            value = entry.getValue();
                        }
                        if (((String) entry.getKey()).equals("abilityProvider")) {
                            value2 = entry.getValue();
                        }
                    }
                } else {
                    value = null;
                    value2 = null;
                }
                C04KC c04kc = new C04KC();
                if (view2 != null) {
                    c04kc.LIZ = view2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleFeedLinkSeatRecyclerView feedPreview=");
                    sb.append(view2.hashCode());
                    C668270Q3a.LIZ("LivePlayFragment", StringBuilderCache.release(sb));
                }
                if (view3 != null) {
                    c04kc.LIZIZ = view3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleFeedLinkSeatRecyclerView previewRecyclerview=");
                    sb2.append(view3.hashCode());
                    C668270Q3a.LIZ("LivePlayFragment", StringBuilderCache.release(sb2));
                    ViewParent parent2 = view3.getParent();
                    if (parent2 instanceof ViewGroup) {
                        c04kc.LIZJ = (ViewGroup) parent2;
                    }
                }
                if (value != null) {
                    c04kc.LIZLLL = value;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handleFeedLinkSeatRecyclerView adapterWrapper=");
                    sb3.append(value.hashCode());
                    C668270Q3a.LIZ("LivePlayFragment", StringBuilderCache.release(sb3));
                }
                if (value2 != null) {
                    c04kc.LJ = value2;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handleFeedLinkSeatRecyclerView linkSeatAbilityProvider=");
                    sb4.append(value2.hashCode());
                    C668270Q3a.LIZ("LivePlayFragment", StringBuilderCache.release(sb4));
                }
                context.LJIIZILJ.lambda$put$1("live_multi_link_feed_enter_room_ui_property", c04kc);
            }
            try {
                HashMap map2 = (HashMap) BinderC280170Ark.LIZ(context.LIZLLL, "feed_chat_room_enter_room_extra_data");
                if (map2 != null && this.o.LJIIZILJ != null) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        if (C1124004Lb.LIZ.getValue().booleanValue() && ((String) entry2.getKey()).equals("is_subtitle_stage_showing")) {
                            this.o.LJIIZILJ.lambda$put$1("data_feed_audio_chat_stage_showing", entry2.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.lin.r.lin10", "hfecha3roenexd", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.i("LinkRoomBusiness", "handleFeedChatRoomEnterExtraData fail");
            }
            Bundle bundle3 = context.LIZLLL;
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("feed_ktv_live_enter_room_extra_data");
                arrayList.add("feed_real_time_live_enter_room_extra_data");
                for (int i = 0; i < arrayList.size(); i++) {
                    HashMap map3 = (HashMap) BinderC280170Ark.LIZ(bundle3, (String) arrayList.get(i));
                    if (map3 != null && this.o.LJIIZILJ != null) {
                        for (Map.Entry entry3 : map3.entrySet()) {
                            this.o.LJIIZILJ.lambda$put$1((String) entry3.getKey(), entry3.getValue());
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.new2.bu.lin.r.lin10", "hfeenexd", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.i("LinkRoomBusiness", "handleFeedEnterExtraData fail");
            }
            LJIILL(context.LIZLLL, "feed_live_view_stub");
            LJIILL(context.LIZLLL, "feed_ktv_live_enter_room_extra_data");
            LJIILL(context.LIZLLL, "feed_real_time_live_enter_room_extra_data");
            TimonTransmit.android_view_View_post(this.p.LIZJ.getPlayerView(), new ARunnableS341S0100000_2(this, 3));
            this.o.LJ("data_hamlet_avatar_status", new AObjectS142S0100000_2((C1116504Ie) this.o.LIZIZ("RoomDataConst_live_room_player_context"), 114));
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE && LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LJIIJ()) {
            LJIILLIIL("onPause");
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            this.q.LJFF = 0L;
            LJIILLIIL("onDestroy");
            DataCenter dataCenter = context.LJIIZILJ;
            if (dataCenter != null) {
                dataCenter.removeObserver(this);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER) {
            C0C58.LJIIL().LJIILJJIL();
            C0C7H.LJIIJ().LJIILLIIL();
            this.q.LJFF = 0L;
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
