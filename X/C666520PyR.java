package X;

import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666520PyR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, int i, int i2, final InterfaceC668580Q4f listener) {
        int i3;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            i3 = 113;
        } else {
            i3 = 15;
        }
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        C668690Q4q.LJIIJ(new C668770Q4y(i3, 0, null, false, 0, C309430Bxq.LJIIL(), null, new Triple(Integer.valueOf(i), Integer.valueOf(i2), "LinkMicGameLayoutConfigProvider#getLayoutConfigFromGecko"), null, null, 862), new InterfaceC668580Q4f() { // from class: X.0Q4e
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                listener.LIZ(request);
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                LinkWindowLayoutConfig linkWindowLayoutConfig = response.LIZ;
                linkWindowLayoutConfig.LJJII(12);
                linkWindowLayoutConfig.LJJIJ(15);
                linkWindowLayoutConfig.LJJIIJZLJL(30);
                linkWindowLayoutConfig.LJJIIZ(6);
                listener.LIZIZ(request, response);
            }
        });
    }
}
