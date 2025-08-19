package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.live.profit.scoreboard.RegionId;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21210917sm implements InterfaceC21212017sx {
    public final RegionId LIZ;
    public final View LIZIZ;
    public final Rect LIZJ;

    @Override // X.InterfaceC21212017sx
    public final Rect LIZ() {
        return this.LIZJ;
    }

    public final Rect LIZIZ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Rect rect2 = new Rect(rect);
        Rect rect3 = this.LIZJ;
        rect2.offset(Math.max(0, rect3.left - rect2.left) + Math.min(0, rect3.right - rect2.right), Math.max(0, rect3.top - rect2.top) + Math.min(0, rect3.bottom - rect2.bottom));
        return rect2;
    }

    public C21210917sm(RegionId name, View view) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = name;
        this.LIZIZ = view;
        this.LIZJ = new Rect();
    }
}
