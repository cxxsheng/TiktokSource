package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0SUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726440SUt {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list) {
        String str;
        List<String> url_list;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EffectCategoryModel effectCategoryModel = (EffectCategoryModel) it.next();
                String name = effectCategoryModel.getName();
                String key = effectCategoryModel.getKey();
                UrlModel icon = effectCategoryModel.getIcon();
                if (icon != null && (url_list = icon.getUrl_list()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
                } else {
                    str = null;
                }
                arrayList.add(new C724320SMp(name, key, str));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZIZ(List list) {
        String strOptString;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Effect effect = (Effect) obj;
                ResourceItem resourceItem = new ResourceItem();
                resourceItem.setOrder(i);
                resourceItem.setName(effect.getName());
                resourceItem.setIcon((String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIcon_url().getUrl_list()));
                resourceItem.setPath(effect.getUnzipPath());
                resourceItem.setStickerType("info");
                resourceItem.setResourceId(effect.getEffect_id());
                String extra = effect.getExtra();
                String strRelease = null;
                if (extra != null && !TextUtils.isEmpty(extra)) {
                    JSONObject jSONObject = new JSONObject(extra);
                    strOptString = jSONObject.optString("resoureType");
                    String strOptString2 = jSONObject.optString("resourceType");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        strOptString = strOptString2;
                    }
                } else {
                    strOptString = null;
                }
                resourceItem.mask = strOptString;
                String extra2 = effect.getExtra();
                if (extra2 != null) {
                    strRelease = "";
                    if (!StringsKt__StringsKt.isBlank(extra2)) {
                        JSONObject jSONObject2 = new JSONObject(extra2);
                        String strOptString3 = jSONObject2.optString("prefix", "");
                        String strOptString4 = jSONObject2.optString("selected_icon", "");
                        Intrinsics.checkNotNull(strOptString4);
                        if (!StringsKt__StringsKt.isBlank(strOptString4)) {
                            Intrinsics.checkNotNull(strOptString3);
                            if (!StringsKt__StringsKt.isBlank(strOptString3)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strOptString3);
                                sb.append(strOptString4);
                                strRelease = StringBuilderCache.release(sb);
                            }
                        }
                    }
                }
                resourceItem.selectedIcon = strRelease;
                resourceItem.extra = effect.getExtra();
                String sdk_extra = effect.getSdk_extra();
                if ((!StringsKt__StringsKt.isBlank(sdk_extra)) && (jSONObjectOptJSONObject = new JSONObject(sdk_extra).optJSONObject("transition")) != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("isOverlap", false);
                } else {
                    zOptBoolean = false;
                }
                resourceItem.overlap = zOptBoolean;
                arrayList.add(resourceItem);
                i = i2;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
