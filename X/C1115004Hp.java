package X;

import Y.AConsumerS90S0100000_2;
import Y.AObjectS64S0200000_2;
import Y.AObserverS236S0100000_2;
import Y.AObserverS383S0200000_2;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_FIX_PREVIEW_MIX_LANDSCAPE;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog;
import com.bytedance.android.livesdk.dislike.preload.datamanager.LLPanelPreprocessor;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.bytedance.android.livesdk.utils.LivePanelsOptUtil;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewLandScapeUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04Hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115004Hp extends AbstractC1132304Og<C04KB> {
    public boolean b;
    public C1116504Ie c;
    public C04IW d;
    public C1121804Kf e;
    public C1116204Ib f;
    public C04L0 g;
    public EndReason.LIVE_END h;
    public AObjectS64S0200000_2 i;
    public HSImageView j;
    public C1117804Ir k;
    public LLPanelPreprocessor l;

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomDataConst_live_end_room_page_context";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(com.bytedance.android.livesdk.chatroom.event.LiveEvent r49) {
        /*
            Method dump skipped, instructions count: 2802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1115004Hp.onEvent(com.bytedance.android.livesdk.chatroom.event.LiveEvent):void");
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C04KB();
    }

    public final InterfaceC282640Avj LJIJ() {
        return C04IU.LJII(this.f);
    }

    public final void LJIILL() {
        boolean zIsHideInteractLayout;
        String strLJII;
        String strLJIIZILJ;
        if (this.l == null && LivePanelsOptUtil.LIZ(this.f.LJIIZILJ)) {
            C04QX c04qx = this.e.LIZJ;
            if (c04qx != null) {
                zIsHideInteractLayout = c04qx.isHideInteractLayout();
            } else {
                zIsHideInteractLayout = false;
            }
            C04MP c04mp = this.d.LJI;
            if (c04mp != null) {
                strLJII = c04mp.LJII();
                strLJIIZILJ = this.d.LJI.LJIIZILJ();
            } else {
                strLJII = "";
                strLJIIZILJ = "";
            }
            C1116204Ib c1116204Ib = this.f;
            Context context = c1116204Ib.LJIIJ;
            DataCenter dataCenter = c1116204Ib.LJIIZILJ;
            Room room = (Room) ((C04MS) c1116204Ib.LJII).U3().getCurRoom();
            C1116204Ib c1116204Ib2 = this.f;
            this.l = new LLPanelPreprocessor(context, dataCenter, room, strLJII, strLJIIZILJ, zIsHideInteractLayout, c1116204Ib2.LIZLLL, c1116204Ib2.LJII);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib context) {
        this.c.LIZLLL.getEventHub().getLiveEnd().setValue(this.d.LIZLLL.LJ.LJ.getValue());
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib context) {
        ILiveAudienceEndFragment iLiveAudienceEndFragment;
        if (!this.d.LJIIIZ) {
            ((InterfaceC1116404Id) context.LIZ(InterfaceC1116404Id.class)).registerRxBus(LiveEvent.class, new AConsumerS90S0100000_2(this, NitaOptAB.OPEN_ALL));
        }
        if (this.b && (iLiveAudienceEndFragment = ((C04KB) this.a).LIZJ) != null) {
            iLiveAudienceEndFragment.setUserVisibleHint(true);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        C04L0 c04l0;
        this.f = context;
        this.c = C04IU.LJFF(context);
        this.d = C04IU.LIZJ(context);
        this.e = C04IU.LJ(context);
        if (context == null) {
            c04l0 = null;
        } else {
            c04l0 = (C04L0) context.LIZIZ("RoomDataConst_live_room_link_context");
        }
        this.g = c04l0;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIL(C1116204Ib context) {
        if (((C04KB) this.a).LIZJ != null && context.LJII.getUserVisibleHint()) {
            this.b = true;
            ((C04KB) this.a).LIZJ.setUserVisibleHint(false);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean LJIILLIIL(LiveEvent liveEvent) {
        if (this.f.LJIL && LIVE_FIX_PREVIEW_MIX_LANDSCAPE.INSTANCE.getValue().booleanValue() && OrientationUtils.LJ(this.d.LIZLLL.LJII()) && PreviewLandScapeUtils.INSTANCE.getEnterRoomId() > 0 && liveEvent.getAction() == 6) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.04Ir] */
    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        if (C1131104Nu.LIZ.getValue().LIZLLL()) {
            AObjectS64S0200000_2 aObjectS64S0200000_2 = new AObjectS64S0200000_2(this, c1116204Ib, 14);
            this.i = aObjectS64S0200000_2;
            c1116204Ib.LJ("cmd_live_end_countdown_to_next_room", aObjectS64S0200000_2);
        }
        LiveZygoteEventHub liveZygoteEventHub = this.d.LIZLLL.LJ;
        liveZygoteEventHub.LJ.observe(c1116204Ib.LJII, new AObserverS383S0200000_2(this, c1116204Ib, 9));
        liveZygoteEventHub.LIZLLL.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(c1116204Ib, 52));
        if (C04L4.LIZ.getValue().LIZIZ()) {
            this.k = new Application.ActivityLifecycleCallbacks() { // from class: X.04Ir
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    C1115004Hp c1115004Hp = this.a;
                    Runnable runnable = ((C04KB) c1115004Hp.a).LIZLLL;
                    if (runnable != null) {
                        TimonTransmit.android_view_View_postDelayed(c1115004Hp.j, runnable, C04L4.LIZ.getValue().LIZJ());
                    }
                }
            };
            if (C442650HHg.LIZ() != null) {
                C442650HHg.LIZ().registerActivityLifecycleCallbacks(this.k);
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        ILiveAudienceEndFragment iLiveAudienceEndFragment;
        ILiveAudienceEndFragment iLiveAudienceEndFragment2;
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE && (iLiveAudienceEndFragment2 = ((C04KB) this.a).LIZJ) != null) {
            iLiveAudienceEndFragment2.onShowFragment();
        }
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE && (iLiveAudienceEndFragment = ((C04KB) this.a).LIZJ) != null) {
            iLiveAudienceEndFragment.onHideFragment();
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIILJJIL(C1116204Ib c1116204Ib, WidgetLevel widgetLevel, C1119604Jj c1119604Jj) {
        if (widgetLevel == WidgetLevel.ALL && !C04IB.LJII(c1119604Jj)) {
            LJIILL();
            LLPanelPreprocessor lLPanelPreprocessor = this.l;
            if (lLPanelPreprocessor != null) {
                Iterator it = ((List) lLPanelPreprocessor.LJIILL.getValue()).iterator();
                while (it.hasNext()) {
                    ((AbstractC1891307Me) it.next()).LIZIZ();
                }
                this.l.LIZ();
            }
        }
        super.LJIILJJIL(c1116204Ib, widgetLevel, c1119604Jj);
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        ILiveAudienceEndFragment iLiveAudienceEndFragment;
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
            this.j = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.o1y);
        }
        if (containerLifecycle == ContainerLifecycle.ON_SET_USER_VISIBLE_HINT && (iLiveAudienceEndFragment = ((C04KB) this.a).LIZJ) != null && (c1128804Mx instanceof C04JU)) {
            iLiveAudienceEndFragment.setUserVisibleHint(((C04JU) c1128804Mx).LIZ.booleanValue());
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            DataCenter dataCenter = context.LJIIZILJ;
            if (dataCenter != null) {
                dataCenter.removeObserver(this.i);
            }
            if (this.k != null && C442650HHg.LIZ() != null) {
                C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.k);
            }
            LLPanelPreprocessor lLPanelPreprocessor = this.l;
            if (lLPanelPreprocessor != null) {
                lLPanelPreprocessor.LIZLLL();
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIIZILJ(Room room, int i, int i2) {
        if (!C04PS.LIZ.getValue().LIZ() || LJIJ().f7().LIZIZ(room.getRoomId())) {
            if (((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isEnablePersonalRecommend()) {
                ToastUtil.centerToast(R.string.__res_0x7f119556);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f119557);
            }
        }
        InterfaceC1117404In interfaceC1117404In = this.d.LJII;
        if (interfaceC1117404In != null) {
            C1116204Ib c1116204Ib = this.f;
            interfaceC1117404In.gK(room, c1116204Ib.LJIILJJIL, Long.valueOf(c1116204Ib.LIZLLL.getLong("enter_preview_time", 0L)));
        }
    }

    public final void LJIJI(Room room, boolean z, String str, String str2) {
        LivePanelsOptUtil.LJ();
        if (LivePanelsOptUtil.LIZ(this.f.LJIIZILJ)) {
            LJIILL();
            LLPanelPreprocessor lLPanelPreprocessor = this.l;
            if (lLPanelPreprocessor != null) {
                lLPanelPreprocessor.LJFF = z;
                lLPanelPreprocessor.LIZJ();
                return;
            }
            return;
        }
        DislikeOptionsBottomDialog dislikeOptionsBottomDialog = new DislikeOptionsBottomDialog(room, str, str2, Boolean.valueOf(z), this.f.LIZLLL);
        dislikeOptionsBottomDialog.setDataCenter(this.f.LJIIZILJ);
        LiveDialogFragment.show(C1295704vQ.LIZIZ(this.f.LJIIJ), dislikeOptionsBottomDialog);
    }
}
