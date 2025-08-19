package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.03o2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C995103o2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            if (view.getWidth() == 0 || view.getHeight() == 0 || view.getVisibility() != 0) {
                return false;
            }
            if (view instanceof ViewGroup) {
                Iterator<Integer> it = RangesKt___RangesKt.until(0, ((ViewGroup) view).getChildCount()).iterator();
                while (it.hasNext()) {
                    View childView = ((ViewGroup) view).getChildAt(((IntIterator) it).nextInt());
                    Intrinsics.checkNotNullExpressionValue(childView, "childView");
                    if (LIZ(childView)) {
                        return true;
                    }
                }
                return false;
            }
            if (view instanceof TextView) {
                return !TextUtils.isEmpty(((TextView) view).getText());
            }
            if (view instanceof ImageView) {
                if (((ImageView) view).getDrawable() == null) {
                    return false;
                }
                return true;
            }
            if ((view instanceof ViewStub) || TextUtils.equals(view.getClass().getName(), View.class.getName())) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.che1.BlankCheckTool", "ch", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return false;
            }
            throw new KotlinNothingValueException();
        }
    }
}
