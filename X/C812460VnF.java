package X;

import android.content.ContentValues;
import android.os.Build;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.ToolUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0VnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812460VnF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        boolean z;
        String str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        if (!StringsKt__StringsJVMKt.equals(MANUFACTURER, "smartisan", true) && !StringsKt__StringsJVMKt.equals(MANUFACTURER, "deltainno", true)) {
            z = false;
        } else {
            z = true;
        }
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(AppContextManager.INSTANCE.getApplicationContext(), "com.smartisanos.keyguard");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data sharing ");
        if (C01Z9.LIZ()) {
            str = "enabled";
        } else {
            str = "disabled";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C01Z9.LIZ() && z && zIsInstalledApp) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!LIZ()) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        String sessionKey = C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext()).getSessionKey();
        Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
        contentValues.put("session_id", sessionKey);
        contentValues.put("install_id", TeaAgent.getInstallId());
        C0VO9.LIZIZ(new RunnableC636302Tm(source, contentValues), "SmartisanManager");
    }
}
