package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.c2_loadmore.SmartC2LoadmoreConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19968412xr extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int l = 0;
    public boolean e;
    public SmartC2LoadmoreConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public long k;

    public C19968412xr() {
        super("smart_c2_loadmore");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public final boolean LJIILJJIL(SmartInputData smartInputData) {
        SmartC2LoadmoreConfig smartC2LoadmoreConfig;
        int i;
        if (!enable() || (smartC2LoadmoreConfig = this.f) == null) {
            return true;
        }
        int i2 = smartC2LoadmoreConfig.skipCount;
        if (i2 > 0 && (i = this.h) < i2) {
            this.h = i + 1;
            return true;
        }
        if (smartC2LoadmoreConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.j < smartC2LoadmoreConfig.runTimeGap) {
                return true;
            }
            this.j = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartC2LoadmoreConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return true;
            }
            this.i = false;
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        long jCurrentTimeMillis;
        SmartOutputData smartOutputDataRunSync = null;
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            boolean z = C20011013Bh.LIZ;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartOutputDataRunSync = smartService.runSync(smartInputData);
            }
            if (z) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runSync end cost:");
                sb.append(jCurrentTimeMillis2);
                sb.append(" result:");
                sb.append(smartOutputDataRunSync);
                sb.append(" extInputs:");
                sb.append(C199875132g.LJIIJ(smartInputData));
                StringBuilderCache.release(sb);
            }
        }
        return smartOutputDataRunSync;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        SmartC2LoadmoreConfig smartC2LoadmoreConfig;
        Aweme awemeLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "c2_feed_scroll_idel")) {
            SmartC2LoadmoreConfig smartC2LoadmoreConfig2 = this.f;
            if ((smartC2LoadmoreConfig2 != null && smartC2LoadmoreConfig2.getOpenForTrack()) || ((smartC2LoadmoreConfig = this.f) != null && smartC2LoadmoreConfig.getTriggerByDefault())) {
                String strLJIIIZ = null;
                if (c19948512ue != null) {
                    awemeLIZ = C19947612uV.LIZ(c19948512ue);
                    strLJIIIZ = c19948512ue.LJIIIZ("enterType");
                } else {
                    awemeLIZ = null;
                }
                runAsync(C199875132g.LJFF(awemeLIZ, strLJIIIZ), new SmartService.Callback() { // from class: X.12w3
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        C19968412xr c19968412xr = this.LIZ;
                        synchronized (c19968412xr.a) {
                            Iterator<InterfaceC19956812vz> it = c19968412xr.a.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                InterfaceC19956812vz next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LJIIZILJ(smartOutputData);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            long j2 = this.k;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12xt
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("runAsyncDelay end cost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" result:");
                            sb.append(smartOutputData);
                            sb.append(" extInputs:");
                            sb.append(C199875132g.LJIIJ(smartInputData));
                            StringBuilderCache.release(sb);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
