package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0E5W;
import X.C0PBI;
import X.C0PDH;
import X.InterfaceC639450Ovs;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.model.KtvSeiModel;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.model.OrderSongSeiModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$10 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$10(Object obj) {
        super(1, obj, C0PBI.class, "sendSei", "sendSei(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        final String asString;
        final String asString2;
        final int asInt;
        final boolean z;
        final boolean z2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("key");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = p0.get("value");
        if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
            asString2 = "";
        }
        JsonElement jsonElement3 = p0.get("send_times");
        if (jsonElement3 != null) {
            asInt = jsonElement3.getAsInt();
        } else {
            asInt = 1;
        }
        JsonElement jsonElement4 = p0.get("key_frame_only");
        if (jsonElement4 != null && jsonElement4.getAsBoolean()) {
            z = true;
        } else {
            z = false;
        }
        JsonElement jsonElement5 = p0.get("can_be_covered");
        if (jsonElement5 != null && jsonElement5.getAsBoolean()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (asString2.length() > 0) {
            UtilityKotlinExtentionsKt.LIZJ(c0pbi, new Function1<C0PDH<C0PBI>, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$sendSei$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C0PDH<C0PBI> c0pdh) {
                    InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
                    C0C8G c0c8g;
                    C0CBI c0cbiLJLJLJ;
                    C0PDH<C0PBI> doAsync = c0pdh;
                    Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
                    try {
                        Gson gson = C0E5W.LIZJ;
                        KtvSeiModel ktvSeiModel = (KtvSeiModel) gson.fromJson(asString2, KtvSeiModel.class);
                        if (ktvSeiModel != null) {
                            ktvSeiModel.setId(Long.valueOf(KtExtFunsKt.parseLong(ktvSeiModel.getIdStr())));
                            ktvSeiModel.setSenderUserId(Long.valueOf(KtExtFunsKt.parseLong(ktvSeiModel.getSenderUserIdStr())));
                            ktvSeiModel.setAnchorId(Long.valueOf(KtExtFunsKt.parseLong(ktvSeiModel.getAnchorIdStr())));
                            OrderSongSeiModel orderInfo = ktvSeiModel.getOrderInfo();
                            if (orderInfo != null) {
                                orderInfo.setUserId(Long.valueOf(KtExtFunsKt.parseLong(ktvSeiModel.getOrderInfo().getUserIdStr())));
                            }
                            JSONObject jSONObject = new JSONObject(gson.toJson(ktvSeiModel));
                            C0C8C c0c8c = c0pbi.LIZIZ;
                            if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
                                interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ();
                            } else {
                                interfaceC639450OvsLJIIIZ = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sendSei, key: ");
                            sb.append(asString);
                            sb.append(", data: ");
                            sb.append(jSONObject);
                            sb.append(", sendTimes: ");
                            sb.append(asInt);
                            sb.append(", keyFrameOnly: ");
                            sb.append(z);
                            sb.append(", canBeCovered: ");
                            sb.append(z2);
                            ALogger.d("KtvJsbHandler", StringBuilderCache.release(sb));
                            if (interfaceC639450OvsLJIIIZ != null) {
                                interfaceC639450OvsLJIIIZ.addSeiField(asString, jSONObject, asInt, z, z2);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.cro1.js.KtvJsbHandler$sendSei$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendSei exception: ");
                        sb2.append(e.getMessage());
                        ALogger.e("KtvJsbHandler", StringBuilderCache.release(sb2));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return jsonObject;
    }
}
