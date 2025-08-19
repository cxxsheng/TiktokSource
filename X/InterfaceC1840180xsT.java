package X;

import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import java.util.List;

/* renamed from: X.0xsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1840180xsT extends IPanelEventListener {
    boolean LIZIZ(TextView textView, List list, BottomSheetDialog bottomSheetDialog);

    void onAttach();

    @Override // com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
    void onPanelEvent(PanelEvent panelEvent);

    void onShow(BottomSheetDialog bottomSheetDialog);
}
