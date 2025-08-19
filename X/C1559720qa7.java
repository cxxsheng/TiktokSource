package X;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.model.DeploymentsData;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qa7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559720qa7 {
    public static void LIZJ(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams, ReqType reqType) {
        C1559740qa9 c1559740qa9LIZIZ = C1559730qa8.LIZIZ(optionCheckUpdateParams, null, null, null);
        if (map != null && !map.isEmpty()) {
            new UpdateRequest(LIZ(map, optionCheckUpdateParams, reqType), c1559740qa9LIZIZ).LJFF();
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("request params can not be null or empty");
        if (optionCheckUpdateParams.getListener() != null) {
            optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, illegalArgumentException);
            throw illegalArgumentException;
        }
        throw illegalArgumentException;
    }

    public static RequestBodyUpdate LIZ(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams, ReqType reqType) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (optionCheckUpdateParams.getTag() != null && optionCheckUpdateParams.getTag().equals(GeckoFetcher.GECKO_SDK_INVOKE_SYNC_TAG)) {
            z = true;
        } else {
            z = false;
        }
        List<String> listLIZJ = C1560390qbC.LJIIIIZZ.LIZJ();
        String str = null;
        for (Map.Entry<String, CheckRequestParamModel> entry : map.entrySet()) {
            String key = entry.getKey();
            if (listLIZJ != null && listLIZJ.contains(key)) {
                z = true;
            }
            CheckRequestParamModel value = entry.getValue();
            ArrayList arrayList = new ArrayList();
            if (value.getTargetChannels() != null) {
                for (CheckRequestBodyModel.TargetChannel targetChannel : value.getTargetChannels()) {
                    if (!arrayList.contains(targetChannel.channelName)) {
                        arrayList.add(targetChannel.channelName);
                    }
                }
            }
            if (AppSettingsManager.inst().isInForbidRequestWhiteList(key, arrayList)) {
                z = true;
            }
            ArrayList arrayList2 = new ArrayList();
            String group = value.getGroup();
            if (!TextUtils.isEmpty(group) && !"default".equals(group)) {
                arrayList2.add(group);
                z = true;
            }
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                str = key;
            } else {
                concurrentHashMap.put(key, new DeploymentsData(arrayList2, arrayList));
            }
        }
        if (!TextUtils.isEmpty(str)) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("request params can not be null or empty");
            if (optionCheckUpdateParams.getListener() != null) {
                optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, illegalArgumentException);
                throw illegalArgumentException;
            }
            throw illegalArgumentException;
        }
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = AppSettingsManager.inst().getGeckoAppSettings();
        if (!z && geckoAppSettings != null && geckoAppSettings.LIZLLL()) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("no need to request");
            if (optionCheckUpdateParams.getListener() != null) {
                optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, illegalArgumentException2);
                throw illegalArgumentException2;
            }
            throw illegalArgumentException2;
        }
        RequestBodyUpdate requestBodyUpdate = new RequestBodyUpdate(reqType);
        requestBodyUpdate.setDeployments(concurrentHashMap);
        requestBodyUpdate.initCustom(new ArrayList(concurrentHashMap.keySet()), null, optionCheckUpdateParams);
        return requestBodyUpdate;
    }

    public static void LIZIZ(GeckoConfig geckoConfig, OptionCheckUpdateParams optionCheckUpdateParams, String str, Map map) {
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), new CheckRequestParamModel(str, (List) entry.getValue()));
            }
        } else {
            Iterator<String> it = geckoConfig.getAccessKeys().iterator();
            while (it.hasNext()) {
                map2.put(it.next(), new CheckRequestParamModel(str));
            }
        }
        new UpdateRequest(LIZ(map2, optionCheckUpdateParams, ReqType.NORMAL), C1559730qa8.LIZIZ(optionCheckUpdateParams, null, null, null)).LJFF();
    }
}
