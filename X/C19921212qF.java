package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.12qF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19921212qF {
    public static String LIZ(Activity activity, String key, HashMap map) {
        Bundle extras;
        String str;
        Intent intent;
        Bundle extras2;
        String string;
        Intent intent2;
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDetailParam...\n            |key = ");
        sb.append(key);
        sb.append("\n            |activity?.intent?.extras = ");
        if (activity != null && (intent2 = activity.getIntent()) != null) {
            extras = intent2.getExtras();
        } else {
            extras = null;
        }
        sb.append(extras);
        sb.append("\n            |logExtra = ");
        sb.append(map);
        sb.append("\n        ");
        StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb), null, 1, null);
        if (activity != null && (intent = activity.getIntent()) != null && (extras2 = intent.getExtras()) != null && (string = extras2.getString(key)) != null) {
            return string;
        }
        if (map == null || (str = (String) map.get(key)) == null) {
            return null;
        }
        return str;
    }
}
