package com.bytedance.android.livesdk.chatroom.ui;

import O.O;
import X.InterfaceC212557180a;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class SSGridLayoutManager extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final boolean isLayoutRTL() {
        InterfaceC212557180a ohrService;
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null && (ohrService = iAiService.getOhrService()) != null && ohrService.isEnable() && ohrService.Hb()) {
            if (ohrService.ca() == 2) {
                return true;
            }
            return false;
        }
        return super.isLayoutRTL();
    }

    public static void LJIJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("status_code", 1);
            jSONObject3.put("error_log", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssg", "opanlaycra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LiveTracingMonitor.LJ("ttlive_gift_panel_layout_crash_error", LiveTracingMonitor.EventModule.LIVE_GIFT, jSONObject, jSONObject2, jSONObject3);
    }

    public SSGridLayoutManager(Context context, int i) {
        super(context, i);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) throws JSONException {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssg", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "SSGridLayoutManager onLayoutChildren error");
            if (e.getCause() != null && e.getCause().getStackTrace() != null) {
                StackTraceElement[] stackTrace = e.getCause().getStackTrace();
                new StringBuilder();
                LJIJ(O.C(e.getCause().getMessage(), "  layout error! ", Arrays.toString(stackTrace)));
                new StringBuilder();
                ALogger.e("SSGridLayoutManager", O.C(e.getCause().getMessage(), "  layout error! ", Arrays.toString(stackTrace)));
                return;
            }
            ALogger.e("SSGridLayoutManager", e);
        }
    }

    public SSGridLayoutManager(Context context, int i, int i2) {
        super(context, i, i2, false);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssg", "com_bytedance_android_livesdk_chatroom_ui_SSGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIIZILJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssg", "com_bytedance_android_livesdk_chatroom_ui_SSGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) throws JSONException {
        try {
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssg", "com_bytedance_android_livesdk_chatroom_ui_SSGridLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            if (e.getCause() != null && e.getCause().getStackTrace() != null) {
                StackTraceElement[] stackTrace = e.getCause().getStackTrace();
                new StringBuilder();
                LJIJ(O.C(e.getCause().getMessage(), "  layout error! ", Arrays.toString(stackTrace)));
                new StringBuilder();
                ALogger.e("SSGridLayoutManager", O.C(e.getCause().getMessage(), "  layout error! ", Arrays.toString(stackTrace)));
                return 0;
            }
            ALogger.e("SSGridLayoutManager", e);
            return 0;
        }
    }

    public final int LJIIZILJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) throws JSONException {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssg", "com_bytedance_android_livesdk_chatroom_ui_SSGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            if (e.getCause() != null && e.getCause().getStackTrace() != null) {
                StackTraceElement[] stackTrace = e.getCause().getStackTrace();
                new StringBuilder();
                ALogger.e("SSGridLayoutManager", O.C(e.getCause().getMessage(), "  layout error! ", Arrays.toString(stackTrace)));
                new StringBuilder();
                LJIJ(O.C(e.getCause().getMessage(), "  layout error! ", Arrays.toString(stackTrace)));
                return 0;
            }
            ALogger.e("SSGridLayoutManager", e);
            return 0;
        }
    }

    public SSGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
