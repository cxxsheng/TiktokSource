package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.036S, reason: invalid class name */
/* loaded from: classes12.dex */
public class C036S extends AbstractC886003Rn<Object> {
    public final C036U b;
    public final AbstractC8302036b c;
    public final String d;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.c;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.d;
    }

    public void LJIIIZ(Aweme aweme, String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.c.LIZJ = aweme.getAid();
        this.c.LIZIZ = tab;
        Object objLIZIZ = this.b.LIZIZ(aweme, tab);
        if (objLIZIZ == null) {
            return;
        }
        this.a.LIZ(objLIZIZ);
    }

    public C036S(C036R selector, String key, C036U oldProvider) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldProvider, "oldProvider");
        this.b = oldProvider;
        this.c = selector;
        this.d = key;
    }
}
