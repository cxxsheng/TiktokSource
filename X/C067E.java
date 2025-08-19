package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067E, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C067E<T extends LayerContext> extends LayerDescriptor<T> implements C06LK {
    @Override // X.C06LK
    public /* synthetic */ Object[] getArgs() {
        return null;
    }

    @Override // X.C06LK
    public boolean isHighPriorityAsyncLoad() {
        return false;
    }

    @Override // X.C06LK
    public final boolean isServiceWidget() {
        return false;
    }

    @Override // X.C06LK
    public final /* synthetic */ boolean needBuildContainer() {
        return true;
    }

    @Override // X.C06LK
    public ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public /* synthetic */ InterfaceC15965066u widgetFactory() {
        return null;
    }
}
