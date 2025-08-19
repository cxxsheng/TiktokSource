package X;

import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.strategy.provider.client.PrefetchType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523650pdw extends AbstractC1523670pdy {
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final PrefetchType LJ;
    public String LJFF;

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return LIZLLL(action);
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("url", this.LIZIZ, jSONObject);
        C03BY.LIZIZ("channel", this.LIZJ, jSONObject);
        C03BY.LIZIZ("bundle", this.LIZLLL, jSONObject);
        String str = this.LJFF;
        if (str == null) {
            str = "";
        }
        C03BY.LIZIZ("host", str, jSONObject);
        C03BY.LIZIZ("type", this.LJ.name(), jSONObject);
        return jSONObject;
    }

    public C1523650pdw(String str, String str2, String str3, PrefetchType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = type;
    }
}
