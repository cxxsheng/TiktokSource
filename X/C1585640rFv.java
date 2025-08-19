package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585640rFv implements InterfaceC1583560rCZ {
    public RoomContext LIZLLL;
    public Context LJ;
    public DataCenter LJFF;
    public MsgOptPanel LJI;
    public Disposable LJII;
    public final List<InterfaceC300900Bk5> LIZ = new ArrayList();
    public final List<InterfaceC300900Bk5> LIZIZ = new ArrayList();
    public final List<InterfaceC300900Bk5> LIZJ = new ArrayList();
    public final C300930Bk8 LJIIIIZZ = C300930Bk8.a;

    @Override // X.InterfaceC1583560rCZ
    public final void destroy() {
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZJ).clear();
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = null;
        ALogger.d("PSOperatePanel", "destroy PSPanelItemManager");
    }

    @Override // X.InterfaceC1583560rCZ
    public final void LIZ(MsgOptPanel list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJI = list;
    }

    public static boolean LIZIZ(List list, PanelItemSymbol panelItemSymbol) {
        if (list.isEmpty() || (list.size() == 1 && ((InterfaceC300900Bk5) list.get(0)).LIZ() == panelItemSymbol)) {
            return true;
        }
        return false;
    }
}
