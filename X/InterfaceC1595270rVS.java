package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Map;

/* renamed from: X.0rVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1595270rVS {
    String LIZ(HighlightItem highlightItem);

    void LIZJ(InterfaceC1595260rVR interfaceC1595260rVR);

    void LIZLLL(InterfaceC1595260rVR interfaceC1595260rVR);

    void LJ(PinType pinType, InterfaceC1595350rVa interfaceC1595350rVa);

    boolean LJFF(HighlightItem highlightItem);

    InterfaceC1595400rVf LJI(HighlightItem highlightItem);

    long LJII();

    List<InterfaceC1595350rVa> LJIIIIZZ(PinType pinType);

    BehaviorSubject LJIIJ();

    Map<String, HighlightItem> LJIILJJIL();

    Context getContext();

    String getCurrentUserId();

    DataCenter getDataCenter();

    RoomContext getDataContext();
}
