package X;

import android.view.View;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324221Frd extends AbstractC2325091Ft2 {
    public final String LIZ;
    public final C2301701EwP LIZIZ;
    public final Map<String, Object> LIZJ;
    public final View LIZLLL;

    public C2324221Frd(String actionType, C2301701EwP c2301701EwP, Map<String, ? extends Object> map, View view) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = actionType;
        this.LIZIZ = c2301701EwP;
        this.LIZJ = map;
        this.LIZLLL = view;
    }
}
