package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Aet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC272200Aet implements InterfaceC272740Afl {
    public final Set<InterfaceC273640AhD> a = new HashSet();
    public int b = 1;

    public List<FeedItem> B2() {
        return null;
    }

    @Override // X.InterfaceC272740Afl
    public FeedItem LJIJI(int i) {
        return null;
    }

    public void LJIJJ(List<Room> list) {
    }

    public void LJIJJLI(int i, FeedItem feedItem) {
    }

    public void LJIL(C04OV c04ov) {
    }

    public void LJJ() {
    }

    public FeedExtra LJJIFFI() {
        return null;
    }

    public List<FeedItem> LJJII() {
        return null;
    }

    public abstract List<Room> LJJIIJ();

    public void LJJIIJZLJL(FeedItem feedItem, Room room, Bundle bundle, int i) {
    }

    public void LJJIIZ(FeedItem feedItem, Room room, Bundle bundle, Long l) {
    }

    public void LJJIIZI(FeedItem feedItem, Room room, Bundle bundle, int i, Function1<Boolean, Unit> function1) {
    }

    public abstract void LJJIJ(int i);

    public void LJJIJIIJI(List<FeedItem> list, FeedExtra feedExtra, Boolean bool) {
    }

    public void LJJIJIIJIL() {
    }

    public void LJJIJIL(String str) {
    }

    public void LJJIJLIJ(FeedItem feedItem) {
    }

    public void LJJIL(FeedItem feedItem) {
    }

    public abstract void LJJIZ(long j);

    public void LJJJ(int i, int i2, List<FeedItem> list, List<FeedItem> list2, InterfaceC279390AqU interfaceC279390AqU) {
    }

    public List<Room> LJJIII() {
        return new ArrayList();
    }

    public void release() {
        ((HashSet) this.a).clear();
    }

    public String LJJIJL() {
        return getClass().getSimpleName();
    }

    public final void LJJI() {
        Iterator it = ((HashSet) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC273640AhD) it.next()).onChange();
        }
    }
}
