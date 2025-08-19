package X;

import com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BFT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BFT {
    public final Map<Integer, InterfaceC926770a7E> LIZ;

    public C0BFT(List<? extends C2284211EMe> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.LIZ = new LinkedHashMap();
        int i = 0;
        for (Object obj : tabList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2284211EMe c2284211EMe = (C2284211EMe) obj;
            this.LIZ.put(Integer.valueOf(c2284211EMe.LJIILIIL()), new MultiTabPreloadModel(c2284211EMe, C286000B2t.LIZIZ(c2284211EMe), i));
            i = i2;
        }
    }
}
