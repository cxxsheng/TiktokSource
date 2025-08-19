package X;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18QC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QC extends C18HZ implements StatefulMethod {
    public final Context d;
    public String e;
    public final String f;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public C18QC() {
        Locale locale;
        String str;
        String lowerCase;
        Activity topActivity = ActivityStack.getTopActivity();
        this.d = topActivity;
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            lowerCase = "RESTRICTED".toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            if (topActivity != null && ContextCompat.checkSelfPermission(topActivity, "android.permission.ACCESS_COARSE_LOCATION") != -1 && ContextCompat.checkSelfPermission(topActivity, "android.permission.ACCESS_FINE_LOCATION") != -1) {
                locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                str = "PERMITTED";
            } else {
                locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                str = "DENIED";
            }
            lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        this.f = lowerCase;
    }

    public final void LIZ(CompletionBlock<InterfaceC21299918Ha> completionBlock) {
        String str;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21299918Ha.class);
        InterfaceC21299918Ha interfaceC21299918Ha = (InterfaceC21299918Ha) xBaseModelCreateXModel;
        interfaceC21299918Ha.setCityCode("110000");
        interfaceC21299918Ha.setCityName("北京");
        InterfaceC1518390pVS interfaceC1518390pVS = (InterfaceC1518390pVS) XBridgeKTXKt.createXModel(InterfaceC1518390pVS.class);
        interfaceC1518390pVS.setStatus(this.f);
        interfaceC21299918Ha.setCheckPermission(interfaceC1518390pVS);
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            str = "distance";
        } else {
            str = "price";
        }
        interfaceC21299918Ha.setSortBy(str);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public final void LIZIZ(LocationResult locationResult, CompletionBlock<InterfaceC21299918Ha> completionBlock) {
        String str;
        if (locationResult == null) {
            LIZ(completionBlock);
            return;
        }
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21299918Ha.class);
        InterfaceC21299918Ha interfaceC21299918Ha = (InterfaceC21299918Ha) xBaseModelCreateXModel;
        interfaceC21299918Ha.setCityCode(locationResult.getCityCode());
        interfaceC21299918Ha.setCityName(locationResult.getCity());
        InterfaceC1518390pVS interfaceC1518390pVS = (InterfaceC1518390pVS) XBridgeKTXKt.createXModel(InterfaceC1518390pVS.class);
        interfaceC1518390pVS.setStatus(this.f);
        interfaceC21299918Ha.setCheckPermission(interfaceC1518390pVS);
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            str = "distance";
        } else {
            str = "price";
        }
        interfaceC21299918Ha.setSortBy(str);
        InterfaceC21300018Hb interfaceC21300018Hb = (InterfaceC21300018Hb) XBridgeKTXKt.createXModel(InterfaceC21300018Hb.class);
        interfaceC21300018Hb.setLatitude(String.valueOf(locationResult.getLatitude()));
        interfaceC21300018Hb.setLongitude(String.valueOf(locationResult.getLongitude()));
        interfaceC21300018Hb.setCityCode(locationResult.getCityCode());
        interfaceC21300018Hb.setCityName(locationResult.getCity());
        interfaceC21300018Hb.setRealCityName(locationResult.getCity());
        interfaceC21300018Hb.setPopSelect(0);
        interfaceC21299918Ha.setGetCurrentGCJLocation(interfaceC21300018Hb);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public final void LIZJ(C18HX params, final CompletionBlock<InterfaceC21299918Ha> callback) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        double dOptDouble;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.d == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context is null", null, 4, null);
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual((Object) params.getNeedForceLocate(), (Object) 1);
        Object objLIZIZ = C1523540pdl.LIZIZ(this.d, "ent_movie_city", this.e);
        if (objLIZIZ != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(objLIZIZ);
        } else {
            jSONObject = null;
        }
        Object objLIZIZ2 = C1523540pdl.LIZIZ(this.d, "ent_movie_gps_city", this.e);
        if (objLIZIZ2 != null) {
            jSONObject2 = FormatExtensionKtKt.toJSONObject(objLIZIZ2);
        } else {
            jSONObject2 = null;
        }
        double dOptDouble2 = 0.0d;
        if (jSONObject != null) {
            dOptDouble = jSONObject.optDouble("timeStamp", 0.0d);
        } else {
            dOptDouble = 0.0d;
        }
        if (jSONObject2 != null) {
            dOptDouble2 = jSONObject2.optDouble("timeStamp", 0.0d);
        }
        if ((jSONObject != null && (jSONObject2 == null || dOptDouble > dOptDouble2)) || (jSONObject = jSONObject2) != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21299918Ha.class);
            InterfaceC21299918Ha interfaceC21299918Ha = (InterfaceC21299918Ha) xBaseModelCreateXModel;
            interfaceC21299918Ha.setCityCode(jSONObject.optString("code", "110000"));
            interfaceC21299918Ha.setCityName(jSONObject.optString("name", "北京"));
            InterfaceC1518390pVS interfaceC1518390pVS = (InterfaceC1518390pVS) XBridgeKTXKt.createXModel(InterfaceC1518390pVS.class);
            interfaceC1518390pVS.setStatus(this.f);
            interfaceC21299918Ha.setCheckPermission(interfaceC1518390pVS);
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                str = "distance";
            } else {
                str = "price";
            }
            interfaceC21299918Ha.setSortBy(str);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            if (zAreEqual) {
                SimpleLocationHelper instance = companion.getINSTANCE();
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getMovieLocate_silent_forcelocate_true_nocache");
                tokenCertWith.auth("efno");
                instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.18QD
                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationSuccess(LocationResult locationResult) {
                        this.a.LIZIZ(locationResult, callback);
                    }

                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationError(LocationException locationException) {
                        Intrinsics.checkNotNullParameter(locationException, "locationException");
                        this.a.LIZ(callback);
                    }
                });
                return;
            }
            SimpleLocationHelper instance2 = companion.getINSTANCE();
            TokenCert tokenCertWith2 = TokenCert.Companion.with("bpea-getMovieLocate_jsb_getLocationFromCache");
            tokenCertWith2.auth("coyn");
            LIZIZ(instance2.getLocationFromCache(tokenCertWith2), callback);
            return;
        }
        LIZ(callback);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C18HX params = (C18HX) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = bridgeContext.getContainerID();
        LIZJ(params, callback);
    }
}
