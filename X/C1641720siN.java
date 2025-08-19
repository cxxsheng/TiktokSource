package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0siN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641720siN implements C07VH {
    public final C21127317fI a;
    public final C1641740siP b;
    public final InterfaceC1641570si8 c;
    public final ConcurrentHashMap<String, Integer> d;

    @Override // X.C07VH
    public final void onStart() {
        this.b.f = true;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.LJIILL();
        C1641740siP c1641740siP = this.b;
        c1641740siP.f = false;
        if (c1641740siP.e.getEnable()) {
            Iterator it = ((ArrayList) c1641740siP.d).iterator();
            while (it.hasNext()) {
                ((InterfaceC1641730siO) it.next()).leaveRoom();
            }
        }
        this.c.G60();
    }

    public final void LIZ(String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Integer num = this.d.get(md5);
        if (num != null) {
            this.d.put(md5, Integer.valueOf(num.intValue() + 1));
        } else {
            this.d.put(md5, 1);
        }
    }

    public C1641720siN(C21127317fI recordService, C1641740siP assetCleanGlobalManageService, InterfaceC1641570si8 assetsService) {
        Intrinsics.checkNotNullParameter(recordService, "recordService");
        Intrinsics.checkNotNullParameter(assetCleanGlobalManageService, "assetCleanGlobalManageService");
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        this.a = recordService;
        this.b = assetCleanGlobalManageService;
        this.c = assetsService;
        this.d = new ConcurrentHashMap<>();
    }
}
