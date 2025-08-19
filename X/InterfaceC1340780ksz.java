package X;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0ksz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1340780ksz {
    Context context();

    void onBind();

    void onUnBind();

    void performClick();

    View rootView();

    void setAccessibilityMsg(String str);

    void setClickListener(Function0<Unit> function0);

    void setText(String str);

    void setToCollect(boolean z);

    void setToUnCollect(boolean z);
}
