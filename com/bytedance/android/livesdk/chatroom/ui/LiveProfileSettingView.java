package com.bytedance.android.livesdk.chatroom.ui;

import X.C04YG;
import X.C05BZ;
import X.C07IR;
import X.C07IS;
import X.C07OU;
import X.C07RC;
import X.C07RD;
import X.C07RJ;
import X.C07RQ;
import X.C07Y0;
import X.C0XNL;
import X.C1295704vQ;
import X.C1418705aA;
import X.C1420410mxQ;
import X.C1483580obJ;
import X.C1484260ocP;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1774206qP;
import X.C1774306qQ;
import X.C1878407Hf;
import X.C1904207Rd;
import X.C1945407cv;
import X.C1950407dj;
import X.C1954407eN;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C647340PKn;
import X.C849740XEz;
import X.InterfaceC1162704Zy;
import X.InterfaceC1420420mxR;
import X.InterfaceC1485280oe3;
import X.InterfaceC1804306vG;
import X.InterfaceC1950507dk;
import X.ViewOnClickListenerC1352705Ba;
import X.ViewOnClickListenerC1352805Bb;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.admin.presenter.AdminPresenter;
import com.bytedance.android.livesdk.audiencereceiver.presenter.AudiencePresenter;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.BlockWordFlowController;
import com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceRequestExplainingProducts;
import com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceShareSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.BroadcastVideoWindowSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.BroadcastWindowSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.LiveRealTimePlaybackSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.LiveRoomCommentSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.ParticipateHourRankSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.RecordReplayHighlightsSetting;
import com.bytedance.android.livesdk.chatroom.ui.setting.SyncCommerceExplainingToProductDetailPage;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveProfileSettingView extends FrameLayout implements View.OnClickListener, InterfaceC1420420mxR, C07IR, InterfaceC1950507dk, C07Y0 {
    public final boolean a;
    public final User b;
    public boolean c;
    public boolean d;
    public final UserProfileEvent e;
    public final Bundle f;
    public final C1878407Hf g;
    public boolean h;
    public final C1420410mxQ i;
    public final AdminPresenter j;
    public final Room k;
    public final AudiencePresenter l;

    /* renamed from: m, reason: collision with root package name */
    public View f6346m;
    public InterfaceC1804306vG n;
    public View o;
    public View p;
    public TextView q;
    public View r;
    public BlockWordFlowController s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f6347t;
    public C849740XEz u;
    public final C07RD v;

    private final boolean getChangeDefaultUIStyleForSaas() {
        return true;
    }

    @Override // X.C07IR
    public final void LLIIIL(C07IS userBean, Exception exception) {
        Intrinsics.checkNotNullParameter(userBean, "userBean");
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    @Override // X.C07Y0
    public final void LIZIZ() {
        refreshSettingItems();
    }

    public final InterfaceC1804306vG getClickCallback() {
        return this.n;
    }

    @Override // X.InterfaceC1950507dk
    public final void dismissDialog() {
        InterfaceC1804306vG interfaceC1804306vG = this.n;
        if (interfaceC1804306vG != null) {
            interfaceC1804306vG.dismissDialog();
        }
    }

    @Override // X.C07Y0
    public final void LIZJ() {
        ToastUtil.centerToast(R.string.__res_0x7f119ffe);
        InterfaceC1804306vG interfaceC1804306vG = this.n;
        if (interfaceC1804306vG != null) {
            interfaceC1804306vG.dismissDialog();
        }
    }

    private final boolean getChangeDefaultUIStyle() {
        if (LJ() && this.a && getChangeDefaultUIStyleForSaas()) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        String ownerUserIdString;
        Room room = this.k;
        String currentUserIdStr = null;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        if (interfaceC1485280oe3LJIIIIZZ != null) {
            currentUserIdStr = interfaceC1485280oe3LJIIIIZZ.getCurrentUserIdStr();
        }
        return Intrinsics.areEqual(ownerUserIdString, currentUserIdStr);
    }

    @Override // X.InterfaceC1950507dk
    public final C849740XEz listAdapter() {
        if (this.u == null) {
            C1484260ocP.LIZJ("live_setting_items", new IllegalStateException(), false);
        }
        return this.u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = true;
        BlockWordFlowController blockWordFlowController = this.s;
        if (blockWordFlowController != null) {
            blockWordFlowController.LJIIIZ();
        }
        this.g.LIZ(RxBus.LIZJ().LIZIZ(C1483580obJ.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 455), 242)));
    }

    @Override // X.InterfaceC1950507dk
    public final void refreshSettingItems() {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        Context context;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) == null || (value = interfaceC1162704ZyYl1.getValue()) == null || (context = getContext()) == null) {
            return;
        }
        C849740XEz c849740XEz = this.u;
        if (c849740XEz != null) {
            c849740XEz.a = LJI(context, value);
        }
        C849740XEz c849740XEz2 = this.u;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        List<?> list;
        Disposable disposable;
        if (C647340PKn.LIZLLL()) {
            LiveRoomManageAppLogger.LIZLLL(C647340PKn.LIZIZ(), true);
        }
        C849740XEz c849740XEz = this.u;
        if (c849740XEz != null && (list = c849740XEz.a) != null) {
            for (Object obj : list) {
                if ((obj instanceof C1904207Rd) && (disposable = ((C1904207Rd) obj).o) != null) {
                    disposable.dispose();
                }
            }
        }
        this.h = false;
        C1420410mxQ c1420410mxQ = this.i;
        c1420410mxQ.LIZ = null;
        c1420410mxQ.LIZIZ.clear();
        this.l.LIZIZ.clear();
        this.g.dispose();
        super.onDetachedFromWindow();
        BlockWordFlowController blockWordFlowController = this.s;
        if (blockWordFlowController != null) {
            blockWordFlowController.LJIIJ();
        }
    }

    public final void setClickCallback(InterfaceC1804306vG interfaceC1804306vG) {
        this.n = interfaceC1804306vG;
    }

    @Override // X.InterfaceC1950507dk
    public final void jumpSubpage(int i) {
        InterfaceC1804306vG interfaceC1804306vG = this.n;
        if (interfaceC1804306vG != null) {
            interfaceC1804306vG.onClick(i);
        }
    }

    @Override // X.C07Y0
    public final void LIZ(Exception exc) throws Resources.NotFoundException {
        ExceptionUtils.handleException(getContext(), exc, R.string.__res_0x7f11a3b8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, LiveProfileSettingView.class.getName());
            LIZLLL(this, view);
        }
    }

    @Override // X.InterfaceC1420420mxR
    public final void i(boolean z) {
        User user;
        int i;
        if (this.h && (user = this.b) != null) {
            if (user.getUserAttr() == null) {
                this.b.setUserAttr(new UserAttr());
            }
            UserAttr userAttr = this.b.getUserAttr();
            if (userAttr != null) {
                userAttr.setMuted(z);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rvj);
            if (textView != null) {
                if (z) {
                    i = R.string.__res_0x7f11a3db;
                } else {
                    i = R.string.__res_0x7f11a3df;
                }
                textView.setText(i);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.liv634", "com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(String str) {
        String idStr;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        User user = this.b;
        if (user != null) {
            idStr = user.getIdStr();
        } else {
            idStr = null;
        }
        map.put("to_user_id", String.valueOf(idStr));
        map.put("popup_title", "管理用户");
        map.put("button_name", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_click_feedback_popup", map, Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1420420mxR
    public final void LLLFF(boolean z, Exception e) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.h) {
            return;
        }
        ExceptionUtils.handleException(getContext(), e, R.string.__res_0x7f11a3b8);
    }

    @Override // X.C07IR
    public final void a1(boolean z, Exception exception) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (!this.h) {
            return;
        }
        ExceptionUtils.handleException(getContext(), exception, R.string.__res_0x7f11a3b8);
    }

    @Override // X.C07IR
    public final void LLFF(User user, boolean z) {
        int i;
        int i2;
        UserAttr userAttr;
        Intrinsics.checkNotNullParameter(user, "user");
        if (!this.h) {
            return;
        }
        User user2 = this.b;
        Intrinsics.checkNotNull(user2);
        if (user2.getUserAttr() == null) {
            this.b.setUserAttr(new UserAttr());
        }
        User user3 = this.b;
        if (user3 != null && (userAttr = user3.getUserAttr()) != null) {
            userAttr.setAdmin(z);
        }
        TextView textView = this.q;
        if (textView != null) {
            if (z) {
                i2 = R.string.__res_0x7f11a3d9;
            } else {
                i2 = R.string.__res_0x7f11a3e1;
            }
            textView.setText(i2);
        }
        if (!LiveFlavorUtils.isDouyin) {
            if (z) {
                i = R.string.__res_0x7f11a3e2;
            } else {
                i = R.string.__res_0x7f11a3da;
            }
            ToastUtil.centerToast(i);
        }
    }

    public final List<Object> LJI(Context context, DataCenter dataCenter) throws IllegalAccessException, InstantiationException {
        long ticketId;
        ITicketData ticketSession;
        String title;
        ITicketData ticketSession2;
        long ticketId2;
        ITicketData ticketSession3;
        String title2;
        ITicketData ticketSession4;
        boolean z = false;
        String str = "";
        Room room = null;
        if (this.f.getBoolean("new_anchor_setting_page", false)) {
            C07RD c07rd = this.v;
            c07rd.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            c07rd.LIZIZ = DataCenterExtensionsKt.room(dataCenter);
            c07rd.LJ = DataCenterExtensionsKt.getLiveMode(dataCenter);
            c07rd.LIZJ = dataCenter;
            c07rd.LIZLLL = context;
            ArrayList arrayList = new ArrayList();
            int size = arrayList.size();
            c07rd.LIZ(C1774306qQ.class, arrayList);
            c07rd.LIZ(C1945407cv.class, arrayList);
            c07rd.LIZ(ECReplaySettingItem.class, arrayList);
            c07rd.LIZ(RecordReplayHighlightsSetting.class, arrayList);
            c07rd.LIZ(C1418705aA.class, arrayList);
            c07rd.LIZ(LiveRealTimePlaybackSettingItem.class, arrayList);
            c07rd.LIZ(C1954407eN.class, arrayList);
            c07rd.LIZ(C07RJ.class, arrayList);
            c07rd.LIZ(C1774206qP.class, arrayList);
            c07rd.LIZ(BroadcastVideoWindowSettingItem.class, arrayList);
            c07rd.LIZ(ViewOnClickListenerC1352705Ba.class, arrayList);
            c07rd.LIZ(C07RC.class, arrayList);
            c07rd.LIZ(BroadcastWindowSettingItem.class, arrayList);
            c07rd.LIZ(ParticipateHourRankSettingItem.class, arrayList);
            if (arrayList.size() > size) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b10d);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                arrayList.add(size, C07RD.LIZLLL(strLJJIII));
            }
            int size2 = arrayList.size();
            c07rd.LIZ(C07RQ.class, arrayList);
            c07rd.LIZ(C05BZ.class, arrayList);
            c07rd.LIZ(LiveRoomCommentSettingItem.class, arrayList);
            c07rd.LIZ(AllowAudienceShareSettingItem.class, arrayList);
            if (c07rd.LIZJ(C07OU.class)) {
                if (DataCenterExtensionsKt.getLiveMode(dataCenter) == LiveMode.MEDIA) {
                    z = true;
                }
                InterfaceC1950507dk interfaceC1950507dk = c07rd.LIZ;
                Room room2 = c07rd.LIZIZ;
                if (room2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room2 = null;
                }
                boolean zIsPaidRoom = room2.isPaidRoom();
                Room room3 = c07rd.LIZIZ;
                if (room3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room3 = null;
                }
                PaidLiveData paidLiveData = room3.paidLiveData;
                if (paidLiveData != null && (ticketSession4 = paidLiveData.getTicketSession()) != null) {
                    ticketId2 = ticketSession4.getTicketId();
                } else {
                    ticketId2 = 0;
                }
                Room room4 = c07rd.LIZIZ;
                if (room4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                } else {
                    room = room4;
                }
                PaidLiveData paidLiveData2 = room.paidLiveData;
                if (paidLiveData2 != null && (ticketSession3 = paidLiveData2.getTicketSession()) != null && (title2 = ticketSession3.getTitle()) != null) {
                    str = title2;
                }
                arrayList.add(new C07OU(false, z, dataCenter, interfaceC1950507dk, zIsPaidRoom, ticketId2, str));
            }
            c07rd.LIZ(C1950407dj.class, arrayList);
            c07rd.LIZ(ViewOnClickListenerC1352805Bb.class, arrayList);
            if (arrayList.size() > size2) {
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b10e);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                arrayList.add(size2, C07RD.LIZLLL(strLJJIII2));
            }
            int size3 = arrayList.size();
            if (C1295704vQ.LIZIZ(context) != null) {
                c07rd.LIZ(SyncCommerceExplainingToProductDetailPage.class, arrayList);
                c07rd.LIZ(AllowAudienceRequestExplainingProducts.class, arrayList);
                if (arrayList.size() > size3) {
                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b112);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                    arrayList.add(size3, C07RD.LIZLLL(strLJJIII3));
                }
            }
            return arrayList;
        }
        if (this.f.getBoolean("new_anchor_admin_page", false)) {
            return this.v.LIZIZ();
        }
        C07RD c07rd2 = this.v;
        c07rd2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        c07rd2.LIZIZ = DataCenterExtensionsKt.room(dataCenter);
        c07rd2.LJ = DataCenterExtensionsKt.getLiveMode(dataCenter);
        c07rd2.LIZJ = dataCenter;
        c07rd2.LIZLLL = context;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(c07rd2.LIZIZ());
        c07rd2.LIZ(C05BZ.class, arrayList2);
        c07rd2.LIZ(C07RQ.class, arrayList2);
        c07rd2.LIZ(BroadcastWindowSettingItem.class, arrayList2);
        c07rd2.LIZ(C1945407cv.class, arrayList2);
        c07rd2.LIZ(ParticipateHourRankSettingItem.class, arrayList2);
        c07rd2.LIZ(ECReplaySettingItem.class, arrayList2);
        c07rd2.LIZ(RecordReplayHighlightsSetting.class, arrayList2);
        c07rd2.LIZ(C1418705aA.class, arrayList2);
        c07rd2.LIZ(C1954407eN.class, arrayList2);
        c07rd2.LIZ(C07RJ.class, arrayList2);
        arrayList2.add(new C1774206qP());
        c07rd2.LIZ(LiveRoomCommentSettingItem.class, arrayList2);
        c07rd2.LIZ(AllowAudienceShareSettingItem.class, arrayList2);
        c07rd2.LIZ(SyncCommerceExplainingToProductDetailPage.class, arrayList2);
        c07rd2.LIZ(AllowAudienceRequestExplainingProducts.class, arrayList2);
        c07rd2.LIZ(C1950407dj.class, arrayList2);
        c07rd2.LIZ(ViewOnClickListenerC1352805Bb.class, arrayList2);
        if (c07rd2.LIZJ(C07OU.class)) {
            if (DataCenterExtensionsKt.getLiveMode(dataCenter) == LiveMode.MEDIA) {
                z = true;
            }
            InterfaceC1950507dk interfaceC1950507dk2 = c07rd2.LIZ;
            Room room5 = c07rd2.LIZIZ;
            if (room5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room5 = null;
            }
            boolean zIsPaidRoom2 = room5.isPaidRoom();
            Room room6 = c07rd2.LIZIZ;
            if (room6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room6 = null;
            }
            PaidLiveData paidLiveData3 = room6.paidLiveData;
            if (paidLiveData3 != null && (ticketSession2 = paidLiveData3.getTicketSession()) != null) {
                ticketId = ticketSession2.getTicketId();
            } else {
                ticketId = 0;
            }
            Room room7 = c07rd2.LIZIZ;
            if (room7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
            } else {
                room = room7;
            }
            PaidLiveData paidLiveData4 = room.paidLiveData;
            if (paidLiveData4 != null && (ticketSession = paidLiveData4.getTicketSession()) != null && (title = ticketSession.getTitle()) != null) {
                str = title;
            }
            arrayList2.add(new C07OU(false, z, dataCenter, interfaceC1950507dk2, zIsPaidRoom2, ticketId, str));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView r21, android.view.View r22) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView.LIZLLL(com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0333  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveProfileSettingView(boolean r17, android.content.Context r18, com.bytedance.android.live.base.model.user.User r19, boolean r20, boolean r21, com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r22, android.os.Bundle r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView.<init>(boolean, android.content.Context, com.bytedance.android.live.base.model.user.User, boolean, boolean, com.bytedance.android.livesdk.chatroom.event.UserProfileEvent, android.os.Bundle):void");
    }
}
