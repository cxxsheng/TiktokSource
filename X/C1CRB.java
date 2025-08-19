package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.dux.searchbar.DuxSearchBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRB, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRB {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(String key, C2234351CQk value, DuxSearchBar view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        DuxSearchBar.Config config = view.getConfig();
        String strLJFF = C2234381CQn.LJFF(key);
        switch (strLJFF.hashCode()) {
            case -1379977056:
                if (strLJFF.equals("showTextAction")) {
                    config.LIZLLL = C2234381CQn.LIZ(value);
                    view.E1(config);
                    return;
                }
                break;
            case -1108115146:
                if (strLJFF.equals("textActionContent")) {
                    Context context = view.getContext();
                    String value2 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value2, "value");
                    String string = context.getString(Integer.parseInt(value2));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    config.getClass();
                    config.LJ = string;
                    view.E1(config);
                    return;
                }
                break;
            case 3202695:
                if (strLJFF.equals("hint")) {
                    Context context2 = view.getContext();
                    String value3 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value3, "value");
                    String string2 = context2.getString(Integer.parseInt(value3));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    config.LJIILIIL = string2;
                    view.E1(config);
                    return;
                }
                break;
            case 1268636701:
                if (strLJFF.equals("showBackIcon")) {
                    config.LJIIJ = C2234381CQn.LIZ(value);
                    view.E1(config);
                    return;
                }
                break;
        }
        Context context3 = view.getContext();
        String simpleName = C1CRB.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C2234381CQn.LJI(context3, simpleName, key);
        throw null;
    }
}
