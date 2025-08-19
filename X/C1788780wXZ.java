package X;

import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* renamed from: X.0wXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788780wXZ {
    public final Set<LiveData> LIZ = Collections.newSetFromMap(new IdentityHashMap());
    public final RoomDatabase LIZIZ;

    public C1788780wXZ(RoomDatabase roomDatabase) {
        this.LIZIZ = roomDatabase;
    }
}
