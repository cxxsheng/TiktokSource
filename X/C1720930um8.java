package X;

import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;

/* renamed from: X.0um8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720930um8 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(InterfaceC1720920um7 interfaceC1720920um7) {
        BaseSlotRipsUI baseSlotRipsUI;
        RipsUI ripsUI;
        NestedRipsUI<?, ?> parent = null;
        if ((interfaceC1720920um7 instanceof RipsUI) && (ripsUI = (RipsUI) interfaceC1720920um7) != null) {
            parent = ripsUI.getParent();
        }
        if ((parent instanceof BaseSlotRipsUI) && (baseSlotRipsUI = (BaseSlotRipsUI) parent) != null) {
            baseSlotRipsUI.requestSlotRefresh(interfaceC1720920um7);
        }
    }
}
