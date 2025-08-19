package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2240108jM {
    public static boolean LIZIZ;
    public static final C2240108jM LIZ = new C2240108jM();
    public static final HashMap<LifecycleOwner, C08O8> LIZJ = new HashMap<>();

    public static C08O8 LIZIZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (!(topActivity instanceof LifecycleOwner) || topActivity == null) {
            return null;
        }
        return LIZJ.get(topActivity);
    }

    public final void LIZ(ViewGroup root, final FragmentActivity lifecycleOwner, String str) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(root, "root");
        try {
            if (!XrDebugUtils.LIZ()) {
                return;
            }
            HashMap<LifecycleOwner, C08O8> map = LIZJ;
            map.get(lifecycleOwner);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d4527, root, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.cya), new View.OnClickListener() { // from class: X.08O6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C08O6.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C08O6 c08o6, View view) {
                    String simpleName;
                    FrameLayout frameLayout2;
                    c08o6.getClass();
                    C2240108jM.LIZIZ = true;
                    C08O8 c08o8LIZIZ = C2240108jM.LIZIZ();
                    if (c08o8LIZIZ != null && (frameLayout2 = c08o8LIZIZ.LIZ) != null) {
                        frameLayout2.setVisibility(8);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c08o6.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.XrFeedShareDebugInfoViewController$addFeedShareDebugInfoView$1", "com_bytedance_android_xr_business_helper_XrFeedShareDebugInfoViewController$addFeedShareDebugInfoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.n29), new ACListenerS16S0200000_2(root, xrRoomInfoLIZJ, 179));
            float screenHeight = UIUtils.getScreenHeight(root.getContext());
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            frameLayout.setTranslationY(screenHeight - UIUtils.dip2Px(context, 120.0f));
            TextView textView = new TextView(root.getContext());
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView.setTextSize(14.0f);
            frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2));
            root.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
            map.put(lifecycleOwner, new C08O8(frameLayout, textView));
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.08jN
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C2240108jM.LIZJ.remove(lifecycleOwner);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.xrf6", "afeshdeiv", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
