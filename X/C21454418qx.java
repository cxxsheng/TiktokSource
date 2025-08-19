package X;

import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.utils.ToolUtils;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21454418qx {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Map<String, String> queryMap, ExcitingAdParamsModel excitingAdParamsModel) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        if (excitingAdParamsModel != null) {
            queryMap.put("ad_from", excitingAdParamsModel.getAdFrom());
            queryMap.put("creator_id", excitingAdParamsModel.getCreatorId());
            if (excitingAdParamsModel.getBannerType() != -1) {
                queryMap.put("banner_type", String.valueOf(excitingAdParamsModel.getBannerType()));
            }
            if (excitingAdParamsModel.getRitIdentity() > 0) {
                queryMap.put("rit_identity", String.valueOf(excitingAdParamsModel.getRitIdentity()));
            }
            queryMap.put("ad_count", String.valueOf(Math.max(excitingAdParamsModel.getRequestDataCount(), 1)));
            queryMap.put("gid", excitingAdParamsModel.getGroupId());
            JSONObject extraJsonObject = ToolUtils.getExtraJsonObject(excitingAdParamsModel.getMpParamsDataMap());
            if (extraJsonObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extraJsonObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            queryMap.put("mp_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e4  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(java.util.Map<java.lang.String, java.lang.String> r38, com.ss.android.excitingvideo.model.BaseRequestModel r39) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21454418qx.LIZIZ(java.util.Map, com.ss.android.excitingvideo.model.BaseRequestModel):void");
    }
}
