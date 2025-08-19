package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveInviteView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;

/* renamed from: X.17IT, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17IT extends AbstractC21053417Kf implements View.OnClickListener {
    public TextView f;
    public TextView g;
    public ScreenLiveInviteView h;
    public Animation j;
    public Animation k;
    public Animation l;

    /* renamed from: m, reason: collision with root package name */
    public int f4418m;
    public String n;
    public String o;
    public C21049917Iw p;
    public long q;
    public long r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public int f4419t;
    public InterfaceC21050717Je u;
    public Room v;

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/game/link/ui/ScreenLiveInviteFragment";
    }

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScreenLiveInviteFragment";
    }

    @Override // X.C17K3
    public final String getTitle() {
        return "";
    }

    @Override // X.C17K3
    public final float uV() {
        return 251.0f;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c.setOutsideCancelable(true);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.cancel();
        this.k.cancel();
        this.l.cancel();
    }

    @Override // X.C17K3
    public final ViewGroup xV() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3842, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0o__res_0x7f0aadcd)).setText(this.s);
        return viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            zV(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            zV(this, view);
        }
    }

    public final void CV(int i) {
        if (!this.mStatusViewValid) {
            return;
        }
        this.f.setText(C1878570ysO.LIZ(getString(R.string.__res_0x7f11913b), Integer.valueOf(i)));
        if (i == 0) {
            int i2 = this.f4418m;
            if (i2 == 1) {
                InterfaceC21050717Je interfaceC21050717Je = this.u;
                if (interfaceC21050717Je != null) {
                    interfaceC21050717Je.LIZIZ(new C20990516yK(14, this.q, this.r, 5, this.n, this.o, Boolean.TRUE, null, new C20990416yJ()));
                }
                BV("reject");
            } else if (i2 == 2) {
                InterfaceC21050717Je interfaceC21050717Je2 = this.u;
                if (interfaceC21050717Je2 != null) {
                    interfaceC21050717Je2.LIZJ(new C20988116xw(14, C17J1.LIZ(), 5, this.r, this.n, this.o));
                }
                AV("2");
            }
            this.c.dismiss();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            this.u = C1456640ntr.LIZ().getLinkOutManager();
        }
        this.j = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f0103f4);
        this.k = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f0103f5);
        this.l = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f0103f6);
        this.j.setRepeatCount(-1);
        this.j.setInterpolator(new LinearInterpolator());
        this.l.setInterpolator(new LinearInterpolator());
    }

    public final void AV(String str) {
        HashMap map = new HashMap();
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null && C1456640ntr.LIZ().getLinkUserCenter() != null) {
            map.put("anchor_connect_status", String.valueOf(C1456640ntr.LIZ().getLinkUserCenter().LLILZ()));
        }
        map.put("connection_type", "anchor");
        map.put("applicant_id", UserIdCompat.CC.validUidOrVal(this.n, "0"));
        map.put("connectapplieddecision", str);
        int i = this.f4419t;
        if (i == 1) {
            map.put("invitee_list", "mutual_follow");
        } else if (i == 2) {
            map.put("invitee_list", "recommend");
        } else if (i == 9) {
            map.put("invitee_list", "campaign");
        }
        map.put("channel_id", String.valueOf(this.q));
        C2359291HGy.LIZLLL().sendLog("livesdk_connectapplied_click", map, Room.class);
    }

    public final void BV(String str) {
        C1445830ncQ c1445830ncQ;
        HashMap map = new HashMap();
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null && C1456640ntr.LIZ().getLinkUserCenter() != null) {
            map.put("anchor_connect_status", String.valueOf(C1456640ntr.LIZ().getLinkUserCenter().LLILZ()));
        }
        map.put("connection_type", "game_anchor_connection");
        map.put("is_game_room", "yes");
        map.put("inviter_game_name", this.p.LJFF);
        Room room = this.v;
        if (room != null && (c1445830ncQ = room.gameCategoryInfo) != null) {
            map.put("invitee_game_name", c1445830ncQ.LIZJ());
        }
        map.put("source_type", "internal_window");
        map.put("inviter_id", UserIdCompat.CC.validUidOrVal(this.n, "0"));
        map.put("selection", str);
        map.put("invitee_list", UserListInviteType.LIZ(this.f4419t, null));
        map.put("channel_id", String.valueOf(this.q));
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_invited", map, Room.class);
    }

    public static void zV(C17IT c17it, View view) {
        int i;
        int i2;
        c17it.getClass();
        int id = view.getId();
        if (id == R.id.cb5 || id == R.id.cc2) {
            int i3 = c17it.f4418m;
            if (i3 == 1) {
                InterfaceC21050717Je interfaceC21050717Je = c17it.u;
                if (interfaceC21050717Je != null) {
                    long j = c17it.q;
                    long j2 = c17it.r;
                    if (id == R.id.cc2) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    interfaceC21050717Je.LIZIZ(new C20990516yK(14, j, j2, i2, c17it.n, c17it.o, Boolean.FALSE, null, new C20990416yJ()));
                }
                if (id == R.id.cb5) {
                    c17it.BV("accept");
                    VideoPlayDataContext.f.getClass();
                    VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
                    if (videoPlayDataContextLIZJ != null && videoPlayDataContextLIZJ.al1().getValue().intValue() != 2) {
                        videoPlayDataContextLIZJ.al1().setValue(2);
                        ToastUtil.centerToast("结束连线状态，可再次使用放映视频");
                    }
                } else if (id == R.id.cc2) {
                    c17it.BV("reject");
                }
            } else if (i3 == 2) {
                InterfaceC21050717Je interfaceC21050717Je2 = c17it.u;
                if (interfaceC21050717Je2 != null) {
                    long jLIZ = C17J1.LIZ();
                    if (id == R.id.cc2) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    interfaceC21050717Je2.LIZJ(new C20988116xw(14, jLIZ, i, c17it.r, c17it.n, c17it.o));
                }
                if (id == R.id.cb5) {
                    c17it.AV(ProfileManager.VERSION);
                } else if (id == R.id.cc2) {
                    c17it.AV("2");
                }
            }
            c17it.c.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c17it.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ui.ScreenLiveInviteFragment", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_ui_ScreenLiveInviteFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String strLJJIII;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3be9, viewGroup, false);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cc2);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cb5);
        ScreenLiveInviteView screenLiveInviteView = (ScreenLiveInviteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ouw);
        this.h = screenLiveInviteView;
        C21049917Iw c21049917Iw = this.p;
        LiveImageUtils.LJJ(screenLiveInviteView.getIvAvatar(), c21049917Iw.LIZIZ, screenLiveInviteView.getIvAvatar().getWidth(), screenLiveInviteView.getIvAvatar().getHeight(), R.drawable.__res_0x7f086941);
        screenLiveInviteView.getTvNickname().setText(c21049917Iw.LIZ);
        if (c21049917Iw.LIZJ.intValue() == 1) {
            screenLiveInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086828);
            screenLiveInviteView.getIvGender().setVisibility(0);
        } else if (c21049917Iw.LIZJ.intValue() == 2) {
            screenLiveInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086827);
            screenLiveInviteView.getIvGender().setVisibility(0);
        } else {
            screenLiveInviteView.getIvGender().setVisibility(8);
        }
        if (c21049917Iw.LIZLLL == 2) {
            screenLiveInviteView.getTvLabelTop().setVisibility(0);
        }
        screenLiveInviteView.getTvFollowCount().setVisibility(0);
        screenLiveInviteView.getTvFollowCount().setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119130, C1478810oTc.LIZLLL(c21049917Iw.LJ, "w")));
        screenLiveInviteView.getTvStatus().setVisibility(0);
        screenLiveInviteView.getTvStatus().setText(c21049917Iw.LJI);
        screenLiveInviteView.setVisibility(0);
        this.h.getIvAvatar().startAnimation(this.j);
        this.h.getViewWave().setVisibility(0);
        this.h.getAnimWave().setVisibility(0);
        this.h.getAnimWave().startAnimation(this.l);
        this.j.setAnimationListener(new Animation.AnimationListener() { // from class: X.17Ji
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                if (this.a.h.getIvAvatar() != null) {
                    C17IT c17it = this.a;
                    if (c17it.k != null) {
                        c17it.h.getIvAvatar().startAnimation(this.a.k);
                    }
                }
            }
        });
        this.k.setAnimationListener(new Animation.AnimationListener() { // from class: X.17Jj
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                if (this.a.h.getIvAvatar() != null) {
                    C17IT c17it = this.a;
                    if (c17it.j != null) {
                        c17it.h.getIvAvatar().startAnimation(this.a.j);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        this.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061c6b));
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.upc);
        if (((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecret() == 1) {
            textView.setVisibility(0);
            C671160QEd c671160QEd = C671160QEd.LIZ;
            c671160QEd.getClass();
            String str = (String) C671160QEd.LJFF.getValue(c671160QEd, C671160QEd.LIZIZ[3]);
            if (!TextUtils.isEmpty(str) && getContext() != null) {
                textView.setText(String.format(str, getContext().getResources().getString(R.string.__res_0x7f119d18)));
            }
            if (layoutParams != null) {
                layoutParams.height = C1621630sBy.LIZJ(251.0f);
            }
        } else {
            textView.setVisibility(8);
            if (layoutParams != null) {
                layoutParams.height = C1621630sBy.LIZJ(223.0f);
            }
        }
        int i = this.f4418m;
        if (i == 1) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11915e);
        } else if (i == 2) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119128);
        } else {
            strLJJIII = "";
        }
        this.s = strLJJIII;
        if (!TextUtils.isEmpty(this.p.LJII)) {
            this.s = this.p.LJII;
        }
        this.c.setOutsideCancelable(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor link invite/apply dialog show, type: ");
        sb.append(this.f4418m);
        ALogger.i("ttlive_anchor", StringBuilderCache.release(sb));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
