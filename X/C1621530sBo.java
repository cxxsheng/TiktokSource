package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.impl.utils.NetworkGson;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncKeyValue;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt___StringsKt;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621530sBo implements IWRDSDecoder {
    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder
    public final Object decode(String key, WebcastRoomDataSyncKeyValue value) throws JSONException {
        ByteString byteString;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Object objFromJson = null;
        if (TextUtils.isEmpty(key) || (byteString = value.payload) == null) {
            return null;
        }
        byte[] byteArray = byteString.toByteArray();
        if (byteArray.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrds key: ");
            sb.append(key);
            sb.append(" decode failed due to payload is empty");
            String info = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(info, "info");
            Long version = value.version;
            Intrinsics.checkNotNullExpressionValue(version, "version");
            long jLongValue = version.longValue();
            String bizLogID = value.bizLogID;
            Intrinsics.checkNotNullExpressionValue(bizLogID, "bizLogID");
            LIZ(jLongValue, key, bizLogID, "payload is empty", null);
            return null;
        }
        Class cls = (Class) ((HashMap) C924920a4F.LIZ).get(key);
        if (cls == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wrds key: ");
            sb2.append(key);
            sb2.append(" decode failed due to no type define");
            String info2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(info2, "info");
            Long version2 = value.version;
            Intrinsics.checkNotNullExpressionValue(version2, "version");
            long jLongValue2 = version2.longValue();
            String bizLogID2 = value.bizLogID;
            Intrinsics.checkNotNullExpressionValue(bizLogID2, "bizLogID");
            LIZ(jLongValue2, key, bizLogID2, "no type define", null);
            return null;
        }
        if (Intrinsics.areEqual(cls, String.class)) {
            return new String(byteArray, Charsets.UTF_8);
        }
        if (!Intrinsics.areEqual(cls, Integer.class) && !Intrinsics.areEqual(cls, Integer.TYPE)) {
            if (!Intrinsics.areEqual(cls, Long.class) && !Intrinsics.areEqual(cls, Long.TYPE)) {
                if (!Intrinsics.areEqual(cls, Short.class) && !Intrinsics.areEqual(cls, Short.TYPE)) {
                    if (!Intrinsics.areEqual(cls, Float.class) && !Intrinsics.areEqual(cls, Float.TYPE)) {
                        if (!Intrinsics.areEqual(cls, Double.class) && !Intrinsics.areEqual(cls, Double.TYPE)) {
                            if (!Intrinsics.areEqual(cls, Character.class) && !Intrinsics.areEqual(cls, Character.TYPE)) {
                                if (!Intrinsics.areEqual(cls, Byte.class) && !Intrinsics.areEqual(cls, Byte.TYPE)) {
                                    if (!Intrinsics.areEqual(cls, Boolean.class) && !Intrinsics.areEqual(cls, Boolean.TYPE)) {
                                        if (Intrinsics.areEqual(cls, byte[].class)) {
                                            return byteArray;
                                        }
                                        try {
                                            IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(cls);
                                            if (protoDecoder != null) {
                                                ProtoReader protoReader = new ProtoReader();
                                                protoReader.setup(new C12XH(byteArray));
                                                objFromJson = protoDecoder.decode(protoReader);
                                            }
                                            if (objFromJson == null) {
                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                                                Gson networkGson = NetworkGson.INSTANCE.getInstance();
                                                objFromJson = networkGson.fromJson(networkGson.newJsonReader(new InputStreamReader(byteArrayInputStream)), cls);
                                                return objFromJson;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.li.wrd.wrd1", "dec", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("wrds key: ");
                                            sb3.append(key);
                                            sb3.append(" decode failed due to ");
                                            sb3.append(e.getMessage());
                                            String info3 = StringBuilderCache.release(sb3);
                                            Intrinsics.checkNotNullParameter(info3, "info");
                                            Long version3 = value.version;
                                            Intrinsics.checkNotNullExpressionValue(version3, "version");
                                            long jLongValue3 = version3.longValue();
                                            String bizLogID3 = value.bizLogID;
                                            Intrinsics.checkNotNullExpressionValue(bizLogID3, "bizLogID");
                                            String message = e.getMessage();
                                            if (message == null) {
                                                message = "decode exception";
                                            }
                                            LIZ(jLongValue3, key, bizLogID3, message, e);
                                        }
                                        return objFromJson;
                                    }
                                    return Boolean.valueOf(Boolean.parseBoolean(new String(byteArray, Charsets.UTF_8)));
                                }
                                return StringsKt__StringNumberConversionsKt.toByteOrNull(new String(byteArray, Charsets.UTF_8));
                            }
                            return StringsKt___StringsKt.firstOrNull(new String(byteArray, Charsets.UTF_8));
                        }
                        return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(new String(byteArray, Charsets.UTF_8));
                    }
                    return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(new String(byteArray, Charsets.UTF_8));
                }
                return StringsKt__StringNumberConversionsKt.toShortOrNull(new String(byteArray, Charsets.UTF_8));
            }
            return StringsKt__StringNumberConversionsKt.toLongOrNull(new String(byteArray, Charsets.UTF_8));
        }
        return StringsKt__StringNumberConversionsKt.toIntOrNull(new String(byteArray, Charsets.UTF_8));
    }

    public static void LIZ(long j, String str, String str2, String str3, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("version", j);
        jSONObject2.put("bizLogId", str2);
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "unknown exception";
            }
            jSONObject2.put("error", message);
        }
        LiveTracingMonitor.LJ("ttlive_wrds_decode_status_error", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, new JSONObject(), jSONObject2);
    }
}
