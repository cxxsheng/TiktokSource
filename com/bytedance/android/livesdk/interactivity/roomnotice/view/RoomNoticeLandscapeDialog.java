package com.bytedance.android.livesdk.interactivity.roomnotice.view;

import X.C06QK;
import X.C06SV;
import X.C0XNL;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1744606ld;
import X.C1744906lg;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.roomnotice.api.RoomNoticeApi;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomNoticeLandscapeDialog extends RoomNoticeBaseDialog {
    public static final C1744606ld Companion = new Object() { // from class: X.06ld
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog
    public String getSavedContent() {
        if (getRoom() == null) {
            return "";
        }
        C1744906lg c1744906lg = RoomNoticeBaseDialog.Companion;
        c1744906lg.getClass();
        long jLongValue = RoomNoticeBaseDialog.savedContent.getFirst().longValue();
        Room room = getRoom();
        Intrinsics.checkNotNull(room);
        if (jLongValue == room.getId()) {
            c1744906lg.getClass();
            return RoomNoticeBaseDialog.savedContent.getSecond();
        }
        Map<Long, String> mapLIZ = LivePluginProperties.LIVE_START_LIVE_NOTICE_CONTENT_UPLOAD.LIZ();
        Room room2 = getRoom();
        Intrinsics.checkNotNull(room2);
        String str = mapLIZ.get(Long.valueOf(room2.getId()));
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            window.getAttributes().gravity = 8388693;
            window.setLayout((int) C06SV.LIZ(window.getContext(), 410.0f), -2);
            window.getAttributes().softInputMode = 16;
        }
    }

    public void com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog__onClick$___twin___(View view) {
        InterfaceC918970Zue interfaceC918970Zue;
        if (view == null) {
            return;
        }
        if (Intrinsics.areEqual(view, _$_findCachedViewById(R.id.sbw))) {
            dismiss();
            return;
        }
        if (!Intrinsics.areEqual(view, _$_findCachedViewById(R.id.sc__res_0x7f0a7973))) {
            return;
        }
        String string = ((EditText) _$_findCachedViewById(R.id.sb7)).getText().toString();
        if (getRoom() != null) {
            Room room = getRoom();
            Intrinsics.checkNotNull(room);
            if (room.getId() != 0 && string.length() > 0) {
                Room room2 = getRoom();
                Intrinsics.checkNotNull(room2);
                C06QK.LIZIZ(room2.getOwnerUserIdString(), "live_more");
                Map<Long, String> mapLIZ = LivePluginProperties.LIVE_START_LIVE_NOTICE_CONTENT_UPLOAD.LIZ();
                Room room3 = getRoom();
                Intrinsics.checkNotNull(room3);
                String str = mapLIZ.get(Long.valueOf(room3.getId()));
                if (str == null) {
                    str = "";
                }
                RoomNoticeApi roomNoticeApi = (RoomNoticeApi) LiveClient.get().getService(RoomNoticeApi.class);
                Room room4 = getRoom();
                Intrinsics.checkNotNull(room4);
                Observable<C941030aUE<Object>> observableNotice = roomNoticeApi.notice(room4.getId(), string, str);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableNotice.compose(new C945080aal());
                if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(getActivity()))) != null) {
                    interfaceC918970Zue.LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(this, string, 17), 523), new AConsumerS91S0100000_3((Function1) AFLambdaS354S0000000_2.get$arr$(71), 523));
                }
            }
        }
        dismiss();
    }

    public static void com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RoomNoticeLandscapeDialog roomNoticeLandscapeDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(roomNoticeLandscapeDialog, view);
        } else {
            OperateMonitor.onClick(view, roomNoticeLandscapeDialog.getClass().getName());
            com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(roomNoticeLandscapeDialog, view);
        }
    }

    @JvmStatic
    public static final RoomNoticeLandscapeDialog requestOpen(FragmentActivity activity, Room room) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(room, "room");
        RoomNoticeLandscapeDialog roomNoticeLandscapeDialog = new RoomNoticeLandscapeDialog();
        roomNoticeLandscapeDialog.setRoom(room);
        roomNoticeLandscapeDialog.show(activity.getSupportFragmentManager(), "RoomNoticeLandscapeDialog");
        return roomNoticeLandscapeDialog;
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) _$_findCachedViewById(R.id.sc__res_0x7f0a7973)).setText("提交");
        _$_findCachedViewById(R.id.sb0).setBackgroundResource(R.drawable.__res_0x7f086110);
    }

    public static void com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RoomNoticeLandscapeDialog roomNoticeLandscapeDialog, View view) {
        String simpleName;
        roomNoticeLandscapeDialog.com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(roomNoticeLandscapeDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo41.v.RoomNoticeLandscapeDialog", "com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeLandscapeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            viewOnCreateView.setPadding(viewOnCreateView.getPaddingLeft(), viewOnCreateView.getPaddingTop(), (int) C06SV.LIZ(C1621630sBy.LJI(), 34.0f), (int) C06SV.LIZ(C1621630sBy.LJI(), 20.0f));
        }
        return viewOnCreateView;
    }
}
