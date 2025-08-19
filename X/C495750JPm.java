package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495750JPm {
    @JvmStatic
    public static boolean LIZ(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        switch (componentName.hashCode()) {
            case -1193508181:
                if (!componentName.equals("idcard")) {
                    return false;
                }
                return true;
            case -1034364087:
                if (!componentName.equals("number")) {
                    return false;
                }
                return true;
            case 3556653:
                if (!componentName.equals("text")) {
                    return false;
                }
                return true;
            case 95582509:
                if (!componentName.equals("digit")) {
                    return false;
                }
                return true;
            case 100358090:
                if (!componentName.equals("input")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }
}
