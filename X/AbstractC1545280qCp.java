package X;

import android.content.Context;
import android.view.ViewStub;
import com.bytedance.android.sif.container.ContainerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1545280qCp implements InterfaceC1541730q76 {
    public abstract ViewStub LIZ();

    @Override // X.InterfaceC1541730q76
    public final ContainerType getType() {
        return ContainerType.VIEW_BY_STUB_INFLATE;
    }

    @Override // X.InterfaceC1541730q76
    public final Context getContext() {
        Context context = LIZ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getViewStub().context");
        return context;
    }
}
