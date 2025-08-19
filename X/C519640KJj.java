package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C519640KJj {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C519640KJj) {
            return CheckNpe.checkEqual(((C519640KJj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateWatchedEvent:%s,%s,%s", LIZIZ());
    }

    public C519640KJj() {
        this("", 0L, "");
    }

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("seriesId", this.LIZ);
        jSONObject.put("awemeId", this.LIZJ);
        EventCenter.enqueueEvent(new Event("openPlatform.innerFeedWatched", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    public C519640KJj(String seriesId, long j, String watchedItem) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Intrinsics.checkNotNullParameter(watchedItem, "watchedItem");
        this.LIZ = seriesId;
        this.LIZIZ = j;
        this.LIZJ = watchedItem;
    }
}
