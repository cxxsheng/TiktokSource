package X;

import Y.ACListenerS80S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210117174e extends AbstractC210099173m {
    public static final /* synthetic */ int n = 0;
    public IBattleLinkerInviteMessageExtra g;
    public IBattleMatchInviteMessage h;
    public boolean k;
    public ViewOnClickListenerC210129174q l;

    /* renamed from: m, reason: collision with root package name */
    public long f4350m;
    public Map<Integer, View> f = new LinkedHashMap();
    public final IRoom j = C20986716xi.LIZ();

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPkMatchInvitedFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPkMatchInvitedFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        return 270.0f;
    }

    @Override // X.InterfaceC210132174t
    public final boolean wk() {
        return this.k;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // X.InterfaceC210132174t
    public final void Wv() {
        IRoom inviteRoom;
        AbstractC210098173l abstractC210098173l;
        String str;
        long fromRoomId;
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = this.g;
        if (iBattleLinkerInviteMessageExtra != null && (inviteRoom = iBattleLinkerInviteMessageExtra.getInviteRoom()) != null && inviteRoom.getOwner() != null && (abstractC210098173l = (AbstractC210098173l) this.e) != null) {
            long jLIZIZ = C20986716xi.LIZIZ();
            IBattleMatchInviteMessage iBattleMatchInviteMessage = this.h;
            if (iBattleMatchInviteMessage != null) {
                str = iBattleMatchInviteMessage.get_fromUid();
            } else {
                str = null;
            }
            IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.h;
            if (iBattleMatchInviteMessage2 != null) {
                fromRoomId = iBattleMatchInviteMessage2.getFromRoomId();
            } else {
                fromRoomId = 0;
            }
            abstractC210098173l.LJ(0L, jLIZIZ, fromRoomId, str, "", "");
        }
        ((AbstractC210098173l) this.e).LJFF();
    }

    @Override // X.AnonymousClass1754
    public final View zV() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d420c, (ViewGroup) getView(), false);
        if (AnonymousClass1768.LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bms).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS80S0100000_43(this, 83));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    @Override // X.AnonymousClass1754
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View xV() throws java.lang.Throwable {
        /*
            r14 = this;
            android.content.Context r0 = r14.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = r14.getView()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0 = 2131575480(0x7f0d42b8, float:1.8776757E38)
            r10 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r1, r10)
            r0 = 2131386854(0x7f0a61e6, float:1.8394178E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            java.lang.String r3 = "null cannot be cast to non-null type android.widget.TextView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0 = 2131396592(0x7f0a87f0, float:1.841393E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            r0 = 8
            r1.setVisibility(r0)
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = X.C20901916k2.LJJJI()
            if (r0 == 0) goto Lcb
            com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage r0 = r14.h
            if (r0 == 0) goto Lcb
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r0.getBattleExtra()
            if (r0 == 0) goto Lcb
            int r0 = r0.getSwitchPlayMode()
        L47:
            r1 = 1
            r13 = 0
            if (r0 != 0) goto Lbd
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r14.g
            java.lang.String r5 = "getString(...)"
            r7 = 2131857223(0x7f118f47, float:1.93482E38)
            if (r0 == 0) goto Lbd
            java.lang.String r6 = r0.getTips()
            if (r6 == 0) goto Lbd
            java.lang.String r3 = X.C1621630sBy.LJJIII(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r6, r3, r10, r0, r13)
            if (r0 != r1) goto Lbd
            android.text.SpannableString r6 = new android.text.SpannableString
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r14.g
            if (r0 == 0) goto Lbb
            java.lang.String r0 = r0.getTips()
        L72:
            r6.<init>(r0)
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r3 = r14.g
            r0 = -1
            if (r3 == 0) goto La7
            java.lang.String r8 = r3.getTips()
            if (r8 == 0) goto La7
            java.lang.String r9 = X.C1621630sBy.LJJIII(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r5)
            r12 = 6
            r11 = r10
            int r5 = kotlin.text.StringsKt.indexOf$default(r8, r9, r10, r11, r12, r13)
            if (r5 == r0) goto La7
            android.text.style.ForegroundColorSpan r3 = new android.text.style.ForegroundColorSpan
            r0 = 2131107136(0x7f061d40, float:1.7826843E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r3.<init>(r0)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r7)
            int r0 = r0.length()
            int r0 = r0 + r5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r6, r3, r5, r0, r10)
        La7:
            r4.setText(r6)
        Laa:
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r14.g
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getActivityName()
            if (r0 == 0) goto Lce
            boolean r0 = X.C1419620mw9.LIZ(r0)
            if (r0 != r1) goto Lce
            return r13
        Lbb:
            r0 = r13
            goto L72
        Lbd:
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r14.g
            if (r0 == 0) goto Lc9
            java.lang.String r0 = r0.getTips()
        Lc5:
            r4.setText(r0)
            goto Laa
        Lc9:
            r0 = r13
            goto Lc5
        Lcb:
            r0 = 0
            goto L47
        Lce:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210117174e.xV():android.view.View");
    }

    @Override // X.AbstractC210099173m
    public final void EV(int i) {
        boolean z;
        ViewOnClickListenerC210129174q viewOnClickListenerC210129174q;
        if (i == 5) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        if (z && (viewOnClickListenerC210129174q = this.l) != null && viewOnClickListenerC210129174q.isShow()) {
            C21198317qk.LIZIZ("已拒绝对方邀请", 0);
        } else {
            this.c.dismiss();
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

    @Override // X.AbstractC210099173m
    public final void FV(int i) {
        IRoom inviteRoom;
        AbstractC210098173l abstractC210098173l;
        String str;
        long fromRoomId;
        if (!this.mStatusViewValid) {
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.cc2)).setText(C952260amL.LIZIZ(getString(R.string.__res_0x7f119cad), Integer.valueOf(i)));
        if (i == 0) {
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = this.g;
            if (iBattleLinkerInviteMessageExtra != null && (inviteRoom = iBattleLinkerInviteMessageExtra.getInviteRoom()) != null && inviteRoom.getOwner() != null && (abstractC210098173l = (AbstractC210098173l) this.e) != null) {
                long jLIZIZ = C20986716xi.LIZIZ();
                IBattleMatchInviteMessage iBattleMatchInviteMessage = this.h;
                if (iBattleMatchInviteMessage != null) {
                    str = iBattleMatchInviteMessage.get_fromUid();
                } else {
                    str = null;
                }
                IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.h;
                if (iBattleMatchInviteMessage2 != null) {
                    fromRoomId = iBattleMatchInviteMessage2.getFromRoomId();
                } else {
                    fromRoomId = 0;
                }
                abstractC210098173l.LJ(0L, jLIZIZ, fromRoomId, str, "", "");
            }
            GV("overtime");
            this.c.setOutsideCancelable(false);
        }
    }

    public final void GV(String str) {
        String str2;
        int inviteType;
        List<IBattleRivalTag> tagList;
        IRoom inviteRoom;
        IBaseUser owner;
        HashMap map = new HashMap();
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = this.g;
        if (iBattleLinkerInviteMessageExtra != null && (inviteRoom = iBattleLinkerInviteMessageExtra.getInviteRoom()) != null && (owner = inviteRoom.getOwner()) != null) {
            String idString = owner.getIdString();
            idString.toString();
            map.put("inviter_id", idString);
            map.put("inviter_room_id", String.valueOf(owner.getLiveRoomId()));
            map.put("inviter_room_status", "live");
            map.put("inviter_connect_cnt", "0");
        }
        map.put("event_page", "live_detail");
        map.put("room_id", String.valueOf(this.c.getCurrentRoom().getId()));
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.h;
        if (iBattleMatchInviteMessage == null || (str2 = iBattleMatchInviteMessage.get_fromUid()) == null) {
            str2 = "";
        }
        map.put("inviter_id", str2);
        map.put("invite_type", "anchor");
        map.put("connection_type", "random_pk");
        map.put("connection_sub_type", "");
        map.put("is_oncemore", "0");
        map.put("selection", str);
        IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.h;
        if (iBattleMatchInviteMessage2 != null) {
            inviteType = iBattleMatchInviteMessage2.getInviteType();
        } else {
            inviteType = 0;
        }
        IBattleAttachedInfo iBattleAttachedInfoLIZJ = null;
        map.put("invitee_list", UserListInviteType.LIZ(inviteType, null));
        map.put("npk_link_type", "single");
        map.put("invitee_connection_status", "live");
        map.put("room_status", "live");
        map.put("anchor_connect_status", "0");
        map.put("anchor_connection_type", "invite");
        map.put("invitee_id", ((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUserId());
        map.put("invite_mode", "routine_pk");
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra2 = this.g;
        if (iBattleLinkerInviteMessageExtra2 != null && (tagList = iBattleLinkerInviteMessageExtra2.getTagList()) != null) {
            IBattleRivalTag.Companion.getClass();
            C268340AWv.LIZIZ(tagList, map);
        }
        map.put("list_num", "0");
        map.put("if_strategy_invite", ProfileManager.VERSION);
        map.put("audience_connect_cnt", String.valueOf(((InterfaceC20905216kZ) C1486680ogJ.LIZ(InterfaceC20905216kZ.class)).LLILLIZIL()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(map);
        IBattleMatchInviteMessage iBattleMatchInviteMessage3 = this.h;
        if (iBattleMatchInviteMessage3 != null) {
            iBattleAttachedInfoLIZJ = C20948816rb.LIZJ(iBattleMatchInviteMessage3);
        }
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfoLIZJ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("connection_invited", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x020e  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210117174e.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f4350m = System.currentTimeMillis();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a5a, viewGroup, false);
    }
}
