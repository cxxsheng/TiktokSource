package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ZT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ZT extends C15ZS {
    public final Context a;

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        return new View(this.a);
    }

    public C15ZT(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
