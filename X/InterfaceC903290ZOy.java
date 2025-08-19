package X;

import com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager.StreamLayoutManager;
import com.bytedance.android.live.revlink.impl.multianchor.service.RevLinkPreloadService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0ZOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC903290ZOy extends C17GD {
    C21037317Ea LJ();

    List<IAnchorLinkUserBridge> LJFF();

    C210212177v LJIIJ();

    RevLinkPreloadService LJIIJJI();

    StreamLayoutManager LJIIL(Function1 function1);

    C21028917Au LJIILIIL(DataCenter dataCenter);

    C21031917By LJIILJJIL(DataCenter dataCenter, Function0 function0);

    int currentRoomLayoutType();
}
