package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0bFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970460bFh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, String str, List list, Map map) {
        String str2;
        Integer numValueOf;
        if (j >= ImSocialEffectSetting.LIZ().LIZJ()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (!((ImSocialBaseData) entry.getValue()).isSuc()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ImSocialRequestType imSocialRequestType = (ImSocialRequestType) entry2.getKey();
                ImSocialBaseData imSocialBaseData = (ImSocialBaseData) entry2.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("name = ");
                sb.append(imSocialRequestType.name());
                sb.append(",  errorMsg =");
                sb.append(imSocialBaseData.getErrorMsg());
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("request_cost", String.valueOf(j));
        linkedHashMap2.put("status_code", String.valueOf(i));
        ImSocialRequestType imSocialRequestType2 = (ImSocialRequestType) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (imSocialRequestType2 != null) {
            numValueOf = Integer.valueOf(imSocialRequestType2.getValue());
        } else {
            numValueOf = null;
        }
        linkedHashMap2.put("request_type", String.valueOf(numValueOf));
        linkedHashMap2.put("is_over_time", str2);
        linkedHashMap2.put("error_msg", str);
        linkedHashMap2.put("detail_error_msg", arrayList.toString());
        String str3 = C1848800y6N.LIZ;
        C1866710yZG.LJFF("im_social_effect_interface", linkedHashMap2);
    }
}
