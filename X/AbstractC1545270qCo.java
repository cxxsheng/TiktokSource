package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.sif.container.ContainerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1545270qCo implements InterfaceC1541730q76 {
    public abstract ViewGroup LIZ();

    @Override // X.InterfaceC1541730q76
    public final ContainerType getType() {
        return ContainerType.VIEW_BY_DYNAMIC_ADD;
    }

    @Override // X.InterfaceC1541730q76
    public final Context getContext() {
        Context context = LIZ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContainerView().context");
        return context;
    }
}
