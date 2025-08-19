package X;

import android.text.TextUtils;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCL {
    public static final /* synthetic */ C0ZCL LIZ = new C0ZCL();

    public static boolean LIZIZ(Map map) {
        Object obj;
        String string;
        if (map == null || (obj = map.get("search_source")) == null || (string = obj.toString()) == null) {
            return false;
        }
        return LIZ(string);
    }

    @JvmStatic
    public static boolean LIZ(String searchSource) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        if (!TextUtils.equals(searchSource, "pull_fresh") && !TextUtils.equals(searchSource, "click_tips_pull_fresh") && !TextUtils.equals(searchSource, "click_tab_pull_fresh") && !TextUtils.equals(searchSource, "switch_tab_hot") && !TextUtils.equals(searchSource, "click_comment") && !TextUtils.equals(searchSource, "switch_tab_tag")) {
            return false;
        }
        return true;
    }
}
