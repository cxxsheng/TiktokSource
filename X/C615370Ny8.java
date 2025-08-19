package X;

import com.bytedance.android.window.shop.widget.popup.entity.WindowPopupActionType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ny8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615370Ny8 extends AbstractC615340Ny5 {
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C615370Ny8(String schema) {
        super(WindowPopupActionType.OPEN_SCHEMA);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = schema;
    }
}
