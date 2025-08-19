package X;

import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1839390xrC implements InterfaceC1840180xsT {
    @Override // X.InterfaceC1840180xsT
    public boolean LIZIZ(TextView view, List selectedList, BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        return false;
    }

    @Override // X.InterfaceC1840180xsT
    public final void onAttach() {
    }

    @Override // X.InterfaceC1840180xsT, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
    public void onPanelEvent(PanelEvent panelEvent) {
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
    }

    @Override // X.InterfaceC1840180xsT
    public final void onShow(BottomSheetDialog bottomSheetDialog) {
    }
}
