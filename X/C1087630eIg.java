package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087630eIg {
    public static void LIZ(String channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public static void LIZIZ(SharePackage unreadySharePackage, Function1 onDataReady) {
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
    }

    public static void LIZJ(InterfaceC1087550eIY interfaceC1087550eIY, SharePackage sharePackage, List<? extends Object> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            interfaceC1087550eIY.onShareFailed(sharePackage);
        }
    }

    public static void LIZLLL(InterfaceC1087550eIY interfaceC1087550eIY, SharePackage sharePackage, List<? extends Object> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            interfaceC1087550eIY.LIZ(sharePackage);
        }
    }
}
