package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852820yCr {
    public final List<InterfaceC1852830yCs> LIZ;
    public InterfaceC1852830yCs LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1852820yCr(List<? extends InterfaceC1852830yCs> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.LIZ = interceptors;
    }

    public final String LIZ(List<? extends BaseInfo> list) {
        if (list == null) {
            return null;
        }
        for (InterfaceC1852830yCs interfaceC1852830yCs : this.LIZ) {
            if (interfaceC1852830yCs.LIZ(list)) {
                this.LIZIZ = interfaceC1852830yCs;
                String strLIZJ = interfaceC1852830yCs.LIZJ(list);
                if (strLIZJ != null) {
                    return strLIZJ;
                }
            }
        }
        return "";
    }
}
