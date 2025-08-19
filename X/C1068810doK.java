package X;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068810doK {
    @JvmStatic
    public static final boolean LIZ(String str) {
        if (!Intrinsics.areEqual("tab_name", str) && !Intrinsics.areEqual("music_id", str)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual("enter_from", str) && !Intrinsics.areEqual("previous_page", str)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Map<String, ? extends Object> params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("cluster_id");
        Object obj2 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj3 = params.get("from_page");
        if (obj3 instanceof String) {
            obj2 = obj3;
        }
        if ((str != null && str.length() > 0) || Intrinsics.areEqual("graphic_minidetail", obj2)) {
            return true;
        }
        return false;
    }
}
