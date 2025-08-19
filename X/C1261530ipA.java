package X;

import Y.ARunnableS0S0310100_27;
import android.widget.PopupWindow;
import androidx.collection.RenamedArrayMap;
import java.lang.ref.WeakReference;

/* renamed from: X.0ipA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261530ipA extends AbstractC1261450ip2<PopupWindow> {
    public final void LIZ(PopupWindow popupWindow, boolean z, RenamedArrayMap renamedArrayMap) {
        if (C1261570ipE.LIZIZ() && C1261510ip8.LJ) {
            C440490H8y.LIZJ().post(new ARunnableS0S0310100_27(this, System.currentTimeMillis(), new WeakReference(popupWindow), z, renamedArrayMap, 4));
        }
    }
}
