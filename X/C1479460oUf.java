package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479460oUf implements InterfaceC1479530oUm {
    public final RegionId LIZ;
    public final View LIZIZ;
    public final Rect LIZJ;

    @Override // X.InterfaceC1479530oUm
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

    public final C1479400oUZ LIZJ(Rect objectRect) {
        float f;
        Intrinsics.checkNotNullParameter(objectRect, "objectRect");
        float fWidth = this.LIZJ.width() - objectRect.width();
        float fHeight = this.LIZJ.height() - objectRect.height();
        float f2 = 0.0f;
        if (fWidth == 0.0f) {
            f = 0.0f;
        } else {
            f = (objectRect.left - this.LIZJ.left) / fWidth;
        }
        if (fHeight != 0.0f) {
            f2 = (objectRect.top - this.LIZJ.top) / fHeight;
        }
        return new C1479400oUZ(f, f2);
    }

    public C1479460oUf(RegionId name, View view) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = name;
        this.LIZIZ = view;
        this.LIZJ = new Rect();
    }
}
