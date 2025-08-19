package X;

import com.bytedance.android.livesdk.utils.landscape.FeedAction;
import com.bytedance.android.livesdk.utils.landscape.LandscapeScene;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281190AtO extends C1627510sLS {
    public static final /* synthetic */ int k = 0;
    public long b;
    public long c;
    public long d;
    public int e;
    public Pair<Long, ? extends LandscapeScene> f = new Pair<>(0L, LandscapeScene.NONE);
    public FeedAction g = FeedAction.NONE;
    public int h;
    public long i;
    public Function2<? super String, ? super HashMap<String, String>, Unit> j;

    public final int Zk1() {
        long j = this.d;
        if (j != 0 && this.e == 1 && j == this.f.getFirst().longValue()) {
            return this.f.getSecond().getValue();
        }
        return LandscapeScene.NONE.getValue();
    }

    @JvmStatic
    public static final void cl1(long j) {
        long j2;
        C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
        if (c281190AtOLIZLLL != null) {
            c281190AtOLIZLLL.d = j;
        }
        C281190AtO c281190AtOLIZLLL2 = C281180AtN.LIZLLL();
        if (c281190AtOLIZLLL2 != null) {
            j2 = c281190AtOLIZLLL2.i;
        } else {
            j2 = 0;
        }
        if (j != 0 && j2 != 0 && j == j2) {
            C281180AtN.LIZJ(FeedAction.CONSUME);
        }
    }

    @JvmStatic
    public static final void al1(int i, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
        if (c281190AtOLIZLLL != null) {
            c281190AtOLIZLLL.bl1(i, method);
        }
    }

    public final void bl1(int i, String str) {
        if (!LiveLandscapeSlideConfig.isSettingExtEnable() && !C286110B3e.LIZ()) {
            return;
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("landscape_scene", String.valueOf(Zk1())), TuplesKt.to("duration", String.valueOf(i)), TuplesKt.to("method", str));
        Function2<? super String, ? super HashMap<String, String>, Unit> function2 = this.j;
        if (function2 != null) {
            function2.invoke("livesdk_landscape_live_duration", mapHashMapOf);
        }
    }
}
