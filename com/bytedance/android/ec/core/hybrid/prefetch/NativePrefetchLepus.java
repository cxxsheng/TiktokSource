package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C0NHP;
import X.C613980Nvt;
import X.C614010Nvw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class NativePrefetchLepus extends NativePrefetch {
    public final Map<String, C613980Nvt> LJIIIZ = new LinkedHashMap();
    public Long LJIIJ;

    public interface SyncCallback {
        void fail(String str);

        void success(String str, boolean z);
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final void LJIILL() {
        super.LJIILL();
        this.LJIIJ = Long.valueOf(System.currentTimeMillis());
    }

    public final synchronized void LJJIII(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.LJIIIZ.remove(apiKey);
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LIZIZ(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        super.LIZIZ(apiKey);
        LJJIII(apiKey);
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final void LJIIJ(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        super.LJIIJ(apiKey);
        this.LJIIIZ.put(apiKey, new C613980Nvt(new C614010Nvw("", -999, ""), 13));
    }

    private final C0NHP LJII(String str) {
        C0NHP c0nhp;
        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(str);
        if (c613980Nvt == null || (c0nhp = c613980Nvt.LIZJ) == null) {
            c0nhp = new C0NHP(null, null, null, null, null, null, null, null, null, null);
        }
        c0nhp.LJI(this.LJIIJ);
        c0nhp.LJII(this.LJIIJ);
        return c0nhp;
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIILIIL(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        super.LJIILIIL(apiKey);
        C0NHP c0nhpLJII = LJII(apiKey);
        c0nhpLJII.LJFF(Long.valueOf(System.currentTimeMillis()));
        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
        if (c613980Nvt != null) {
            c613980Nvt.LIZJ = c0nhpLJII;
        }
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIILJJIL(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        super.LJIILJJIL(apiKey);
        C0NHP c0nhpLJII = LJII(apiKey);
        c0nhpLJII.LJIIIIZZ(Long.valueOf(System.currentTimeMillis()));
        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
        if (c613980Nvt != null) {
            c613980Nvt.LIZJ = c0nhpLJII;
        }
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIJJ(String apiKey, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        super.LJIJJ(apiKey, jSONObject);
        C0NHP c0nhpLJII = LJII(apiKey);
        c0nhpLJII.LJIIIIZZ = jSONObject;
        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
        if (c613980Nvt != null) {
            c613980Nvt.LIZJ = c0nhpLJII;
        }
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIJ(String str, String apiKey) {
        boolean z;
        NativePrefetchLepus nativePrefetchLepus;
        C613980Nvt c613980Nvt;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (str == null) {
            return;
        }
        NativePrefetchUtil.INSTANCE.getClass();
        if (!StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        NativePrefetch nativePrefetch = null;
        if (!z) {
            nativePrefetch = NativePrefetchUtil.LIZ.get(str);
        }
        if ((nativePrefetch instanceof NativePrefetchLepus) && (nativePrefetchLepus = (NativePrefetchLepus) nativePrefetch) != null && (c613980Nvt = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey)) != null) {
            this.LJIIIZ.put(apiKey, c613980Nvt);
        }
        super.LJIJ(str, apiKey);
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIJI(int i, String apiKey) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        super.LJIJI(i, apiKey);
        try {
            C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
            if (c613980Nvt != null) {
                C613980Nvt c613980Nvt2 = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
                if (c613980Nvt2 == null || (jSONObject = c613980Nvt2.LIZLLL) == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.putOpt("na_prefetch_config_from", Integer.valueOf(i));
                c613980Nvt.LIZLLL = jSONObject;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.NativePrefetchLepus", "setConfigFrom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIJJLI(C614010Nvw data, String apiKey) {
        SyncCallback syncCallback;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
        if (c613980Nvt != null && (syncCallback = c613980Nvt.LIZ) != null) {
            int i = data.LIZIZ;
            if (i != 1) {
                if (i == 2) {
                    syncCallback.fail("");
                }
            } else {
                syncCallback.success(data.LIZ, true);
            }
        } else {
            C613980Nvt c613980Nvt2 = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
            if (c613980Nvt2 != null) {
                c613980Nvt2.LIZIZ = data;
            }
        }
        C613980Nvt c613980Nvt3 = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
        if (c613980Nvt3 != null) {
            c613980Nvt3.LIZ = null;
        }
        super.LJIJJLI(data, apiKey);
    }

    @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
    public final synchronized void LJIL(String apiKey, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (jSONObject == null) {
            return;
        }
        try {
            C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
            if (c613980Nvt != null) {
                C613980Nvt c613980Nvt2 = (C613980Nvt) ((LinkedHashMap) this.LJIIIZ).get(apiKey);
                if (c613980Nvt2 == null || (jSONObject2 = c613980Nvt2.LIZLLL) == null) {
                    jSONObject2 = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.putOpt(next, jSONObject.opt(next));
                }
                c613980Nvt.LIZLLL = jSONObject2;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.NativePrefetchLepus", "setPrefetchExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        super.LJIL(apiKey, jSONObject);
    }
}
