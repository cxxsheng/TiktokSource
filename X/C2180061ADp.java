package X;

import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.net.RequestType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180061ADp<Item, Response, RequestParam> {
    public final C2180021ADl<Item, Response, RequestParam> LIZ;
    public final C2180051ADo<Item, Response, RequestParam> LIZIZ;
    public final C1AFJ<Boolean> LIZJ;

    public final void LIZIZ() {
        this.LIZ.getClass();
    }

    public final C1AFJ<C1ADO<RequestParam>> LIZJ(RequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.LIZJ(type);
    }

    public final void LIZ(boolean z) {
        if (Intrinsics.areEqual(this.LIZJ.LIZ(), Boolean.valueOf(z))) {
            return;
        }
        this.LIZIZ.LJ = z;
        this.LIZJ.LJ(Boolean.valueOf(z));
    }

    public C2180061ADp(int i, ListCache listCache, C2180021ADl dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        this.LIZ = dataSource;
        this.LIZIZ = new C2180051ADo<>(i, listCache, dataSource);
        this.LIZJ = new C1AFJ<>(false);
        Boolean bool = dataSource.LJIIIIZZ.LIZIZ;
        if (bool != null) {
            LIZ(bool.booleanValue());
        }
        dataSource.LJIIIIZZ.LJI(new C1AFQ() { // from class: X.1ADq
            @Override // X.C1AFQ
            public final void update(Object obj) {
                C2180061ADp this$0 = this.LIZ;
                Boolean bool2 = (Boolean) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (bool2 != null) {
                    this$0.LIZ(bool2.booleanValue());
                }
            }
        });
    }
}
