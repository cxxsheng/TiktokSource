package X;

import Y.AObserverS256S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0hMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205440hMh extends BaseModule {
    public final AObserverS256S0100000_26 d = new AObserverS256S0100000_26(this, 63);

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        NextLiveData<Pair<AiCardClientDataHolder, AiStreamCommand>> nextLiveData;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && c0zhlB02.LIZIZ != null && (c0zhlB0 = B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) != null && (nextLiveData = searchAiStreamControlManageVMLIZ.k) != null) {
            nextLiveData.removeObserver(this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        NextLiveData<Pair<AiCardClientDataHolder, AiStreamCommand>> nextLiveData;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && (c0zhlB0 = B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) != null && (nextLiveData = searchAiStreamControlManageVMLIZ.k) != null) {
            nextLiveData.observe(fragment, this.d);
        }
    }

    public static Map I0(JsonObject jsonObject) {
        String asString;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        String asString6;
        JsonArray asJsonArray;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        String asString7;
        String asString8;
        String string;
        String asString9;
        String asString10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonElement jsonElement2 = jsonObject.get("enter_from");
        if (jsonElement2 != null && (asString10 = jsonElement2.getAsString()) != null) {
            linkedHashMap.put("enter_from", asString10);
        }
        JsonElement jsonElement3 = jsonObject.get("impr_id");
        if (jsonElement3 != null && (asString9 = jsonElement3.getAsString()) != null) {
            linkedHashMap.put("impr_id", asString9);
        }
        JsonElement jsonElement4 = jsonObject.get("log_pb");
        if (jsonElement4 != null && (string = jsonElement4.toString()) != null) {
            linkedHashMap.put("log_pb", string);
        }
        JsonElement jsonElement5 = jsonObject.get("sub_result");
        if (jsonElement5 != null && jsonElement5.isJsonArray() && (asJsonArray = jsonElement5.getAsJsonArray()) != null && asJsonArray.size() > 0 && (jsonElement = asJsonArray.get(0)) != null && jsonElement.isJsonObject() && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            JsonElement jsonElement6 = asJsonObject.get("list_result_type");
            String str = "";
            if (jsonElement6 == null || (asString7 = jsonElement6.getAsString()) == null) {
                asString7 = "";
            }
            linkedHashMap.put("list_result_type", asString7);
            JsonElement jsonElement7 = asJsonObject.get("list_item_id");
            if (jsonElement7 != null && (asString8 = jsonElement7.getAsString()) != null) {
                str = asString8;
            }
            linkedHashMap.put("list_item_id", str);
        }
        JsonElement jsonElement8 = jsonObject.get("token_type");
        if (jsonElement8 != null && (asString6 = jsonElement8.getAsString()) != null) {
            linkedHashMap.put("token_type", asString6);
        }
        JsonElement jsonElement9 = jsonObject.get("search_keyword");
        if (jsonElement9 != null && (asString5 = jsonElement9.getAsString()) != null) {
            linkedHashMap.put("search_keyword", asString5);
        }
        JsonElement jsonElement10 = jsonObject.get("search_id");
        if (jsonElement10 != null && (asString4 = jsonElement10.getAsString()) != null) {
            linkedHashMap.put("search_id", asString4);
        }
        JsonElement jsonElement11 = jsonObject.get("search_result_id");
        if (jsonElement11 != null && (asString3 = jsonElement11.getAsString()) != null) {
            linkedHashMap.put("search_result_id", asString3);
        }
        linkedHashMap.put("is_aladdin", ProfileManager.VERSION);
        linkedHashMap.put("rank", "0");
        JsonElement jsonElement12 = jsonObject.get("root_impr_id");
        if (jsonElement12 != null && (asString2 = jsonElement12.getAsString()) != null && asString2.length() != 0) {
            linkedHashMap.put("impr_id", asString2);
        }
        JsonElement jsonElement13 = jsonObject.get("root_search_id");
        if (jsonElement13 != null && (asString = jsonElement13.getAsString()) != null && asString.length() != 0 && asString != null) {
            linkedHashMap.put("search_id", asString);
        }
        return linkedHashMap;
    }
}
