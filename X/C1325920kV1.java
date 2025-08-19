package X;

import com.ss.android.ugc.aweme.notification.adapter.UrgeAdapterV2;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325920kV1 extends UrgeAdapterV2.UrgeListElement {
    public final UrgeStruct LIZIZ;
    public final UrgeModelV2.Data LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325920kV1(UrgeStruct urgeDetail, UrgeModelV2.Data adapterData) {
        super(UrgeAdapterV2.UrgeListElement.ViewType.HEADER.getViewType());
        Intrinsics.checkNotNullParameter(urgeDetail, "urgeDetail");
        Intrinsics.checkNotNullParameter(adapterData, "adapterData");
        this.LIZIZ = urgeDetail;
        this.LIZJ = adapterData;
    }
}
