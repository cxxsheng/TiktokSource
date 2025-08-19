package com.bytedance.android.ec.common.impl.entranceinfo;

import X.C0D2A;
import X.C337220D3t;
import X.C337230D3u;
import X.C348120De3;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class EntranceInfoService implements IEntranceInfoService {
    public Set<C337220D3t> LIZ = new LinkedHashSet();

    @Override // com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService
    public final String filterEntranceInfoInLocalTest(String str) {
        JSONObject jSONObjectLJFF;
        Iterator<String> itKeys;
        if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest() || !C0D2A.LIZIZ() || (jSONObjectLJFF = C348120De3.LJFF(str)) == null) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectLJFF2 = C348120De3.LJFF(str);
        if (jSONObjectLJFF2 != null && (itKeys = jSONObjectLJFF2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                HashSet<String> whiteList = ECSettingKeys.getENTRANCE_INFO_WHITE_LIST().getWhiteList();
                if (whiteList != null && !whiteList.contains(next)) {
                    Intrinsics.checkNotNull(next);
                    arrayList.add(next);
                    jSONObjectLJFF.remove(next);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ECLocalError eCLocalError = ECLocalError.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("entrance_info中字段不在白名单,已被过滤, ");
            sb.append(arrayList);
            eCLocalError.w("ENTRANCE_INFO_FILTER", StringBuilderCache.release(sb), null, null);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF);
    }

    @Override // com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService
    public final List<String> fetchFilteredEntranceInfo(List<String> entranceInfoList) throws JSONException {
        Intrinsics.checkNotNullParameter(entranceInfoList, "entranceInfoList");
        if (C0D2A.LIZIZ()) {
            HashSet<String> whiteList = ECSettingKeys.getENTRANCE_INFO_WHITE_LIST().getWhiteList();
            ArrayList arrayList = new ArrayList();
            if (whiteList != null && !whiteList.isEmpty()) {
                for (String str : entranceInfoList) {
                    if (!whiteList.contains(str)) {
                        arrayList.add(str);
                        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                            ECLocalError eCLocalError = ECLocalError.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("entrance_info 中 key值 ");
                            sb.append(str);
                            sb.append(" 不在白名单内");
                            ECLocalError.i$default(eCLocalError, "ENTRANCE_INFO_WHITE_LIST_FILTER", StringBuilderCache.release(sb), null, null, 12, null);
                        }
                    }
                }
                return arrayList;
            }
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("entrance_info"), "white list empty", null, 2, null);
            IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            if (iECMonitorService != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PushMessageHelper.ERROR_TYPE, "white_list_error");
                iECMonitorService.monitorEvent("ec_entrance_info_check_result", jSONObject, null, null);
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService
    public final IEntranceInfo initEntranceInfo(EntranceInfoScene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C337220D3t c337220D3tLIZ = C337230D3u.LIZ(scene, str);
        c337220D3tLIZ.LJI = new ALambdaS891S0100000_7(this, 4);
        return c337220D3tLIZ;
    }
}
