package X;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0yt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879040yt9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        try {
            TextPaint paint = textView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            textView.setTypeface(LIZ(i, paint));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecl41", "sewei", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public static Typeface LIZ(int i, Paint textPaint) {
        Typeface typefaceCreate;
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 28) {
            Typeface typeface = textPaint.getTypeface();
            int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 1, 1000);
            Typeface typeface2 = textPaint.getTypeface();
            if (typeface2 == null || typeface2.getStyle() != 2) {
                z = false;
            }
            Typeface typefaceCreate2 = Typeface.create(typeface, iCoerceIn, z);
            Intrinsics.checkNotNull(typefaceCreate2);
            return typefaceCreate2;
        }
        if (i >= 500) {
            Typeface typeface3 = textPaint.getTypeface();
            if (typeface3 != null && typeface3.getStyle() == 2) {
                typefaceCreate = Typeface.create(textPaint.getTypeface(), 3);
            } else {
                typefaceCreate = Typeface.create(textPaint.getTypeface(), 1);
            }
        } else {
            Typeface typeface4 = textPaint.getTypeface();
            if (typeface4 != null && typeface4.getStyle() == 2) {
                typefaceCreate = Typeface.create(textPaint.getTypeface(), 2);
            } else {
                typefaceCreate = Typeface.DEFAULT;
            }
        }
        Intrinsics.checkNotNull(typefaceCreate);
        return typefaceCreate;
    }
}
