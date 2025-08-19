package X;

import android.view.MotionEvent;

/* renamed from: X.0XfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858450XfE {
    public static void LIZ(int i) {
        int length;
        MotionEvent.PointerCoords[] pointerCoordsArr = C858410XfA.i;
        if (pointerCoordsArr != null) {
            if (pointerCoordsArr.length < i) {
                length = pointerCoordsArr.length;
            } else {
                return;
            }
        } else {
            length = 8;
        }
        while (length < i) {
            length *= 2;
        }
        MotionEvent.PointerCoords[] pointerCoordsArr2 = new MotionEvent.PointerCoords[length];
        for (int i2 = 0; i2 < length; i2++) {
            pointerCoordsArr2[i2] = new MotionEvent.PointerCoords();
        }
        C858410XfA.i = pointerCoordsArr2;
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[length];
        for (int i3 = 0; i3 < length; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        C858410XfA.j = pointerPropertiesArr;
    }
}
