package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.05yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1569805yX {
    FragmentManager getChildFragmentManager();

    boolean isAdded();

    void onActivityResult(int i, int i2, Intent intent);

    Fragment self();

    void setArguments(Bundle bundle);

    void show(FragmentManager fragmentManager, String str);

    void showNow(FragmentManager fragmentManager, String str);
}
