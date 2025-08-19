package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.01Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC383401Uf {
    void dismissDialog();

    void onCompositeFail();

    void setCancelAction(Function0<Unit> function0);

    void setConfirmAction(Function1<? super String, Unit> function1);

    void setRetryAction(Function0<Unit> function0);

    void startShowAnim();

    void updateImage(String str);
}
