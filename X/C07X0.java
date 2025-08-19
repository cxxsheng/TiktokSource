package X;

import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07X0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07X0 extends C07X1 {
    public final Class<? extends Widget> LIZLLL;

    @Override // X.C07X1
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetStatusTab —————— tabName: ");
        sb.append(this.LIZIZ);
        sb.append(", changeInfo:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07X0(String str, String str2, String str3, Class widgetClass) {
        super(str, str2, str3);
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        this.LIZLLL = widgetClass;
    }
}
