package X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.1E64, reason: invalid class name */
/* loaded from: classes46.dex */
public interface C1E64 {
    boolean enableContextProvider();

    FragmentActivity provideActivity();

    Application provideApplication();

    Context provideApplicationContext();

    Context provideContext();
}
