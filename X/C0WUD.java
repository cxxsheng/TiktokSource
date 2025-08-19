package X;

import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WUD {
    public final Function0<Unit> LIZ;
    public CheckBox LIZIZ;
    public SeekBar LIZJ;
    public SeekBar LIZLLL;
    public View LJ;

    public static void LIZIZ() {
        WorldActivity worldActivity;
        if (C12TL.LIZJ() && (worldActivity = C12R8.LIZJ) != null) {
            TextView textView = worldActivity.h;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("displayDelay");
                textView = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前画质:");
            sb.append(DebugHelper.LIZJ());
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    public C0WUD(Function0<Unit> closeCallaBack) {
        Intrinsics.checkNotNullParameter(closeCallaBack, "closeCallaBack");
        this.LIZ = closeCallaBack;
    }

    public final void LIZ(FragmentActivity activity, View panelView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        WindowManager windowManager = activity.getWindowManager();
        if (windowManager != null) {
            WindowViewHook.onWindowViewRemoved(new Object[]{panelView});
            windowManager.removeView(panelView);
        }
    }
}
