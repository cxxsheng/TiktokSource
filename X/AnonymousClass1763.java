package X;

import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1763, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1763 {
    public static AnonymousClass1761 LIZ(InterfaceC210136174x interfaceC210136174x, DataCenter dataCenter, String str, boolean z, boolean z2, AnonymousClass1786 searchSource) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        SearchSourceFlag searchSourceFlag = searchSource.LIZ;
        AnonymousClass1761 anonymousClass1761 = new AnonymousClass1761();
        anonymousClass1761.e = new AnonymousClass1765(anonymousClass1761, z2, searchSourceFlag);
        anonymousClass1761.c = interfaceC210136174x;
        anonymousClass1761.f = dataCenter;
        anonymousClass1761.h = str;
        anonymousClass1761.j = z;
        anonymousClass1761.k = "";
        anonymousClass1761.l = z2;
        anonymousClass1761.f4362m = searchSource;
        return anonymousClass1761;
    }
}
