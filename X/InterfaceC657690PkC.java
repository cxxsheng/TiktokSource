package X;

import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;

/* renamed from: X.0PkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC657690PkC extends InterfaceC650650PXg {
    KtvContext LIZ();

    C657820PkP LIZJ();

    List<MusicPanel> LIZLLL();

    void LJFF(String str);

    void LJIIIIZZ(KtvMvViewModel ktvMvViewModel);

    boolean currentUserIsSinger();

    DataCenter getDataCenter();

    long getRoomId();

    void onReportEvent(C0PX6 c0px6);
}
