package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* renamed from: X.1CPL, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CPL extends View {
    public static final /* synthetic */ int a = 0;

    public static void LIZ(View view) {
        view.onFinishInflate();
    }

    public static void LIZLLL(int i, View view) {
        ((TextView) view).setMinHeight(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Method LIZJ(Class cls, Class cls2) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = cls.getDeclaredMethod("setTextCursorDrawable", cls2);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMethod failed ");
            sb.append("setTextCursorDrawable");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public static ViewGroup.MarginLayoutParams LIZIZ(ViewGroup viewGroup, int i, int i2) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(i, i2);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(i, i2);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(i, i2);
        }
        if (viewGroup instanceof ConstraintLayout) {
            return new ConstraintLayout.LayoutParams(i, i2);
        }
        return new ViewGroup.MarginLayoutParams(i, i2);
    }
}
