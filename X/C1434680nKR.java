package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434680nKR {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(JsonObject jsonObject) {
        String asString;
        JsonObject asJsonObject;
        JsonArray asJsonArray;
        Object objFromJson = null;
        try {
            JsonElement jsonElement = jsonObject.get("adjustment");
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            JsonElement jsonElement2 = new JsonParser().parse(asString);
            if (jsonElement2 != null) {
                asJsonObject = jsonElement2.getAsJsonObject();
            } else {
                asJsonObject = null;
            }
            if (asJsonObject == null) {
                asJsonArray = null;
            } else {
                asJsonArray = asJsonObject.getAsJsonArray("items");
            }
            objFromJson = GsonHelper.get().fromJson(asJsonArray, new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nKV
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ut.LiveStickerExtraHelper", "convertAVAdjustConfigList", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveEffectExtraHelper", th);
        }
        List list = (List) objFromJson;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public static List LIZIZ(String str) {
        boolean z;
        JsonObject asJsonObject;
        String asString;
        JsonObject asJsonObject2;
        JsonArray asJsonArray;
        JsonElement jsonElement;
        Object objFromJson = null;
        if (str != null) {
            try {
                boolean z2 = true;
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return new ArrayList();
                }
                JsonElement jsonElement2 = new JsonParser().parse(str);
                if (jsonElement2 != null) {
                    asJsonObject = jsonElement2.getAsJsonObject();
                } else {
                    asJsonObject = null;
                }
                if (asJsonObject != null && (jsonElement = asJsonObject.get("beautyConfig")) != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                if (asString != null && asString.length() != 0) {
                    z2 = false;
                }
                if (z2) {
                    return new ArrayList();
                }
                JsonElement jsonElement3 = new JsonParser().parse(asString);
                if (jsonElement3 != null) {
                    asJsonObject2 = jsonElement3.getAsJsonObject();
                } else {
                    asJsonObject2 = null;
                }
                if (asJsonObject2 == null) {
                    asJsonArray = null;
                } else {
                    asJsonArray = asJsonObject2.getAsJsonArray("items");
                }
                objFromJson = GsonHelper.get().fromJson(asJsonArray, new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nKW
                }.getType());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ut.LiveStickerExtraHelper", "con1tconli", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveEffectExtraHelper", th);
            }
        }
        List list = (List) objFromJson;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public static void LIZJ(Effect effect, Sticker stickerBean) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        try {
            String extra = effect.getExtra();
            if (extra != null && extra.length() != 0) {
                JsonObject asJsonObject = new JsonParser().parse(effect.getExtra()).getAsJsonObject();
                if (asJsonObject.has("MakeupType")) {
                    stickerBean.setStickerFeature(asJsonObject.get("MakeupType").getAsInt());
                }
                if (asJsonObject.has("beautyConfig")) {
                    List<C1434790nKc> list = (List) GsonHelper.get().fromJson(new JsonParser().parse(asJsonObject.get("beautyConfig").getAsString()).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nKX
                    }.getType());
                    Intrinsics.checkNotNull(list);
                    stickerBean.setComposerConfigList(list);
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        stickerBean.getUpdateKeys().add(((C1434790nKc) it.next()).LJFF());
                    }
                    return;
                }
                if (asJsonObject.has("filterconfig")) {
                    C1434780nKb c1434780nKb = (C1434780nKb) GsonHelper.get().fromJson(asJsonObject.get("filterconfig"), C1434780nKb.class);
                    stickerBean.setComposerConfigList(CollectionsKt__CollectionsJVMKt.listOf(new C1434790nKc("Filter_intensity", c1434780nKb.LIZ(), c1434780nKb.LIZJ(), c1434780nKb.LIZIZ())));
                    return;
                }
                if (asJsonObject.has("adjustment")) {
                    stickerBean.setComposerConfigList(LIZ(asJsonObject));
                    return;
                }
                if (asJsonObject.has("cameraConfig") && LiveEffectSettings.LIVE_EFFECT_ENABLE_INDEPENDENT_CAMERA_MOVEMENT_PANEL.getValue().booleanValue()) {
                    List<C1434790nKc> list2 = (List) GsonHelper.get().fromJson(new JsonParser().parse(asJsonObject.get("cameraConfig").getAsString()).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nKY
                    }.getType());
                    Intrinsics.checkNotNull(list2);
                    stickerBean.setComposerConfigList(list2);
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        stickerBean.getUpdateKeys().add(((C1434790nKc) it2.next()).LJFF());
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ut.LiveStickerExtraHelper", "hsma1itbeaef", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveEffectExtraHelper", th);
        }
    }
}
