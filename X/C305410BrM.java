package X;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305410BrM {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        String strValueOf;
        String strValueOf2;
        int i2 = i / 60;
        int i3 = i % 60;
        if (i2 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i2);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(i2);
        }
        if (i3 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i3);
            strValueOf2 = StringBuilderCache.release(sb2);
        } else {
            strValueOf2 = String.valueOf(i3);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strValueOf);
        sb3.append(':');
        sb3.append(strValueOf2);
        return StringBuilderCache.release(sb3);
    }

    public static int LIZIZ(Activity activity) throws Resources.NotFoundException {
        if (activity == null) {
            return -1;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int navigationBarHeight = 0;
        try {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            if (2 == activity.getResources().getConfiguration().orientation) {
                if (point.x != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content).getWidth()) {
                    navigationBarHeight = ScreenUtils.getNavigationBarHeight();
                }
            } else {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                if (rect.bottom != point.y) {
                    navigationBarHeight = ScreenUtils.getNavigationBarHeight();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.ut.vid263", "isnavbars", "java/lang/Exception", ProfileManager.VERSION);
        }
        return i - navigationBarHeight;
    }
}
