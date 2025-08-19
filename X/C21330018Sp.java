package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21330018Sp {

    @SerializedName("realtime_v1_preload_config_enable")
    public final int LIZ;

    @SerializedName("main_realtime_enable")
    public final int LIZIZ;

    @SerializedName("default_config")
    public final C21340318Wo LIZJ;

    @SerializedName("detail_config")
    public final List<C21340318Wo> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21330018Sp)) {
            return false;
        }
        C21330018Sp c21330018Sp = (C21330018Sp) obj;
        return this.LIZ == c21330018Sp.LIZ && this.LIZIZ == c21330018Sp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21330018Sp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21330018Sp.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C21340318Wo c21340318Wo = this.LIZJ;
        int iHashCode = (i + (c21340318Wo == null ? 0 : c21340318Wo.hashCode())) * 31;
        List<C21340318Wo> list = this.LIZLLL;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashAdRealtimePreloadConfig(configEnable=");
        sb.append(this.LIZ);
        sb.append(", mainRealtimeEnable=");
        sb.append(this.LIZIZ);
        sb.append(", defaultConfig=");
        sb.append(this.LIZJ);
        sb.append(", detailConfigList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21340318Wo LIZIZ() {
        return this.LIZJ;
    }

    public final List<C21340318Wo> LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public C21330018Sp(int i, int i2, C21340318Wo c21340318Wo, List<C21340318Wo> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c21340318Wo;
        this.LIZLLL = list;
    }
}
