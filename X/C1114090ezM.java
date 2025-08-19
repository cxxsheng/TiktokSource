package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.intelligentpopup.ConcentrationScoreExperiment;
import com.ss.android.ugc.aweme.intelligentpopup.compensatescene.FeedPanelScene;
import com.ss.android.ugc.aweme.intelligentpopup.compensatescene.ForegroundScene;
import com.ss.android.ugc.aweme.intelligentpopup.compensatescene.PageChangeScene;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114090ezM {
    public final Map<String, InterfaceC1114200ezX> LIZ = new LinkedHashMap();
    public final Map<String, AbstractC1103060ehZ> LIZIZ;
    public final Map<String, InterfaceC1101920efj<Boolean>> LIZJ;
    public final Keva LIZLLL;

    public C1114090ezM() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("intelligent_popup", 1);
        linkedHashMap.put("page_change", new PageChangeScene());
        linkedHashMap.put("foreground", new ForegroundScene());
        linkedHashMap.put("feed_panel", new FeedPanelScene());
        linkedHashMap.put("concentration", new AbstractC1103200ehn<Boolean>() { // from class: X.0ezY
            public C1114220ezZ LIZLLL;

            @Override // X.C1101930efk
            public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                super.LIZJ(observer);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [X.0ezZ] */
            @Override // X.C1101930efk
            public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                super.LIZ(observer);
                if (this.LIZLLL == null) {
                    this.LIZLLL = new InterfaceC19956812vz() { // from class: X.0ezZ
                        @Override // X.InterfaceC19956812vz
                        public final void LJIIZILJ(SmartOutputData smartOutputData) {
                            if (smartOutputData != null && smartOutputData.success()) {
                                Float value = smartOutputData.getValue();
                                float fFloatValue = ((Number) ConcentrationScoreExperiment.LIZ.getValue()).floatValue();
                                if (value != null) {
                                    C1114210ezY c1114210ezY = this.a;
                                    value.floatValue();
                                    if (value.floatValue() < fFloatValue) {
                                        c1114210ezY.LIZIZ(Boolean.TRUE);
                                    }
                                }
                            }
                        }
                    };
                    SmartService service = SmartServiceManager.Companion.instance().getService("smart_show_time_strategy");
                    if (service != null) {
                        service.LIZIZ(this.LIZLLL);
                    }
                }
            }
        });
    }

    public final boolean LIZ(String str) {
        int iIntValue;
        Integer numLIZ;
        Keva keva = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_compensate_");
        sb.append(str);
        if (DateUtils.LJI(keva.getLong(StringBuilderCache.release(sb), 0L), C1114080ezL.LIZ())) {
            InterfaceC1114110ezO interfaceC1114110ezOLIZ = C1114100ezN.LIZ(str);
            if (interfaceC1114110ezOLIZ != null && (numLIZ = interfaceC1114110ezOLIZ.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 3;
            }
            Keva keva2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("compensate_times_today_");
            sb2.append(str);
            if (keva2.getInt(StringBuilderCache.release(sb2), 0) >= iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ(String str) {
        Keva keva = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_compensate_");
        sb.append(str);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        long jLIZ = C1114080ezL.LIZ();
        if (DateUtils.LJI(j, jLIZ)) {
            Keva keva2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("compensate_times_today_");
            sb2.append(str);
            int i = keva2.getInt(StringBuilderCache.release(sb2), 0);
            Keva keva3 = this.LIZLLL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("compensate_times_today_");
            sb3.append(str);
            keva3.storeInt(StringBuilderCache.release(sb3), i + 1);
        } else {
            Keva keva4 = this.LIZLLL;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("compensate_times_today_");
            sb4.append(str);
            keva4.storeInt(StringBuilderCache.release(sb4), 1);
        }
        Keva keva5 = this.LIZLLL;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("last_compensate_");
        sb5.append(str);
        keva5.storeLong(StringBuilderCache.release(sb5), jLIZ);
    }
}
