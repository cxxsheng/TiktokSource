package X;

import android.view.View;
import android.widget.PopupWindow;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1365120lWF extends PopupWindow {
    public abstract void LIZ();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1365120lWF(View contentView) {
        super(contentView, -1, -1, true);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
    }
}
