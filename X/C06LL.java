package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06LL, reason: invalid class name */
/* loaded from: classes34.dex */
public class C06LL implements C06LK {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Class<? extends Widget> LIZJ;
    public Object[] LIZLLL;

    @Override // X.C06LK
    public final boolean isServiceWidget() {
        return false;
    }

    @Override // X.C06LK
    public final boolean needBuildContainer() {
        return false;
    }

    @Override // X.C06LK
    public final ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C06LK
    public /* synthetic */ InterfaceC15965066u widgetFactory() {
        return null;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.C06LK
    public final Object[] getArgs() {
        return this.LIZLLL;
    }

    @Override // X.C06LK
    public final boolean isHighPriorityAsyncLoad() {
        return this.LIZIZ;
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return this.LIZ;
    }

    public final void LIZJ(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Object obj : args) {
            if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Long) && !(obj instanceof Boolean) && !(obj instanceof Byte)) {
                boolean z = obj instanceof Bundle;
            }
        }
        this.LIZLLL = args;
    }

    public C06LL(boolean z, boolean z2, Class widgetClz) {
        Intrinsics.checkNotNullParameter(widgetClz, "widgetClz");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = widgetClz;
    }
}
