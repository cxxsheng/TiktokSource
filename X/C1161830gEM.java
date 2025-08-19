package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.service.IContainerService;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.ab.IABService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161830gEM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        Object settingsByKey;
        ArrayList arrayList;
        Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
        IABService iABService = ABServiceManager.get(ILuckyDogSettingsService.class);
        if (!(iABService instanceof ILuckyDogSettingsService)) {
            iABService = null;
        }
        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) iABService;
        if (iLuckyDogCommonSettingsService != null) {
            settingsByKey = iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.remove_data");
        } else {
            settingsByKey = null;
        }
        if (settingsByKey instanceof String) {
            try {
                JSONArray jSONArray = new JSONArray((String) settingsByKey);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkExpressionValueIsNotNull(jSONObject, "this.getJSONObject(i)");
                    String type = jSONObject.optString("type");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
                    if (jSONArrayOptJSONArray != null) {
                        arrayList = new ArrayList();
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i2);
                            Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(i)");
                            arrayList.add(strOptString);
                        }
                    } else {
                        arrayList = null;
                    }
                    long jOptLong = jSONObject.optLong("version");
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(type, "type");
                            long jLIZ = sharePrefHelper.LIZ(-1L, LIZIZ(type, str));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key is:");
                            sb.append(str);
                            sb.append("&localVersion:");
                            sb.append(jLIZ);
                            sb.append("&version:");
                            sb.append(jOptLong);
                            LuckyDogLogger.d("FirstScreenDataCleanManager", StringBuilderCache.release(sb));
                            if (jLIZ < jOptLong) {
                                int iHashCode = type.hashCode();
                                if (iHashCode != -1672220236) {
                                    if (iHashCode != -1288666633) {
                                        if (iHashCode == 1871131410 && type.equals("cat_storage")) {
                                            IContainerService iContainerService = (IContainerService) UgServiceMgr.get(IContainerService.class);
                                            if (iContainerService != null) {
                                                iContainerService.removeStorageItem(str);
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("clean cat storage");
                                            sb2.append(str);
                                            LuckyDogLogger.d("FirstScreenDataCleanManager", StringBuilderCache.release(sb2));
                                        }
                                    } else if (type.equals("prefetch")) {
                                        LuckyDogApiConfigManager.INSTANCE.getClass();
                                        InterfaceC1161840gEN interfaceC1161840gEN = LuckyDogApiConfigManager.LJIJI;
                                        if (interfaceC1161840gEN != null) {
                                            interfaceC1161840gEN.LIZ(CollectionsKt__CollectionsJVMKt.listOf(str));
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("clean prefetch url:");
                                        sb3.append(str);
                                        LuckyDogLogger.d("FirstScreenDataCleanManager", StringBuilderCache.release(sb3));
                                    }
                                } else if (type.equals("x_storage") && appContext != null) {
                                    LuckyDogApiConfigManager.INSTANCE.getClass();
                                    InterfaceC1161840gEN interfaceC1161840gEN2 = LuckyDogApiConfigManager.LJIJI;
                                    if (interfaceC1161840gEN2 != null) {
                                        interfaceC1161840gEN2.LIZIZ(appContext, null, CollectionsKt__CollectionsJVMKt.listOf(str));
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("clean x storage");
                                    sb4.append(str);
                                    LuckyDogLogger.d("FirstScreenDataCleanManager", StringBuilderCache.release(sb4));
                                }
                            } else {
                                LuckyDogLogger.d("FirstScreenDataCleanManager", "local version >= server version,not need clean");
                            }
                            SharePrefHelper.getInstance().LIZLLL(jOptLong, LIZIZ(type, str));
                        }
                    }
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.man.FirstScreenDataCleanManager", "doClean", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("FirstScreenDataCleanManager", "remove data is not json array");
                return;
            }
        }
        LuckyDogLogger.e("FirstScreenDataCleanManager", "remove data is config error");
    }

    public static String LIZIZ(String str, String str2) {
        if (Intrinsics.areEqual(str, "prefetch")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(DigestUtils.md5Hex(str2));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }
}
