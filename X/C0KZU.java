package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0KZU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C523540KYj a;
    public final /* synthetic */ XReadableMap b;
    public final /* synthetic */ C0KYJ c;
    public final /* synthetic */ XReadableMap d;
    public final /* synthetic */ XBridgePlatformType e;
    public final /* synthetic */ InterfaceC523570KYm f;
    public final /* synthetic */ XReadableMap g;
    public final /* synthetic */ boolean h;

    public C0KZU(C523540KYj c523540KYj, XReadableMap xReadableMap, C0KYJ c0kyj, XReadableMap xReadableMap2, XBridgePlatformType xBridgePlatformType, C523550KYk c523550KYk, XReadableMap xReadableMap3, boolean z) {
        this.a = c523540KYj;
        this.b = xReadableMap;
        this.c = c0kyj;
        this.d = xReadableMap2;
        this.e = xBridgePlatformType;
        this.f = c523550KYk;
        this.g = xReadableMap3;
        this.h = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        String str;
        String str2;
        JSONObject jSONObject;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        XReadableMap xReadableMap = this.b;
        if (xReadableMap != null) {
            XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
            str = null;
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                String strOptString = XCollectionsKt.optString(xReadableMap, strNextKey, "");
                if (strOptString.length() > 0) {
                    linkedHashMap.put(strNextKey, strOptString);
                    if (StringsKt__StringsJVMKt.equals("content-type", strNextKey, true)) {
                        str = strOptString;
                    }
                }
            }
        } else {
            str = null;
        }
        C523540KYj c523540KYj = this.a;
        String str3 = this.c.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str3 = null;
        }
        XReadableMap xReadableMap2 = this.d;
        XBridgePlatformType xBridgePlatformType = this.e;
        c523540KYj.getClass();
        C602802Gp c602802Gp = new C602802Gp(str3);
        if (xReadableMap2 != null) {
            XKeyIterator xKeyIteratorKeyIterator2 = xReadableMap2.keyIterator();
            while (xKeyIteratorKeyIterator2.hasNextKey()) {
                String strNextKey2 = xKeyIteratorKeyIterator2.nextKey();
                XDynamic xDynamic = xReadableMap2.get(strNextKey2);
                int i = C0KZT.LIZ[xDynamic.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                c602802Gp.LIZ(strNextKey2, String.valueOf(xDynamic.asBoolean()));
                            }
                        } else {
                            c602802Gp.LIZ(strNextKey2, xDynamic.asString());
                        }
                    } else {
                        c602802Gp.LIZ(strNextKey2, String.valueOf(xDynamic.asDouble()));
                    }
                } else {
                    c602802Gp.LIZ(strNextKey2, String.valueOf(xDynamic.asInt()));
                }
            }
        }
        if (xBridgePlatformType == XBridgePlatformType.WEB) {
            str2 = "h5";
        } else if (xBridgePlatformType == XBridgePlatformType.LYNX) {
            str2 = "lynx";
        } else {
            str2 = "";
        }
        c602802Gp.LIZ("request_tag_from", str2);
        String TAG = C523540KYj.c;
        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("build url is ");
        sb.append(c602802Gp.LIZIZ());
        StringBuilderCache.release(sb);
        C0KZV.LIZ(TAG);
        String strLIZIZ = c602802Gp.LIZIZ();
        C08DH c08dh = new C08DH() { // from class: X.0KZ2
            @Override // X.C08DH
            public final void LIZIZ(Integer num, Throwable th) {
                int iIntValue;
                InterfaceC523570KYm interfaceC523570KYm = this.LIZ.f;
                C0KZ1 c0kz1 = new C0KZ1();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -408;
                }
                c0kz1.LIZ = Integer.valueOf(iIntValue);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (num == null) {
                    num = -408;
                }
                linkedHashMap2.put("errCode", num);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                linkedHashMap2.put("message", message);
                linkedHashMap2.put("prompts", "");
                c0kz1.LIZJ = linkedHashMap2;
                interfaceC523570KYm.LIZ("", c0kz1);
            }

            @Override // X.C08DH
            public final void LIZ(JSONObject jSONObject2, String str4, LinkedHashMap<String, String> linkedHashMap2, Integer num, boolean z) {
                int iIntValue;
                InterfaceC523570KYm interfaceC523570KYm = this.LIZ.f;
                C0KZ1 c0kz1 = new C0KZ1();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                c0kz1.LIZ = Integer.valueOf(iIntValue);
                c0kz1.LIZIZ = linkedHashMap2;
                try {
                    String str5 = linkedHashMap2.get("x-tt-logid");
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkExpressionValueIsNotNull(itKeys, "body.keys()");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        Object obj = jSONObject2.get(key);
                        Intrinsics.checkExpressionValueIsNotNull(obj, "body.get(key)");
                        linkedHashMap3.put(key, obj);
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    linkedHashMap3.put("_Header_RequestID", str5);
                    c0kz1.LIZJ = linkedHashMap3;
                    if (z) {
                        c0kz1.LIZLLL = str4;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.XRequestMethod$handle$2$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    String TAG2 = C523540KYj.c;
                    Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
                    C0KZV.LIZIZ(TAG2);
                }
                interfaceC523570KYm.LIZIZ(c0kz1, "");
            }
        };
        String str4 = this.c.LIZIZ;
        if (str4 != null) {
            String lowerCase = str4.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.hashCode() == 3446944 && lowerCase.equals("post")) {
                XReadableMap xReadableMap3 = this.g;
                if (xReadableMap3 != null) {
                    jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap3);
                } else {
                    jSONObject = new JSONObject();
                }
                if (str == null) {
                    str = "application/x-www-form-urlencoded";
                }
                linkedHashMap.put("Content-Type", str);
                C1518530pVg c1518530pVg = C1518530pVg.LIZIZ;
                boolean z = this.h;
                c1518530pVg.getClass();
                C1518530pVg.LIZJ(strLIZIZ, linkedHashMap, str, jSONObject, c08dh, z);
                return;
            }
            C1561650qdE c1561650qdE = new C1561650qdE(strLIZIZ);
            c1561650qdE.LIZIZ = linkedHashMap;
            c1561650qdE.LIZJ = this.h;
            AbstractC1518490pVc abstractC1518490pVcLIZ = c1561650qdE.LIZ();
            C1518530pVg.LIZIZ.getClass();
            C1518530pVg.LIZ(abstractC1518490pVcLIZ, c08dh);
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("method");
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
