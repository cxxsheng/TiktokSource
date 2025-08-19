package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1593260rSD {
    public static boolean LIZ() {
        if (LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE.getValue().booleanValue() && LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE_SWITCHER.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static String LIZJ(InterfaceC1593270rSE interfaceC1593270rSE) {
        View contentView = interfaceC1593270rSE.getContentView();
        if (contentView != null && interfaceC1593270rSE.o7() && interfaceC1593270rSE.f5().booleanValue()) {
            contentView.setVisibility(0);
            interfaceC1593270rSE.Xf(Boolean.FALSE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC1593270rSE.na());
            sb.append(" SHOW");
            ALogger.i("CleanScreenManager", StringBuilderCache.release(sb));
            return interfaceC1593270rSE.na();
        }
        return null;
    }

    public static String LIZIZ(InterfaceC1593270rSE interfaceC1593270rSE) {
        View contentView = interfaceC1593270rSE.getContentView();
        if (contentView != null && interfaceC1593270rSE.o7() && contentView.getVisibility() != 8 && contentView.getVisibility() != 4) {
            contentView.setVisibility(8);
            interfaceC1593270rSE.Xf(Boolean.TRUE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC1593270rSE.na());
            sb.append(" GONE");
            ALogger.i("CleanScreenManager", StringBuilderCache.release(sb));
            return interfaceC1593270rSE.na();
        }
        return null;
    }
}
