package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonElement;

/* renamed from: X.02l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C722402l9 {
    public final int LIZ;
    public final String LIZIZ;
    public C719402kf LIZJ;
    public final Throwable LIZLLL;
    public final JsonElement LJ;

    public C722402l9() {
        this(0, null, null, null, null, 31);
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[code = ");
        sb.append(this.LIZ);
        sb.append(", ruleModel=");
        C719402kf c719402kf = this.LIZJ;
        if (c719402kf != null) {
            string = c719402kf.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", msg = ");
        sb.append(this.LIZIZ);
        sb.append(", error = ");
        sb.append(this.LIZLLL);
        sb.append(", result = ");
        sb.append(this.LJ);
        sb.append(", useRuleHardCode = ");
        sb.append(false);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C722402l9(int i, String str, RuleHardCodeModel ruleHardCodeModel, Throwable th, JsonElement jsonElement, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        str = (i2 & 2) != 0 ? null : str;
        ruleHardCodeModel = (i2 & 4) != 0 ? null : ruleHardCodeModel;
        th = (i2 & 8) != 0 ? null : th;
        jsonElement = (i2 & 16) != 0 ? null : jsonElement;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = ruleHardCodeModel;
        this.LIZLLL = th;
        this.LJ = jsonElement;
    }
}
