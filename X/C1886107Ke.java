package X;

import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabType;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886107Ke extends C1886207Kf {
    public final Class<? extends Widget> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1886107Ke(String title, Class widgetClass, long j) {
        super(TabType.IS_WIDGET_TAB, j, title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        this.LIZLLL = widgetClass;
    }
}
