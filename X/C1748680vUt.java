package X;

import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748680vUt extends AbstractC575740MbJ {
    public final String LIZ;
    public final List<Module> LIZIZ;
    public final transient Map<String, Module> LIZJ;

    public C1748680vUt() {
        this(null, null);
    }

    public final Module LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return (Module) ((LinkedHashMap) this.LIZJ).get(id);
    }

    public C1748680vUt(String str, List list) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = new LinkedHashMap();
    }
}
