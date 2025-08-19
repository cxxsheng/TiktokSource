package X;

import com.ss.android.ugc.aweme.player.sdk.v3.GlobalPlayerHandlerThreadPool;
import com.ss.android.ugc.aweme.player.sdk.v3.PlayerHandlerThreadWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.13fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20109713fY {
    public static final /* synthetic */ C20109713fY LIZ = new C20109713fY();

    @JvmStatic
    public static InterfaceC20109613fX LIZ() {
        if (PlayerSettingCenter.isEnableGlobalPlayThread()) {
            return GlobalPlayerHandlerThreadPool.LIZIZ;
        }
        return new InterfaceC20109613fX() { // from class: X.1I0Q
            public static final ConcurrentLinkedQueue<PlayerHandlerThreadWrapper> LIZJ = new ConcurrentLinkedQueue<>();

            @Override // X.InterfaceC20109613fX
            public final void LIZ(InterfaceC20110413ff interfaceC20110413ff) {
                if (interfaceC20110413ff != null) {
                    interfaceC20110413ff.exit();
                }
                TypeIntrinsics.asMutableCollection(LIZJ).remove(interfaceC20110413ff);
            }

            @Override // X.InterfaceC20109613fX
            public final InterfaceC20110413ff LIZIZ(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                PlayerHandlerThreadWrapper playerHandlerThreadWrapper = new PlayerHandlerThreadWrapper(name);
                LIZJ.add(playerHandlerThreadWrapper);
                return playerHandlerThreadWrapper;
            }

            @Override // X.InterfaceC20109613fX
            public final void updateAppState(boolean z) {
                if (z) {
                    Iterator<PlayerHandlerThreadWrapper> it = LIZJ.iterator();
                    while (it.hasNext()) {
                        C1I0V c1i0v = it.next().d.c;
                        if (c1i0v != null) {
                            c1i0v.h.post(new C1I0U(c1i0v));
                        }
                    }
                    return;
                }
                Iterator<PlayerHandlerThreadWrapper> it2 = LIZJ.iterator();
                while (it2.hasNext()) {
                    C1I0V c1i0v2 = it2.next().d.c;
                    if (c1i0v2 != null) {
                        c1i0v2.h.post(new C1I0X(c1i0v2));
                    }
                }
            }
        };
    }
}
