package X;

import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Y5L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y5L {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, Object... obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(obj, "obj");
    }

    public static String LIZIZ(Object[] objArr) {
        String string;
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (!(obj instanceof CharSequence) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                if (obj == null) {
                    string = "null";
                } else if (obj instanceof Aweme) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(obj.getClass().getSimpleName());
                    sb2.append('(');
                    Aweme aweme = (Aweme) obj;
                    String desc = aweme.getDesc();
                    if (desc == null) {
                        desc = aweme.getTitle();
                    }
                    sb2.append(desc);
                    sb2.append(')');
                    string = StringBuilderCache.release(sb2);
                } else if (obj instanceof MotionEvent) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(obj.getClass().getSimpleName());
                    sb3.append('(');
                    MotionEvent motionEvent = (MotionEvent) obj;
                    sb3.append(motionEvent.getActionMasked());
                    sb3.append('|');
                    sb3.append(motionEvent.getX());
                    sb3.append(',');
                    sb3.append(motionEvent.getY());
                    sb3.append(')');
                    string = StringBuilderCache.release(sb3);
                } else {
                    Lazy lazy = SearchTools.LIZ;
                    string = String.format("%s@%08x", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName(), Integer.valueOf(obj.hashCode())}, 2));
                    Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                }
            } else {
                string = obj.toString();
            }
            sb.append(string);
            sb.append(" ");
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
