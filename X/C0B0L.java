package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0101000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0B0L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0L {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final C280970At2 LIZLLL = new C280970At2();
    public final long LJ = System.currentTimeMillis();

    public final void LIZ(Function1 function1) {
        Pair[] pairArr = new Pair[3];
        String str = this.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        String str3 = this.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("enter_method", str2);
        pairArr[2] = TuplesKt.to("retry_time", String.valueOf(0));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        function1.invoke(mapMutableMapOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("simple_live_plugin_load", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.live.plugin.live.LivePluginLoadHelper", "com.ss.android.ugc.aweme.live.plugin.live.LivePluginLoadHelper", "sendEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    @Subscribe
    public final void onPluginCallback(C0B0M callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.getClass();
        if (C0B0M.LIZJ) {
            EventBusWrapper.unregister(this);
            this.LIZLLL.LIZ.postValue(C280900Asv.LIZ);
            LIZ(new ALambdaS890S0100000_6(this, 695));
        } else {
            if (C0B0M.LIZLLL) {
                C280970At2 c280970At2 = this.LIZLLL;
                final Throwable th = new Throwable();
                c280970At2.getClass();
                c280970At2.LIZ.postValue(new AbstractC280870Ass(th) { // from class: X.0Asu
                    public final Throwable LIZ;

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed(throwable=");
                        sb.append(this.LIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        Intrinsics.checkNotNullParameter(th, "throwable");
                        this.LIZ = th;
                    }
                });
                LIZ(new ALambdaS111S0101000_6(0, this, 10));
                return;
            }
            C280970At2 c280970At22 = this.LIZLLL;
            int i = C0B0M.LIZIZ;
            if (Intrinsics.areEqual(c280970At22.LIZ.getValue(), C280900Asv.LIZ)) {
                return;
            }
            c280970At22.LIZ.postValue(new C280880Ast(i));
        }
    }
}
