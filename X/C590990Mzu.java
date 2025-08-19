package X;

import com.bytedance.android.shopping.mall.homepage.card.flexible.event.EventTrigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590990Mzu {

    @SerializedName("trigger")
    public final EventTrigger LIZ;

    @SerializedName("event_name")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C590990Mzu)) {
            return false;
        }
        C590990Mzu c590990Mzu = (C590990Mzu) obj;
        return this.LIZ == c590990Mzu.LIZ && Intrinsics.areEqual(this.LIZIZ, c590990Mzu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c590990Mzu.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalEvent(trigger=");
        sb.append(this.LIZ);
        sb.append(", eventName=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZJ;
    }

    public final EventTrigger LIZJ() {
        return this.LIZ;
    }

    public C590990Mzu(EventTrigger trigger, String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = trigger;
        this.LIZIZ = eventName;
        this.LIZJ = map;
    }
}
