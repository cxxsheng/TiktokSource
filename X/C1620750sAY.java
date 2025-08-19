package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessageDelegate;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.message.LiveMessageMemOptConfig;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.message.lazy.LazyText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sAY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620750sAY implements C1DGR {
    public static final Set<String> c = new HashSet();
    public final boolean a;
    public C1620760sAZ b = new C1620760sAZ();

    public C1620750sAY(boolean z) {
        this.a = z;
        LazyText.Companion.setLazySupport(LiveMessageMemOptConfig.Companion.get().getLazyTextOpt());
    }

    public final void LIZJ(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1620760sAZ c1620760sAZ = this.b;
        c1620760sAZ.getClass();
        if (c1620760sAZ.LIZ != 0 || c1620760sAZ.LIZIZ + c1620760sAZ.LIZJ + c1620760sAZ.LIZLLL + c1620760sAZ.LJ + c1620760sAZ.LJFF + c1620760sAZ.LJI + c1620760sAZ.LJII != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success_rate", Float.valueOf(c1620760sAZ.LIZ / (r4 + ((((((c1620760sAZ.LIZIZ + c1620760sAZ.LIZJ) + c1620760sAZ.LIZLLL) + c1620760sAZ.LJ) + c1620760sAZ.LJFF) + c1620760sAZ.LJI) + c1620760sAZ.LJII))));
            jSONObject2.put("decode_success_count", c1620760sAZ.LIZ);
            jSONObject2.put("decode_failed_count_due_to_method_empty", c1620760sAZ.LIZIZ);
            jSONObject2.put("decode_failed_count_due_to_payload_empty", c1620760sAZ.LIZJ);
            jSONObject2.put("decode_failed_count_due_to_method_not_register", c1620760sAZ.LIZLLL);
            jSONObject2.put("decode_failed_count_due_to_decoder_not_found", c1620760sAZ.LJ);
            jSONObject2.put("decode_failed_count_due_to_base_message_null", c1620760sAZ.LJFF);
            jSONObject2.put("decode_failed_count_due_to_method_not_valid", c1620760sAZ.LJI);
            jSONObject2.put("decode_failed_count_due_to_exception", c1620760sAZ.LJII);
            LiveTracingMonitor.LJ("ttlive_message_decode_status_all", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, jSONObject2, new JSONObject());
        }
        this.b = new C1620760sAZ();
    }

    public final IMessage LIZ(C260270A1u sdkMessage) {
        boolean z;
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        byte[] bArr = sdkMessage.LIZIZ;
        if (!TextUtils.isEmpty(sdkMessage.LIZ) && bArr != null) {
            if (bArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.b.LIZJ++;
                long j = sdkMessage.LIZJ;
                String strLIZ = sdkMessage.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getMethod(...)");
                C1DGN.LIZJ(j, strLIZ);
                return null;
            }
            try {
                String strLIZ2 = sdkMessage.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ2, "getMethod(...)");
                Class clsLIZ = C1480110oVi.LIZ(strLIZ2);
                if (clsLIZ == null) {
                    this.b.LIZLLL++;
                    long j2 = sdkMessage.LIZJ;
                    String strLIZ3 = sdkMessage.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ3, "getMethod(...)");
                    LIZIZ(strLIZ3, j2, "method not register", null);
                    return null;
                }
                IProtoDecoder iProtoDecoderLIZIZ = C1480110oVi.LIZIZ(clsLIZ);
                if (iProtoDecoderLIZIZ != null) {
                    ProtoReader protoReader = new ProtoReader();
                    protoReader.setup(new C12XH(bArr));
                    IMessage iMessage = (IMessage) iProtoDecoderLIZIZ.decode(protoReader);
                    String str = "";
                    if (iMessage instanceof ILiveMessage) {
                        ((ILiveMessageDelegate) iMessage).setGeneralMessageType(sdkMessage.LIZLLL);
                        String str2 = sdkMessage.LIZ;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (C1480110oVi.LIZJ(iMessage, str)) {
                            ((ILiveMessageDelegate) iMessage).setRawPayload(bArr);
                        }
                        ((ILiveMessageDelegate) iMessage).setMessageExtra(sdkMessage.LJFF);
                        ((ILiveMessageDelegate) iMessage).setCommonMessageData(((ILiveMessage) iMessage).getCommon());
                        if (((ILiveMessage) iMessage).getCommon() == null) {
                            this.b.LJFF++;
                            long j3 = sdkMessage.LIZJ;
                            String strLIZ4 = sdkMessage.LIZ();
                            Intrinsics.checkNotNullExpressionValue(strLIZ4, "getMethod(...)");
                            C1DGN.LIZIZ(j3, strLIZ4);
                            long j4 = sdkMessage.LIZJ;
                            String strLIZ5 = sdkMessage.LIZ();
                            Intrinsics.checkNotNullExpressionValue(strLIZ5, "getMethod(...)");
                            LIZIZ(strLIZ5, j4, "base message null", null);
                            return null;
                        }
                    } else if (iMessage instanceof AbstractC1602990rhu) {
                        ((AbstractC1602990rhu) iMessage).setGeneralMessageType(sdkMessage.LIZLLL);
                        String str3 = sdkMessage.LIZ;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (C1480110oVi.LIZJ(iMessage, str)) {
                            ((AbstractC1602990rhu) iMessage).rawPayload = bArr;
                        }
                        ((AbstractC1602990rhu) iMessage).messageExtra = sdkMessage.LJFF;
                        ((AbstractC1602990rhu) iMessage).setCurrUserIsAnchor(this.a);
                        ((InterfaceC1449080nhf) ServiceManager.LJIIJ(InterfaceC1449080nhf.class)).LJJLIIIJLLLLLLLZ().LIZJ();
                        ((AbstractC1602990rhu) iMessage).checkValid();
                        if (((AbstractC1602990rhu) iMessage).baseMessage == null) {
                            this.b.LJFF++;
                            long j5 = sdkMessage.LIZJ;
                            String strLIZ6 = sdkMessage.LIZ();
                            Intrinsics.checkNotNullExpressionValue(strLIZ6, "getMethod(...)");
                            C1DGN.LIZIZ(j5, strLIZ6);
                            long j6 = sdkMessage.LIZJ;
                            String strLIZ7 = sdkMessage.LIZ();
                            Intrinsics.checkNotNullExpressionValue(strLIZ7, "getMethod(...)");
                            LIZIZ(strLIZ7, j6, "base message null", null);
                            return null;
                        }
                    }
                    return iMessage;
                }
                this.b.LJ++;
                long j7 = sdkMessage.LIZJ;
                String strLIZ8 = sdkMessage.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ8, "getMethod(...)");
                LIZIZ(strLIZ8, j7, "find decoder failed", null);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.mes.con1.dep.mes18", "dec", "java/lang/Throwable", ProfileManager.VERSION);
                long j8 = sdkMessage.LIZJ;
                String strLIZ9 = sdkMessage.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ9, "getMethod(...)");
                LIZIZ(strLIZ9, j8, BgAudioManagerClient.API_CALLBACK_EXCEPTION, th);
                return null;
            }
        }
        this.b.LIZIZ++;
        return null;
    }

    @Override // X.C1DGR
    public final IMessage decode(SdkMessage sdkMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        if (!TextUtils.isEmpty(sdkMessage.method) && sdkMessage.payload != null) {
            String method = sdkMessage.method;
            Intrinsics.checkNotNullExpressionValue(method, "method");
            int i = 0;
            if (!StringsKt__StringsJVMKt.startsWith$default(method, "Webcast", false, 2, null)) {
                this.b.LJI++;
                Long msg_id = sdkMessage.msg_id;
                Intrinsics.checkNotNullExpressionValue(msg_id, "msg_id");
                long jLongValue = msg_id.longValue();
                String method2 = sdkMessage.method;
                Intrinsics.checkNotNullExpressionValue(method2, "method");
                LIZIZ(method2, jLongValue, "method前缀缺少Webcast", null);
                return null;
            }
            ByteString payload = sdkMessage.payload;
            Intrinsics.checkNotNullExpressionValue(payload, "payload");
            byte[] byteArray = payload.toByteArray();
            if (byteArray.length == 0) {
                this.b.LIZJ++;
                Long msg_id2 = sdkMessage.msg_id;
                Intrinsics.checkNotNullExpressionValue(msg_id2, "msg_id");
                long jLongValue2 = msg_id2.longValue();
                String method3 = sdkMessage.method;
                Intrinsics.checkNotNullExpressionValue(method3, "method");
                C1DGN.LIZJ(jLongValue2, method3);
                return null;
            }
            try {
                String method4 = sdkMessage.method;
                Intrinsics.checkNotNullExpressionValue(method4, "method");
                Class<C1486360ofn> clsLIZ = C1480110oVi.LIZ(method4);
                if (clsLIZ == null) {
                    String method5 = sdkMessage.method;
                    Intrinsics.checkNotNullExpressionValue(method5, "method");
                    if (C1480110oVi.LIZJ(null, method5)) {
                        clsLIZ = C1486360ofn.class;
                    } else {
                        this.b.LIZLLL++;
                        Long msg_id3 = sdkMessage.msg_id;
                        Intrinsics.checkNotNullExpressionValue(msg_id3, "msg_id");
                        long jLongValue3 = msg_id3.longValue();
                        String method6 = sdkMessage.method;
                        Intrinsics.checkNotNullExpressionValue(method6, "method");
                        LIZIZ(method6, jLongValue3, "method not register", null);
                        clsLIZ = null;
                    }
                }
                IProtoDecoder iProtoDecoderLIZIZ = C1480110oVi.LIZIZ(clsLIZ);
                if (iProtoDecoderLIZIZ != null) {
                    ProtoReader protoReader = new ProtoReader();
                    protoReader.setup(new C12XH(byteArray), byteArray.length);
                    IMessage iMessage = (IMessage) iProtoDecoderLIZIZ.decode(protoReader);
                    String str = "";
                    if (iMessage instanceof ILiveMessage) {
                        Integer msg_type = sdkMessage.msg_type;
                        Intrinsics.checkNotNullExpressionValue(msg_type, "msg_type");
                        ((ILiveMessageDelegate) iMessage).setGeneralMessageType(msg_type.intValue());
                        ((ILiveMessageDelegate) iMessage).setTimestamp(sdkMessage.timestamp);
                        ILiveMessageDelegate iLiveMessageDelegate = (ILiveMessageDelegate) iMessage;
                        if (!sdkMessage.fromHttp) {
                            i = 1;
                        }
                        iLiveMessageDelegate.setMessageFrom(i);
                        String str2 = sdkMessage.method;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (C1480110oVi.LIZJ(iMessage, str)) {
                            ((ILiveMessageDelegate) iMessage).setRawPayload(byteArray);
                        }
                        ((ILiveMessageDelegate) iMessage).setMessageExtra(sdkMessage.message_extra);
                        ((ILiveMessageDelegate) iMessage).setCommonMessageData(((ILiveMessage) iMessage).getCommon());
                        if (((ILiveMessage) iMessage).getCommon() == null) {
                            this.b.LJFF++;
                            Long msg_id4 = sdkMessage.msg_id;
                            Intrinsics.checkNotNullExpressionValue(msg_id4, "msg_id");
                            long jLongValue4 = msg_id4.longValue();
                            String method7 = sdkMessage.method;
                            Intrinsics.checkNotNullExpressionValue(method7, "method");
                            C1DGN.LIZIZ(jLongValue4, method7);
                            Long msg_id5 = sdkMessage.msg_id;
                            Intrinsics.checkNotNullExpressionValue(msg_id5, "msg_id");
                            long jLongValue5 = msg_id5.longValue();
                            String method8 = sdkMessage.method;
                            Intrinsics.checkNotNullExpressionValue(method8, "method");
                            LIZIZ(method8, jLongValue5, "base message null", null);
                            return null;
                        }
                    } else if (iMessage instanceof AbstractC1602990rhu) {
                        Integer msg_type2 = sdkMessage.msg_type;
                        Intrinsics.checkNotNullExpressionValue(msg_type2, "msg_type");
                        ((AbstractC1602990rhu) iMessage).setGeneralMessageType(msg_type2.intValue());
                        ((AbstractC1602990rhu) iMessage).timestamp = sdkMessage.timestamp;
                        AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) iMessage;
                        if (!sdkMessage.fromHttp) {
                            i = 1;
                        }
                        abstractC1602990rhu.setMessageFrom(i);
                        String str3 = sdkMessage.method;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (C1480110oVi.LIZJ(iMessage, str)) {
                            ((AbstractC1602990rhu) iMessage).rawPayload = byteArray;
                        }
                        ((AbstractC1602990rhu) iMessage).messageExtra = sdkMessage.message_extra;
                        ((AbstractC1602990rhu) iMessage).setCurrUserIsAnchor(this.a);
                        ((InterfaceC1449080nhf) ServiceManager.LJIIJ(InterfaceC1449080nhf.class)).LJJLIIIJLLLLLLLZ().LIZJ();
                        ((AbstractC1602990rhu) iMessage).checkValid();
                        if (((AbstractC1602990rhu) iMessage).baseMessage == null) {
                            this.b.LJFF++;
                            Long msg_id6 = sdkMessage.msg_id;
                            Intrinsics.checkNotNullExpressionValue(msg_id6, "msg_id");
                            long jLongValue6 = msg_id6.longValue();
                            String method9 = sdkMessage.method;
                            Intrinsics.checkNotNullExpressionValue(method9, "method");
                            C1DGN.LIZIZ(jLongValue6, method9);
                            Long msg_id7 = sdkMessage.msg_id;
                            Intrinsics.checkNotNullExpressionValue(msg_id7, "msg_id");
                            long jLongValue7 = msg_id7.longValue();
                            String method10 = sdkMessage.method;
                            Intrinsics.checkNotNullExpressionValue(method10, "method");
                            LIZIZ(method10, jLongValue7, "base message null", null);
                            return null;
                        }
                    }
                    this.b.LIZ++;
                    return iMessage;
                }
                this.b.LJ++;
                Long msg_id8 = sdkMessage.msg_id;
                Intrinsics.checkNotNullExpressionValue(msg_id8, "msg_id");
                long jLongValue8 = msg_id8.longValue();
                String method11 = sdkMessage.method;
                Intrinsics.checkNotNullExpressionValue(method11, "method");
                LIZIZ(method11, jLongValue8, "find decoder failed", null);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.mes.con1.dep.mes18", "dec", "java/lang/Throwable", ProfileManager.VERSION);
                Long msg_id9 = sdkMessage.msg_id;
                Intrinsics.checkNotNullExpressionValue(msg_id9, "msg_id");
                long jLongValue9 = msg_id9.longValue();
                String method12 = sdkMessage.method;
                Intrinsics.checkNotNullExpressionValue(method12, "method");
                LIZIZ(method12, jLongValue9, BgAudioManagerClient.API_CALLBACK_EXCEPTION, th);
                this.b.LJII++;
                return null;
            }
        }
        this.b.LIZIZ++;
        return null;
    }

    public final void LIZIZ(String str, long j, String str2, Throwable th) throws JSONException {
        String userId;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", str);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
        JSONObject jSONObject2 = new JSONObject();
        if (th != null) {
            jSONObject2.put("msg_id", j);
            String message = th.getMessage();
            if (message == null) {
                message = "unknown exception";
            }
            jSONObject2.put("cause", message);
        }
        if (Intrinsics.areEqual(str, "WebcastLinkMessage") && this.a && new SSettingKey<Boolean>() { // from class: X.0Onl
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (userId = currentUser.getUserId()) == null) {
                userId = "";
            }
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_interact_sdk_api_call", "pk");
            c929660aBtLIZ.LIZJ = String.valueOf(j);
            c929660aBtLIZ.LJ = "webcast_client_revenue_interact";
            c929660aBtLIZ.LJIIIIZZ = userId;
            Map<String, Object> index = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Constants.APP_ID, 1128), TuplesKt.to("android_event_key", "linkmessage_decode_error"));
            Intrinsics.checkNotNullParameter(index, "index");
            c929660aBtLIZ.LJIIJJI = index;
            c929660aBtLIZ.LJIIIZ = 1;
            c929660aBtLIZ.LJIIJ = str2;
            c929660aBtLIZ.LJII = userId;
            c929660aBtLIZ.LJI = "0";
            c929660aBtLIZ.LIZLLL = String.valueOf(j);
            C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
            if (th != null) {
                jSONObject2.put("stack", ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                jSONObject2.put("android_event_key", "linkmessage_decode_error");
            }
            TraceMonitor.monitorEvent(c2237351CaoLIZ, jSONObject2);
        }
        LiveTracingMonitor.LJ("ttlive_message_decode_status_error", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, new JSONObject(), jSONObject2);
    }
}
