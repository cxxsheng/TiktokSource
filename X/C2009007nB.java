package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.anchor.settings.InjectParamConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2009007nB {

    @SerializedName("injectParams")
    public final List<InjectParamConfig> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2009007nB) && Intrinsics.areEqual(this.LIZ, ((C2009007nB) obj).LIZ);
    }

    public final int hashCode() {
        List<InjectParamConfig> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPublishLynxSettingEntity(injectParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<InjectParamConfig> LIZ() {
        return this.LIZ;
    }

    public C2009007nB() {
        this(null);
    }

    public C2009007nB(List<InjectParamConfig> list) {
        this.LIZ = list;
    }
}
