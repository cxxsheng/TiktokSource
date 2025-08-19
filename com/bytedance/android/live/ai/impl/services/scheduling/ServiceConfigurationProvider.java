package com.bytedance.android.live.ai.impl.services.scheduling;

import X.C0UP7;
import X.C0UPA;
import X.C0UPE;
import X.C2359291HGy;
import X.C595602Dv;
import X.C638750Ouk;
import X.C785630Ul4;
import X.C912230Zjm;
import X.C913480Zln;
import X.C918510Ztu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ServiceConfigurationProvider {
    public Disposable LIZ;
    public final C638750Ouk LIZIZ = C595602Dv.LIZ.getValue();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConfigSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConfigSource[] $VALUES;
        public static final ConfigSource FALLBACK;
        public static final ConfigSource LOCAL;
        public static final ConfigSource REMOTE;

        public static EnumEntries<ConfigSource> getEntries() {
            return $ENTRIES;
        }

        public static ConfigSource[] values() {
            return (ConfigSource[]) $VALUES.clone();
        }

        static {
            ConfigSource configSource = new ConfigSource("LOCAL", 0);
            LOCAL = configSource;
            ConfigSource configSource2 = new ConfigSource("REMOTE", 1);
            REMOTE = configSource2;
            ConfigSource configSource3 = new ConfigSource("FALLBACK", 2);
            FALLBACK = configSource3;
            ConfigSource[] configSourceArr = {configSource, configSource2, configSource3};
            $VALUES = configSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(configSourceArr);
        }

        public static ConfigSource valueOf(String str) {
            return (ConfigSource) Enum.valueOf(ConfigSource.class, str);
        }

        public ConfigSource(String str, int i) {
        }
    }

    public static Map LIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_live_asr", Boolean.valueOf(C918510Ztu.LJJIJIIJI())), TuplesKt.to("live_anchor_ocr", Boolean.valueOf(C912230Zjm.LIZ())), TuplesKt.to("porn_live_demo", Boolean.valueOf(C785630Ul4.LIZ.getValue().LIZLLL())), TuplesKt.to("live_qr_code", Boolean.valueOf(C913480Zln.h)));
    }

    public static void LJFF(C0UP7 c0up7) {
        try {
            Map<String, Boolean> mapLIZ = LIZ();
            LIZJ(new C0UPE(mapLIZ, ConfigSource.LOCAL));
            c0up7.LIZ(mapLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.scheduling.ServiceConfigurationProvider", "provideLocalConfiguration", "java/lang/Exception", ProfileManager.VERSION);
            c0up7.LIZIZ(e);
        }
    }

    public static void LIZJ(C0UPE c0upe) {
        Collection<Boolean> collectionValues = c0upe.LIZ.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_ai_service_schedule", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", ProfileManager.VERSION), TuplesKt.to("source", c0upe.LIZIZ.name())), new Object[0]);
    }

    public static Map LJ(C0UPA c0upa) {
        boolean z;
        boolean z2;
        boolean z3;
        Pair[] pairArr = new Pair[4];
        boolean z4 = true;
        if (c0upa.LIZ() > 0 && C918510Ztu.LJJIJIIJI()) {
            z = true;
        } else {
            z = false;
        }
        pairArr[0] = TuplesKt.to("aweme_live_asr", Boolean.valueOf(z));
        if (c0upa.LIZJ() > 0 && C912230Zjm.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        pairArr[1] = TuplesKt.to("live_anchor_ocr", Boolean.valueOf(z2));
        if (c0upa.LIZIZ() > 0 && C785630Ul4.LIZ.getValue().LIZLLL()) {
            z3 = true;
        } else {
            z3 = false;
        }
        pairArr[2] = TuplesKt.to("porn_live_demo", Boolean.valueOf(z3));
        if (c0upa.LIZLLL() <= 0 || !C913480Zln.h) {
            z4 = false;
        }
        pairArr[3] = TuplesKt.to("live_qr_code", Boolean.valueOf(z4));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static void LIZIZ(Throwable th, final C0UP7 c0up7) {
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_ai_service_schedule", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "0"), TuplesKt.to("source", "remote"), TuplesKt.to("error", String.valueOf(th.getMessage()))), new Object[0]);
        LJFF(new C0UP7() { // from class: X.0UPD
            @Override // X.C0UP7
            public final void LIZ(Map<String, Boolean> enabledServices) {
                Intrinsics.checkNotNullParameter(enabledServices, "enabledServices");
                c0up7.LIZ(enabledServices);
            }

            @Override // X.C0UP7
            public final void LIZIZ(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                c0up7.LIZIZ(error);
            }
        });
    }

    public static void LIZLLL(C0UPA c0upa, C0UPE c0upe) {
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", ProfileManager.VERSION), TuplesKt.to("source", c0upe.LIZIZ.name()));
        mapHashMapOf.put("aweme_live_asr", String.valueOf(c0upa.LIZ()));
        mapHashMapOf.put("live_anchor_ocr", String.valueOf(c0upa.LIZJ()));
        mapHashMapOf.put("porn_live_demo", String.valueOf(c0upa.LIZIZ()));
        mapHashMapOf.put("live_qr_code", String.valueOf(c0upa.LIZLLL()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_ai_service_schedule", mapHashMapOf, new Object[0]);
        LIZJ(c0upe);
    }
}
