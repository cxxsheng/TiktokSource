package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C543101xK {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str, String str2, String str3, JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        if (StringExtKt.isNotNullOrEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<Where=");
            sb2.append(str);
            sb2.append('>');
            sb.append(StringBuilderCache.release(sb2));
        }
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<What=");
            sb3.append(str2);
            sb3.append('>');
            sb.append(StringBuilderCache.release(sb3));
        }
        if (StringExtKt.isNotNullOrEmpty(str3)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("<Who=");
            sb4.append(str3);
            sb4.append('>');
            sb.append(StringBuilderCache.release(sb4));
        }
        if (StringExtKt.isNotNullOrEmpty(null)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("<EventType=");
            sb5.append((String) null);
            sb5.append('>');
            sb.append(StringBuilderCache.release(sb5));
        }
        if (StringExtKt.isNotNullOrEmpty(null)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("<LinkID=");
            sb6.append((String) null);
            sb6.append('>');
            sb.append(StringBuilderCache.release(sb6));
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("<extra=");
            sb7.append(jSONObject);
            sb7.append('>');
            sb.append(StringBuilderCache.release(sb7));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZ(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[v1]<Where=");
        sb.append(str);
        sb.append("><What=");
        sb.append(str2);
        sb.append('>');
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (StringExtKt.isNotNullOrEmpty(str3)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<Who=");
            sb3.append(str3);
            sb3.append('>');
            sb2.append(StringBuilderCache.release(sb3));
        }
        if (StringExtKt.isNotNullOrEmpty(str4)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("<EventType=");
            sb4.append(str4);
            sb4.append('>');
            sb2.append(StringBuilderCache.release(sb4));
        }
        if (StringExtKt.isNotNullOrEmpty(str5)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("<LinkID=");
            sb5.append(str5);
            sb5.append('>');
            sb2.append(StringBuilderCache.release(sb5));
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("<extra=");
            sb6.append(jSONObject);
            sb6.append('>');
            sb2.append(StringBuilderCache.release(sb6));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
