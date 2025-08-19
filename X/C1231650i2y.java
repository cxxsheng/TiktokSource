package X;

import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1231650i2y {
    public final Map<C2MobEventName, AbstractC20294114Me<?>> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final int e;
    public boolean f;

    public Map<String, String> LIZ(C1BBI cardMobInfo) {
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        return null;
    }

    public Map<String, String> LIZIZ(C1BBY pageMobInfo) {
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        return null;
    }

    public Map<String, String> LIZJ(C2CardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        return null;
    }

    public boolean LIZLLL(String eventName, C1BBI cardMobInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        return false;
    }

    public boolean LJ(String eventName, C1BBY pageMobInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        return false;
    }

    public C1231650i2y(Map customizedMobEvent, int i, int i2) {
        boolean z;
        boolean z2;
        customizedMobEvent = (i2 & 1) != 0 ? MapsKt__MapsKt.emptyMap() : customizedMobEvent;
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        i = (i2 & 16) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(customizedMobEvent, "customizedMobEvent");
        this.a = customizedMobEvent;
        this.b = false;
        this.c = z;
        this.d = z2;
        this.e = i;
        this.f = true;
    }
}
