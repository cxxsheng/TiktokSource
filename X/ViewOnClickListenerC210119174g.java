package X;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.ui.AnchorLinkInfoInviteView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC210119174g extends AbstractC210127174o implements View.OnClickListener {
    public static final /* synthetic */ int U = 0;
    public LiveDialog A;
    public InterfaceC20941316qO B;
    public InterfaceC20961816th C;
    public ILinkerMessage D;
    public ILinkerInviteContent E;
    public String F;
    public String G;

    /* renamed from: J, reason: collision with root package name */
    public IAnchorLinkUser f4355J;
    public C20981216wp L;
    public IBattleConfigSetting M;

    /* renamed from: O, reason: collision with root package name */
    public View f4356O;
    public TextView f;
    public TextView g;
    public AnchorLinkInfoInviteView h;
    public AnchorLinkInfoInviteView j;
    public AnchorLinkInfoInviteView k;
    public Animation l;

    /* renamed from: m, reason: collision with root package name */
    public Animation f4357m;
    public Animation n;
    public boolean o;
    public int p;
    public IAnchorLinkUser q;
    public String r;
    public String s;
    public long u;
    public long v;
    public CharSequence w;
    public int x;
    public int y;
    public int z;

    /* renamed from: t, reason: collision with root package name */
    public final List<IAnchorLinkUser> f4358t = new ArrayList();
    public String H = "";
    public final HashMap<Integer, String> I = new HashMap<>();
    public final InterfaceC20920216mz K = C20901916k2.LIZ();
    public String N = "";
    public Integer P = 0;
    public final C210130174r Q = new C210130174r(this);
    public final C20961116ta R = new C20934316pG() { // from class: X.16ta
        @Override // X.C20934316pG, X.InterfaceC20957316sy
        public final void J1(C20987116xm params, ILinkReplyResult replyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(replyResult, "replyResult");
            InterfaceC210136174x interfaceC210136174x = this.a.c;
            if (interfaceC210136174x != null && params.LJ != 4) {
                interfaceC210136174x.dismiss();
            }
        }
    };
    public final long S = System.currentTimeMillis();
    public final C20961216tb T = new C20868316ec() { // from class: X.16tb
        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LJ(int i, List<? extends IAnchorLinkUser> list) {
            String idString;
            if (!C20933016p3.LIZ(this.a.D) && this.a.E == null && list != null) {
                ArrayList arrayList = (ArrayList) list;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        String idString2 = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) it.next();
                        IBaseUser user = iAnchorLinkUser.getUser();
                        if (user != null) {
                            idString2 = user.getIdString();
                        }
                        if (TextUtils.equals(idString2, this.a.r)) {
                            this.a.q = iAnchorLinkUser;
                        }
                    }
                    List<IAnchorLinkUser> list2 = this.a.f4358t;
                    Intrinsics.checkNotNull(list2);
                    ((ArrayList) list2).clear();
                    ViewOnClickListenerC210119174g viewOnClickListenerC210119174g = this.a;
                    IAnchorLinkUser iAnchorLinkUser2 = viewOnClickListenerC210119174g.q;
                    if (iAnchorLinkUser2 != null) {
                        ((ArrayList) viewOnClickListenerC210119174g.f4358t).add(iAnchorLinkUser2);
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        IAnchorLinkUser iAnchorLinkUser3 = (IAnchorLinkUser) it2.next();
                        IBaseUser user2 = iAnchorLinkUser3.getUser();
                        if (user2 != null) {
                            idString = user2.getIdString();
                        } else {
                            idString = null;
                        }
                        if (!TextUtils.equals(idString, this.a.r) && iAnchorLinkUser3.getStatus() == 2) {
                            ((ArrayList) this.a.f4358t).add(iAnchorLinkUser3);
                        }
                    }
                    this.a.getClass();
                    if (((ArrayList) this.a.f4358t).size() > 1) {
                        ArrayList arrayList2 = (ArrayList) this.a.f4358t;
                        arrayList2.subList(1, arrayList2.size()).clear();
                        this.a.o = true;
                    }
                    ViewOnClickListenerC210119174g viewOnClickListenerC210119174g2 = this.a;
                    viewOnClickListenerC210119174g2.MV(viewOnClickListenerC210119174g2.f4358t);
                }
            }
        }
    };

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/fragment/AnchorLinkInviteFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorLinkInviteFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final <S> InterfaceC1631180sRN<S> uV() {
        InterfaceC1631180sRN<S> interfaceC1631180sRNUV = super.uV();
        Intrinsics.checkNotNullExpressionValue(interfaceC1631180sRNUV, "autoDispose(...)");
        return interfaceC1631180sRNUV;
    }

    public final int GV() {
        ILinkerMessage iLinkerMessage = this.D;
        Intrinsics.checkNotNull(iLinkerMessage);
        if (iLinkerMessage.getInvite() == null) {
            return 0;
        }
        ILinkerMessage iLinkerMessage2 = this.D;
        Intrinsics.checkNotNull(iLinkerMessage2);
        ILinkerInviteContent invite = iLinkerMessage2.getInvite();
        Intrinsics.checkNotNull(invite);
        return invite.getMultiPkMode();
    }

    public final boolean TV() {
        ILinkerMessage iLinkerMessage = this.D;
        Intrinsics.checkNotNull(iLinkerMessage);
        if (iLinkerMessage.getInvite() == null) {
            return false;
        }
        ILinkerMessage iLinkerMessage2 = this.D;
        Intrinsics.checkNotNull(iLinkerMessage2);
        ILinkerInviteContent invite = iLinkerMessage2.getInvite();
        Intrinsics.checkNotNull(invite);
        return invite.getSupportMultiPkTeamMode();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c.setOutsideCancelable(true);
        InterfaceC20920216mz interfaceC20920216mz = this.K;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this.R);
        }
        InterfaceC20941316qO interfaceC20941316qO = this.B;
        if (interfaceC20941316qO != null) {
            Intrinsics.checkNotNull(interfaceC20941316qO);
            interfaceC20941316qO.LJII(this.T);
        }
    }

    public final C20941516qQ HV() {
        String str;
        boolean z = !TextUtils.isEmpty(this.H);
        if (z) {
            str = "multiReply";
        } else if (JV()) {
            str = "npkInvite";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        int i = this.y;
        int i2 = this.x;
        int i3 = this.z;
        IBattleConfigSetting iBattleConfigSetting = this.M;
        boolean zJV = JV();
        String str2 = this.r;
        ILinkerMessage iLinkerMessage = this.D;
        Intrinsics.checkNotNull(iLinkerMessage);
        return new C20941516qQ(i, i2, i3, iBattleConfigSetting, zJV, z, false, str, 0, str2, iLinkerMessage.getInvite(), null, 2048);
    }

    public final boolean JV() {
        ILinkerMessage iLinkerMessage = this.D;
        if (iLinkerMessage != null) {
            Intrinsics.checkNotNull(iLinkerMessage);
            if (iLinkerMessage.getInvite() != null) {
                ILinkerMessage iLinkerMessage2 = this.D;
                Intrinsics.checkNotNull(iLinkerMessage2);
                ILinkerInviteContent invite = iLinkerMessage2.getInvite();
                Intrinsics.checkNotNull(invite);
                if (invite.getInviteSource() == 1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        List<IBattleRivalTag> matchTags;
        C210130174r c210130174r = this.Q;
        ILinkerMessage iLinkerMessage = this.D;
        c210130174r.getClass();
        if (iLinkerMessage != null && (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage)) != null && (matchTags = iBattleLinkerInviteMessageExtraLIZ.getMatchTags()) != null && !matchTags.isEmpty()) {
            return 275.0f;
        }
        return 251.0f;
    }

    public static boolean KV() {
        C17G4 roomContext;
        if (Intrinsics.areEqual(C05GZ.LIZ.getValue(), Boolean.FALSE)) {
            return false;
        }
        try {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
            if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || roomContext.getRoom() == null || roomContext.getRoom().getValue() == null) {
                return false;
            }
            if (roomContext.getRoom().getValue().getStreamType() != LiveMode.SCREEN_RECORD) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.di.fra.anc31", "judcuroisscrrec", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC20899716jg perfManager;
        super.onDestroyView();
        ((AbstractC210125174m) this.e).LJ();
        Animation animation = this.l;
        Intrinsics.checkNotNull(animation);
        animation.cancel();
        Animation animation2 = this.f4357m;
        Intrinsics.checkNotNull(animation2);
        animation2.cancel();
        Animation animation3 = this.n;
        Intrinsics.checkNotNull(animation3);
        animation3.cancel();
        ILinkerMessage iLinkerMessage = this.D;
        if ((iLinkerMessage == null || !C20933016p3.LIZ(iLinkerMessage)) && (perfManager = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager()) != null) {
            perfManager.LJII();
        }
        ((InterfaceC210131174s) C1486680ogJ.LIZ(InterfaceC210131174s.class)).checkRecoverForNative("anchor_invited_panel", "dismiss");
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        int i;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        int iGV = GV();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null) {
            room.getValue();
        }
        if (this.p == 2 && iGV == 2 && !TV()) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f99, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.title)).setText(this.w);
            if (!TV()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.am4)).setText(R.string.__res_0x7f11a6e2);
            }
            if (KV()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.am4).setVisibility(8);
            }
            return viewGroup;
        }
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f9a, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.am4);
        if (this.p == 1) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0o__res_0x7f0aadcd)).setText(this.w);
        if (KV()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.am4).setVisibility(8);
        }
        if (this.p == 3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.am4).setVisibility(8);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0o__res_0x7f0aadcd)).setTypeface(Typeface.DEFAULT);
        }
        return viewGroup2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            FV(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC210119174g.class.getName());
            FV(this, view);
        }
    }

    @Override // X.AnonymousClass1754
    public final int AV(View topView) {
        Intrinsics.checkNotNullParameter(topView, "topView");
        int iGV = GV();
        if (this.p == 2 && iGV == 2 && !TV()) {
            topView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            return topView.getMeasuredHeight();
        }
        return super.AV(topView);
    }

    public final void RV(int i) {
        C20981216wp c20981216wp = this.L;
        if (c20981216wp != null && this.E != null) {
            Intrinsics.checkNotNull(c20981216wp);
            String str = this.r;
            Intrinsics.checkNotNull(str);
            ILinkerInviteContent iLinkerInviteContent = this.E;
            Intrinsics.checkNotNull(iLinkerInviteContent);
            long fromRoomId = iLinkerInviteContent.getFromRoomId();
            ILinkerInviteContent iLinkerInviteContent2 = this.E;
            Intrinsics.checkNotNull(iLinkerInviteContent2);
            c20981216wp.LJIILJJIL(i, fromRoomId, iLinkerInviteContent2.getToJoinChannelId(), this.y, this.x, str);
        }
    }

    public final void SV(final AnchorLinkInfoInviteView anchorLinkInfoInviteView) {
        Intrinsics.checkNotNull(anchorLinkInfoInviteView);
        anchorLinkInfoInviteView.getIvAvatar().startAnimation(this.l);
        anchorLinkInfoInviteView.getViewWave().setVisibility(0);
        anchorLinkInfoInviteView.getAnimWave().setVisibility(0);
        anchorLinkInfoInviteView.getAnimWave().startAnimation(this.n);
        Animation animation = this.l;
        Intrinsics.checkNotNull(animation);
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.174k
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation2) {
                Intrinsics.checkNotNullParameter(animation2, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation2) {
                Intrinsics.checkNotNullParameter(animation2, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation2) {
                Intrinsics.checkNotNullParameter(animation2, "animation");
                if (anchorLinkInfoInviteView.getIvAvatar() != null && this.f4357m != null) {
                    anchorLinkInfoInviteView.getIvAvatar().startAnimation(this.f4357m);
                }
            }
        });
        Animation animation2 = this.f4357m;
        Intrinsics.checkNotNull(animation2);
        animation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.174l
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation3) {
                Intrinsics.checkNotNullParameter(animation3, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation3) {
                Intrinsics.checkNotNullParameter(animation3, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation3) {
                Intrinsics.checkNotNullParameter(animation3, "animation");
                if (anchorLinkInfoInviteView.getIvAvatar() != null && this.l != null) {
                    anchorLinkInfoInviteView.getIvAvatar().startAnimation(this.l);
                }
            }
        });
    }

    public final String IV(IAnchorLinkUser iAnchorLinkUser) {
        IBaseUser user;
        String strRelease;
        String idString = null;
        if (iAnchorLinkUser != null && iAnchorLinkUser.getUser() != null && (user = iAnchorLinkUser.getUser()) != null && user.getNickName() != null) {
            IBaseUser user2 = iAnchorLinkUser.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            }
            if (!Intrinsics.areEqual(idString, C20986716xi.LIZJ())) {
                IBaseUser user3 = iAnchorLinkUser.getUser();
                if (user3 == null || (strRelease = user3.getNickName()) == null) {
                    strRelease = "";
                }
                if (strRelease.length() > 7) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = strRelease.substring(0, 6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                }
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a701, strRelease);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                return strLJJIIJ;
            }
        }
        TextUtils.isEmpty(this.N);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118ed2);
        Intrinsics.checkNotNull(strLJJIII);
        return strLJJIII;
    }

    public final void NV(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        map.put("button_clicked", str);
        map.put("end_reason", "anchor_interact");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.GAME_PARAM_ITEM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_little_game_share_screen_switch_to_interact", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.AbstractC210127174o
    public final void EV(int i) {
        long jLIZJ;
        String interactIdStr;
        ILinkerInviteContent invite;
        ILinkMicInfo fromLinkMicInfo;
        if (!this.mStatusViewValid) {
            return;
        }
        TextView textView = this.f;
        Intrinsics.checkNotNull(textView);
        textView.setText(C1878570ysO.LIZ(getString(R.string.__res_0x7f118f01), Integer.valueOf(i)));
        if (i == 0) {
            LiveDialog liveDialog = this.A;
            if (liveDialog != null) {
                Intrinsics.checkNotNull(liveDialog);
                if (liveDialog.isShowing()) {
                    LiveDialog liveDialog2 = this.A;
                    Intrinsics.checkNotNull(liveDialog2);
                    liveDialog2.dismiss();
                }
            }
            int i2 = this.p;
            if (i2 == 1) {
                C20987116xm c20987116xm = new C20987116xm(7, BizType.AnchorLink.ordinal(), this.u, this.v, 5, this.r, this.s, Boolean.TRUE, Integer.valueOf(GV()), HV(), this.F, "", this.G, null);
                InterfaceC20961816th interfaceC20961816th = this.C;
                Intrinsics.checkNotNull(interfaceC20961816th);
                interfaceC20961816th.LIZJ(c20987116xm, null);
                PV(this, "overtime");
            } else if (i2 == 2) {
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                long j = this.v;
                String str = this.r;
                String str2 = this.s;
                ILinkerMessage iLinkerMessage = this.D;
                if (iLinkerMessage != null && (invite = iLinkerMessage.getInvite()) != null && (fromLinkMicInfo = invite.getFromLinkMicInfo()) != null) {
                    interactIdStr = fromLinkMicInfo.getInteractIdStr();
                } else {
                    interactIdStr = null;
                }
                C20987816xt c20987816xt = new C20987816xt(7, str, jLIZJ, str2, j, 5, interactIdStr);
                InterfaceC20961816th interfaceC20961816th2 = this.C;
                Intrinsics.checkNotNull(interfaceC20961816th2);
                interfaceC20961816th2.LJII(c20987816xt, null);
                PV(this, "overtime");
                OV("2");
            } else if (i2 == 3) {
                RV(5);
                PV(this, "overtime");
            }
            this.c.dismiss();
        }
    }

    public final void MV(List<? extends IAnchorLinkUser> list) {
        int i;
        if (this.q != null) {
            loadUser(this.h, this.q);
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 1 && ((i = this.p) == 1 || i == 3)) {
                if (arrayList.size() == 2) {
                    loadUser(this.j, (IAnchorLinkUser) arrayList.get(1));
                    AnchorLinkInfoInviteView anchorLinkInfoInviteView = this.h;
                    Intrinsics.checkNotNull(anchorLinkInfoInviteView);
                    ViewGroup.LayoutParams layoutParams = anchorLinkInfoInviteView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    AnchorLinkInfoInviteView anchorLinkInfoInviteView2 = this.j;
                    Intrinsics.checkNotNull(anchorLinkInfoInviteView2);
                    ViewGroup.LayoutParams layoutParams2 = anchorLinkInfoInviteView2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = C1621630sBy.LIZJ(40.0f);
                    marginLayoutParams2.rightMargin = C1621630sBy.LIZJ(40.0f);
                    AnchorLinkInfoInviteView anchorLinkInfoInviteView3 = this.h;
                    Intrinsics.checkNotNull(anchorLinkInfoInviteView3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anchorLinkInfoInviteView3, marginLayoutParams);
                    AnchorLinkInfoInviteView anchorLinkInfoInviteView4 = this.j;
                    Intrinsics.checkNotNull(anchorLinkInfoInviteView4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anchorLinkInfoInviteView4, marginLayoutParams2);
                } else if (arrayList.size() == 3) {
                    loadUser(this.j, (IAnchorLinkUser) arrayList.get(1));
                    loadUser(this.k, (IAnchorLinkUser) arrayList.get(2));
                }
            }
            if (this.p == 3) {
                if (arrayList.size() == 2) {
                    SV(this.j);
                    return;
                }
                return;
            }
            SV(this.h);
        }
    }

    public final void OV(String str) {
        Integer numValueOf;
        InterfaceC20941316qO linkUserCenter;
        HashMap map = new HashMap();
        if (C20901916k2.LJJII() != null) {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
            } else {
                numValueOf = null;
            }
            map.put("anchor_connect_status", String.valueOf(numValueOf));
        }
        map.put("connection_type", "anchor");
        map.put("applicant_id", String.valueOf(this.r));
        map.put("connectapplieddecision", str);
        int i = this.x;
        if (i == 1) {
            map.put("invitee_list", "mutual_follow");
        } else if (i == 2) {
            map.put("invitee_list", "recommend");
        } else if (i == 9) {
            map.put("invitee_list", "campaign");
        }
        map.put("channel_id", String.valueOf(this.u));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connectapplied_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC20961816th interfaceC20961816thB9;
        InterfaceC20941316qO linkUserCenter;
        super.onCreate(bundle);
        if (C20901916k2.LJIJI() != null) {
            InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
            C20981216wp c20981216wpF9 = null;
            if (interfaceC20907116ksLJIJI != null) {
                interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9();
            } else {
                interfaceC20961816thB9 = null;
            }
            this.C = interfaceC20961816thB9;
            InterfaceC20920216mz interfaceC20920216mz = this.K;
            if (interfaceC20920216mz != null) {
                interfaceC20920216mz.gx0(7, this.R);
            }
            InterfaceC20907116ks interfaceC20907116ksLJIJI2 = C20901916k2.LJIJI();
            if (interfaceC20907116ksLJIJI2 != null) {
                linkUserCenter = interfaceC20907116ksLJIJI2.getLinkUserCenter();
            } else {
                linkUserCenter = null;
            }
            this.B = linkUserCenter;
            if (linkUserCenter != null) {
                linkUserCenter.LJIJ(this.T);
            }
            InterfaceC20907116ks interfaceC20907116ksLJIJI3 = C20901916k2.LJIJI();
            if (interfaceC20907116ksLJIJI3 != null) {
                c20981216wpF9 = interfaceC20907116ksLJIJI3.F9();
            }
            this.L = c20981216wpF9;
        }
        this.l = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030a);
        this.f4357m = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030b);
        this.n = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030c);
        Animation animation = this.l;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.l;
        if (animation2 != null) {
            animation2.setInterpolator(new LinearInterpolator());
        }
        Animation animation3 = this.n;
        if (animation3 != null) {
            animation3.setInterpolator(new LinearInterpolator());
        }
        this.I.put(101, "mutual_follow");
        this.I.put(102, "recommend");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData mutableLiveDataCg;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((InterfaceC210131174s) C1486680ogJ.LIZ(InterfaceC210131174s.class)).checkDegradeForNative("anchor_invited_panel");
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) != null) {
            AbstractC20956016sl abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue();
            if ((abstractC20956016sl != null && abstractC20956016sl.LIZLLL == 2) || !KV()) {
                return;
            }
            this.c.dismiss();
        }
    }

    public final void loadUser(AnchorLinkInfoInviteView anchorLinkInfoInviteView, IAnchorLinkUser iAnchorLinkUser) {
        long followerCount;
        IListUserLinkmicContent iListUserLinkmicContentLIZ;
        IFollowInfo followInfo;
        if (anchorLinkInfoInviteView == null) {
            return;
        }
        Intrinsics.checkNotNull(iAnchorLinkUser);
        IBaseUser user = iAnchorLinkUser.getUser();
        if (user == null) {
            return;
        }
        LiveImageUtils.LJJ(anchorLinkInfoInviteView.getIvAvatar(), user.getAvatarThumb(), anchorLinkInfoInviteView.getIvAvatar().getWidth(), anchorLinkInfoInviteView.getIvAvatar().getHeight(), R.drawable.__res_0x7f086941);
        anchorLinkInfoInviteView.getTvNickname().setText(user.getNickName());
        if (user.getGender() == 1) {
            anchorLinkInfoInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086828);
            anchorLinkInfoInviteView.getIvGender().setVisibility(0);
        } else if (user.getGender() == 2) {
            anchorLinkInfoInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086827);
            anchorLinkInfoInviteView.getIvGender().setVisibility(0);
        } else {
            anchorLinkInfoInviteView.getIvGender().setVisibility(8);
        }
        if (user.getFollowInfo() != null && (followInfo = user.getFollowInfo()) != null && followInfo.getFollowStatus() == 2) {
            anchorLinkInfoInviteView.getTvLabelTop().setVisibility(0);
        }
        if (JV()) {
            anchorLinkInfoInviteView.getTvDistance().setVisibility(0);
            if (C267190ASk.LIZJ(iAnchorLinkUser) != null && C267210ASm.LIZ(C267190ASk.LIZJ(iAnchorLinkUser)) != null && (iListUserLinkmicContentLIZ = C267210ASm.LIZ(C267190ASk.LIZJ(iAnchorLinkUser))) != null) {
                anchorLinkInfoInviteView.getTvDistance().setText(iListUserLinkmicContentLIZ.getFanTicket());
            }
        } else {
            anchorLinkInfoInviteView.getTvDistance().setVisibility(0);
            if (user.getFollowInfo() != null) {
                TextView tvDistance = anchorLinkInfoInviteView.getTvDistance();
                Object[] objArr = new Object[1];
                IFollowInfo followInfo2 = user.getFollowInfo();
                if (followInfo2 != null) {
                    followerCount = followInfo2.getFollowerCount();
                } else {
                    followerCount = 0;
                }
                objArr[0] = C1478810oTc.LIZLLL(followerCount, "w");
                tvDistance.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118ee7, objArr));
            }
        }
        if (this.p == 3 && iAnchorLinkUser == this.q) {
            anchorLinkInfoInviteView.getTvLabelBottom().setVisibility(0);
            anchorLinkInfoInviteView.getTvLabelBottom().setText("发起者");
            anchorLinkInfoInviteView.getTvLabelBottom().setTextSize(1, 10.0f);
            anchorLinkInfoInviteView.getTvLabelBottom().setBackgroundResource(R.drawable.__res_0x7f086066);
            UIUtils.updateLayout(anchorLinkInfoInviteView.getTvLabelBottom(), C1621630sBy.LIZJ(36.0f), C1621630sBy.LIZJ(14.0f));
        }
        anchorLinkInfoInviteView.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void FV(X.ViewOnClickListenerC210119174g r33, android.view.View r34) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210119174g.FV(X.174g, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void PV(X.ViewOnClickListenerC210119174g r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210119174g.PV(X.174g, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04fb  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r24, android.view.ViewGroup r25, android.os.Bundle r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210119174g.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
