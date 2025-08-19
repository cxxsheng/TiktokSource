package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0Aes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272190Aes extends AbstractC272200Aet {
    public final Bundle c;
    public List<Room> d = new ArrayList();

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        return 0;
    }

    @Override // X.AbstractC272200Aet
    public final void LJIJJLI(int i, FeedItem feedItem) {
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJ(int i) {
    }

    @Override // X.AbstractC272200Aet
    public final String LJJIJL() {
        return "SingleRoomListProvider";
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        return 1;
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIII() {
        return this.d;
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        return Collections.EMPTY_LIST;
    }

    @Override // X.InterfaceC272740Afl
    public final Bundle LJIIJJI(int i) {
        return this.c;
    }

    public C272190Aes(Bundle bundle) {
        this.c = bundle == null ? new Bundle() : bundle;
    }

    @Override // X.AbstractC272200Aet
    public final void LJIJJ(List<Room> list) {
        if (Lists.isEmpty(list)) {
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).add(((ArrayList) list).get(0));
    }
}
