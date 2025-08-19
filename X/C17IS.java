package X;

import Y.AComparatorS819S0100000_43;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.ui.MediaAnchorLinkInfoInviteView;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.17IS, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17IS extends AbstractC293640BWd implements View.OnClickListener {
    public static final /* synthetic */ int H = 0;
    public InterfaceC21050717Je A;
    public LinkerMessage B;
    public final C20991116yQ E;
    public final C21050517Jc F;
    public final C21049717Iu G;
    public TextView f;
    public TextView g;
    public MediaAnchorLinkInfoInviteView h;
    public MediaAnchorLinkInfoInviteView j;
    public MediaAnchorLinkInfoInviteView k;
    public Animation l;

    /* renamed from: m, reason: collision with root package name */
    public Animation f4416m;
    public Animation n;
    public int o;
    public AnchorLinkUser p;
    public String q;
    public String r;

    /* renamed from: t, reason: collision with root package name */
    public long f4417t;
    public long u;
    public String v;
    public int w;
    public int x;
    public int y;
    public C17JI z;
    public final List<AnchorLinkUser> s = new ArrayList();
    public String C = "";
    public final SparseArray<String> D = new SparseArray<>();

    @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/medialink/dialog/MediaAnchorLinkInviteFragment";
    }

    @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediaAnchorLinkInviteFragment";
    }

    @Override // X.C0BW9
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW9
    public final float vV() {
        return 251.0f;
    }

    public final C20990416yJ CV() {
        return new C20990416yJ(this.w, this.x, this.y, 0, null, false, !TextUtils.isEmpty(this.C), false, "multiReply", 0, this.q, null);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c.setOutsideCancelable(true);
        C20991116yQ c20991116yQ = this.E;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(17, this.F);
        }
        C17JI c17ji = this.z;
        if (c17ji != null) {
            c17ji.LIZLLL(this.G);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((AbstractC293680BWh) this.e).LIZJ();
        this.l.cancel();
        this.f4416m.cancel();
        this.n.cancel();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.17Jc] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.17Iu] */
    public C17IS() {
        C17I8.LIZ.getClass();
        this.E = C17I5.LIZ();
        this.F = new C21050217Iz() { // from class: X.17Jc
            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void n9(C20990516yK c20990516yK, LinkReplyResult linkReplyResult, long j) {
                super.n9(c20990516yK, linkReplyResult, j);
                InterfaceC291070BMg interfaceC291070BMg = this.a.c;
                if (interfaceC291070BMg != null && c20990516yK.LIZLLL != 4) {
                    interfaceC291070BMg.dismiss();
                }
            }
        };
        this.G = new C21051717Jo() { // from class: X.17Iu
            @Override // X.C21051717Jo, X.C17JX
            public final void LJ(int i, List<AnchorLinkUser> list) {
                if (!C267270ASs.LIZ(this.a.B) && list != null) {
                    ArrayList arrayList = (ArrayList) list;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) it.next();
                            if (UserIdCompat.CC.compareEqual(anchorLinkUser.getUser().getIdString(), this.a.q)) {
                                this.a.p = anchorLinkUser;
                            }
                        }
                        ((ArrayList) this.a.s).clear();
                        C17IS c17is = this.a;
                        AnchorLinkUser anchorLinkUser2 = c17is.p;
                        if (anchorLinkUser2 != null) {
                            ((ArrayList) c17is.s).add(anchorLinkUser2);
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            AnchorLinkUser anchorLinkUser3 = (AnchorLinkUser) it2.next();
                            if (!UserIdCompat.CC.compareEqual(anchorLinkUser3.getUser().getIdString(), this.a.q) && anchorLinkUser3.getStatus() == 2) {
                                ((ArrayList) this.a.s).add(anchorLinkUser3);
                            }
                        }
                        C17IS c17is2 = this.a;
                        c17is2.EV(c17is2.s);
                    }
                }
            }
        };
    }

    @Override // X.C0BW9
    public final ViewGroup zV() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f52, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0o__res_0x7f0aadcd)).setText(this.v);
        return viewGroup;
    }

    @Override // X.C0BW9
    public final int xV(View view) {
        return C1621630sBy.LIZJ(51.5f);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            BV(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            BV(this, view);
        }
    }

    @Override // X.AbstractC293640BWd
    public final void AV(int i) {
        if (!this.mStatusViewValid) {
            return;
        }
        this.f.setText(C1878570ysO.LIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a5dc), Integer.valueOf(i)));
        if (i == 0) {
            if (this.o == 1) {
                this.A.LIZIZ(new C20990516yK(17, this.f4417t, this.u, 5, this.q, this.r, Boolean.TRUE, 0, CV()));
                C17IY.LIZ(this.f4417t, "reject", this.q);
            }
            this.c.dismiss();
        }
    }

    public final void EV(List<AnchorLinkUser> list) {
        if (this.p != null) {
            FV(this.h, this.p);
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 1 && this.o == 1) {
                if (arrayList.size() == 2) {
                    FV(this.j, (AnchorLinkUser) arrayList.get(1));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.j.getLayoutParams();
                    marginLayoutParams.leftMargin = C1621630sBy.LIZJ(40.0f);
                    marginLayoutParams2.rightMargin = C1621630sBy.LIZJ(40.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, marginLayoutParams2);
                } else if (arrayList.size() == 3) {
                    FV(this.j, (AnchorLinkUser) arrayList.get(1));
                    FV(this.k, (AnchorLinkUser) arrayList.get(2));
                }
            }
            this.h.getIvAvatar().startAnimation(this.l);
            this.h.getViewWave().setVisibility(0);
            this.h.getAnimWave().setVisibility(0);
            this.h.getAnimWave().startAnimation(this.n);
            this.l.setAnimationListener(new Animation.AnimationListener() { // from class: X.17Jk
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    if (this.a.h.getIvAvatar() != null) {
                        C17IS c17is = this.a;
                        if (c17is.f4416m != null) {
                            c17is.h.getIvAvatar().startAnimation(this.a.f4416m);
                        }
                    }
                }
            });
            this.f4416m.setAnimationListener(new Animation.AnimationListener() { // from class: X.17Jl
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    if (this.a.h.getIvAvatar() != null) {
                        C17IS c17is = this.a;
                        if (c17is.l != null) {
                            c17is.h.getIvAvatar().startAnimation(this.a.l);
                        }
                    }
                }
            });
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ != null && (interfaceC306520Bt9LIZ instanceof InterfaceC21050917Jg)) {
            this.A = ((InterfaceC21050917Jg) interfaceC306520Bt9LIZ).getLinkOutManager();
            C20991116yQ c20991116yQ = this.E;
            if (c20991116yQ != null) {
                c20991116yQ.LIZ(17, this.F);
            }
            C17JI linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter();
            this.z = linkUserCenter;
            linkUserCenter.LJ(this.G);
        }
        this.l = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010339);
        this.f4416m = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01033a);
        this.n = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01033b);
        this.l.setRepeatCount(-1);
        this.l.setInterpolator(new LinearInterpolator());
        this.n.setInterpolator(new LinearInterpolator());
        this.D.put(101, "mutual_follow");
        this.D.put(102, "recommend");
    }

    public static void BV(C17IS c17is, View view) {
        int i;
        c17is.getClass();
        int id = view.getId();
        if (id == R.id.cb5 || id == R.id.cc2) {
            if (c17is.o == 1) {
                InterfaceC21050717Je interfaceC21050717Je = c17is.A;
                if (interfaceC21050717Je != null) {
                    long j = c17is.f4417t;
                    long j2 = c17is.u;
                    if (id == R.id.cc2) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    interfaceC21050717Je.LIZIZ(new C20990516yK(17, j, j2, i, c17is.q, c17is.r, Boolean.FALSE, 0, c17is.CV()));
                }
                if (id == R.id.cb5) {
                    C17IY.LIZ(c17is.f4417t, "accept", c17is.q);
                    VideoPlayDataContext.f.getClass();
                    VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
                    if (videoPlayDataContextLIZJ != null && videoPlayDataContextLIZJ.al1().getValue().intValue() != 2) {
                        videoPlayDataContextLIZJ.al1().setValue(2);
                        ToastUtil.centerToast("结束连线状态，可再次使用放映视频");
                    }
                } else if (id == R.id.cc2) {
                    C17IY.LIZ(c17is.f4417t, "reject", c17is.q);
                }
            }
            c17is.c.dismiss();
            ((AbstractC293680BWh) c17is.e).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c17is.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.di.MediaAnchorLinkInviteFragment", "com_bytedance_android_livesdk_interactivity_medialink_dialog_MediaAnchorLinkInviteFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void FV(MediaAnchorLinkInfoInviteView mediaAnchorLinkInfoInviteView, AnchorLinkUser anchorLinkUser) {
        User user = anchorLinkUser.getUser();
        LiveImageUtils.LJJ(mediaAnchorLinkInfoInviteView.getIvAvatar(), user.getAvatarThumb(), mediaAnchorLinkInfoInviteView.getIvAvatar().getWidth(), mediaAnchorLinkInfoInviteView.getIvAvatar().getHeight(), R.drawable.__res_0x7f086941);
        mediaAnchorLinkInfoInviteView.getTvNickname().setText(user.getNickName());
        mediaAnchorLinkInfoInviteView.getIvGender().setVisibility(8);
        if (user.getFollowInfo().getFollowStatus() == 2) {
            mediaAnchorLinkInfoInviteView.getTvLabelTop().setVisibility(0);
        }
        mediaAnchorLinkInfoInviteView.getTvMoney().setVisibility(8);
        mediaAnchorLinkInfoInviteView.getIvLocation().setVisibility(8);
        mediaAnchorLinkInfoInviteView.getTvDistance().setVisibility(0);
        mediaAnchorLinkInfoInviteView.getTvDistance().setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5d4, C1478810oTc.LIZLLL(user.getFollowInfo().getFollowerCount(), "w")));
        mediaAnchorLinkInfoInviteView.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3f4c, viewGroup, false);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cc2);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cb5);
        this.h = (MediaAnchorLinkInfoInviteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oux);
        this.j = (MediaAnchorLinkInfoInviteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ouy);
        this.k = (MediaAnchorLinkInfoInviteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ouz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        this.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620b7));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.upc);
        if (((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecret() == 1) {
            textView.setVisibility(0);
            String value = C671180QEf.LIZ.getValue();
            if (!TextUtils.isEmpty(value) && getContext() != null) {
                textView.setText(String.format(value, getContext().getResources().getString(R.string.__res_0x7f119d18)));
            }
        } else {
            textView.setVisibility(8);
        }
        if (this.o == 1) {
            this.v = C1621630sBy.LJJIII(R.string.__res_0x7f11a5dd);
        }
        if (C267270ASs.LIZ(this.B)) {
            ((ArrayList) this.s).addAll(this.B.mInvite.mInviterUsers);
            Collections.sort(this.s, new AComparatorS819S0100000_43(this, 0));
            EV(this.s);
        } else {
            C17JI c17ji = this.z;
            if (c17ji != null) {
                c17ji.LIZJ(4, "show_be_invited_applied_dialog");
            }
        }
        this.c.setOutsideCancelable(false);
        ((AbstractC293680BWh) this.e).LIZLLL(10);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor link invite/apply dialog show, type: ");
        sb.append(this.o);
        ALogger.e("ttlive_anchor", StringBuilderCache.release(sb));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
