package X;

import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06IE extends LayerContext {
    public final DataCenter LIZLLL;
    public final C1629906Jq LJ;
    public C1627510sLS LJFF;
    public IComponentsAlign LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06IE(Context context, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = dataCenter;
        this.LJ = new C1629906Jq();
    }
}
