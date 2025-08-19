package X;

import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0rMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589680rMR {
    public final ArrayDeque<AbstractC1587520rIx<?>> LIZ;
    public final LinkedList<AbstractC1587520rIx<?>> LIZIZ = new LinkedList<>();
    public final int LIZJ = 100;
    public final Set<String> LIZLLL = SetsKt__SetsKt.mutableSetOf("WebcastGiftMessage", "GiftGroupMessage", "WebcastDoodleGiftMessage", "WebcastChatMessage", "WebcastMemberMessage", "WebcastScreenChatMessage", "WebcastDiggMessage", "WebcastLikeMessage", "WebcastSocialMessage", "WebcastRoomMessage", "WebcastPrivilegeScreenChatMessage");
    public final Map<Integer, Long> LJ;
    public final Map<Integer, Pair<Long, Integer>> LJFF;
    public final int LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final int LJIIIZ;
    public boolean LJIIJ;

    public C1589680rMR() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJ = linkedHashMap;
        this.LJFF = new LinkedHashMap();
        this.LIZ = new ArrayDeque<>(100);
        C1457490nvE value = C1457470nvC.LIZ.getValue();
        this.LJI = value.LIZJ();
        this.LJII = value.LIZLLL();
        this.LJIIIIZZ = value.LIZIZ();
        this.LJIIIZ = value.LIZ();
        linkedHashMap.put(1, 0L);
        linkedHashMap.put(2, 0L);
    }

    public final boolean LIZ(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Pair pair = (Pair) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
        if (pair != null && jUptimeMillis - ((Number) pair.getFirst()).longValue() <= this.LJIIIIZZ) {
            if (((Number) pair.getSecond()).intValue() < this.LJIIIZ) {
                this.LJFF.put(Integer.valueOf(i), new Pair<>(Long.valueOf(jUptimeMillis), Integer.valueOf(((Number) pair.getSecond()).intValue() + 1)));
                return false;
            }
            return true;
        }
        this.LJFF.put(Integer.valueOf(i), new Pair<>(Long.valueOf(jUptimeMillis), 1));
        return false;
    }
}
