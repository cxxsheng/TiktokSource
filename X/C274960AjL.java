package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0AjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274960AjL extends AbstractC272200Aet implements InterfaceC273830AhW {
    public final List<Bundle> c;
    public final List<Room> d;

    @Override // X.InterfaceC273830AhW
    public final void LJIILL(long j) {
    }

    @Override // X.AbstractC272200Aet
    public final void LJIJJLI(int i, FeedItem feedItem) {
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJ(int i) {
    }

    @Override // X.AbstractC272200Aet
    public final String LJJIJL() {
        return "FixedRoomListProvider";
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        return this.d;
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        return ((ArrayList) this.c).size();
    }

    @Override // X.AbstractC272200Aet
    public final void release() {
        super.release();
        ((ArrayList) this.c).clear();
        ((ArrayList) this.d).clear();
    }

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        return ((ArrayList) this.c).indexOf(bundle);
    }

    @Override // X.InterfaceC272740Afl
    public final Bundle LJIIJJI(int i) {
        return (Bundle) ((ArrayList) this.c).get(i);
    }

    public C274960AjL(List<Room> list) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        arrayList.clear();
        arrayList2.clear();
        if (!Lists.isEmpty(list)) {
            arrayList2.addAll(list);
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Room room = (Room) it.next();
                ((ArrayList) this.c).add(ArgumentsBuilder.LIZJ(room));
            }
        }
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
        for (int i = 0; i < ((ArrayList) this.c).size(); i++) {
            if (((Room) ((ArrayList) this.d).get(i)).getId() == j) {
                ((ArrayList) this.c).remove(i);
                ((ArrayList) this.d).remove(i);
                LJJI();
                return;
            }
        }
    }
}
