package X;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.0jkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1297160jkd {
    void dismissAllowingStateLoss();

    boolean isShowing();

    void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener);

    void show(FragmentManager fragmentManager, String str);
}
