package X;

import android.content.Context;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC841160WsR extends BasicPanelHeader {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC841160WsR(Context context, boolean z, int i) {
        super(context, z, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AbstractC841160WsR(Context context, boolean z, int i, int i2) {
        this(context, (i & 2) != 0 ? false : z, 0);
    }
}
