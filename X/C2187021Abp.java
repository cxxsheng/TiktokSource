package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureColorModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureInfoModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Abp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187021Abp {
    public List<ProfileNaviUserConfigureModel> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends Effect> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final Map<String, Effect> LIZJ = new LinkedHashMap();

    public final List<List<String>> LIZJ() {
        ArrayList arrayList = new ArrayList();
        for (ProfileNaviUserConfigureModel config : this.LIZ) {
            Intrinsics.checkNotNullParameter(config, "config");
            ArrayList arrayList2 = new ArrayList();
            try {
                String config2 = config.getConfig();
                Intrinsics.checkNotNull(config2);
                JSONObject jSONObject = new JSONObject(config2);
                if (jSONObject.has("features")) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "features");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = (ProfileNaviFeatureInfoModel) new Gson().fromJson(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "info"), ProfileNaviFeatureInfoModel.class);
                        if (profileNaviFeatureInfoModel.getInspirationKey() != null) {
                            String inspirationKey = profileNaviFeatureInfoModel.getInspirationKey();
                            Intrinsics.checkNotNull(inspirationKey);
                            arrayList2.add(inspirationKey);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro33", "extconins16na", "java/lang/Exception", ProfileManager.VERSION);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final List<List<String>> LIZ() {
        ArrayList arrayList = new ArrayList();
        for (ProfileNaviUserConfigureModel config : this.LIZ) {
            Intrinsics.checkNotNullParameter(config, "config");
            ArrayList arrayList2 = new ArrayList();
            try {
                String config2 = config.getConfig();
                Intrinsics.checkNotNull(config2);
                JSONObject jSONObject = new JSONObject(config2);
                if (jSONObject.has("features")) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "features");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = (ProfileNaviFeatureInfoModel) new Gson().fromJson(JSONObjectProtectorUtils.getString(jSONObject2, "info"), ProfileNaviFeatureInfoModel.class);
                        String string = JSONObjectProtectorUtils.getString(jSONObject2, "category_key");
                        ProfileNaviFeatureColorModel color = profileNaviFeatureInfoModel.getColor();
                        ProfileNaviFeatureColorModel singleColor = profileNaviFeatureInfoModel.getSingleColor();
                        if (color != null) {
                            arrayList2.add(color.toEffectMsg(string));
                        } else if (singleColor != null) {
                            Intrinsics.checkNotNull(string);
                            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "hair", false, 2, (Object) null)) {
                                String effectMsg = singleColor.toEffectMsg("hair_color");
                                ProfileNaviFeatureColorModel gradientColor = profileNaviFeatureInfoModel.getGradientColor();
                                ProfileNaviFeatureColorModel streakColor = profileNaviFeatureInfoModel.getStreakColor();
                                if (gradientColor != null) {
                                    String effectMsg2 = gradientColor.toEffectMsg(null);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(effectMsg);
                                    sb.append("_gradient_");
                                    sb.append(effectMsg2);
                                    effectMsg = StringBuilderCache.release(sb);
                                } else if (streakColor != null) {
                                    String effectMsg3 = streakColor.toEffectMsg(null);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(effectMsg);
                                    sb2.append("_select_");
                                    sb2.append(effectMsg3);
                                    effectMsg = StringBuilderCache.release(sb2);
                                }
                                arrayList2.add(effectMsg);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro33", "extconcol", "java/lang/Exception", ProfileManager.VERSION);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1921640zzr> LIZIZ() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2187021Abp.LIZIZ():java.util.List");
    }
}
