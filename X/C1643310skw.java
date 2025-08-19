package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0skw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643310skw implements C07VH, InterfaceC1610706Cg {
    public final HashMap<Long, C1644150smI> a;
    public IGift b;
    public final HashMap<Long, IGift> c;
    public boolean d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1643310skw() {
        GsonHelper.get();
        this.a = new HashMap<>();
        this.c = new HashMap<>();
    }

    public final IGift LIZ() {
        IRoom room;
        InterfaceC1642330sjM interfaceC1642330sjMLIZLLL = LIZLLL();
        if (interfaceC1642330sjMLIZLLL == null || (room = interfaceC1642330sjMLIZLLL.k6()) == null) {
            return null;
        }
        return this.c.get(Long.valueOf(room.getId()));
    }

    public final InterfaceC1642330sjM LIZLLL() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    public final C1644150smI LJIIIZ() {
        IRoom room;
        InterfaceC1642330sjM interfaceC1642330sjMLIZLLL = LIZLLL();
        if (interfaceC1642330sjMLIZLLL == null || (room = interfaceC1642330sjMLIZLLL.k6()) == null || !this.a.containsKey(Long.valueOf(room.getId()))) {
            return null;
        }
        return this.a.get(Long.valueOf(room.getId()));
    }

    public final void LJIIJ(IGift gift) {
        IRoom room;
        Intrinsics.checkNotNullParameter(gift, "gift");
        InterfaceC1642330sjM interfaceC1642330sjMLIZLLL = LIZLLL();
        if (interfaceC1642330sjMLIZLLL != null && (room = interfaceC1642330sjMLIZLLL.k6()) != null) {
            this.c.put(Long.valueOf(room.getId()), gift);
        }
    }
}
