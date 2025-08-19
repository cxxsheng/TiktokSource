package X;

import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.adapter.UrgeAdapterV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325930kV2 extends UrgeAdapterV2.UrgeListElement {
    public final UrgeUserStruct LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325930kV2(UrgeUserStruct data) {
        super(UrgeAdapterV2.UrgeListElement.ViewType.ITEM.getViewType());
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = data;
    }
}
