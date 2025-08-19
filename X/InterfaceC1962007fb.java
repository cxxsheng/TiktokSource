package X;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.07fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1962007fb {
    void dismissAllowingStateLoss();

    boolean isDialogShowing();

    void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener);

    void show(FragmentManager fragmentManager, String str);
}
