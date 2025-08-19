package X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183490gnI {
    public static final String LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int i = C901830ZJi.LIZJ;
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.left < i / 2) {
            return "left";
        }
        return "right";
    }
}
