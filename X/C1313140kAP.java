package X;

import android.text.TextPaint;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313140kAP {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(TeenLongDescContext context) {
        TextPaint paint;
        Intrinsics.checkNotNullParameter(context, "context");
        TeenScrollMentionTextView teenScrollMentionTextView = context.LIZJ().LIZIZ;
        int measuredWidth = 0;
        if (teenScrollMentionTextView == null || (paint = teenScrollMentionTextView.getPaint()) == null) {
            return 0;
        }
        DuxTextView duxTextView = context.LIZJ().LIZLLL;
        if (duxTextView != null) {
            if (duxTextView.getMeasuredWidth() == 0) {
                duxTextView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), 0);
            }
            measuredWidth = duxTextView.getMeasuredWidth();
        }
        return MathKt__MathJVMKt.roundToInt(paint.measureText("... ")) + measuredWidth;
    }

    public static int LIZIZ(TeenScrollMentionTextView view, CharSequence fullText, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        int i4 = 1;
        try {
            float fMeasureText = view.getPaint().measureText(C1313160kAR.LIZIZ(fullText, i - 1, i).toString());
            while (i4 < i2) {
                if (fMeasureText >= i3) {
                    break;
                }
                i4++;
                fMeasureText = view.getPaint().measureText(C1313160kAR.LIZIZ(fullText, i - i4, i).toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.lon2.ut.tee30", "gtru2telen", "java/lang/Exception", ProfileManager.VERSION);
        }
        return i4;
    }
}
