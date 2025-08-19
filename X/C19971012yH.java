package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.impl.brightness.SmartBrightnessConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19971012yH extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int l = 0;
    public boolean e;
    public SmartBrightnessConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public long k;

    public C19971012yH() {
        super("smart_brightness");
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
        SmartBrightnessConfig smartBrightnessConfig;
        int i;
        if (!enable() || (smartBrightnessConfig = this.f) == null) {
            return true;
        }
        int i2 = smartBrightnessConfig.skipCount;
        if (i2 > 0 && (i = this.h) < i2) {
            this.h = i + 1;
            return true;
        }
        if (smartBrightnessConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.j < smartBrightnessConfig.runTimeGap) {
                return true;
            }
            this.j = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartBrightnessConfig.getFilters();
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
        Object obj;
        SmartOutputData smartOutputDataRunSync = null;
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            boolean z = C20011013Bh.LIZ;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            Map<String, Object> map = smartInputData.LJ;
            if (map != null) {
                obj = ((HashMap) map).get("target_aid");
            } else {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                smartInputData.LJII = C19948912ui.LIZ(str);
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
        SmartBrightnessConfig smartBrightnessConfig;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "play_first_frame") && c19948512ue != null) {
            SmartBrightnessConfig smartBrightnessConfig2 = this.f;
            if ((smartBrightnessConfig2 != null && smartBrightnessConfig2.getOpenForTrack()) || ((smartBrightnessConfig = this.f) != null && smartBrightnessConfig.getTriggerByDefault())) {
                runAsync(C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType")), new SmartService.Callback() { // from class: X.12w1
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        C19971012yH c19971012yH = this.LIZ;
                        synchronized (c19971012yH.a) {
                            Iterator<InterfaceC19956812vz> it = c19971012yH.a.iterator();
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
        Object obj = null;
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            long j2 = this.k;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            Map<String, Object> map = smartInputData.LJ;
            if (map != null) {
                obj = ((HashMap) map).get("target_aid");
            }
            String str = (String) obj;
            if (str != null) {
                smartInputData.LJII = C19948912ui.LIZ(str);
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yG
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
