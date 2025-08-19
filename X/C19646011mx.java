package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.utility.reflect.JavaCalls;

/* renamed from: X.11mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19646011mx {
    public static String LIZ;

    public static String LIZ(String str) {
        return (String) JavaCalls.callStaticMethod("android.os.SystemProperties", FetchV3Method.METHOD_GET, str, "");
    }
}
