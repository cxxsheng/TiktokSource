package X;

import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC210129174q extends AnonymousClass1754<C177Q> implements View.OnClickListener {
    public static final /* synthetic */ int n = 0;
    public IBaseUser g;
    public IRoom h;
    public ILinkerMessage k;
    public InterfaceC210132174t l;

    /* renamed from: m, reason: collision with root package name */
    public IBattleLinkerInviteMessageExtra f4360m;
    public Map<Integer, View> f = new LinkedHashMap();
    public final C20903816kL j = C20901916k2.LJIIIZ();

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/PkBanSettingFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PkBanSettingFragment";
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        return 177.0f;
    }

    public final boolean isShow() {
        return this.mStatusViewValid;
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4134, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R.string.__res_0x7f119bfc)) == null) {
            return "";
        }
        return string;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC210132174t interfaceC210132174t = this.l;
        if (interfaceC210132174t != null && interfaceC210132174t.wk()) {
            this.c.dismiss();
        }
        ((LinkedHashMap) this.f).clear();
    }

    @Override // X.AnonymousClass1754
    public final View xV() {
        View view = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(1, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS80S0100000_43(this, 45));
        return view;
    }

    public final Map<String, String> GV() {
        String activityId;
        IVoteSetting voteSetting;
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        IBattleConfigSetting battleConfigSetting;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IRoom currentRoom = this.c.getCurrentRoom();
        ILinkerMessage iLinkerMessage = this.k;
        if (iLinkerMessage != null && (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage)) != null && (battleConfigSetting = iBattleLinkerInviteMessageExtraLIZ.getBattleConfigSetting()) != null) {
            activityId = battleConfigSetting.getActivityId();
        } else {
            activityId = null;
        }
        int iLJFF = 0;
        if (activityId != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(activityId)) {
            activityId.toString();
            linkedHashMap.put("flex_activity_id", activityId);
        }
        if (currentRoom != null) {
            linkedHashMap.put("room_id", String.valueOf(currentRoom.getId()));
            linkedHashMap.put("anchor_id", String.valueOf(currentRoom.getAnchorId()));
        }
        IBaseUser iBaseUser = this.g;
        if (iBaseUser != null) {
            linkedHashMap.put("inviter_id", String.valueOf(C1639270seQ.LIZ(iBaseUser)));
        }
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = this.f4360m;
        if (iBattleLinkerInviteMessageExtra != null) {
            voteSetting = iBattleLinkerInviteMessageExtra.getVoteSetting();
        } else {
            voteSetting = null;
        }
        if (voteSetting != null) {
            linkedHashMap.put("invite_mode", "vote");
        } else {
            linkedHashMap.put("invite_mode", "routine_pk");
        }
        C20903816kL c20903816kL = this.j;
        if (c20903816kL != null) {
            iLJFF = c20903816kL.LJFF();
        }
        linkedHashMap.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        return linkedHashMap;
    }

    @Override // X.AnonymousClass1754
    public final int AV(View view) {
        return C1621630sBy.LIZJ(50.0f);
    }

    public final void EV(IBattleMatchInviteMessage iBattleMatchInviteMessage) {
        IBaseUser owner;
        IRoom inviteRoom;
        if (iBattleMatchInviteMessage != null) {
            this.f4360m = iBattleMatchInviteMessage.getBattleExtra();
            IBattleLinkerInviteMessageExtra battleExtra = iBattleMatchInviteMessage.getBattleExtra();
            if (battleExtra != null && (inviteRoom = battleExtra.getInviteRoom()) != null) {
                owner = inviteRoom.getOwner();
            } else {
                owner = null;
            }
            this.g = owner;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            FV(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC210129174q.class.getName());
            FV(this, view);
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

    public final void HV(int i) {
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        IBattleConfigSetting battleConfigSetting;
        String activityId;
        Map<String, String> mapGV = GV();
        ILinkerMessage iLinkerMessage = this.k;
        if (iLinkerMessage != null && (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage)) != null && (battleConfigSetting = iBattleLinkerInviteMessageExtraLIZ.getBattleConfigSetting()) != null && (activityId = battleConfigSetting.getActivityId()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(activityId)) {
            activityId.toString();
            mapGV.put("flex_activity_id", activityId);
        }
        mapGV.put("panel_select", String.valueOf(i));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapGV);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_disturb_settings_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ILinkerInviteContent invite;
        String inviteRejectTemporaryText;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._1rf_res_0x7f0ab480);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._1re_res_0x7f0ab47f);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        ILinkerMessage iLinkerMessage = this.k;
        if (iLinkerMessage != null && (invite = iLinkerMessage.getInvite()) != null && (inviteRejectTemporaryText = invite.getInviteRejectTemporaryText()) != null && inviteRejectTemporaryText.length() > 0) {
            ((TextView) _$_findCachedViewById(R.id._1re_res_0x7f0ab47f)).setText(inviteRejectTemporaryText);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.tv_cancel), new ACListenerS80S0100000_43(this, 36));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(GV());
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_disturb_settings_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void FV(ViewOnClickListenerC210129174q viewOnClickListenerC210129174q, View view) {
        Integer numValueOf;
        String secUid;
        InterfaceC918970Zue interfaceC918970Zue;
        String strLIZ;
        String secUid2;
        InterfaceC918970Zue interfaceC918970Zue2;
        viewOnClickListenerC210129174q.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id._1rf_res_0x7f0ab480) {
                viewOnClickListenerC210129174q.HV(1);
                IRoom iRoom = viewOnClickListenerC210129174q.h;
                if (iRoom != null) {
                    HashMap map = new HashMap();
                    map.put("auto_reject_curr_room", Boolean.TRUE);
                    InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                    long id = iRoom.getId();
                    IBaseUser owner = iRoom.getOwner();
                    if (owner != null) {
                        secUid2 = owner.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    Observable observableLJJIJLIJ = interfaceC20981816wvLIZ.LJJIJLIJ(3, secUid2, id, map);
                    if (observableLJJIJLIJ != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableLJJIJLIJ.as(viewOnClickListenerC210129174q.vV())) != null) {
                        interfaceC918970Zue2.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(viewOnClickListenerC210129174q, 138), 312), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(75), 313));
                    }
                }
            } else if (numValueOf.intValue() == R.id._1re_res_0x7f0ab47f) {
                viewOnClickListenerC210129174q.HV(2);
                IRoom iRoom2 = viewOnClickListenerC210129174q.h;
                if (iRoom2 != null) {
                    HashMap map2 = new HashMap();
                    map2.put("invite_reject_temporary", Boolean.TRUE);
                    IBaseUser iBaseUser = viewOnClickListenerC210129174q.g;
                    if (iBaseUser != null && (strLIZ = C1639270seQ.LIZ(iBaseUser)) != null) {
                        map2.put("rival_anchor_id", strLIZ);
                    }
                    InterfaceC20981816wv interfaceC20981816wvLIZ2 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                    long id2 = iRoom2.getId();
                    IBaseUser owner2 = iRoom2.getOwner();
                    if (owner2 != null) {
                        secUid = owner2.getSecUid();
                    } else {
                        secUid = null;
                    }
                    Observable observableLJJIJLIJ2 = interfaceC20981816wvLIZ2.LJJIJLIJ(11, secUid, id2, map2);
                    if (observableLJJIJLIJ2 != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJIJLIJ2.as(viewOnClickListenerC210129174q.vV())) != null) {
                        interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(viewOnClickListenerC210129174q, 139), 315), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(77), 317));
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC210129174q.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.PkBanSettingFragment", "com_bytedance_android_live_revlink_impl_pk_dialog_PkBanSettingFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a58, viewGroup, false);
    }
}
