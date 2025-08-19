package X;

import Y.ACallableS431S0100000_44;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.xbridge.api.XRequestNetworkApi;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.18kX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21414618kX implements InterfaceC1506370pC4 {
    public final C0KYJ LIZ;
    public final XReadableMap LIZIZ;
    public final C0JYA LIZJ;
    public final InterfaceC964560b6B LIZLLL;
    public final TransmitHandler LJ;
    public String LJFF;
    public String LJI;
    public XReadableMap LJII;
    public XReadableMap LJIIIIZZ;
    public List<Header> LJIIIZ;
    public String LJIIJ;
    public final ACallableS431S0100000_44 LJIIJJI;
    public final ACallableS431S0100000_44 LJIIL;
    public final ACallableS431S0100000_44 LJIILIIL;
    public final ACallableS431S0100000_44 LJIILJJIL;
    public C803810VYi LJIILL;
    public final XRequestNetworkApi LJIILLIIL;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC1506370pC4
    public final void execute() {
        XReadableType type;
        String strValueOf;
        XDynamic xDynamic;
        XDynamic xDynamic2;
        C0KYJ c0kyj = this.LIZ;
        String str = c0kyj.LIZ;
        XReadableMap xReadableMapAsMap = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str = null;
        }
        this.LJFF = str;
        String str2 = c0kyj.LIZIZ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("method");
            str2 = null;
        }
        this.LJI = str2;
        this.LJII = c0kyj.LIZLLL;
        Object obj = c0kyj.LIZJ;
        boolean z = obj instanceof XDynamic;
        if (z && (xDynamic2 = (XDynamic) obj) != null) {
            type = xDynamic2.getType();
        } else {
            type = null;
        }
        if (type == XReadableType.Map) {
            if (z && (xDynamic = (XDynamic) obj) != null) {
                xReadableMapAsMap = xDynamic.asMap();
            }
            this.LJIIIIZZ = xReadableMapAsMap;
        }
        XReadableMap xReadableMap = c0kyj.LJ;
        if (xReadableMap != null) {
            this.LJIIIZ = new ArrayList();
            XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                XDynamic xDynamic3 = xReadableMap.get(strNextKey);
                int i = C523820KZl.LIZ[xDynamic3.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                strValueOf = "";
                            } else {
                                strValueOf = String.valueOf(xDynamic3.asBoolean());
                            }
                        } else {
                            strValueOf = xDynamic3.asString();
                        }
                    } else {
                        strValueOf = String.valueOf(xDynamic3.asDouble());
                    }
                } else {
                    strValueOf = String.valueOf(xDynamic3.asInt());
                }
                if (strValueOf.length() > 0) {
                    List<Header> list = this.LJIIIZ;
                    if (list != null) {
                        list.add(new Header(strNextKey, strValueOf));
                    }
                    if (StringsKt__StringsJVMKt.equals("content-type", strNextKey, true)) {
                        this.LJIIJ = strValueOf;
                    }
                }
            }
        }
        this.LJIILL = new C803810VYi();
        String str3 = this.LJI;
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1335458389:
                    if (lowerCase.equals("delete")) {
                        C1008460cEz.LIZIZ().LIZ(this.LJ, this.LJIILJJIL, 38);
                        break;
                    }
                    break;
                case 102230:
                    if (lowerCase.equals(FetchV3Method.METHOD_GET)) {
                        C1008460cEz.LIZIZ().LIZ(this.LJ, this.LJIIJJI, 35);
                        break;
                    }
                    break;
                case 111375:
                    if (lowerCase.equals("put")) {
                        C1008460cEz.LIZIZ().LIZ(this.LJ, this.LJIILIIL, 37);
                        break;
                    }
                    break;
                case 3446944:
                    if (lowerCase.equals("post")) {
                        C1008460cEz.LIZIZ().LIZ(this.LJ, this.LJIIL, 36);
                        break;
                    }
                    break;
            }
        }
    }

    public final String LIZIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            String name = header.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String lowerCase = name.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual("x-tt-logid", lowerCase)) {
                String value = header.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }
        }
        return "";
    }

    public final String LIZ(XReadableMap xReadableMap, String str) {
        Map<String, String> mapLIZ;
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        if (xReadableMap != null) {
            XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                XDynamic xDynamic = xReadableMap.get(strNextKey);
                int i = C523820KZl.LIZ[xReadableMap.getType(strNextKey).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                c1440650nU4.LIZLLL(strNextKey, String.valueOf(xDynamic.asBoolean()));
                            }
                        } else {
                            c1440650nU4.LIZLLL(strNextKey, xDynamic.asString());
                        }
                    } else {
                        c1440650nU4.LIZLLL(strNextKey, String.valueOf(xDynamic.asDouble()));
                    }
                } else {
                    c1440650nU4.LIZLLL(strNextKey, String.valueOf(xDynamic.asInt()));
                }
            }
        }
        C803810VYi c803810VYi = this.LJIILL;
        if (c803810VYi != null && (mapLIZ = c803810VYi.LIZ()) != null && (!mapLIZ.isEmpty())) {
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key.length() > 0 && value.length() > 0) {
                    c1440650nU4.LIZLLL(key, value);
                }
            }
        }
        List<C2376871HuM> list = c1440650nU4.LIZ;
        if (list != null && (!((ArrayList) list).isEmpty())) {
            Iterator<C2376871HuM> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.equals("request_tag_from", it.next().a, true)) {
                    break;
                }
            }
            c1440650nU4.LIZLLL("request_tag_from", "h5");
        } else {
            c1440650nU4.LIZLLL("request_tag_from", "h5");
        }
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        return strLJ;
    }

    public C21414618kX(C0KYJ mMsg, XReadableMap xReadableMap, C0JYA mInvoker, InterfaceC964560b6B interfaceC964560b6B) {
        Intrinsics.checkNotNullParameter(mMsg, "mMsg");
        Intrinsics.checkNotNullParameter(mInvoker, "mInvoker");
        this.LIZ = mMsg;
        this.LIZIZ = xReadableMap;
        this.LIZJ = mInvoker;
        this.LIZLLL = interfaceC964560b6B;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.18kY
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i == 35 || i == 36 || i == 38 || i == 37) {
                    Object obj = msg.obj;
                    if (obj == null) {
                        return true;
                    }
                    try {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        Map<String, ? extends Object> map = (Map) obj;
                        C21414618kX c21414618kX = this.a;
                        if (c21414618kX.LIZLLL != null) {
                            C964540b69 c964540b69 = new C964540b69(c21414618kX.LJIIIIZZ, c21414618kX.LJI, c21414618kX.LIZ(c21414618kX.LJII, c21414618kX.LJFF));
                            if (map.containsKey("response")) {
                                Object obj2 = map.get("response");
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                            }
                            c21414618kX.LIZLLL.LIZ(c964540b69);
                        }
                        this.a.LIZJ.LIZ(map);
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.n.XProxySendJsRequestHelper$1", "com_ss_android_ugc_aweme_xbridge_network_XProxySendJsRequestHelper$1_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
                return false;
            }
        });
        QmiHandler.setName2(transmitHandler, "XProxySendJsRequestHelper_<init>_mHandler");
        this.LJ = transmitHandler;
        this.LJIIJJI = new ACallableS431S0100000_44(this, 23);
        this.LJIIL = new ACallableS431S0100000_44(this, 21);
        this.LJIILIIL = new ACallableS431S0100000_44(this, 22);
        this.LJIILJJIL = new ACallableS431S0100000_44(this, 20);
        XRequestNetworkApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(XRequestNetworkApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LJIILLIIL = (XRequestNetworkApi) objCreate;
    }

    public static void LIZJ(int i, int i2, String str, Map map) {
        try {
            map.put("code", Integer.valueOf(i));
            map.put("httpCode", Integer.valueOf(i2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                linkedHashMap.put("errCode", Integer.valueOf(i2));
                linkedHashMap.put("message", str);
                linkedHashMap.put("prompts", "");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.n.xp", "seres1incompar2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            map.put("response", linkedHashMap);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.n.xp", "res1ertfroendwra1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
