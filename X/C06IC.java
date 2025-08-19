package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IC, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06IC<T extends LayerContext> extends LayerDescriptor<T> implements InterfaceC1631006Kb {
    @Override // X.InterfaceC1631006Kb
    public final /* synthetic */ Object[] getArgs() {
        return null;
    }

    @Override // X.InterfaceC1631006Kb
    public final boolean isHighPriorityAsyncLoad() {
        return false;
    }

    @Override // X.InterfaceC1631006Kb
    public final boolean isServiceWidget() {
        return false;
    }

    @Override // X.InterfaceC1631006Kb
    public /* synthetic */ boolean needBuildContainer() {
        return true;
    }

    @Override // X.InterfaceC1631006Kb
    public final ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1631006Kb
    public /* synthetic */ InterfaceC1629306Jk widgetFactory() {
        return null;
    }
}
