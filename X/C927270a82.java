package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.distribution.ORIENTATION;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.DetailRenderType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a82, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927270a82 implements InterfaceC282570Avc {
    public final /* synthetic */ AbsInnerRoomWidget LIZ;

    @Override // X.InterfaceC282590Ave
    public final void LIZIZ(int i, String str) {
    }

    @Override // X.InterfaceC282590Ave
    public final void LIZJ(int i, String str) {
    }

    @Override // X.InterfaceC282570Avc
    public final void LIZLLL(ExternalRoomExitReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.InterfaceC282590Ave
    public final void LJ(int i, String str) {
    }

    @Override // X.InterfaceC282570Avc
    public final void LJII(String str) {
    }

    @Override // X.InterfaceC282590Ave
    public final void LJIIJJI() {
        this.LIZ.yi();
    }

    @Override // X.InterfaceC282590Ave
    public final void LJI() {
        this.LIZ.wi(8, "onEndPageShow");
    }

    @Override // X.InterfaceC282570Avc
    public final void onFirstFrame() {
        String aid;
        String aid2;
        Aweme aweme;
        String aid3;
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        if (AppContextManager.INSTANCE.isDouyinLite() && (aweme = this.LIZ.p) != null && (aid3 = aweme.getAid()) != null && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.onStartPlayLive(aid3);
        }
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        Aweme aweme2 = this.LIZ.p;
        String str = "";
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        c2401111IsM.LJJJJ(aid);
        C20123413hl.LJIIIIZZ(this.LIZ.B, DetailRenderType.LIVE_RESUME);
        C928050a9I c928050a9I = new C928050a9I();
        Aweme aweme3 = this.LIZ.p;
        if (aweme3 != null && (aid2 = aweme3.getAid()) != null) {
            str = aid2;
        }
        c928050a9I.LIZJ = str;
        EventBusWrapper.post(c928050a9I);
        this.LIZ.wi(8, "inner onFirstFrame");
    }

    public C927270a82(AbsInnerRoomWidget absInnerRoomWidget) {
        this.LIZ = absInnerRoomWidget;
    }

    @Override // X.InterfaceC282590Ave
    public final void LJIILIIL(ORIENTATION orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    @Override // X.InterfaceC282590Ave
    public final void LIZ(long j) {
        AbsInnerRoomWidget absInnerRoomWidget = this.LIZ;
        Room room = absInnerRoomWidget.q;
        if (room != null && room.getId() == j) {
            EventBusWrapper.post(new DeleteAwemeEvent(absInnerRoomWidget.p, absInnerRoomWidget.B, "AbsInnerRoomWidget"));
        }
    }

    @Override // X.InterfaceC282570Avc
    public final void LJIIIIZZ(Room room) throws JSONException {
        String ownerUserIdString;
        AwemeRawAd awemeRawAdLIZIZ;
        this.LIZ.wi(8, "onEnterRoomSuccess");
        this.LIZ.f10183t = System.currentTimeMillis();
        AbsInnerRoomWidget absInnerRoomWidget = this.LIZ;
        absInnerRoomWidget.u = true;
        if (absInnerRoomWidget.Li()) {
            if (!Intrinsics.areEqual(this.LIZ.B, "search_order_center_tab_shop") || !Intrinsics.areEqual(this.LIZ.B, "ecom_search_except_search_order_center_shop") || !this.LIZ.x) {
                AbsInnerRoomWidget absInnerRoomWidget2 = this.LIZ;
                JSONObject jSONObject = absInnerRoomWidget2.s;
                Room room2 = absInnerRoomWidget2.q;
                String string = null;
                if (room2 != null) {
                    ownerUserIdString = room2.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                jSONObject.put("anchor_id", ownerUserIdString);
                AbsInnerRoomWidget absInnerRoomWidget3 = this.LIZ;
                JSONObject jSONObject2 = absInnerRoomWidget3.s;
                Room room3 = absInnerRoomWidget3.q;
                if (room3 != null) {
                    string = Long.valueOf(room3.getId()).toString();
                }
                jSONObject2.put("room_id", string);
                AbsInnerRoomWidget absInnerRoomWidget4 = this.LIZ;
                absInnerRoomWidget4.s.put("action_type", absInnerRoomWidget4.zi());
                AbsInnerRoomWidget absInnerRoomWidget5 = this.LIZ;
                AbsInnerRoomWidget.vi(absInnerRoomWidget5, "play", null, 0L, absInnerRoomWidget5.s, 6);
                Aweme aweme = this.LIZ.p;
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    C1570310qrC.LIZIZ.LIZ("play", awemeRawAdLIZIZ.getPlayTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                }
            }
            AbsInnerRoomWidget absInnerRoomWidget6 = this.LIZ;
            if (absInnerRoomWidget6.x) {
                absInnerRoomWidget6.x = false;
            }
        }
        EventBusWrapper.post(new C779000UaN(room));
    }

    @Override // X.InterfaceC282570Avc
    public final void LJFF(String str, ExternalRoomExitReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventBusWrapper.post(new C986703mg(this.LIZ.q));
        AbsInnerRoomWidget absInnerRoomWidget = this.LIZ;
        absInnerRoomWidget.getClass();
        if (reason == ExternalRoomExitReason.NORMAL || reason == ExternalRoomExitReason.USER_PASSIVE_KICTOUT || reason == ExternalRoomExitReason.REPEAT_ENTER || reason == ExternalRoomExitReason.ROOM_ERROR) {
            absInnerRoomWidget.yi();
        }
    }

    @Override // X.InterfaceC282590Ave
    public final void LJIILJJIL(String layerType, boolean z) {
        C920120ZwV c920120ZwV;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        VHPreviewContext vHPreviewContextEh = this.LIZ.Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC2238708j8 = c920120ZwV.L1) != null) {
            C21629419e5 c21629419e5 = new C21629419e5(59);
            c21629419e5.LJIJ = z;
            interfaceC2238708j8.onInternalEvent(c21629419e5);
        }
    }

    @Override // X.InterfaceC282590Ave
    public final void LJIIL(boolean z, View view, View view2) {
        Activity activity;
        Window window;
        C920120ZwV c920120ZwV;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this.LIZ, 2173));
        }
        if (ABManager.getInstance().getBooleanValue(true, "nearby_live_optimize_enable", 31744, false)) {
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else if (view2 != null) {
            view2.setVisibility(8);
        }
        VHPreviewContext vHPreviewContextEh = this.LIZ.Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC2238708j8 = c920120ZwV.L1) != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(50, Boolean.valueOf(!z)));
        }
        Context context = this.LIZ.context;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
            return;
        }
        if (z) {
            C928110a9O c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII();
            if (c928110a9OLLLLII != null && c928110a9OLLLLII.LIZ(activity)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
    }
}
