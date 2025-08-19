package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.0uVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1710680uVb extends InterfaceC1710620uVV, InterfaceC1710690uVc {
    void beforeBind(InterfaceC581890MlE interfaceC581890MlE, int i);

    void bindState(InterfaceC581890MlE interfaceC581890MlE, int i);

    View createView(Context context, ViewGroup viewGroup, InterfaceC581950MlK interfaceC581950MlK);

    int getContainerId();

    void preloadView(Context context, ViewGroup viewGroup);

    void viewCreated(Context context, ViewGroup viewGroup);
}
