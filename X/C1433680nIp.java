package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0nIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433680nIp {
    public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(C1431860nFt.LJIIIIZZ, C1431860nFt.LJIIIZ, C1431860nFt.LIZ, C1431860nFt.LJIIJ, "livebody", "live_camera_move");

    public final C1431630nFW LIZ(Sticker sticker) {
        int effect_type;
        int iIntValue;
        JsonObject jsonObject;
        JsonArray jsonArray;
        int i;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        JsonObject jsonObject2 = new JsonObject();
        List<C1435700nM5> listLLLLLZIL = iLiveEffectComposerManagerLIZ.LLLLLZIL();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : listLLLLLZIL) {
            C1435700nM5 c1435700nM5 = (C1435700nM5) obj;
            if (!LiveEffectSettings.LIVE_ANCHOR_EFFECT_PREVIEW_SCENE_BLACKLIST.getValue().contains(c1435700nM5.LIZ) && this.LIZ.contains(c1435700nM5.LIZ)) {
                arrayList4.add(obj);
            }
        }
        arrayList.addAll(arrayList4);
        C1435700nM5 c1435700nM52 = new C1435700nM5(C1431860nFt.LIZJ, sticker.getEffectId(), System.currentTimeMillis(), sticker.getResourceId(), sticker.getUnzipPath(), false, false);
        Effect effect = sticker.getEffect();
        if (effect != null) {
            effect_type = effect.getEffect_type();
        } else {
            effect_type = 0;
        }
        c1435700nM52.LJIILIIL = effect_type;
        arrayList.add(c1435700nM52);
        ArrayList arrayList5 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1435700nM5 c1435700nM53 = (C1435700nM5) next;
            int stickerFeature = sticker.getStickerFeature();
            String str = c1435700nM53.LIZ;
            if (!Intrinsics.areEqual(str, C1431860nFt.LJIIIIZZ) && !Intrinsics.areEqual(str, C1431860nFt.LJIIIZ)) {
                if (Intrinsics.areEqual(str, C1431860nFt.LIZ)) {
                    i = 1;
                } else if (Intrinsics.areEqual(str, C1431860nFt.LJIIJ)) {
                    i = 2;
                } else if (Intrinsics.areEqual(str, "livebody")) {
                    i = 16;
                } else if (Intrinsics.areEqual(str, "live_camera_move")) {
                    i = 128;
                } else {
                    i = 0;
                }
            } else {
                i = 4;
            }
            if ((stickerFeature & i) == 0 && (c1435700nM53.LJIIIZ || Intrinsics.areEqual(c1435700nM53.LIZIZ, sticker.getEffectId()))) {
                if (!Intrinsics.areEqual(c1435700nM53.LIZ, "beauty") || !InterfaceC1432320nGd.LIZLLL.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).booleanValue()) {
                    if (!Intrinsics.areEqual(c1435700nM53.LIZ, "livebody") || !InterfaceC1432320nGd.LJIILLIIL.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).booleanValue()) {
                        if (c1435700nM53.LJIIL == ILiveEffectComposerManager.EffectInstanceType.DEFAULT) {
                            arrayList5.add(next);
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            C1435700nM5 c1435700nM54 = (C1435700nM5) it2.next();
            arrayList2.add(c1435700nM54.LIZLLL);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(c1435700nM54.LIZIZ);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList3.add(Integer.valueOf(iIntValue));
            if (jsonObject2.has(c1435700nM54.LIZLLL)) {
                JsonElement jsonElement = jsonObject2.get(c1435700nM54.LIZLLL);
                Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonObject");
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = new JsonObject();
            }
            if (jsonObject.has("intensity_configs")) {
                JsonElement jsonElement2 = jsonObject.get("intensity_configs");
                Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type com.google.gson.JsonArray");
                jsonArray = (JsonArray) jsonElement2;
            } else {
                jsonArray = new JsonArray();
            }
            Iterator it3 = ((ArrayList) c1435700nM54.LJIIIIZZ).iterator();
            while (it3.hasNext()) {
                C1435850nMK c1435850nMK = (C1435850nMK) it3.next();
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("tag", c1435850nMK.LIZ);
                jsonObject3.addProperty("value", c1435850nMK.LIZIZ);
                jsonArray.add(jsonObject3);
            }
            jsonObject.remove("intensity_configs");
            jsonObject.add("intensity_configs", jsonArray);
            jsonObject.remove("tag_configs");
            jsonObject.addProperty("tag_configs", c1435700nM54.LJIIJJI);
            jsonObject2.remove(c1435700nM54.LIZLLL);
            jsonObject2.add(c1435700nM54.LIZLLL, jsonObject);
        }
        String string = jsonObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = new StringBuilder();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            String str2 = (String) it4.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = new StringBuilder();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            int iIntValue2 = ((Number) it5.next()).intValue();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(iIntValue2);
            sb4.append(',');
            sb3.append(StringBuilderCache.release(sb4));
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_STICKER_TRY_OUT_PARAMS, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LJIIIIZZ(sb.toString(), "pathList");
        c944660aa5LIZJ.LJIIIIZZ(sb3.toString(), "idList");
        c944660aa5LIZJ.LJIIIIZZ(string, "stickerConfig");
        c944660aa5LIZJ.LIZ().LIZ();
        return new C1431630nFW(arrayList2, arrayList3, string);
    }
}
