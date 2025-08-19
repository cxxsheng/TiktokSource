package X;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* renamed from: X.1CLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233181CLx {
    public static void LIZ(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof InterfaceC2233191CLy) {
                    editorInfo.hintText = ((InterfaceC2233191CLy) parent).getHint();
                    return;
                }
            }
        }
    }
}
