package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.List;
import java.util.Map;

/* renamed from: X.06Bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1608306Bi {
    C06DX LIZ();

    C1613006Dd LIZIZ();

    List<InterfaceC1131904Oc> LIZJ(DataCenter dataCenter);

    C06DK LIZLLL();

    C1612806Db LJFF();

    C06DY LJII();

    C06DZ LJIIIIZZ();

    Class<? extends Widget> LJIIIZ();

    PlayerProgressBridge LJIIJ(C1718006hL c1718006hL, long j, DataCenter dataCenter, LifecycleOwner lifecycleOwner, C1714906gq c1714906gq);

    void LJIIJJI(Bundle bundle, DataCenter dataCenter);

    void LJIILIIL();

    C1715506gw LJIILJJIL(DataCenter dataCenter);

    Map<Integer, Class<? extends View>> getPreTetrisLayout();
}
