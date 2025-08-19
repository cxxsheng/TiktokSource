package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

@CloudGameRuntimeProvider(isLazyInit = false)
/* renamed from: X.1250, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1250 extends C123Y implements C0X5S {
    public final String b = "CGSideBarProvider";

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        C19758012Bz c19758012Bz;
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        List<String> listLIZLLL;
        Map<String, String> gameParams;
        AnonymousClass1252 value = AnonymousClass1253.LIZ.getValue();
        if (value.LIZ() && (c19758012Bz = this.a) != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && anonymousClass1258LJJIJL.LJJIZ) {
            InterfaceC197421125w interfaceC197421125w = anonymousClass1258LJJIJL.LIZ;
            if (interfaceC197421125w != null && (cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w.LJIJ(CloudGameInternalDataProvider.class)) != null) {
                String strLJI = cloudGameInternalDataProvider.LJI();
                if (strLJI != null && (listLIZLLL = value.LIZLLL()) != null) {
                    if ((listLIZLLL instanceof Collection) && listLIZLLL.isEmpty()) {
                        return;
                    }
                    Iterator<T> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLJI, (CharSequence) it.next(), false, 2, (Object) null)) {
                            String strLJIIIZ = cloudGameInternalDataProvider.LJIIIZ();
                            if (strLJIIIZ != null) {
                                List<String> listLIZJ = value.LIZJ();
                                if (listLIZJ != null && listLIZJ.contains(strLJIIIZ)) {
                                    String strLIZ = C197380124h.LIZ(cloudGameInternalDataProvider.LJIILJJIL());
                                    List<String> listLJ = value.LJ();
                                    if (listLJ == null || !listLJ.contains(strLIZ)) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (!anonymousClass1258LJJIJL.LJJI.LJIIJ()) {
                                return;
                            }
                            C124W c124wLIZ = AnonymousClass1255.LIZ(this);
                            if (c124wLIZ != null) {
                                gameParams = c124wLIZ.LJJJJZI();
                            } else {
                                gameParams = MapsKt__MapsKt.emptyMap();
                            }
                            Intrinsics.checkNotNullParameter(gameParams, "gameParams");
                            AnonymousClass1256.LIZ = new AnonymousClass1251(strLJI, SystemClock.elapsedRealtime(), gameParams);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            C1EWE.LIZIZ(4, this.b, "notifyAudienceGameDetail data provider为空");
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }
}
