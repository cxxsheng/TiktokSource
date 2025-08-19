package X;

import X.C078W;
import X.InterfaceC1462530o3M;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.NetworkIcon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0o3F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1462460o3F<ICON extends ExtendedToolbarButton.NetworkIcon, DATA extends InterfaceC1462530o3M, BEHAVIOR extends C078W> {
    public final Map<C1462470o3G, Pair<ICON, BEHAVIOR>> LIZ = new LinkedHashMap();

    public abstract C1462500o3J LIZ(InterfaceC1462530o3M interfaceC1462530o3M);

    public abstract BEHAVIOR LIZIZ(DATA data);

    public abstract void LIZJ(DATA data);

    public abstract C1462500o3J LIZLLL(InterfaceC1462530o3M interfaceC1462530o3M, ExtendedToolbarButton.NetworkIcon networkIcon);
}
