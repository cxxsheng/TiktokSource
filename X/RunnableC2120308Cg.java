package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final /* synthetic */ class RunnableC2120308Cg implements Runnable {
    public final /* synthetic */ C2120408Ch a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ String c;

    public /* synthetic */ RunnableC2120308Cg(C2120408Ch c2120408Ch, Map map, String str) {
        this.a = c2120408Ch;
        this.b = map;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map mapMutableMapOf;
        C2120408Ch this$0 = this.a;
        Map mapEmptyMap = this.b;
        String str = this.c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HunterContext hunterContext = this$0.LIZIZ.get();
            if (hunterContext == null) {
                mapMutableMapOf = MapsKt__MapsKt.emptyMap();
            } else {
                mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uri", hunterContext.LIZIZ.toString()));
            }
            linkedHashMap.putAll(mapMutableMapOf);
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            C2120408Ch.LIZIZ(str, new JSONObject(linkedHashMap));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ut.hun6", "log14", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
