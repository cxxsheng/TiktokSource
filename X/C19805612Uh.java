package X;

import Y.ARunnableS45S1200000_46;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19805612Uh extends AbstractC2206101BFt {
    public static final Field LJII;
    public final View LJFF;
    public ViewOnScrollChangeListenerC19805712Ui LJI;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
            LJII = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sight.ScrollableViewDetector", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        ViewOnScrollChangeListenerC1866700yZF viewOnScrollChangeListenerC1866700yZF;
        ViewOnScrollChangeListenerC19805712Ui viewOnScrollChangeListenerC19805712Ui = this.LJI;
        if (viewOnScrollChangeListenerC19805712Ui != null) {
            View view = this.LJFF;
            Intrinsics.checkNotNullParameter(view, "<this>");
            Object tag = view.getTag(R.id.ybq);
            if ((tag instanceof ViewOnScrollChangeListenerC1866700yZF) && (viewOnScrollChangeListenerC1866700yZF = (ViewOnScrollChangeListenerC1866700yZF) tag) != null) {
                ((ArrayList) viewOnScrollChangeListenerC1866700yZF.LIZ).remove(viewOnScrollChangeListenerC19805712Ui);
            }
            this.LJI = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19805612Uh(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.12Ui, java.lang.Object] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        ViewOnScrollChangeListenerC1866700yZF viewOnScrollChangeListenerC1866700yZF;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r4 = new View.OnScrollChangeListener() { // from class: X.12Ui
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                Runnable callback2 = callback;
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                callback2.run();
            }
        };
        View view = this.LJFF;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(R.id.ybq);
        if (!(tag instanceof ViewOnScrollChangeListenerC1866700yZF) || (viewOnScrollChangeListenerC1866700yZF = (ViewOnScrollChangeListenerC1866700yZF) tag) == null) {
            viewOnScrollChangeListenerC1866700yZF = new ViewOnScrollChangeListenerC1866700yZF();
            view.setOnScrollChangeListener(viewOnScrollChangeListenerC1866700yZF);
            view.setTag(R.id.ybq, viewOnScrollChangeListenerC1866700yZF);
        }
        if (!((ArrayList) viewOnScrollChangeListenerC1866700yZF.LIZ).contains(r4)) {
            ((ArrayList) viewOnScrollChangeListenerC1866700yZF.LIZ).add(r4);
        }
        this.LJI = r4;
    }
}
