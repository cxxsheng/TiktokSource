package X;

import com.bytedance.android.annie.Annie;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426720n7b {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(final String bizKey) {
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1519780pXh(new InterfaceC1426730n7c() { // from class: X.0n7a
            @Override // X.InterfaceC1426730n7c
            public final void LIZ(Map map) {
                if (map != null) {
                    ((InterfaceC937980aPJ) Annie.LJIIIZ(InterfaceC937980aPJ.class, bizKey)).logV3("livesdk_live_jsbridge_call", map);
                }
            }
        }));
        listMutableListOf.addAll(((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJJJLL());
        return listMutableListOf;
    }
}
