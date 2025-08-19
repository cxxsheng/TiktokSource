package X;

import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08d7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2201408d7 extends AbstractC1309620k4j {
    public final int i;
    public DuxPopover j;

    public C2201408d7(int i) {
        this.i = i;
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C2201108d4(view, this);
    }
}
