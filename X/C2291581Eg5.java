package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

/* renamed from: X.1Eg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291581Eg5 {
    public static View.AccessibilityDelegate LIZ(View view) {
        return view.getAccessibilityDelegate();
    }

    public static ContentCaptureSession LIZIZ(View view) {
        return view.getContentCaptureSession();
    }

    public static List<Rect> LIZJ(View view) {
        return view.getSystemGestureExclusionRects();
    }

    public static void LJ(View view, ContentCaptureSession contentCaptureSession) {
        view.setContentCaptureSession(contentCaptureSession);
    }

    public static void LJFF(View view, List<Rect> list) {
        view.setSystemGestureExclusionRects(list);
    }

    public static void LIZLLL(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
    }
}
