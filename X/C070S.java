package X;

import Y.AActionS571S0100000_3;
import Y.ACListenerS199S0000000_3;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS532S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS296S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog.ReplayDialog;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.070S, reason: invalid class name */
/* loaded from: classes34.dex */
public class C070S extends C04YA implements View.OnClickListener, InterfaceC18338070b {
    public static final /* synthetic */ int V = 0;
    public View A;
    public ImageView B;
    public View C;
    public HSImageView D;
    public LinearLayout E;
    public IBaseUser H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f1230J;
    public String K;
    public Episode L;
    public boolean M;
    public C070R N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f1231O;
    public boolean P;
    public long Q;
    public String R;
    public C070N S;
    public TextView c;
    public TextView d;
    public View e;
    public TextView f;
    public TextView g;
    public View h;
    public TextView j;
    public TextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1232m;
    public TextView n;
    public View o;
    public View p;
    public Activity q;
    public DataCenter r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f1233t;
    public TextView u;
    public View v;
    public View w;
    public TextView x;
    public RecyclerView y;
    public C070V z;
    public final Animator[] F = {null, null};
    public final Animator[] G = {null, null};
    public final String T = "";
    public final boolean U = true;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/profilecard/ReplayLiveProfileDetailFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReplayLiveProfileDetailFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a214";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f1231O = false;
        vV(this.F[0]);
        vV(this.F[1]);
        vV(this.G[0]);
        vV(this.G[1]);
    }

    public final HashMap<String, String> xV() {
        long idExt;
        String idString;
        String poiIdStr;
        String str;
        Episode episode = this.L;
        if (episode != null) {
            idExt = episode.getIdExt();
        } else {
            idExt = 0;
        }
        HashMap<String, String> map = new HashMap<>();
        Episode episode2 = this.L;
        if (episode2 != null) {
            idString = episode2.getOwner().getIdString();
        } else {
            idString = "0";
        }
        map.put("anchor_id", idString);
        map.put("room_id", String.valueOf(idExt));
        if (this.H.getPoiInfo() != null) {
            poiIdStr = this.H.getPoiInfo().getPoiIdStr();
        } else {
            poiIdStr = "";
        }
        if (this.I && this.f1230J) {
            str = "live_take_detail";
        } else {
            str = "live_page";
        }
        map.put("event_page", str);
        map.put("poi_id", poiIdStr);
        return map;
    }

    public static void vV(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.removeAllListeners();
        if (animator.isRunning()) {
            animator.cancel();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            wV(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            wV(this, view);
        }
    }

    public final void AV(IBaseUser iBaseUser) {
        if (iBaseUser == null) {
            return;
        }
        if (!iBaseUser.isFollowing()) {
            UIUtils.setViewVisibility(this.f1232m, 0);
            UIUtils.setViewVisibility(this.n, 8);
        } else {
            UIUtils.setViewVisibility(this.f1232m, 8);
            UIUtils.setViewVisibility(this.n, 0);
        }
    }

    public final void zV(IFollowPair iFollowPair) {
        IBaseUser iBaseUser;
        if (this.f1231O && (iBaseUser = this.H) != null && iBaseUser.getFollowInfo() != null && ((int) this.H.getFollowInfo().getFollowStatus()) != iFollowPair.getFollowStatus()) {
            this.H.setFollowStatus(iFollowPair.getFollowStatus());
            AV(this.H);
        }
    }

    public final void uV(IBaseUser iBaseUser) {
        if (this.f1231O && iBaseUser != null && !TextUtils.isEmpty(iBaseUser.getIdString())) {
            if (this.p.getVisibility() == 8) {
                this.p.setVisibility(0);
            }
            this.H = iBaseUser;
            this.K = iBaseUser.getIdString();
            String currentUserId = C1696306dq.LIZ().getCurrentUserId();
            this.I = TextUtils.equals(currentUserId, this.K);
            this.f1230J = TextUtils.equals(currentUserId, this.L.getOwner().getIdString());
            this.z.setData(this.H.getBadgeImageListV2Ext());
            this.z.LIZ(new ACListenerS41S0100000_3(this, 444));
            this.c.setText(this.H.getRemarkNameOrRealNickName());
            if (this.H.getGender() == 1) {
                if (C2308711FIk.LIZ) {
                    this.B.setImageResource(R.drawable.__res_0x7f0870d8);
                    UIUtils.setViewVisibility(this.B, 0);
                }
            } else if (this.H.getGender() == 2) {
                if (C2308711FIk.LIZ) {
                    this.B.setImageResource(R.drawable.__res_0x7f0870d7);
                    UIUtils.setViewVisibility(this.B, 0);
                }
            } else {
                UIUtils.setViewVisibility(this.x, 8);
                UIUtils.setViewVisibility(this.B, 8);
            }
            if (TextUtils.isEmpty(this.H.getLocationCity()) && (!this.L.getRoomAuthStatus().isEnablePoi() || this.H.getPoiInfo() == null || TextUtils.isEmpty(this.H.getPoiInfo().getPoiName()))) {
                UIUtils.setViewVisibility(this.d, 8);
                UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.pz4), 8);
                UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.pz8), 8);
            } else if (this.L.getRoomAuthStatus().isEnablePoi() && this.H.getPoiInfo() != null && !TextUtils.isEmpty(this.H.getPoiInfo().getPoiName())) {
                String poiName = this.H.getPoiInfo().getPoiName();
                if (poiName.length() > 8) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(poiName.substring(0, 8));
                    sb.append("...");
                    poiName = StringBuilderCache.release(sb);
                }
                this.d.setText(poiName);
                this.e.setVisibility(0);
                C1721806hx.LIZ(this.r).LIZLLL("poi_icon_show_vs", xV(), new Object[0]);
            } else {
                this.d.setText(this.H.getLocationCity());
            }
            if (!TextUtils.isEmpty(this.H.getSpecialId())) {
                this.f.setVisibility(8);
                this.g.setVisibility(0);
                this.g.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ad99, this.H.getSpecialId()));
                TimonTransmit.android_view_View_postDelayed(this.g, new ARunnableS342S0100000_3(this, 44), 1000L);
            } else {
                this.f.setVisibility(8);
                this.g.setVisibility(8);
                this.h.setVisibility(8);
            }
            if (this.H.isVerified() && !TextUtils.isEmpty(this.H.getVerifiedReason())) {
                this.j.setText(this.H.getVerifiedReason());
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(8);
            }
            if (TextUtils.isEmpty(this.H.getSignature())) {
                this.k.setText(R.string.__res_0x7f11ad9e);
            } else if (C2308711FIk.LIZ) {
                if (!TextUtils.isEmpty(this.H.getSignature())) {
                    String strReplace = this.H.getSignature().replace("\n", " ");
                    if (!TextUtils.isEmpty(strReplace) && strReplace.length() > 20) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strReplace.substring(0, 20));
                        sb2.append("...");
                        strReplace = StringBuilderCache.release(sb2);
                    }
                    this.k.setText(strReplace);
                }
            } else {
                this.k.setText(this.H.getSignature());
            }
            this.s.setVisibility(8);
            this.f1233t.setVisibility(0);
            this.u.setVisibility(0);
            this.v.setVisibility(0);
            if (!TextUtils.isEmpty(this.H.getSpecialId())) {
                this.w.setVisibility(0);
            } else {
                this.w.setVisibility(8);
            }
            if (C2308711FIk.LIZ) {
                this.k.setMaxLines(1);
            } else {
                this.k.setMaxLines(2);
            }
            IFollowInfo followInfo = this.H.getFollowInfo();
            if (followInfo != null) {
                TextView textView = this.u;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("关注 ");
                sb3.append(C2287361EYh.LIZ(followInfo.getFollowingCount()));
                textView.setText(StringBuilderCache.release(sb3));
            } else {
                TextView textView2 = this.u;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("关注 ");
                sb4.append(String.valueOf(0));
                textView2.setText(StringBuilderCache.release(sb4));
            }
            if (followInfo != null) {
                TextView textView3 = this.f1233t;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("粉丝 ");
                sb5.append(C2287361EYh.LIZ(followInfo.getFollowerCount()));
                textView3.setText(StringBuilderCache.release(sb5));
            } else {
                TextView textView4 = this.f1233t;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("粉丝 ");
                sb6.append(String.valueOf(0));
                textView4.setText(StringBuilderCache.release(sb6));
            }
            if (this.I) {
                this.f1232m.setVisibility(8);
                this.n.setVisibility(8);
                if (this.U) {
                    UIUtils.setViewVisibility(this.o, 0);
                    this.o.setTag(this.H);
                }
                this.l.setVisibility(8);
            } else {
                AV(this.H);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f1232m, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
                boolean zIsTalkRoomAdmin = C1696306dq.LIZ().isTalkRoomAdmin();
                if (this.f1230J) {
                    UIUtils.setViewVisibility(this.o, 8);
                    UIUtils.setViewVisibility(null, 8);
                } else if (zIsTalkRoomAdmin) {
                    if (this.U) {
                        UIUtils.setViewVisibility(this.o, 0);
                    }
                    UIUtils.setViewVisibility(null, 8);
                } else {
                    UIUtils.setViewVisibility(null, 8);
                    if (this.U) {
                        UIUtils.setViewVisibility(this.o, 0);
                        this.o.setTag(this.H);
                    }
                }
                this.l.setVisibility(0);
            }
            IBaseUser iBaseUser2 = this.H;
            if (iBaseUser2 != null && iBaseUser2.getAuthenticationInfo() != null) {
                ImageLoader.LJFF(this.D, this.H.getAuthenticationInfo().getAuthenticationBadge());
                UIUtils.setViewVisibility(this.D, 0);
                return;
            }
            return;
        }
        View view = this.p;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static void wV(C070S c070s, View view) {
        String str;
        String str2;
        C070Y poiInfo;
        IBaseUser iBaseUser;
        c070s.getClass();
        int id = view.getId();
        if (id == R.id.ko8) {
            if (!c070s.f1230J && (iBaseUser = c070s.H) != null) {
                ((Integer) c070s.r.get("data_link_state", (String) 0)).intValue();
                HashMap map = new HashMap();
                map.put("to_user_id", String.valueOf(c070s.K));
                map.put("vs_click_relation_type", c070s.T);
                map.put("vs_enter_user_profile_page_positioin", "homepage_button");
                c070s.S.LIZ(map);
                HashMap map2 = new HashMap(1);
                map2.put("log_enter_live_source", c070s.r.get("log_enter_live_source"));
                map2.put("sec_user_id", iBaseUser.getSecUid());
                map2.put("enter_from", "vs_player_detail");
                C1724606iP.LIZ().LIZ(c070s.getContext(), iBaseUser.getIdString(), map2);
            }
        } else if (id != R.id.jbj && id != R.id.jey) {
            if (id == R.id.pzq && c070s.L.getRoomAuthStatus().isEnablePoi() && (poiInfo = c070s.H.getPoiInfo()) != null && !TextUtils.isEmpty(poiInfo.getPoiIdStr()) && !TextUtils.isEmpty(poiInfo.getPoiName())) {
                if (c070s.I && c070s.f1230J) {
                    AnonymousClass0701.LJIILLIIL().showManagePoiDialog(c070s.getActivity(), true, c070s.H.getLiveRoomId(), null);
                } else {
                    AnonymousClass0701.LJIILLIIL().showPoiInfoDialogForAudience(c070s.getActivity(), poiInfo.getPoiIdStr(), c070s.H.getIdString(), String.valueOf(c070s.H.getLiveRoomId()));
                }
                C070R c070r = c070s.N;
                if (c070r != null && c070r.getViewInterface() != null) {
                    c070r.getViewInterface().hide();
                }
                C1721806hx.LIZ(c070s.r).LIZLLL("poi_icon_click_vs", c070s.xV(), new Object[0]);
            }
        } else if (!AnonymousClass0701.LJIILLIIL().LIZLLL(Integer.valueOf(id), c070s.R)) {
            HashMap map3 = new HashMap();
            if (c070s.H.isFollowing()) {
                str = "unfollow";
            } else {
                str = "follow";
            }
            map3.put("follow_type", str);
            C1721806hx.LIZ(c070s.r).LIZLLL("pre_follow_vs", map3, new Object[0]);
            HashMap map4 = new HashMap();
            if (c070s.H.isFollowing()) {
                str2 = "unfollow";
            } else {
                str2 = "follow";
            }
            map4.put("follow_type", str2);
            map4.put("type", "native");
            C936910aNa.LJII("ttlive_vs_monitor_pre_profile_follow_vs", 0, map4);
            if (!C1696306dq.LIZ().isLogin()) {
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", "live_detail");
                bundle.putString("action_type", "follow");
                bundle.putString("source", "live");
                bundle.putString("v1_source", "follow");
                C1696306dq.LIZ().LIZLLL(c070s.q, C1696306dq.LIZ().LJIIJJI(), "live", "live_detail", C1696306dq.LIZ().LJII(), "follow", -1).subscribe(new LiveEmptyObserver());
            } else if (!NetworkUtils.isNetworkAvailable(c070s.getContext())) {
                C1741306l6.LIZ(R.string.__res_0x7f11ad98);
            } else if (!c070s.H.isFollowing()) {
                C070R c070r2 = c070s.N;
                Activity activity = c070s.q;
                String strValueOf = String.valueOf(c070s.K);
                DataCenter dataCenter = c070s.r;
                C070N c070n = c070s.S;
                String str3 = c070n.LIZIZ;
                String str4 = c070n.LIZJ;
                if (!c070r2.c) {
                    c070r2.c = true;
                    Observable observableLIZ = C1696406dr.LIZ.LIZ(activity, strValueOf, dataCenter, str3, str4, c070n.LIZLLL, null, LiveFollowScene.REPLAY_USER_INFO);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    observableLIZ.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(c070r2, 651), new AConsumerS91S0100000_3(c070r2, 652), new AActionS571S0100000_3(c070r2, 21));
                }
            } else {
                if (C070X.LIZ == null) {
                    synchronized (C070X.class) {
                        if (C070X.LIZ == null) {
                            C070X.LIZ = new C070X();
                        }
                    }
                }
                C070X c070x = C070X.LIZ;
                Context context = c070s.getContext();
                c070x.getClass();
                C18445074e c18445074e = new C18445074e(context, 0);
                c18445074e.LIZIZ(R.string.__res_0x7f11adcb);
                c18445074e.LIZ(0, R.string.__res_0x7f11a812, new ACListenerS532S0100000_3(c070s, 26));
                c18445074e.LIZ(1, R.string.__res_0x7f11921e, new ACListenerS199S0000000_3(3));
                Context context2 = c18445074e.LIZ.LIZIZ;
                if (context2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ReplayDialog(context2, c18445074e.LIZ));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c070s.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pro80.rep87", "com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDetailFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        LinearLayout linearLayout;
        this.f1231O = true;
        C1696306dq.LIZ().LIZIZ(this, new AObjectS296S0100000_3(this, 21));
        boolean z = C2308711FIk.LIZ;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d40d2, viewGroup, false);
        C1737406kT c1737406kTLIZ = C1737506kU.LIZ();
        View view = this.p;
        if (c1737406kTLIZ.LJII()) {
            if (view != null) {
                view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08632a));
            }
        } else if (view != null) {
            view.setBackground(new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f0623a8)));
        }
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.ob2);
        this.y = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id._30v_res_0x7f0ac298);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.pzq);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.pzx);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.kti);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.yrs);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.yj__res_0x7f0aa068);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id._4_6_res_0x7f0aca87);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.ybt);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id._1cg_res_0x7f0ab224);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.ej);
        C1737406kT c1737406kTLIZ2 = C1737506kU.LIZ();
        View view2 = this.l;
        boolean z2 = this.M;
        if ((c1737406kTLIZ2.LJII() || !z2) && view2 != null) {
            view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0870f3));
        }
        this.f1232m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.jbj);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.jey);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.ko8);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.jw9);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.pz4);
        this.f1233t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.je9);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.je4);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.jfo);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.jfa);
        this.B = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.jw7);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.iwy);
        this.D = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.yd2);
        this.E = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id.c_q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id._1cb_res_0x7f0ab21f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.p, R.id._1cc_res_0x7f0ab220);
        if (!this.M && (linearLayout = this.E) != null) {
            linearLayout.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        this.z = AnonymousClass0701.LJIILLIIL().LIZJ();
        this.y.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.y.setAdapter(this.z.getAdapter());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o, this);
        uV(this.H);
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        if (this.Q != 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", "native");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pro80.rep87", "ocv", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C936910aNa.LJIIJ("vs_video_user_profile_card_first_screen_vs", 0, jUptimeMillis - this.Q, jSONObject);
            C070N c070n = this.S;
            String mUserId = this.K;
            c070n.getClass();
            Intrinsics.checkNotNullParameter(mUserId, "mUserId");
            HashMap map = new HashMap();
            map.put("to_user_id", mUserId);
            map.put("vs_click_relation_type", c070n.LIZJ);
            map.put("vs_profile_card_position", c070n.LIZIZ);
            map.putAll(MapsKt__MapsKt.toMap(c070n.LIZLLL));
            C1721806hx.LIZ(c070n.LIZ).LIZLLL("user_profile_card_show", map, new Object[0]);
        }
        return this.p;
    }
}
