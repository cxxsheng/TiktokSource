package Y;

import X.C1C0R;
import X.C1F50;
import X.C1F5L;
import X.C1GAS;
import X.C1GAT;
import X.C1HO6;
import X.C2305221F4z;
import X.C937270aOA;
import X.InterfaceC462501kK;
import android.os.SystemClock;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class AOSubscribeS380S0200000_50 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C2305221F4z> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$3(AOSubscribeS380S0200000_50 aOSubscribeS380S0200000_50, ObservableEmitter observableEmitter) {
        C1HO6 c1ho6 = (C1HO6) aOSubscribeS380S0200000_50.l0;
        List list = (List) aOSubscribeS380S0200000_50.l1;
        c1ho6.getClass();
        C1GAS c1gas = new C1GAS(list, new C1GAT(c1ho6, observableEmitter));
        if (!c1gas.LIZ) {
            c1gas.LIZ = true;
            c1gas.LIZ();
        }
    }

    public static final void subscribe$0(AOSubscribeS380S0200000_50 aOSubscribeS380S0200000_50, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class);
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("data.common_info.extra.sjb_schema");
        final WebcastRedirectReportInfo webcastRedirectReportInfo = (WebcastRedirectReportInfo) aOSubscribeS380S0200000_50.l0;
        final C1F5L c1f5l = (C1F5L) aOSubscribeS380S0200000_50.l1;
        iMiddleWareHostContext.getUgSettingsByKey(0, listListOf, new InterfaceC462501kK() { // from class: X.1F5M
            @Override // X.InterfaceC462501kK
            public final void LIZ(Map<String, Object> map) {
                JSONObject jSONObject;
                long jLIZ;
                if (map != null) {
                    WebcastRedirectReportInfo webcastRedirectReportInfo2 = webcastRedirectReportInfo;
                    long j = jUptimeMillis;
                    ObservableEmitter<C2305221F4z> observableEmitter = emitter;
                    C1F5L c1f5l2 = c1f5l;
                    Object obj = ((LinkedHashMap) map).get("data.common_info.extra.sjb_schema");
                    if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
                        C1C0R c1c0r = new C1C0R(jSONObject, null);
                        if (c1c0r.LIZ() > 0) {
                            jLIZ = c1c0r.LIZ();
                        } else {
                            jLIZ = 180;
                        }
                        webcastRedirectReportInfo2.LIZ("ugsettings_source", "2");
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - j;
                        ((Map) webcastRedirectReportInfo2.LIZJ.getValue()).put("ugsettings_elapsed", Long.valueOf(jUptimeMillis2));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hit by async, elapsed ");
                        sb.append(jUptimeMillis2);
                        C937270aOA.LIZ("UGSettingsInterceptor", StringBuilderCache.release(sb));
                        C2305221F4z c2305221F4zLIZ = C1F50.LIZ(c1c0r, c1f5l2.LIZ, jLIZ, TimeUnit.SECONDS);
                        c1f5l2.LIZIZ = c2305221F4zLIZ;
                        observableEmitter.onNext(c2305221F4zLIZ);
                    }
                }
                emitter.onComplete();
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS380S0200000_50 aOSubscribeS380S0200000_50, ObservableEmitter emitter) {
        C2305221F4z c2305221F4z;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1F5L c1f5l = (C1F5L) aOSubscribeS380S0200000_50.l0;
        synchronized (c1f5l.LIZJ) {
            C2305221F4z c2305221F4z2 = c1f5l.LIZIZ;
            c2305221F4z = null;
            if (c2305221F4z2 != null) {
                if (c2305221F4z2.LIZIZ.LIZ()) {
                    c2305221F4z2 = null;
                }
                c2305221F4z = c2305221F4z2;
            }
        }
        if (c2305221F4z != null) {
            ((WebcastRedirectReportInfo) aOSubscribeS380S0200000_50.l1).LIZ("ugsettings_source", "0");
            C937270aOA.LIZ("UGSettingsInterceptor", "hit from cache");
            emitter.onNext(c2305221F4z);
        }
        emitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS380S0200000_50 aOSubscribeS380S0200000_50, ObservableEmitter emitter) {
        JSONObject jSONObject;
        long jLIZ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Object ugSettingsByKey = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUgSettingsByKey(0, "data.common_info.extra.sjb_schema");
        if ((ugSettingsByKey instanceof JSONObject) && (jSONObject = (JSONObject) ugSettingsByKey) != null) {
            WebcastRedirectReportInfo webcastRedirectReportInfo = (WebcastRedirectReportInfo) aOSubscribeS380S0200000_50.l0;
            C1F5L c1f5l = (C1F5L) aOSubscribeS380S0200000_50.l1;
            C1C0R c1c0r = new C1C0R(jSONObject, null);
            if (c1c0r.LIZ() > 0) {
                jLIZ = c1c0r.LIZ();
            } else {
                jLIZ = 180;
            }
            webcastRedirectReportInfo.LIZ("ugsettings_source", ProfileManager.VERSION);
            C937270aOA.LIZ("UGSettingsInterceptor", "hit by sync");
            C2305221F4z c2305221F4zLIZ = C1F50.LIZ(c1c0r, c1f5l.LIZ, jLIZ, TimeUnit.SECONDS);
            c1f5l.LIZIZ = c2305221F4zLIZ;
            emitter.onNext(c2305221F4zLIZ);
        }
        emitter.onComplete();
    }

    public AOSubscribeS380S0200000_50(C1HO6 c1ho6, List list, int i) {
        this.$t = i;
        this.l0 = c1ho6;
        this.l1 = list;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AOSubscribeS380S0200000_50(X.C1F5L r2, com.bytedance.android.live.schema.api.WebcastRedirectReportInfo r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 0: goto Le;
                case 1: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS380S0200000_50.<init>(X.1F5L, com.bytedance.android.live.schema.api.WebcastRedirectReportInfo, int):void");
    }
}
