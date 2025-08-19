package X;

import android.view.View;
import com.bytedance.ies.argus.aspect.eventCenter.GlobalEventCenter;
import com.lynx.tasm.LynxView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524450pfE extends AbstractC1523960peR<LynxView> {
    public final C1522440pbz LIZIZ = new C1522440pbz();

    @Override // X.AbstractC1523960peR
    public final AbstractC1522570pcC LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1523960peR
    public final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Lazy<GlobalEventCenter> lazy = GlobalEventCenter.LIZJ;
        GlobalEventCenter globalEventCenterLIZ = C1524530pfM.LIZ();
        globalEventCenterLIZ.getClass();
        Intrinsics.checkNotNullParameter(this, "delegate");
        String str = this.LIZIZ.LJ;
        if (str != null) {
            globalEventCenterLIZ.LIZ.put(str, new WeakReference<>(this));
        }
    }
}
