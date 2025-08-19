package com.bytedance.android.gamecp.business.download.ai;

import X.C1884340z1h;
import X.C19607711gm;
import X.C19607811gn;
import Y.AConsumerS126S0100000_39;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS51S0301000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AiUserPortraitUtils {
    public static JSONObject LIZ;
    public static JSONObject LIZIZ;
    public static final Map<String, JSONObject> LIZJ = new LinkedHashMap();
    public static final Map<String, JSONObject> LIZLLL = new LinkedHashMap();
    public static JSONObject LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    static {
        C19607811gn c19607811gn = C19607811gn.LIZ;
        LJFF = c19607811gn.getValue().LJIIL();
        LJI = c19607811gn.getValue().LJIIIIZZ();
    }

    public static String LIZIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("user_id", "");
        String strOptString2 = jSONObject.optString("game_id", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append('-');
        sb.append(strOptString2);
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(int i, JSONObject jSONObject, JSONObject jSONObject2, Function1 function1) {
        GameCPLogger.LIZJ("explain_card_calculate_trigger_predict", "用户画像数据使用缓存数据 sense=" + i + " and " + jSONObject);
        try {
            jSONObject2.put("is_new_tag", ProfileManager.VERSION);
            jSONObject2.put("tag_data_new", jSONObject);
            function1.invoke(jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.ai.aiu", "hca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static Disposable LIZ(int i, JSONObject params, Function1 onSuccess, Function2 onFail) {
        boolean z;
        Object objCreateFailure;
        KeyPair keyPairGenKeyPair;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strLIZLLL;
        String str;
        String str2;
        String str3;
        String str4;
        PublicKey publicKey;
        byte[] encoded;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (1 == i) {
            z = true;
        } else {
            z = false;
        }
        String strEncodeToString = null;
        if (z) {
            if (LJFF && LJI) {
                JSONObject jSONObject = (JSONObject) ((LinkedHashMap) LIZLLL).get(LIZIZ(params));
                if (jSONObject != null) {
                    LIZJ(i, jSONObject, params, onSuccess);
                    return null;
                }
            } else {
                JSONObject jSONObject2 = LIZIZ;
                if (jSONObject2 != null) {
                    LIZJ(i, jSONObject2, params, onSuccess);
                    return null;
                }
            }
        } else if (2 == i) {
            JSONObject jSONObject3 = LIZ;
            if (jSONObject3 != null) {
                LIZJ(i, jSONObject3, params, onSuccess);
                return null;
            }
        } else if (3 == i) {
            JSONObject jSONObject4 = LJ;
            if (jSONObject4 != null) {
                LIZJ(i, jSONObject4, params, onSuccess);
                return null;
            }
        } else if (4 == i) {
            JSONObject jSONObject5 = (JSONObject) ((LinkedHashMap) LIZJ).get(LIZIZ(params));
            if (jSONObject5 != null) {
                LIZJ(i, jSONObject5, params, onSuccess);
                return null;
            }
        }
        try {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator.initialize(1024);
                keyPairGenKeyPair = keyPairGenerator.genKeyPair();
                if (keyPairGenKeyPair != null && (publicKey = keyPairGenKeyPair.getPublic()) != null && (encoded = publicKey.getEncoded()) != null) {
                    strEncodeToString = Base64.encodeToString(encoded, 2);
                }
            } catch (NoSuchAlgorithmException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.rs", "gersakpai2", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                keyPairGenKeyPair = null;
            }
            C19607811gn c19607811gn = C19607811gn.LIZ;
            if (c19607811gn.getValue().LJIIL() && 1 == i) {
                Object objOpt = params.opt("user_id");
                if (!(objOpt instanceof String) || (str3 = (String) objOpt) == null) {
                    str3 = "";
                }
                Object objOpt2 = params.opt("game_id");
                if (!(objOpt2 instanceof String) || (str4 = (String) objOpt2) == null) {
                    str4 = "";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("client_intelligence_user", str3);
                linkedHashMap.put("client_intelligence_game", str4);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap));
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            if (4 == i) {
                Object objOpt3 = params.opt("user_id");
                if (!(objOpt3 instanceof String) || (str = (String) objOpt3) == null) {
                    str = "";
                }
                Object objOpt4 = params.opt("game_id");
                if (!(objOpt4 instanceof String) || (str2 = (String) objOpt4) == null) {
                    str2 = "";
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("client_intelligence_user", str);
                linkedHashMap2.put("client_intelligence_game", str2);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2));
            }
            Lazy lazy = LiveBroadcastBaseClient.LIZ;
            GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(new ArrayList(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (1 == i) {
                strLIZLLL = c19607811gn.getValue().LIZLLL();
            } else if (2 == i) {
                strLIZLLL = C1884340z1h.LIZ.getValue().LIZ();
            } else if (3 == i) {
                strLIZLLL = C19607711gm.LIZ.getValue().LIZLLL();
            } else {
                strLIZLLL = null;
            }
            objCreateFailure = gamePromoteApi.fetchUserPortrait(strJoinToString$default, strLIZLLL, strEncodeToString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS51S0301000_39(keyPairGenKeyPair, (KeyPair) onSuccess, (Function1<? super JSONObject, Unit>) params, (JSONObject) i, 1), 19), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(onFail, (Function2<? super Integer, ? super String, Unit>) 42), 19));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.ai.aiu", "fetuspor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Disposable) objCreateFailure;
    }
}
