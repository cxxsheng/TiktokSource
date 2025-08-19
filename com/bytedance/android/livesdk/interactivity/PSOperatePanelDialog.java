package com.bytedance.android.livesdk.interactivity;

import X.C04YG;
import X.C06R7;
import X.C07YI;
import X.C0XNL;
import X.C1460470o02;
import X.C1578470r4M;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C300910Bk6;
import X.InterfaceC1162204Zt;
import X.InterfaceC1484970odY;
import X.InterfaceC1586800rHn;
import X.InterfaceC1702306eo;
import X.InterfaceC300900Bk5;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.PSOperatePanelDialog;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.utils.CommentControlSwitchHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class PSOperatePanelDialog extends DialogFragment implements View.OnClickListener, C06R7 {
    public static final C300910Bk6 Companion = new Object() { // from class: X.0Bk6
    };
    public LinearLayout bottomItemContainer;
    public C1578470r4M event;
    public LinearLayout messageContainer;
    public LinearLayout middleItemContainer;
    public LinearLayout rootView;
    public LinearLayout topItemContainer;
    public List<? extends InterfaceC300900Bk5> topItemList = new ArrayList();
    public List<? extends InterfaceC300900Bk5> midItemList = new ArrayList();
    public List<? extends InterfaceC300900Bk5> bottomItemList = new ArrayList();
    public final InterfaceC1484970odY panelInfoProvider = new InterfaceC1484970odY() { // from class: X.0Bk2
        @Override // X.InterfaceC1484970odY
        public final PanelName LIZIZ() {
            return PanelName.PublicScreenOperatePanel;
        }

        @Override // X.InterfaceC1484970odY
        public final int getUnionId() {
            return hashCode();
        }

        @Override // X.InterfaceC1484970odY
        public final void LIZ(final Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
            Intrinsics.checkNotNullParameter(continueAction, "continueAction");
            Intrinsics.checkNotNullParameter(stopAction, "stopAction");
            final PSOperatePanelDialog pSOperatePanelDialog = this.LIZ;
            LinearLayout linearLayout = pSOperatePanelDialog.rootView;
            if (linearLayout != null) {
                TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0Bk3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        Function1<Integer, Unit> function1 = continueAction;
                        LinearLayout linearLayout2 = pSOperatePanelDialog.rootView;
                        if (linearLayout2 != null) {
                            height = linearLayout2.getHeight();
                        } else {
                            height = 0;
                        }
                        function1.invoke(Integer.valueOf(height));
                    }
                });
            } else {
                stopAction.invoke("root view is null");
            }
        }
    };

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.C06R7
    public void dismissDialog() {
        dismiss();
    }

    public final List<InterfaceC300900Bk5> getBottomItemList() {
        return this.bottomItemList;
    }

    public final C1578470r4M getEvent() {
        return this.event;
    }

    public final List<InterfaceC300900Bk5> getMidItemList() {
        return this.midItemList;
    }

    public final List<InterfaceC300900Bk5> getTopItemList() {
        return this.topItemList;
    }

    private final Context getMyContext() {
        C1578470r4M c1578470r4M = this.event;
        if (c1578470r4M != null) {
            return c1578470r4M.LIZIZ;
        }
        return null;
    }

    @Override // X.C06R7
    public int getTotalHeight() {
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            return linearLayout.getHeight();
        }
        return 0;
    }

    public final void tryChangeDialogHeight() {
        WindowManager.LayoutParams attributes;
        Window window;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window3;
        Dialog dialog = getDialog();
        Integer numValueOf = null;
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            attributes = window3.getAttributes();
        } else {
            attributes = null;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
        }
        if (attributes != null) {
            int iLJIL = (int) (C1621630sBy.LJIL() * 0.6d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PSOperatePanelDialog-height is ");
            sb.append(attributes.height);
            sb.append(" maxHeight = ");
            sb.append(iLJIL);
            sb.append(" h = ");
            sb.append(numValueOf);
            ALogger.d("PSOperatePanel", StringBuilderCache.release(sb));
            if (numValueOf != null && numValueOf.intValue() > iLJIL) {
                attributes.height = iLJIL;
                Dialog dialog3 = getDialog();
                if (dialog3 != null && (window = dialog3.getWindow()) != null) {
                    window.setAttributes(attributes);
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        long id = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(null, id);
        if (c07yiLIZ != null) {
            c07yiLIZ.HO0(PanelName.PublicScreenOperatePanel, this.panelInfoProvider);
        }
        LinearLayout linearLayout = this.topItemContainer;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.middleItemContainer;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        LinearLayout linearLayout3 = this.bottomItemContainer;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
        }
        LinearLayout linearLayout4 = this.messageContainer;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout4);
        }
        Iterator<T> it = this.topItemList.iterator();
        while (it.hasNext()) {
            ((InterfaceC300900Bk5) it.next()).onDestroyView();
        }
        Iterator<T> it2 = this.midItemList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC300900Bk5) it2.next()).onDestroyView();
        }
        Iterator<T> it3 = this.bottomItemList.iterator();
        while (it3.hasNext()) {
            ((InterfaceC300900Bk5) it3.next()).onDestroyView();
        }
        super.onDestroyView();
    }

    public final void setEvent(C1578470r4M c1578470r4M) {
        this.event = c1578470r4M;
    }

    public final void setBottomItemList(List<? extends InterfaceC300900Bk5> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bottomItemList = list;
    }

    public final void setMidItemList(List<? extends InterfaceC300900Bk5> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.midItemList = list;
    }

    public final void setTopItemList(List<? extends InterfaceC300900Bk5> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.topItemList = list;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120b9e);
        super.onCreate(bundle);
    }

    public void com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog__onClick$___twin___(View view) {
        if (!dispatchClickEvent(this.topItemList, view) && !dispatchClickEvent(this.midItemList, view)) {
            dispatchClickEvent(this.bottomItemList, view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setGravity(80);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        PluginProperty<Long> pluginProperty = CommentControlSwitchHelper.LIZ;
        long id = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        }
        CommentControlSwitchHelper.LIZIZ(id);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<InterfaceC300900Bk5> preProcessItem(List<? extends InterfaceC300900Bk5> list) {
        String str;
        boolean z;
        Object obj;
        String idStr;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C1578470r4M c1578470r4M = this.event;
        if (c1578470r4M == null) {
            return list;
        }
        ALogger.e("PSOperatePanel", "PSOperatePanelDialog-preProcessItem");
        for (InterfaceC300900Bk5 interfaceC300900Bk5 : list) {
            View view = interfaceC300900Bk5.getView(c1578470r4M.LIZIZ);
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
            }
            interfaceC300900Bk5.LIZIZ(c1578470r4M, this);
            if (c1578470r4M.LIZ instanceof InterfaceC1586800rHn) {
                str = "reply";
            } else {
                str = "create";
            }
            Map extra = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_user_type", str));
            long id = interfaceC300900Bk5.LIZ().getId();
            C04YG c04yg = RoomContext.R9;
            String ownerUserIdString = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNullParameter(extra, "extra");
            HashMap map = new HashMap();
            map.put("item_id", String.valueOf(id));
            String str2 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_anchor", obj);
            map.putAll(extra);
            if (id == PanelItemSymbol.COMMENT_CONTROL_MODE.getId()) {
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value2 = room2.getValue()) != null) {
                    idStr = value2.getIdStr();
                } else {
                    idStr = null;
                }
                map.put("anchor_id", idStr);
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 != null && (room = roomContextLIZLLL3.getRoom()) != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                }
                map.put("room_id", ownerUserIdString);
                long jLIZJ = CommentControlSwitchHelper.LIZJ();
                if (jLIZJ == 0 || jLIZJ != 1) {
                    str2 = "0";
                }
                map.put("item_style", str2);
            }
            C2359291HGy.LIZLLL().sendLog("live_public_screen_action_sheet_item_show", map, Room.class);
        }
        return list;
    }

    public static void com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PSOperatePanelDialog pSOperatePanelDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pSOperatePanelDialog, view);
        } else {
            OperateMonitor.onClick(view, pSOperatePanelDialog.getClass().getName());
            com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pSOperatePanelDialog, view);
        }
    }

    private final boolean dispatchClickEvent(List<? extends InterfaceC300900Bk5> list, View view) {
        Object tag;
        for (InterfaceC300900Bk5 interfaceC300900Bk5 : list) {
            if (view != null) {
                tag = view.getTag();
            } else {
                tag = null;
            }
            if (tag == interfaceC300900Bk5.LIZ()) {
                interfaceC300900Bk5.onClick(view);
                return true;
            }
        }
        return false;
    }

    public final void show(Context context, String str) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            show(fragmentActivity.getSupportFragmentManager(), str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context is ");
        sb.append(context);
        ALogger.e("PSOperatePanel", StringBuilderCache.release(sb));
    }

    public static void com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PSOperatePanelDialog pSOperatePanelDialog, View view) {
        String simpleName;
        pSOperatePanelDialog.com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pSOperatePanelDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.PSOperatePanelDialog", "com_bytedance_android_livesdk_interactivity_PSOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        C1578470r4M c1578470r4M;
        LinearLayout linearLayout;
        Context context;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        Context context2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ALogger.e("PSOperatePanel", "PSOperatePanelDialog-onCreateView");
        Context myContext = getMyContext();
        Context context3 = null;
        if (myContext == null || (c1578470r4M = this.event) == null) {
            return null;
        }
        ALogger.e("PSOperatePanel", "PSOperatePanelDialog-context is not null");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4078, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.topItemContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0z1_res_0x7f0aaf91);
        this.middleItemContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_5_res_0x7f0a722c);
        LinearLayout linearLayout4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_g_res_0x7f0a12ae);
        this.bottomItemContainer = linearLayout4;
        if (linearLayout4 != null && (viewTreeObserver = linearLayout4.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Bk4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    LinearLayout linearLayout5 = this.a.bottomItemContainer;
                    if (linearLayout5 != null && (viewTreeObserver2 = linearLayout5.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    this.a.tryChangeDialogHeight();
                }
            });
        }
        this.messageContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qs1);
        this.rootView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_view);
        View viewCreateMessageViewInPSOperatePanel = ((IPublicScreenService) ServiceManager.LJIIJ(IPublicScreenService.class)).createMessageViewInPSOperatePanel(myContext, c1578470r4M);
        LinearLayout linearLayout5 = this.messageContainer;
        if (linearLayout5 != null) {
            linearLayout5.addView(viewCreateMessageViewInPSOperatePanel, new ViewGroup.LayoutParams(-2, -2));
        }
        int i = 1;
        if (this.topItemList.isEmpty()) {
            LinearLayout linearLayout6 = this.topItemContainer;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
        } else {
            int size = this.topItemList.size();
            int size2 = this.topItemList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070db9));
                layoutParams.weight = 1.0f;
                LinearLayout linearLayout7 = this.topItemContainer;
                if (linearLayout7 != null) {
                    linearLayout7.addView(this.topItemList.get(i2).getView(myContext), layoutParams);
                }
                if (size > 1 && i2 < size - 1 && (linearLayout = this.topItemContainer) != null) {
                    LinearLayout linearLayout8 = this.topItemContainer;
                    if (linearLayout8 != null) {
                        context = linearLayout8.getContext();
                    } else {
                        context = null;
                    }
                    TextView textView = new TextView(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dba), 1));
                    textView.setBackgroundColor(0);
                    linearLayout.addView(textView);
                }
            }
        }
        if (this.midItemList.isEmpty()) {
            LinearLayout linearLayout9 = this.middleItemContainer;
            if (linearLayout9 != null) {
                linearLayout9.setVisibility(8);
            }
        } else {
            int size3 = this.midItemList.size();
            int size4 = this.midItemList.size();
            int i3 = 0;
            while (i3 < size4) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c9e));
                LinearLayout linearLayout10 = this.middleItemContainer;
                if (linearLayout10 != null) {
                    linearLayout10.addView(this.midItemList.get(i3).getView(myContext), layoutParams2);
                }
                if (size3 > 1 && i3 < size3 - 1 && (linearLayout2 = this.middleItemContainer) != null) {
                    LinearLayout linearLayout11 = this.middleItemContainer;
                    if (linearLayout11 != null) {
                        context3 = linearLayout11.getContext();
                    }
                    TextView textView2 = new TextView(context3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new ViewGroup.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c9f)));
                    textView2.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f0620cd));
                    linearLayout2.addView(textView2);
                }
                i3++;
                context3 = null;
            }
        }
        long id = 0;
        if (this.bottomItemList.isEmpty()) {
            LinearLayout linearLayout12 = this.bottomItemContainer;
            if (linearLayout12 != null) {
                linearLayout12.setVisibility(8);
            }
        } else {
            int size5 = this.bottomItemList.size();
            int size6 = this.bottomItemList.size();
            int i4 = 0;
            while (i4 < size6) {
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c9e));
                if (this.bottomItemList.get(i4).LIZ() == PanelItemSymbol.COMMENT_CONTROL_MODE) {
                    long jLIZJ = CommentControlSwitchHelper.LIZJ();
                    if (jLIZJ == 0) {
                        layoutParams3 = new LinearLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b2d));
                    } else if (jLIZJ == 1) {
                        layoutParams3 = new LinearLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b2c));
                    }
                }
                LinearLayout linearLayout13 = this.bottomItemContainer;
                if (linearLayout13 != null) {
                    linearLayout13.addView(this.bottomItemList.get(i4).getView(myContext), layoutParams3);
                }
                if (size5 > i && i4 < size5 - 1 && (linearLayout3 = this.bottomItemContainer) != null) {
                    LinearLayout linearLayout14 = this.bottomItemContainer;
                    if (linearLayout14 != null) {
                        context2 = linearLayout14.getContext();
                    } else {
                        context2 = null;
                    }
                    TextView textView3 = new TextView(context2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new ViewGroup.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c9f)));
                    textView3.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f0620cd));
                    linearLayout3.addView(textView3);
                }
                i4++;
                i = 1;
            }
        }
        preProcessItem(this.topItemList);
        preProcessItem(this.midItemList);
        preProcessItem(this.bottomItemList);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(null, id);
        if (c07yiLIZ != null) {
            c07yiLIZ.Nl(PanelName.PublicScreenOperatePanel, this.panelInfoProvider);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
