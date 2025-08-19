package X;

import com.GlobalProxyLancet;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.conv.dto.CanEvaluateResp;
import com.ss.android.ecom.pigeon.conv.dto.CommentConversationReqParams;
import com.ss.android.ecom.pigeon.conv.dto.CommentResult;
import com.ss.android.ecom.pigeon.conv.dto.LinkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0edm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100710edm extends C1099670ec6 {
    public final InterfaceC1100920ee7 LIZLLL;

    public final void LJI(String pigeonBizType, final IOperationCallback<? super LinkInfo> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(this.LIZLLL.LJFF(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), new IOperationCallback<BizResponse>() { // from class: X.0edr
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                String strOptString;
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZ = data.LIZ();
                String str = "";
                if (jSONObjectLIZ == null) {
                    IOperationCallback<LinkInfo> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                IOperationCallback<LinkInfo> iOperationCallback2 = callback;
                String strOptString2 = jSONObjectLIZ.optString("token");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "obj.optString(\"token\")");
                Boolean boolValueOf = Boolean.valueOf(jSONObjectLIZ.optBoolean("isFusionUser"));
                Boolean boolValueOf2 = Boolean.valueOf(jSONObjectLIZ.optBoolean("isImChainUser"));
                JSONObject jSONObjectLIZ2 = data.LIZ();
                if (jSONObjectLIZ2 != null && (strOptString = jSONObjectLIZ2.optString("pigeon_sign")) != null) {
                    str = strOptString;
                }
                iOperationCallback2.onSuccess(new LinkInfo(strOptString2, boolValueOf, boolValueOf2, str));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100710edm(String host, C1099470ebm path, InterfaceC1100100ecn netDepend) {
        super(netDepend, host);
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(netDepend, "netDepend");
        this.LIZLLL = path;
    }

    public final void LJII(CommentConversationReqParams reqParams, boolean z, final IOperationCallback<? super CommentResult> callback) throws JSONException {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            strLIZJ = this.LIZLLL.LJ();
        } else {
            strLIZJ = this.LIZLLL.LIZJ();
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", reqParams.getPigeonBizType()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizConversationId", reqParams.getBizConversationId());
        jSONObject.put("stars", reqParams.getStar());
        jSONObject.put("talkId", reqParams.getTalkId());
        jSONObject.put("pigeonCid", reqParams.getPigeonCid());
        jSONObject.put("commentTag", reqParams.getCommentTag());
        jSONObject.put("message_id", reqParams.getServerMessageId());
        jSONObject.put("remark", reqParams.getRemark());
        jSONObject.put("bizCommentExt", reqParams.getBizCommentExt());
        Iterator<T> it = reqParams.LJIIIZ.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            jSONObject.put((String) pair.getFirst(), pair.getSecond());
        }
        LJFF(strLIZJ, mapMutableMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0edz
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                Object objOpt;
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                IOperationCallback<CommentResult> iOperationCallback = callback;
                CommentResult commentResult = new CommentResult();
                JSONObject jSONObjectLIZ = data.LIZ();
                if (jSONObjectLIZ != null && (objOpt = jSONObjectLIZ.opt("successTips")) != null && !Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    commentResult.LIZ = objOpt.toString();
                }
                iOperationCallback.onSuccess(commentResult);
            }
        });
    }

    public final void LJIIIIZZ(String pigeonBizType, final String bizConId, String str, final IOperationCallback<? super CanEvaluateResp> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(bizConId, "bizConId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZIZ = this.LIZLLL.LIZIZ();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizConversationId", bizConId);
        if (str != null && str.length() != 0) {
            jSONObject.put("commentType", str);
        }
        LJFF(strLIZIZ, mapMutableMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0eeM
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            public static Map LIZ(JSONObject jSONObject2) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (jSONObject2 != null && jSONObject2.names() != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(key);
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                arrayList.add(strOptString);
                            }
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            linkedHashMap.put(key, arrayList);
                        }
                    }
                }
                return linkedHashMap;
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                String strOptString;
                String strOptString2;
                boolean zOptBoolean;
                String strOptString3;
                JSONObject jSONObjectOptJSONObject;
                String strOptString4;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                IOperationCallback<CanEvaluateResp> iOperationCallback = callback;
                CanEvaluateResp canEvaluateResp = new CanEvaluateResp();
                String str2 = bizConId;
                JSONObject jSONObjectLIZ = data.LIZ();
                JSONObject jSONObjectOptJSONObject2 = null;
                if (jSONObjectLIZ != null) {
                    strOptString = jSONObjectLIZ.optString("pigeonCid");
                } else {
                    strOptString = null;
                }
                String str3 = "";
                if (strOptString == null) {
                    strOptString = "";
                }
                canEvaluateResp.setPigeonCid(strOptString);
                canEvaluateResp.setBizConversationId(str2);
                if (jSONObjectLIZ == null || (strOptString2 = jSONObjectLIZ.optString("talkId")) == null) {
                    strOptString2 = "";
                }
                canEvaluateResp.setTalkId(strOptString2);
                if (jSONObjectLIZ != null) {
                    zOptBoolean = jSONObjectLIZ.optBoolean("canComment");
                } else {
                    zOptBoolean = false;
                }
                canEvaluateResp.setCanComment(zOptBoolean);
                if (jSONObjectLIZ == null || (strOptString3 = jSONObjectLIZ.optString("tips")) == null) {
                    strOptString3 = "";
                }
                canEvaluateResp.setTips(strOptString3);
                if (jSONObjectLIZ != null) {
                    jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("csTags");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                canEvaluateResp.setCsTags(LIZ(jSONObjectOptJSONObject));
                if (jSONObjectLIZ != null) {
                    jSONObjectOptJSONObject2 = jSONObjectLIZ.optJSONObject("robotTags");
                }
                canEvaluateResp.setRobotTags(LIZ(jSONObjectOptJSONObject2));
                if (jSONObjectLIZ == null || (strOptString4 = jSONObjectLIZ.optString("commentType")) == null) {
                    strOptString4 = "";
                }
                canEvaluateResp.setCommentType(strOptString4);
                if (jSONObjectLIZ == null || (strOptString5 = jSONObjectLIZ.optString("render_type")) == null) {
                    strOptString5 = "";
                }
                canEvaluateResp.LIZJ(strOptString5);
                if (jSONObjectLIZ == null || (strOptString6 = jSONObjectLIZ.optString("render_schema")) == null) {
                    strOptString6 = "";
                }
                canEvaluateResp.LIZIZ(strOptString6);
                if (jSONObjectLIZ != null && (strOptString7 = jSONObjectLIZ.optString("render_content_json")) != null) {
                    str3 = strOptString7;
                }
                canEvaluateResp.LIZ(str3);
                if (jSONObjectLIZ != null) {
                    jSONObjectLIZ.optInt("priority");
                }
                iOperationCallback.onSuccess(canEvaluateResp);
            }
        });
    }

    public final void LJIIIZ(String pigeonBizType, String str, String str2, Map<String, String> ext, JSONObject jSONObject, final IOperationCallback<? super Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZ = this.LIZLLL.LIZ();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("bizConversationId", str);
        jSONObject2.put("shopId", str2);
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry entry : ((LinkedHashMap) ext).entrySet()) {
            jSONObject3.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject2.put("msgExtParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        if (jSONObject != null) {
            jSONObject2.put("extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        LJFF(strLIZ, mapMutableMapOf, jSONObject2, new IOperationCallback<BizResponse>() { // from class: X.0ebA
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                callback.onSuccess(Unit.INSTANCE);
            }
        });
    }
}
