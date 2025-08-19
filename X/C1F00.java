package X;

import O.O;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.PageFinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F00, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F00 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PageFinder pageFinder) {
        String canonicalName;
        String canonicalName2;
        if (pageFinder == null) {
            return "null";
        }
        Object obj = pageFinder.page;
        String canonicalName3 = null;
        if (obj != null) {
            canonicalName = obj.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        View view = pageFinder.view;
        if (view != null) {
            canonicalName2 = view.getClass().getCanonicalName();
        } else {
            canonicalName2 = null;
        }
        Fragment fragment = pageFinder.fragment;
        if (fragment != null) {
            canonicalName3 = fragment.getClass().getCanonicalName();
        }
        if (canonicalName != null) {
            return canonicalName;
        }
        if (canonicalName2 != null) {
            return canonicalName2;
        }
        if (canonicalName3 != null) {
            return canonicalName3;
        }
        String str = pageFinder.btmPageId;
        if (str == null) {
            return "null";
        }
        return str;
    }

    public static String LIZIZ(PageFinder pageFinder) {
        String canonicalName;
        String canonicalName2;
        String str;
        String canonicalName3;
        String str2 = "null";
        if (pageFinder == null) {
            return "null";
        }
        Object obj = pageFinder.page;
        if (obj == null || (canonicalName = obj.getClass().getCanonicalName()) == null) {
            canonicalName = "null";
        }
        View view = pageFinder.view;
        if (view == null || (canonicalName2 = view.getClass().getCanonicalName()) == null) {
            canonicalName2 = "null";
        }
        Fragment fragment = pageFinder.fragment;
        if (fragment != null && (canonicalName3 = fragment.getClass().getCanonicalName()) != null) {
            str2 = canonicalName3;
        }
        String str3 = pageFinder.btmPageId;
        if (str3 != null) {
            if (str3.length() == 0) {
                str = "empty";
            } else {
                str = "true";
            }
        } else {
            str = "false";
        }
        String strC = O.C("page: ", canonicalName, ", view: ", canonicalName2, ", fragment: ", str2, ", has_page_id: ", str);
        Intrinsics.checkExpressionValueIsNotNull(strC, "sb.toString()");
        return strC;
    }
}
