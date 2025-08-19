package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelStore;

/* renamed from: X.0CwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC333960CwJ {
    public static final C334180Cwf LLLLIILLL = C334180Cwf.LIZ;

    String LIZLLL();

    C331850Csu LJ();

    String LJFF();

    void LJI();

    C0B0T getLifecycleOwner();

    String getSessionId();

    ViewModelStore getViewModelStore();

    boolean onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onSaveInstanceState(Bundle bundle);

    View provideTopRightViews();
}
