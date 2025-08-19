package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.Logger;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516130pRo {
    @JvmStatic
    public static final JavaOnlyArray LIZ(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONArray) {
                javaOnlyArray.add(LIZ((JSONArray) objOpt));
            } else if (objOpt instanceof JSONObject) {
                javaOnlyArray.add(LIZIZ((JSONObject) objOpt));
            } else {
                javaOnlyArray.add(objOpt);
            }
        }
        return javaOnlyArray;
    }

    @JvmStatic
    public static final JavaOnlyMap LIZIZ(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                javaOnlyMap.put(next, LIZIZ((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                javaOnlyMap.put(next, LIZ((JSONArray) objOpt));
            } else {
                javaOnlyMap.put(next, objOpt);
            }
        }
        return javaOnlyMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:5:0x0010, B:7:0x0016, B:12:0x0026, B:13:0x0030, B:14:0x0037, B:16:0x003a, B:17:0x0044, B:18:0x004b, B:19:0x004c), top: B:24:0x0010 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONArray LIZJ(com.lynx.react.bridge.JavaOnlyArray r8) {
        /*
            org.json.JSONArray r7 = new org.json.JSONArray
            r7.<init>()
            int r6 = r8.size()
            r5 = 0
        La:
            if (r5 >= r6) goto L76
            java.lang.Object r2 = r8.get(r5)
            com.lynx.react.bridge.ReadableType r0 = r8.getType(r5)     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4c
            int[] r1 = X.C1516140pRp.LIZ     // Catch: java.lang.Throwable -> L50
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L50
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L50
            r0 = 1
            if (r1 == r0) goto L38
            r0 = 2
            if (r1 != r0) goto L4c
            if (r2 == 0) goto L30
            com.lynx.react.bridge.JavaOnlyArray r2 = (com.lynx.react.bridge.JavaOnlyArray) r2     // Catch: java.lang.Throwable -> L50
            org.json.JSONArray r0 = LIZJ(r2)     // Catch: java.lang.Throwable -> L50
            r7.put(r0)     // Catch: java.lang.Throwable -> L50
            goto L73
        L30:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyArray"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L50
            throw r1     // Catch: java.lang.Throwable -> L50
        L38:
            if (r2 == 0) goto L44
            com.lynx.react.bridge.JavaOnlyMap r2 = (com.lynx.react.bridge.JavaOnlyMap) r2     // Catch: java.lang.Throwable -> L50
            org.json.JSONObject r0 = LIZLLL(r2)     // Catch: java.lang.Throwable -> L50
            r7.put(r0)     // Catch: java.lang.Throwable -> L50
            goto L73
        L44:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L50
            throw r1     // Catch: java.lang.Throwable -> L50
        L4c:
            r7.put(r2)     // Catch: java.lang.Throwable -> L50
            goto L73
        L50:
            r4 = move-exception
            java.lang.String r3 = "c.b.sd.br.ly.LynxBridgeConverter"
            java.lang.String r2 = "revertJavaOnlyArray2JSONArray"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.sdk.bridge.Logger r2 = com.bytedance.sdk.bridge.Logger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "revertJavaOnlyArray2JSONArray "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LynxBridgeConverter"
            r2.e(r0, r1)
        L73:
            int r5 = r5 + 1
            goto La
        L76:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1516130pRo.LIZJ(com.lynx.react.bridge.JavaOnlyArray):org.json.JSONArray");
    }

    @JvmStatic
    public static final JSONObject LIZLLL(JavaOnlyMap javaOnlyMap) {
        ReadableType type;
        JSONObject jSONObject = new JSONObject();
        if (javaOnlyMap.isEmpty()) {
            return jSONObject;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = javaOnlyMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            Object obj = javaOnlyMap.get(strNextKey);
            try {
                type = javaOnlyMap.getType(strNextKey);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.br.ly.LynxBridgeConverter", "revertJavaOnlyMap2JSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                Logger logger = Logger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("revertJavaOnlyMap2JSONObject ");
                sb.append(th);
                logger.e("LynxBridgeConverter", StringBuilderCache.release(sb));
            }
            if (type != null) {
                int i = C1516140pRp.LIZIZ[type.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        if (obj != null) {
                            jSONObject.putOpt(strNextKey, LIZLLL((JavaOnlyMap) obj));
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                        }
                    }
                } else if (obj != null) {
                    jSONObject.putOpt(strNextKey, LIZJ((JavaOnlyArray) obj));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyArray");
                }
            }
            jSONObject.putOpt(strNextKey, obj);
        }
        return jSONObject;
    }
}
