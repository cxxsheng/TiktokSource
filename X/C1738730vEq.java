package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashSet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738730vEq {
    public static int LIZ;
    public static final LinkedHashSet<InterfaceC1738710vEo> LIZIZ = new LinkedHashSet<>();

    public static int LIZ() {
        int iD0 = LIZ;
        if (iD0 == 0) {
            iD0 = PlatformAbility.LIZIZ.getAwemeMain().D0();
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MsgUnReadManager_getMsgTabUnRead", MapsKt__MapsKt.mapOf(TuplesKt.to("unReadNum", String.valueOf(LIZ)), TuplesKt.to("result", String.valueOf(iD0))));
        return iD0;
    }

    public static void LIZIZ(InterfaceC1738710vEo observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LinkedHashSet<InterfaceC1738710vEo> linkedHashSet = LIZIZ;
        if (!linkedHashSet.contains(observer)) {
            linkedHashSet.add(observer);
        }
    }

    public static void LIZJ(InterfaceC1738710vEo observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LinkedHashSet<InterfaceC1738710vEo> linkedHashSet = LIZIZ;
        if (linkedHashSet.contains(observer)) {
            linkedHashSet.remove(observer);
        }
    }
}
