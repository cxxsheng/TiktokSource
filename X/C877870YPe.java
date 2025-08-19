package X;

import com.ss.android.ugc.aweme.discover.model.LiveReservationUser;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877870YPe {
    public String LIZ;
    public List<LiveReservationUser> LIZIZ;
    public ItemMobParam LIZJ;

    public C877870YPe(String str, List<LiveReservationUser> liveReservation, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(liveReservation, "liveReservation");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = str;
        this.LIZIZ = liveReservation;
        this.LIZJ = itemMobParam;
    }
}
