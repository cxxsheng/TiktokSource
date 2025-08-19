package X;

import Y.ACListenerS80S0100000_43;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210032170x extends FrameLayout {
    public Map<Integer, View> a;
    public final IRoom b;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.GuestPkReMatchView", "com_bytedance_android_live_revlink_impl_pk_ui_GuestPkReMatchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210032170x(Context context, IRoom iRoom, DataCenter dataCenter) {
        String idString;
        String theme;
        String inviteMode;
        C20982116wy c20982116wyLIZIZ;
        C20982116wy c20982116wyLIZIZ2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = new LinkedHashMap();
        this.b = iRoom;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d42bd, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.iqx), new ACListenerS80S0100000_43(this, 140));
        if (AnonymousClass1768.LJIILJJIL() == 0) {
            LIZ(R.id.k30).setVisibility(0);
            LIZ(R.id.qk__res_0x7f0a6e1f).setVisibility(8);
        } else {
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI != null) {
                iPKLinkBizDataServiceLJJJI.sS(true);
            }
            InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
            if (interfaceC20946916rILJJIL != null && (c20982116wyLIZIZ2 = interfaceC20946916rILJJIL.LIZIZ()) != null) {
                c20982116wyLIZIZ2.LIZJ = 0L;
            }
            InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
            if (interfaceC20946916rILJJIL2 != null && (c20982116wyLIZIZ = interfaceC20946916rILJJIL2.LIZIZ()) != null) {
                c20982116wyLIZIZ.LIZIZ = System.currentTimeMillis();
            }
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI != null) {
                c20982316x0LJI.LJ(iRoom != null ? iRoom.getId() : 0L, false, false, 0, 0, "", "", null);
            }
            LIZ(R.id.k30).setVisibility(8);
            LIZ(R.id.qk__res_0x7f0a6e1f).setVisibility(0);
            C05FN.LIZ((SimpleDraweeView) LIZ(R.id.awb), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/dy_pk_rematch_loading.webp");
            C20901916k2.LJIIIZ();
            C20935716pU.LIZJ("reinvite");
            HashMap map = new HashMap();
            map.put("is_oncemore", "0");
            map.put("connection_type", "random_pk");
            map.put("pk_description", "routine");
            InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
            map.put("invite_mode", (pkService == null || (inviteMode = pkService.getInviteMode()) == null || inviteMode.length() == 0) ? "routine_pk" : inviteMode);
            InterfaceC1647280srL pkService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
            if (pkService2 != null && (theme = pkService2.getTheme()) != null && theme.length() != 0) {
                map.put("theme", theme);
            }
            map.put("pk_activity_type", "");
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            map.put("from_room_status", c20926216nxLJIIJJI != null ? c20926216nxLJIIJJI.LIZ() : "");
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI2 = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI2 != null) {
                IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
                if (currentUser != null) {
                    idString = currentUser.getIdString();
                } else {
                    idString = null;
                }
                String strA30 = iPKLinkBizDataServiceLJJJI2.A30(null, idString);
                if (strA30 != null && strA30.length() != 0) {
                    map.put("transform_reason", strA30);
                }
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
            new C20935816pV(c210257179oQR).LIZIZ(300);
            ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
            C20903916kM.LIZIZ(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.vys), new ACListenerS80S0100000_43(this, 141));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.iq0), new ACListenerS80S0100000_43(this, 143));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.vfk), new ACListenerS80S0100000_43(this, 145));
    }
}
