package com.bytedance.android.livesdk.ktvimpl.realtimechorus.dialog;

import X.C05F3;
import X.C270760AcZ;
import X.C274780Aj3;
import X.C291190BMs;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.RTChorusNetCellularConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class RealTimeChrousCellularDialog extends BaseKtvDialogFragment {
    public static final C291190BMs Companion = new Object() { // from class: X.0BMs
    };
    public static String TAG = "RealTimeChrousCellularDialog";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int autoDissmissTime = ((RTChorusNetCellularConfig) KtvSettingHelper.LJJIIJ.getValue()).getCellularDialogDurationTime() * 1000;

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "RealTimeChrousCellularDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a77;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @JvmStatic
    public static final RealTimeChrousCellularDialog newInstance() {
        Companion.getClass();
        return new RealTimeChrousCellularDialog();
    }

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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._094_res_0x7f0ab124), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 625)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dx7), new ACListenerS40S0100000_2(this, 803));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._094_res_0x7f0ab124);
        if (view_$_findCachedViewById != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0BMr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissAllowingStateLoss();
                }
            }, this.autoDissmissTime);
        }
        HashMap map = new HashMap();
        map.put("live_type", C270760AcZ.LIZLLL());
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_weak_network_notification_show", map, IRoom.class, C274780Aj3.class);
    }
}
