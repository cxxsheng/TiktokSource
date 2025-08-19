package com.bytedance.android.live.effect.utils;

import X.C1425000n4p;
import X.C1425170n56;
import X.C1431860nFt;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435700nM5;
import X.C1436810nNs;
import X.C1436820nNt;
import X.InterfaceC1425160n55;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433650nIm;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveAnchorBeautifyLogHelper implements InterfaceC1425160n55, InterfaceC1433650nIm {
    public final String a;
    public final String b;
    public final LiveEffectContextFactoryDelegate$Type c;
    public final CompositeDisposable d;
    public final HashMap<String, Disposable> e;
    public final HashMap<String, Disposable> f;
    public final HashMap<String, Disposable> g;
    public final HashMap<String, Long> h;
    public final HashMap<String, HashMap<String, Float>> i;
    public final HashMap<String, Sticker> j;
    public final HashMap<String, HashMap<String, String>> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5792m;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class AnchorBeautifyLogEventType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ AnchorBeautifyLogEventType[] $VALUES;
            public static final AnchorBeautifyLogEventType EFFECTIVE_USE;
            public static final AnchorBeautifyLogEventType SELECT;
            public static final AnchorBeautifyLogEventType USE_TIME;
            public final Map<String, String> keyMap;

            public static EnumEntries<AnchorBeautifyLogEventType> getEntries() {
                return $ENTRIES;
            }

            public final Map<String, String> getKeyMap() {
                return this.keyMap;
            }

            public static AnchorBeautifyLogEventType[] values() {
                return (AnchorBeautifyLogEventType[]) $VALUES.clone();
            }

            static {
                String str = C1431860nFt.LJIIIIZZ;
                String str2 = C1431860nFt.LIZ;
                String str3 = C1431860nFt.LJIIJ;
                AnchorBeautifyLogEventType anchorBeautifyLogEventType = new AnchorBeautifyLogEventType("SELECT", 0, MapsKt__MapsKt.mapOf(TuplesKt.to(str, "livesdk_beauty_select"), TuplesKt.to("livebody", "livesdk_anchor_beautybody_select"), TuplesKt.to(str2, "livesdk_filter_select"), TuplesKt.to(str3, "livesdk_makeup_select"), TuplesKt.to("live_adjustment", "livesdk_sound_image_set_tab_color_detail_param_select_click"), TuplesKt.to("live_camera_move", "livesdk_camera_movement_effect_click")));
                SELECT = anchorBeautifyLogEventType;
                AnchorBeautifyLogEventType anchorBeautifyLogEventType2 = new AnchorBeautifyLogEventType("EFFECTIVE_USE", 1, MapsKt__MapsKt.mapOf(TuplesKt.to(str, "livesdk_live_take_beauty_effective_use"), TuplesKt.to("livebody", "livesdk_anchor_beautybody_select_effective_use"), TuplesKt.to(str2, "livesdk_live_take_filter_effective_use"), TuplesKt.to(str3, "livesdk_makeup_effective_use"), TuplesKt.to("live_camera_move", "livesdk_camera_movement_effect_effective_use")));
                EFFECTIVE_USE = anchorBeautifyLogEventType2;
                AnchorBeautifyLogEventType anchorBeautifyLogEventType3 = new AnchorBeautifyLogEventType("USE_TIME", 2, MapsKt__MapsKt.mapOf(TuplesKt.to(str, "livesdk_beauty_use_time"), TuplesKt.to("livebody", "livesdk_beautybody_use_time"), TuplesKt.to(str2, "livesdk_filter_use_time"), TuplesKt.to(str3, "livesdk_makeup_use_time"), TuplesKt.to("live_camera_move", "livesdk_camera_movement_effect_use_time")));
                USE_TIME = anchorBeautifyLogEventType3;
                AnchorBeautifyLogEventType[] anchorBeautifyLogEventTypeArr = {anchorBeautifyLogEventType, anchorBeautifyLogEventType2, anchorBeautifyLogEventType3};
                $VALUES = anchorBeautifyLogEventTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(anchorBeautifyLogEventTypeArr);
            }

            public static AnchorBeautifyLogEventType valueOf(String str) {
                return (AnchorBeautifyLogEventType) Enum.valueOf(AnchorBeautifyLogEventType.class, str);
            }

            public AnchorBeautifyLogEventType(String str, int i, Map map) {
                this.keyMap = map;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class UseTimeTriggerType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ UseTimeTriggerType[] $VALUES;
            public static final UseTimeTriggerType ADD;
            public static final UseTimeTriggerType CHANGE_VALUE;
            public static final UseTimeTriggerType REMOVE;

            public static EnumEntries<UseTimeTriggerType> getEntries() {
                return $ENTRIES;
            }

            public static UseTimeTriggerType[] values() {
                return (UseTimeTriggerType[]) $VALUES.clone();
            }

            static {
                UseTimeTriggerType useTimeTriggerType = new UseTimeTriggerType("ADD", 0);
                ADD = useTimeTriggerType;
                UseTimeTriggerType useTimeTriggerType2 = new UseTimeTriggerType("REMOVE", 1);
                REMOVE = useTimeTriggerType2;
                UseTimeTriggerType useTimeTriggerType3 = new UseTimeTriggerType("CHANGE_VALUE", 2);
                CHANGE_VALUE = useTimeTriggerType3;
                UseTimeTriggerType[] useTimeTriggerTypeArr = {useTimeTriggerType, useTimeTriggerType2, useTimeTriggerType3};
                $VALUES = useTimeTriggerTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(useTimeTriggerTypeArr);
            }

            public static UseTimeTriggerType valueOf(String str) {
                return (UseTimeTriggerType) Enum.valueOf(UseTimeTriggerType.class, str);
            }

            public UseTimeTriggerType(String str, int i) {
            }
        }
    }

    @Override // X.InterfaceC1425160n55
    public final void LIZJ(String str, Sticker sticker, HashMap<String, String> map) {
    }

    @Override // X.InterfaceC1433670nIo
    public final void LLILLL(String str, Sticker sticker, String str2, float f) {
    }

    @Override // X.InterfaceC1435890nMO
    public final void onChange(boolean z, String str, Sticker sticker) {
    }

    public final boolean LJ() {
        String str = this.a;
        if (Intrinsics.areEqual(str, C1431860nFt.LJIIIIZZ)) {
            Boolean boolLIZ = InterfaceC1432320nGd.LIZLLL.LIZ(this.c);
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            return boolLIZ.booleanValue();
        }
        if (Intrinsics.areEqual(str, "livebody")) {
            Boolean boolLIZ2 = InterfaceC1432320nGd.LJIILLIIL.LIZ(this.c);
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
            return boolLIZ2.booleanValue();
        }
        return true;
    }

    public final void LJIIIZ() {
        this.l = LJ();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1436820nNt.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 845), 368)), this.d);
    }

    public final boolean LJFF(Sticker sticker) {
        List<C1434790nKc> composerConfigList = sticker.getComposerConfigList();
        if (composerConfigList.isEmpty()) {
            return false;
        }
        Iterator<C1434790nKc> it = composerConfigList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((ILiveEffectComposerManager) this.f5792m.getValue()).LLLZLL(sticker.getEffectId(), it.next().LJFF()), 0.0f)) {
                return false;
            }
        }
        return true;
    }

    public final HashMap<String, Float> LJII(Sticker sticker) {
        HashMap<String, Float> map = new HashMap<>();
        for (C1434790nKc c1434790nKc : sticker.getComposerConfigList()) {
            map.put(c1434790nKc.LJFF(), ((ILiveEffectComposerManager) this.f5792m.getValue()).LLLZLL(sticker.getEffectId(), c1434790nKc.LJFF()));
        }
        return map;
    }

    public final void LJI(boolean z) {
        Set<Map.Entry<String, Disposable>> setEntrySet = this.e.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            ((Disposable) ((Map.Entry) it.next()).getValue()).dispose();
        }
        this.e.clear();
        Set<Map.Entry<String, Disposable>> setEntrySet2 = this.f.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
        Iterator<T> it2 = setEntrySet2.iterator();
        while (it2.hasNext()) {
            ((Disposable) ((Map.Entry) it2.next()).getValue()).dispose();
        }
        this.f.clear();
        for (Map.Entry<String, Long> entry : this.h.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<String, Long> entry2 = entry;
            String key = entry2.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            Sticker sticker = this.j.get(key);
            HashMap<String, String> map = this.k.get(key);
            if (sticker != null) {
                String key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                LJIILIIL(key2, sticker, map);
            }
        }
        Set<Map.Entry<String, Disposable>> setEntrySet3 = this.g.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
        Iterator<T> it3 = setEntrySet3.iterator();
        while (it3.hasNext()) {
            ((Disposable) ((Map.Entry) it3.next()).getValue()).dispose();
        }
        this.h.clear();
        this.i.clear();
        if (z) {
            this.d.clear();
            this.j.clear();
            this.k.clear();
        }
    }

    @Override // X.InterfaceC1435890nMO
    public final void beforeAdd(String str, Sticker sticker) {
        C1425170n56.LIZ(this, str, sticker);
    }

    @Override // X.InterfaceC1425150n54
    public final void LIZ(List<C1435700nM5> sortList, Map<String, ? extends List<Sticker>> allStickerList) {
        Intrinsics.checkNotNullParameter(sortList, "sortList");
        Intrinsics.checkNotNullParameter(allStickerList, "allStickerList");
    }

    public final void LJIILJJIL(Companion.AnchorBeautifyLogEventType anchorBeautifyLogEventType, HashMap<String, String> map) {
        String str = anchorBeautifyLogEventType.getKeyMap().get(this.a);
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return;
        }
        C1425000n4p.LIZIZ(str, this.b, map);
    }

    public final HashMap<String, String> LJIIIIZZ(Sticker sticker, HashMap<String, String> map) {
        String str;
        HashMap<String, String> map2 = new HashMap<>();
        if (map != null && map.containsKey("is_restore")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_live_take_default", str);
        map2.put("effect_id", sticker.getEffectId());
        String name = sticker.getName();
        if (name == null) {
            name = "";
        }
        map2.put("effect_name", name);
        LIZLLL(map2, LJII(sticker), sticker);
        return map2;
    }

    public final void LJIILIIL(String str, Sticker sticker, HashMap<String, String> map) {
        long jLongValue;
        HashMap<String, String> mapLJIIIIZZ = LJIIIIZZ(sticker, map);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.h.get(str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mapLJIIIIZZ.put("use_time", String.valueOf((jCurrentTimeMillis - jLongValue) / 1000));
        HashMap<String, Float> map2 = this.i.get(str);
        if (map2 != null) {
            LIZLLL(mapLJIIIIZZ, map2, sticker);
        }
        LJIILJJIL(Companion.AnchorBeautifyLogEventType.USE_TIME, mapLJIIIIZZ);
    }

    public LiveAnchorBeautifyLogHelper(LiveEffectContextFactoryDelegate$Type type, String panel, String eventPage) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = panel;
        this.b = eventPage;
        this.c = type;
        this.d = new CompositeDisposable();
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new HashMap<>();
        this.k = new HashMap<>();
        this.l = true;
        this.f5792m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 562));
    }

    public final void LJIIJJI(String str, Sticker sticker, HashMap<String, String> map) {
        Disposable disposableRemove = this.e.remove(str);
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        if (LJ() && LJFF(sticker)) {
            HashMap<String, Disposable> map2 = this.e;
            Long value = LiveEffectSettings.LIVE_FACE_STICKER_EFFECTIVELY_USE_TIME.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            map2.put(str, Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, (LiveAnchorBeautifyLogHelper) sticker, (Sticker) map, (HashMap<String, String>) 31), 368)));
        }
    }

    public final void LJIIL(String str, Sticker sticker, HashMap<String, String> map) {
        Disposable disposableRemove = this.f.remove(str);
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        if (LJ() && LJFF(sticker)) {
            HashMap<String, Disposable> map2 = this.f;
            Long value = LiveEffectSettings.LIVE_BODY_BEAUTY_ADJUST_LOG_SQUASH_TIME.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            map2.put(str, Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, (LiveAnchorBeautifyLogHelper) sticker, (Sticker) map, (HashMap<String, String>) 32), 368)));
        }
    }

    public static void LIZLLL(HashMap map, HashMap map2, Sticker sticker) {
        String str;
        List<C1434790nKc> composerConfigList = sticker.getComposerConfigList();
        boolean zAreEqual = true;
        if (composerConfigList.size() == 1) {
            C1434790nKc c1434790nKc = (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) composerConfigList);
            if (c1434790nKc == null) {
                return;
            }
            Float f = (Float) map2.get(c1434790nKc.LJFF());
            float fLIZLLL = C1434810nKe.LIZLLL(c1434790nKc, c1434790nKc.LIZ());
            map.put("effect_value", String.valueOf(f));
            map.put("default_value", String.valueOf(fLIZLLL));
            zAreEqual = Intrinsics.areEqual(f, fLIZLLL);
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C1434790nKc c1434790nKc2 : composerConfigList) {
                Float f2 = (Float) map2.get(c1434790nKc2.LJFF());
                HashMap map3 = new HashMap();
                map3.put("type", c1434790nKc2.LJFF());
                map3.put("name", c1434790nKc2.LJ());
                map3.put("value", String.valueOf(f2));
                arrayList.add(map3);
                float fLIZLLL2 = C1434810nKe.LIZLLL(c1434790nKc2, c1434790nKc2.LIZ());
                HashMap map4 = new HashMap();
                map4.put("type", c1434790nKc2.LJFF());
                map4.put("name", c1434790nKc2.LJ());
                map4.put("value", String.valueOf(fLIZLLL2));
                arrayList2.add(map4);
                if (!Intrinsics.areEqual(f2, fLIZLLL2)) {
                    zAreEqual = false;
                }
            }
            map.put("effect_value", GsonProtectorUtils.toJson(GsonHelper.get(), arrayList));
            map.put("default_value", GsonProtectorUtils.toJson(GsonHelper.get(), arrayList2));
        }
        if (zAreEqual) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_default_value", str);
    }

    @Override // X.InterfaceC1425160n55
    public final void LIZIZ(Sticker sticker, String str, HashMap map, boolean z) {
        if (Intrinsics.areEqual(str, this.a)) {
            if ((map != null && map.containsKey("is_not_in_use")) || sticker == null) {
                return;
            }
            String effectId = sticker.getEffectId();
            if (z) {
                this.j.put(effectId, sticker);
                this.k.put(effectId, map);
                LJIIL(effectId, sticker, map);
                LJIIJJI(effectId, sticker, map);
                LJIIJ(effectId, sticker, map, Companion.UseTimeTriggerType.ADD, LJII(sticker));
                return;
            }
            this.j.remove(effectId);
            this.k.remove(effectId);
            Disposable disposableRemove = this.f.remove(effectId);
            if (disposableRemove != null) {
                disposableRemove.dispose();
            }
            Disposable disposableRemove2 = this.e.remove(effectId);
            if (disposableRemove2 != null) {
                disposableRemove2.dispose();
            }
            LJIIJ(effectId, sticker, map, Companion.UseTimeTriggerType.REMOVE, LJII(sticker));
        }
    }

    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        if (Intrinsics.areEqual(str, this.a)) {
            if ((map != null && map.containsKey("is_not_in_use")) || sticker == null) {
                return;
            }
            String effectId = sticker.getEffectId();
            this.j.put(effectId, sticker);
            this.k.put(effectId, map);
            LJIIL(effectId, sticker, map);
            LJIIJJI(effectId, sticker, map);
            LJIIJ(effectId, sticker, map, Companion.UseTimeTriggerType.CHANGE_VALUE, LJII(sticker));
        }
    }

    public final void LJIIJ(final String str, final Sticker sticker, final HashMap<String, String> map, Companion.UseTimeTriggerType useTimeTriggerType, final HashMap<String, Float> map2) {
        Disposable disposableRemove = this.g.remove(str);
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        int i = C1436810nNs.LIZ[useTimeTriggerType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                if (this.h.containsKey(str)) {
                    LJIILIIL(str, sticker, map);
                    this.h.remove(str);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Disposable> map3 = this.g;
        Long value = LiveEffectSettings.LIVE_BODY_BEAUTY_ADJUST_LOG_SQUASH_TIME.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        map3.put(str, Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.effect.utils.LiveAnchorBeautifyLogHelper$recordUseTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                if (this.this$0.h.containsKey(str)) {
                    this.this$0.LJIILIIL(str, sticker, map);
                    this.this$0.h.remove(str);
                }
                if (this.this$0.LJ() && this.this$0.LJFF(sticker)) {
                    this.this$0.h.put(str, Long.valueOf(jCurrentTimeMillis));
                    this.this$0.i.put(str, map2);
                }
                return Unit.INSTANCE;
            }
        }, 368)));
    }
}
