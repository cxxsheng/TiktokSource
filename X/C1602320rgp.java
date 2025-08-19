package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting.SimpleZDanmakuSettingDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602320rgp {
    @JvmStatic
    public static void LIZ(Context context, C04W5 params) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            SimpleZDanmakuSettingDialogFragment simpleZDanmakuSettingDialogFragment = new SimpleZDanmakuSettingDialogFragment();
            simpleZDanmakuSettingDialogFragment.openParams = params;
            simpleZDanmakuSettingDialogFragment.show(supportFragmentManager, "SimpleZDanmakuSettingDialogFragment");
        }
    }
}
