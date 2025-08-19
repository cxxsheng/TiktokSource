package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.rifle.lynx.RifleAdLiteBridgeRegistry;
import com.bytedance.android.ad.rifle.lynx.RifleAdLynxBridgeModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatform;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatform;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0pEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1508090pEq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RifleAdLynxBridgeModule a;
    public final /* synthetic */ ReadableMap b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Callback d;

    public RunnableC1508090pEq(RifleAdLynxBridgeModule rifleAdLynxBridgeModule, ReadableMap readableMap, String str, Callback callback) {
        this.a = rifleAdLynxBridgeModule;
        this.b = readableMap;
        this.c = str;
        this.d = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.Map] */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InstantiationException {
        HashMap<String, Object> hashMap;
        XBridgeMethod xBridgeMethodProvideMethod;
        XReadableMap xReadableMapCreateXReadableMap;
        try {
            hashMap = this.b.toHashMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.ly.RifleAdLynxBridgeModule$call$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (hashMap != null) {
            Object obj = hashMap.get("data");
            if (!(obj instanceof Map)) {
                obj = null;
            }
            ?? r1 = (Map) obj;
            if (r1 != 0) {
                hashMap = r1;
            }
        } else {
            hashMap = null;
        }
        RifleAdLiteBridgeRegistry bridgeRegistry = this.a.getBridgeRegistry();
        if (bridgeRegistry != null && (xBridgeMethodProvideMethod = bridgeRegistry.provideMethod(XBridgePlatformType.LYNX, this.c, this.a.contextProvider)) != null) {
            XBridgePlatform platform = XBridge.INSTANCE.getPlatform(LynxPlatform.class);
            if (platform == null || (xReadableMapCreateXReadableMap = platform.createXReadableMap(hashMap)) == null) {
                xReadableMapCreateXReadableMap = new XReadableMap() { // from class: X.0pDw
                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final XReadableArray getArray(String str) {
                        return null;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final boolean getBoolean(String str) {
                        return false;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final double getDouble(String str) {
                        return 0.0d;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final int getInt(String str) {
                        return 0;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final XReadableMap getMap(String str) {
                        return null;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final String getString(String str) {
                        return "";
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final boolean hasKey(String str) {
                        return false;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final boolean isNull(String str) {
                        return true;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final XKeyIterator keyIterator() {
                        return new XKeyIterator() { // from class: X.0pDx
                            @Override // com.bytedance.ies.xbridge.XKeyIterator
                            public final boolean hasNextKey() {
                                return false;
                            }

                            @Override // com.bytedance.ies.xbridge.XKeyIterator
                            public final String nextKey() {
                                return "";
                            }
                        };
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final Map<String, Object> toMap() {
                        return MapsKt__MapsKt.emptyMap();
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final XReadableType getType(String str) {
                        return XReadableType.Null;
                    }

                    @Override // com.bytedance.ies.xbridge.XReadableMap
                    public final XDynamic get(String str) {
                        return new XDynamic() { // from class: X.0pDv
                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final XReadableArray asArray() {
                                return null;
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final boolean asBoolean() {
                                return false;
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final double asDouble() {
                                return 0.0d;
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final int asInt() {
                                return 0;
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final XReadableMap asMap() {
                                return null;
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final String asString() {
                                return "";
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final boolean isNull() {
                                return false;
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final void recycle() {
                            }

                            @Override // com.bytedance.ies.xbridge.XDynamic
                            public final XReadableType getType() {
                                return XReadableType.Null;
                            }
                        };
                    }
                };
            }
            xBridgeMethodProvideMethod.handle(xReadableMapCreateXReadableMap, new XBridgeMethod.Callback() { // from class: X.0pEr
                @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                public final void invoke(Map<String, Object> map) {
                    Object objCreateFailure;
                    try {
                        C1508110pEs.LIZ.getClass();
                        objCreateFailure = C1516560pSV.LIZLLL(map);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.rif.ly.RifleAdLynxBridgeModule$call$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        this.LIZ.d.invoke(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt("code", -5);
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "failed";
                        }
                        writableMapCreateMap.putString("msg", message);
                        this.LIZ.d.invoke(writableMapCreateMap);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                }
            }, XBridgePlatformType.LYNX);
        }
    }
}
