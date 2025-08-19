package X;

import com.bytedance.ies.argus.bean.AspectConfigItem;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ped, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524080ped {

    @SerializedName("version")
    public final String LIZ;

    @SerializedName("switch")
    public Integer LIZIZ;

    @SerializedName("index")
    public final int LIZJ;

    @SerializedName("type")
    public final String LIZLLL;
    public String LJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1524080ped() {
        this(null, null, 0, AspectConfigItem.StrategyRuleType.UNSET.getStr());
    }

    public final void LJ(Integer num) {
        this.LIZIZ = num;
    }

    public C1524080ped(String str, Integer num, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = i;
        this.LIZLLL = str2;
    }
}
