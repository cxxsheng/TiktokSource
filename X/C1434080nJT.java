package X;

import Y.AComparatorS811S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0nJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434080nJT {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final SimpleDateFormat LIZLLL;
    public final List<String> LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final C1434070nJS LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0nJS] */
    public C1434080nJT(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        this.LJ = new ArrayList();
        SettingKey<C1433390nIM> settingKey = LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG;
        this.LJFF = settingKey.getValue().LJ();
        this.LJI = settingKey.getValue().LIZLLL();
        this.LJII = settingKey.getValue().LJFF();
        this.LJIIIIZZ = new InterfaceC1433650nIm() { // from class: X.0nJS
            @Override // X.InterfaceC1433670nIo
            public final void LLILLL(String str, Sticker sticker, String str2, float f) {
                C1433660nIn.LIZ(this, str, sticker, str2, f);
            }

            @Override // X.InterfaceC1433650nIm
            public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
                String resourceId;
                if (Intrinsics.areEqual(str, C1431860nFt.LJIIIIZZ) && map != null && map.containsKey("is_adjust_by_user") && sticker != null) {
                    C1434080nJT c1434080nJT = this.a;
                    c1434080nJT.LIZJ.put(sticker.getResourceId(), String.valueOf(System.currentTimeMillis()));
                    Map<String, String> map2 = c1434080nJT.LIZIZ;
                    String resourceId2 = sticker.getResourceId();
                    if (!sticker.isSubItem() || (resourceId = sticker.getParentResId()) == null) {
                        resourceId = sticker.getResourceId();
                    }
                    map2.put(resourceId2, resourceId);
                }
            }
        };
    }

    public final void LIZ(boolean z) {
        double dDoubleValue;
        long time;
        if (z || ((ArrayList) this.LJ).isEmpty()) {
            Map<String, Map<String, Double>> mapLIZ = InterfaceC1432320nGd.LIZ.LIZ(this.LIZ);
            Date date = new Date();
            int i = -this.LJFF;
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(6, i);
            Date time2 = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
            Intrinsics.checkNotNull(mapLIZ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Map<String, Double>> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                try {
                    Date date2 = this.LIZLLL.parse(key);
                    if (date2 != null) {
                        time = date2.getTime();
                    } else {
                        time = 0;
                    }
                    if (time > time2.getTime()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                } catch (ParseException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.liv545", "chlocrec", "java/text/ParseException", ProfileManager.VERSION);
                    ALogger.e("LiveBeautyItemLRUManager", "ParseException: " + key);
                }
            }
            C1436560nNT<Map<String, Map<String, Double>>> c1436560nNT = InterfaceC1432320nGd.LIZ;
            c1436560nNT.LIZJ(this.LIZ, linkedHashMap);
            ALogger.d("LiveBeautyItemLRUManager", "LocalRecord checked: " + linkedHashMap);
            final Map<String, String> mapLIZ2 = InterfaceC1432320nGd.LIZIZ.LIZ(this.LIZ);
            Map<String, Map<String, Double>> mapLIZ3 = c1436560nNT.LIZ(this.LIZ);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator<Map.Entry<String, Map<String, Double>>> it = mapLIZ3.entrySet().iterator();
            double dDoubleValue2 = 0.0d;
            while (it.hasNext()) {
                for (Map.Entry<String, Double> entry2 : it.next().getValue().entrySet()) {
                    String key2 = entry2.getKey();
                    Double d = (Double) linkedHashMap2.get(entry2.getKey());
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    Double value = entry2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    linkedHashMap2.put(key2, Double.valueOf(dDoubleValue + value.doubleValue()));
                    Double value2 = entry2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                    dDoubleValue2 += value2.doubleValue();
                }
            }
            ((ArrayList) this.LJ).clear();
            if (dDoubleValue2 >= this.LJII) {
                List<String> list = this.LJ;
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new AComparatorS811S0100000_30(new Function2<Map.Entry<String, Double>, Map.Entry<String, Double>, Integer>() { // from class: com.bytedance.android.live.effect.beauty.smallitem.LiveBeautyItemLRUManager$generateFrequentUseItemIDList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Integer invoke(Map.Entry<String, Double> entry3, Map.Entry<String, Double> entry4) {
                        long jLongValue;
                        Long longOrNull;
                        Long longOrNull2;
                        Map.Entry<String, Double> entry5 = entry3;
                        Map.Entry<String, Double> entry6 = entry4;
                        int iDoubleValue = (int) (entry6.getValue().doubleValue() - entry5.getValue().doubleValue());
                        if (iDoubleValue == 0) {
                            String str = mapLIZ2.get(entry6.getKey());
                            long jLongValue2 = 0;
                            if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                                jLongValue = longOrNull2.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            String str2 = mapLIZ2.get(entry5.getKey());
                            if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                                jLongValue2 = longOrNull.longValue();
                            }
                            iDoubleValue = (int) (jLongValue - jLongValue2);
                        }
                        return Integer.valueOf(iDoubleValue);
                    }
                }, 1));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it2 = listSortedWith.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((Map.Entry) it2.next()).getKey());
                }
                ((ArrayList) list).addAll(arrayList);
                ALogger.d("LiveBeautyItemLRUManager", new InterfaceC212618182j() { // from class: X.0nJU
                    @Override // X.InterfaceC212618182j
                    public final String generate() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FrequentUseItemIDList generated: ");
                        sb.append(this.LIZ.LJ);
                        return StringBuilderCache.release(sb);
                    }
                });
            }
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.LIZ).LIZ().LLLLLL(this.LJIIIIZZ);
    }
}
