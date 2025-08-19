package X;

import Y.ACListenerS80S0100000_43;
import Y.AConsumerS115S0100000_28;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS319S0100000_28;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.ui.AnchorLinkInfoInviteView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210120174h extends AbstractC210127174o implements InterfaceC210132174t {
    public static final /* synthetic */ int p = 0;
    public IBattleMatchInviteMessage g;
    public Animation h;
    public Animation j;
    public Animation k;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC20961816th f4359m;
    public boolean n;
    public long o;
    public Map<Integer, View> f = new LinkedHashMap();
    public final int l = 251;

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/fragment/AnchorLinkMatchInviteFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorLinkMatchInviteFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        return this.l;
    }

    @Override // X.InterfaceC210132174t
    public final boolean wk() {
        return this.n;
    }

    @Override // X.InterfaceC210132174t
    public final void Wv() {
        GV(5L);
        ((AbstractC210125174m) this.e).LJ();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    public C210120174h() {
        InterfaceC20961816th interfaceC20961816thB9;
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null) {
            interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9();
        } else {
            interfaceC20961816thB9 = null;
        }
        this.f4359m = interfaceC20961816thB9;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((AbstractC210125174m) this.e).LJ();
        Animation animation = this.h;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.j;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.k;
        if (animation3 != null) {
            animation3.cancel();
        }
    }

    @Override // X.AnonymousClass1754
    public final View zV() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d420c, (ViewGroup) getView(), false);
        if (AnonymousClass1768.LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bms).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS80S0100000_43(this, 30));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        String tips;
        IBattleLinkerInviteMessageExtra battleExtra;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f9a, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.am4).setVisibility(8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0o__res_0x7f0aadcd);
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.g;
        if (iBattleMatchInviteMessage == null || (battleExtra = iBattleMatchInviteMessage.getBattleExtra()) == null || (tips = battleExtra.getTips()) == null) {
            tips = "";
        }
        textView.setText(tips);
        return viewGroup;
    }

    @Override // X.AbstractC210127174o
    public final void EV(int i) {
        if (!this.mStatusViewValid) {
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.cc2)).setText(C1878570ysO.LIZ(getString(R.string.__res_0x7f118f01), Integer.valueOf(i)));
        if (i == 0) {
            this.n = true;
            FV("overtime");
            GV(5L);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void GV(long j) {
        String str;
        InterfaceC918970Zue interfaceC918970Zue;
        String clientInfo;
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        long jLIZIZ = C20986716xi.LIZIZ();
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.g;
        String str2 = "";
        if (iBattleMatchInviteMessage == null || (str = iBattleMatchInviteMessage.get_fromUid()) == null) {
            str = "";
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.g;
        if (iBattleMatchInviteMessage2 != null && (clientInfo = iBattleMatchInviteMessage2.getClientInfo()) != null) {
            str2 = clientInfo;
        }
        Observable<ExtraResponse<Object, Extra>> observableLJJIIJZLJL = interfaceC20981816wvLIZ.LJJIIJZLJL(j, jLIZIZ, str, str2);
        if (observableLJJIIJZLJL != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableLJJIIJZLJL.compose(new C945080aal());
            if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(uV())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43(this, 227), new AConsumerS130S0100000_43(this, 229));
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o = System.currentTimeMillis();
        this.h = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030a);
        this.j = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030b);
        this.k = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030c);
        Animation animation = this.h;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.h;
        if (animation2 != null) {
            animation2.setInterpolator(new LinearInterpolator());
        }
        Animation animation3 = this.k;
        if (animation3 != null) {
            animation3.setInterpolator(new LinearInterpolator());
        }
        this.c.setOutsideCancelable(false);
    }

    public final void FV(String str) {
        IClientAttachedInfo iClientAttachedInfo;
        IBattleAttachedInfo iBattleAttachedInfoLIZJ;
        IRoom inviteRoom;
        String strLIZ;
        int inviteType;
        String strLIZ2;
        String strLJIILL;
        String strLJIIZILJ;
        String strLJIIZILJ2;
        String strLJIIZILJ3;
        IBattleLinkerInviteMessageExtra battleExtra;
        String string;
        IBattleLinkerInviteMessageExtra battleExtra2;
        IBaseUser owner;
        IBattleLinkerInviteMessageExtra battleExtra3;
        String clientInfo;
        Object objCreateFailure;
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.g;
        if (iBattleMatchInviteMessage != null && (clientInfo = iBattleMatchInviteMessage.getClientInfo()) != null) {
            try {
                objCreateFailure = (IClientAttachedInfo) C637402Tx.LIZ(clientInfo, IClientAttachedInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.di.fra.anc19", "lcon12inv13", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            iClientAttachedInfo = (IClientAttachedInfo) objCreateFailure;
        } else {
            iClientAttachedInfo = null;
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.g;
        if (iBattleMatchInviteMessage2 != null) {
            iBattleAttachedInfoLIZJ = C20948816rb.LIZJ(iBattleMatchInviteMessage2);
        } else {
            iBattleAttachedInfoLIZJ = null;
        }
        HashMap map = new HashMap();
        IBattleMatchInviteMessage iBattleMatchInviteMessage3 = this.g;
        if (iBattleMatchInviteMessage3 != null && (battleExtra3 = iBattleMatchInviteMessage3.getBattleExtra()) != null) {
            inviteRoom = battleExtra3.getInviteRoom();
        } else {
            inviteRoom = null;
        }
        String str2 = "";
        if (inviteRoom == null || (owner = inviteRoom.getOwner()) == null || (strLIZ = C1639270seQ.LIZ(owner)) == null) {
            strLIZ = "";
        }
        map.put("inviter_id", strLIZ);
        String strLIZ3 = C1639270seQ.LIZ(((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUser());
        if (strLIZ3 == null) {
            strLIZ3 = "";
        }
        map.put("invitee_id", strLIZ3);
        map.put("selection", str);
        IBattleMatchInviteMessage iBattleMatchInviteMessage4 = this.g;
        boolean z = false;
        if (iBattleMatchInviteMessage4 != null && (battleExtra2 = iBattleMatchInviteMessage4.getBattleExtra()) != null) {
            inviteType = (int) battleExtra2.getInviteType();
        } else {
            inviteType = 0;
        }
        map.put("invitee_list", UserListInviteType.LIZ(inviteType, null));
        map.put("npk_link_type", "single");
        map.put("connection_type", "random_link");
        map.put("connection_sub_type", "random_nlink");
        map.put("audience_connect_cnt", "0");
        map.put("list_num", "0");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ2 = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ2 = "";
        }
        map.put("anchor_connect_status", strLIZ2);
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL == null) {
            strLJIILL = "";
        } else {
            strLJIILL = c20921316nALJIL.LJIILL();
        }
        map.put("invitee_connection_status", strLJIILL);
        map.put("anchor_connection_type", "invite");
        map.put("is_oncemore", "0");
        map.put("invite_mode", "connection");
        map.put("invite_type", "anchor");
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        map.put("inviter_connect_cnt", "0");
        map.put("inviter_room_status", "live");
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJIIZILJ2 = "";
        } else {
            strLJIIZILJ2 = c20900016jjLJJJJZI3.LJIIZILJ();
        }
        map.put("from_room_status", strLJIIZILJ2);
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 == null) {
            strLJIIZILJ3 = "";
        } else {
            strLJIIZILJ3 = c20900016jjLJJJJZI4.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ3);
        if (inviteRoom != null && (string = Long.valueOf(inviteRoom.getRoomId()).toString()) != null) {
            str2 = string;
        }
        map.put("inviter_room_id", str2);
        IBattleMatchInviteMessage iBattleMatchInviteMessage5 = this.g;
        if (iBattleMatchInviteMessage5 != null && (battleExtra = iBattleMatchInviteMessage5.getBattleExtra()) != null && ((int) battleExtra.getInviteType()) == 13) {
            z = true;
        }
        if (z) {
            map.put("if_strategy_invite", ProfileManager.VERSION);
        } else {
            map.put("if_strategy_invite", "0");
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(map);
        C20939816q9.LJ(c1148680ft9, iClientAttachedInfo);
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfoLIZJ);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invited", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int waitSec;
        IClientAttachedInfo iClientAttachedInfo;
        IBattleAttachedInfo iBattleAttachedInfoLIZJ;
        int inviteType;
        String string;
        IBattleLinkerInviteMessageExtra battleExtra;
        IBattleLinkerInviteMessageExtra battleExtra2;
        String clientInfo;
        Object objCreateFailure;
        IBattleLinkerInviteMessageExtra battleExtra3;
        IRoom inviteRoom;
        IBaseUser owner;
        IBattleLinkerInviteMessageExtra battleExtra4;
        List<IBattleRivalTag> matchTags;
        long followerCount;
        IFollowInfo followInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IBaseUser currentUser = ((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUser();
        int matchType = 0;
        if (currentUser != null && currentUser.getSecret() == 1) {
            _$_findCachedViewById(R.id.upc).setVisibility(0);
            String strLIZ = C20887816hl.LIZ.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                TextView textView = (TextView) _$_findCachedViewById(R.id.upc);
                String str = String.format(strLIZ, Arrays.copyOf(new Object[]{Integer.valueOf(R.string.__res_0x7f119d18)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.g;
        String str2 = null;
        if (iBattleMatchInviteMessage != null && (battleExtra3 = iBattleMatchInviteMessage.getBattleExtra()) != null && (inviteRoom = battleExtra3.getInviteRoom()) != null && (owner = inviteRoom.getOwner()) != null) {
            AnchorLinkInfoInviteView anchorLinkInfoInviteView = (AnchorLinkInfoInviteView) _$_findCachedViewById(R.id.oux);
            LiveImageUtils.LJJ(anchorLinkInfoInviteView.getIvAvatar(), owner.getAvatarThumb(), anchorLinkInfoInviteView.getIvAvatar().getWidth(), anchorLinkInfoInviteView.getIvAvatar().getHeight(), R.drawable.__res_0x7f086941);
            anchorLinkInfoInviteView.getTvNickname().setText(owner.getNickName());
            if (owner.getGender() == 1) {
                anchorLinkInfoInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086828);
                anchorLinkInfoInviteView.getIvGender().setVisibility(0);
            } else if (owner.getGender() == 2) {
                anchorLinkInfoInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086827);
                anchorLinkInfoInviteView.getIvGender().setVisibility(0);
            } else {
                anchorLinkInfoInviteView.getIvGender().setVisibility(8);
            }
            if (owner.getFollowInfo() != null && (followInfo = owner.getFollowInfo()) != null && followInfo.getFollowStatus() == 2) {
                anchorLinkInfoInviteView.getTvLabelTop().setVisibility(0);
            }
            anchorLinkInfoInviteView.getTvDistance().setVisibility(0);
            if (owner.getFollowInfo() != null) {
                TextView tvDistance = anchorLinkInfoInviteView.getTvDistance();
                Object[] objArr = new Object[1];
                IFollowInfo followInfo2 = owner.getFollowInfo();
                if (followInfo2 != null) {
                    followerCount = followInfo2.getFollowerCount();
                } else {
                    followerCount = 0;
                }
                objArr[0] = C1478810oTc.LIZLLL(followerCount, "w");
                tvDistance.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118ee7, objArr));
            }
            anchorLinkInfoInviteView.setVisibility(0);
            IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.g;
            if (iBattleMatchInviteMessage2 != null && (battleExtra4 = iBattleMatchInviteMessage2.getBattleExtra()) != null && (matchTags = battleExtra4.getMatchTags()) != null) {
                for (IBattleRivalTag iBattleRivalTag : matchTags) {
                    ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.amw);
                    if (viewGroup != null) {
                        View viewInflate = LayoutInflater.from(_$_findCachedViewById(R.id.amw).getContext()).inflate(R.layout.__res_0x7f0d3e76, (ViewGroup) null);
                        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                        TextView textView2 = (TextView) viewInflate;
                        textView2.setText(iBattleRivalTag.getContent());
                        try {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(iBattleRivalTag.getFontColor()));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.di.fra.anc19", "ctag1", "java/lang/Exception", ProfileManager.VERSION);
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff3b61"));
                        }
                        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iBattleRivalTag.getBackgroundImage());
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(uV())).LIZ(new AConsumerS115S0100000_28((Object) new AObjectS319S0100000_28(textView2, 12), 141));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C1641050shI.LIZIZ(20));
                        layoutParams.rightMargin = C1641050shI.LIZIZ(4);
                        viewGroup.addView(textView2, layoutParams);
                    }
                }
            }
        }
        final AnchorLinkInfoInviteView anchorLinkInfoInviteView2 = (AnchorLinkInfoInviteView) _$_findCachedViewById(R.id.oux);
        anchorLinkInfoInviteView2.getIvAvatar().startAnimation(this.h);
        anchorLinkInfoInviteView2.getViewWave().setVisibility(0);
        anchorLinkInfoInviteView2.getAnimWave().setVisibility(0);
        anchorLinkInfoInviteView2.getAnimWave().startAnimation(this.k);
        Animation animation = this.h;
        if (animation != null) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.174i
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
                    if (anchorLinkInfoInviteView2.getIvAvatar() != null && this.j != null) {
                        anchorLinkInfoInviteView2.getIvAvatar().startAnimation(this.j);
                    }
                }
            });
        }
        Animation animation2 = this.j;
        if (animation2 != null) {
            animation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.174j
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
                    if (anchorLinkInfoInviteView2.getIvAvatar() != null && this.h != null) {
                        anchorLinkInfoInviteView2.getIvAvatar().startAnimation(this.h);
                    }
                }
            });
        }
        AbstractC210125174m abstractC210125174m = (AbstractC210125174m) this.e;
        IBattleMatchInviteMessage iBattleMatchInviteMessage3 = this.g;
        if (iBattleMatchInviteMessage3 != null) {
            waitSec = (int) iBattleMatchInviteMessage3.getWaitSec();
        } else {
            waitSec = 10;
        }
        abstractC210125174m.LJFF(waitSec);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cc2), new ACListenerS80S0100000_43(this, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cb5), new ACListenerS80S0100000_43(this, 29));
        IBattleMatchInviteMessage iBattleMatchInviteMessage4 = this.g;
        if (iBattleMatchInviteMessage4 != null && (clientInfo = iBattleMatchInviteMessage4.getClientInfo()) != null) {
            try {
                objCreateFailure = (IClientAttachedInfo) C637402Tx.LIZ(clientInfo, IClientAttachedInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.di.fra.anc19", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            iClientAttachedInfo = (IClientAttachedInfo) objCreateFailure;
        } else {
            iClientAttachedInfo = null;
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage5 = this.g;
        if (iBattleMatchInviteMessage5 != null) {
            iBattleAttachedInfoLIZJ = C20948816rb.LIZJ(iBattleMatchInviteMessage5);
        } else {
            iBattleAttachedInfoLIZJ = null;
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            IBattleMatchInviteMessage iBattleMatchInviteMessage6 = this.g;
            if (iBattleMatchInviteMessage6 != null && (battleExtra2 = iBattleMatchInviteMessage6.getBattleExtra()) != null) {
                inviteType = (int) battleExtra2.getInviteType();
            } else {
                inviteType = 0;
            }
            IBattleMatchInviteMessage iBattleMatchInviteMessage7 = this.g;
            if (iBattleMatchInviteMessage7 != null && (battleExtra = iBattleMatchInviteMessage7.getBattleExtra()) != null) {
                matchType = (int) battleExtra.getMatchType();
            }
            IBattleMatchInviteMessage iBattleMatchInviteMessage8 = this.g;
            if (iBattleMatchInviteMessage8 != null) {
                str2 = iBattleMatchInviteMessage8.get_fromUid();
            }
            IBattleMatchInviteMessage iBattleMatchInviteMessage9 = this.g;
            if (iBattleMatchInviteMessage9 == null || (string = Long.valueOf(iBattleMatchInviteMessage9.getFromRoomId()).toString()) == null) {
                string = "";
            }
            C20921316nA.LJIILJJIL(c20921316nALJIL, inviteType, false, false, 1, false, matchType, str2, string, iClientAttachedInfo, iBattleAttachedInfoLIZJ, null, 1024);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ba9, viewGroup, false);
    }
}
