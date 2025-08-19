package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.performance.async.AsyncLoadSetting;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

@ABKey("search_async_load")
/* renamed from: X.0YcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882040YcB {
    public static final AsyncLoadSetting LIZ;

    static {
        AsyncLoadSetting asyncLoadSetting = new AsyncLoadSetting(false, true, true, true, "", null, 5L, false, new C891480YrP(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L), new C891480YrP(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L));
        new AsyncLoadSetting(false, true, true, true, "", null, 5L, false, new C891480YrP(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L), new C891480YrP(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L));
        AsyncLoadSetting asyncLoadSetting2 = (AsyncLoadSetting) ABManager.getInstance().getValueSafely(true, "search_async_load", 31744, AsyncLoadSetting.class, asyncLoadSetting);
        if (asyncLoadSetting2 != null) {
            asyncLoadSetting = asyncLoadSetting2;
        }
        LIZ = asyncLoadSetting;
    }
}
