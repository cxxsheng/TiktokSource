package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerInstances;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0llS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374550llS {
    public static final Keva LIZ = Keva.getRepo("info_sticker_keva");

    public static ArrayList LIZ() {
        boolean z;
        Type type = new TypeToken<ArrayList<InfoStickerItem>>() { // from class: X.0llT
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String string = LIZ.getString("lru_stickers", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(string, type);
                Intrinsics.checkNotNull(objFromJson);
                return (ArrayList) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.dat.inf95", "glrusti1", "java/lang/Exception", ProfileManager.VERSION);
                return new ArrayList();
            }
        }
        return new ArrayList();
    }

    public static void LIZIZ(InfoStickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayListLIZ = LIZ();
        if (arrayListLIZ.contains(item)) {
            arrayListLIZ.remove(item);
        } else if (arrayListLIZ.size() >= 8) {
            CollectionsKt__MutableCollectionsKt.removeLast(arrayListLIZ);
        }
        arrayListLIZ.add(0, item);
        LIZ.storeString("lru_stickers", GsonUtil.toJson(arrayListLIZ));
        InfoStickerEffect infoStickerEffect = item.getInfoStickerEffect();
        if (infoStickerEffect != null) {
            InfoStickerInstances.LIZ().LJIIL(C1379790ltu.LIZ(infoStickerEffect));
        }
    }
}
