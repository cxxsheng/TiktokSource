package X;

import com.bytedance.android.ec.core.apt.ActionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347590DdC {
    public final List<String> LIZ;
    public final C620102Ng<ActionType> LIZIZ;
    public final C620102Ng<String> LIZJ;

    public C347590DdC(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LIZ = new ArrayList();
        this.LIZIZ = new C620102Ng<>(prefix);
        this.LIZJ = new C620102Ng<>(prefix);
    }
}
