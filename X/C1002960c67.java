package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0c67, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002960c67 {
    public static final /* synthetic */ int LIZ = 0;

    public static Integer LIZ(String string, boolean z) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(string, "#", false, 2, null)) {
                string = string.substring(1);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(string, "%23", false, 2, null)) {
                string = string.substring(3);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
            int length = string.length();
            if (length != 3) {
                if (length != 6) {
                    if (length == 8) {
                        if (z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(string);
                            string = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('#');
                            sb2.append(StringsKt___StringsKt.takeLast(string, 2));
                            sb2.append(StringsKt___StringsKt.dropLast(string, 2));
                            string = StringBuilderCache.release(sb2);
                        }
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("#FF");
                    sb3.append(string);
                    string = StringBuilderCache.release(sb3);
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("#FF");
                sb4.append(string.charAt(0));
                sb4.append(string.charAt(0));
                sb4.append(string.charAt(1));
                sb4.append(string.charAt(1));
                sb4.append(string.charAt(2));
                sb4.append(string.charAt(2));
                string = StringBuilderCache.release(sb4);
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.par1.UIColor", "fstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
