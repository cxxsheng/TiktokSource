package X;

import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IF, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06IF extends LayerContext {
    public final DataCenter LIZLLL;
    public final C06IK LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06IF(Context context, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = dataCenter;
        this.LJ = C06IK.LIZ;
    }
}
