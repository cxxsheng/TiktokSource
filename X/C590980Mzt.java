package X;

import com.bytedance.android.shopping.mall.homepage.card.flexible.event.EventTrigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590980Mzt {

    @SerializedName("trigger")
    public final EventTrigger LIZ;

    @SerializedName("event_name")
    public final String LIZIZ;

    @SerializedName("target_component_ids")
    public final Set<String> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C590980Mzt)) {
            return false;
        }
        C590980Mzt c590980Mzt = (C590980Mzt) obj;
        return this.LIZ == c590980Mzt.LIZ && Intrinsics.areEqual(this.LIZIZ, c590980Mzt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c590980Mzt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c590980Mzt.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentEvent(trigger=");
        sb.append(this.LIZ);
        sb.append(", eventName=");
        sb.append(this.LIZIZ);
        sb.append(", targetComponentIds=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZJ;
    }

    public final EventTrigger LIZJ() {
        return this.LIZ;
    }

    public C590980Mzt(EventTrigger trigger, String eventName, Set<String> targetComponentIds, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(targetComponentIds, "targetComponentIds");
        this.LIZ = trigger;
        this.LIZIZ = eventName;
        this.LIZJ = targetComponentIds;
        this.LIZLLL = map;
    }
}
