package X;

import androidx.fragment.app.FragmentManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0kXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1327410kXQ {
    String getDialogTag();

    String getDialogType();

    boolean needForceInterruptFlow();

    void setFirstFlag(boolean z);

    void setLastFlag(boolean z);

    void setOnDismissListener(Function1<? super String, Unit> function1);

    void setOnProfileUpdateListener(Function0<Unit> function0);

    void setScene(InterfaceC1327330kXI interfaceC1327330kXI);

    void setTitle(String str);

    void showNow(FragmentManager fragmentManager, String str);
}
