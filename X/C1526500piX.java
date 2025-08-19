package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;

/* renamed from: X.0piX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526500piX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BulletContainerView bulletContainerView, IKitViewService iKitViewService) {
        ResourceInfo resourceInfo;
        if (BulletEnv.Companion.getInstance().LIZ && iKitViewService != null && bulletContainerView != null) {
            DebugConfig debugConfig = DebugConfig.INSTANCE;
            String bid = bulletContainerView.getBid();
            debugConfig.getClass();
            if (!(!DebugConfig.LIZ(bid).getShowDebugTagView())) {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.LynxKitView");
                    if (!clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.isInstance(iKitViewService)) {
                        return;
                    }
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("resourceInfo");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(iKitViewService);
                    ResourceFrom from = null;
                    if (obj instanceof ResourceInfo) {
                        resourceInfo = (ResourceInfo) obj;
                    } else {
                        resourceInfo = null;
                    }
                    View viewInflate = LayoutInflater.from(iKitViewService.getContext().getServiceContext().getContext()).inflate(R.layout.__res_0x7f0d35f3, (ViewGroup) null);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 8388693;
                    int dimensionPixelSize = bulletContainerView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070242);
                    layoutParams.rightMargin = dimensionPixelSize;
                    layoutParams.bottomMargin = dimensionPixelSize;
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0bw_res_0x7f0aabae);
                    if (textView != null) {
                        if (resourceInfo != null) {
                            from = resourceInfo.getFrom();
                        }
                        textView.setText(String.valueOf(from));
                    }
                    bulletContainerView.addView(viewInflate, layoutParams);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.tee45", "ares2loc1tag", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
