package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803370VWq {
    @JvmStatic
    public static C19NE LIZ(Context context) {
        ComponentActivity componentActivity;
        if (context == null) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            componentActivity = (ComponentActivity) context;
        } else {
            if (!(context instanceof ContextThemeWrapper)) {
                return null;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof FragmentActivity) {
                componentActivity = (ComponentActivity) baseContext;
            }
            return null;
        }
        if (componentActivity != null) {
            return (C19NE) new ViewModelProvider(componentActivity).get(C19NE.class);
        }
        return null;
    }
}
