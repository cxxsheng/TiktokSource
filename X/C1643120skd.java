package X;

import android.util.Base64;
import com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0skd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643120skd {
    public static final C1643110skc LIZJ = new InterfaceC21095917aE<C1643120skd>() { // from class: X.0skc
        @Override // X.InterfaceC21095917aE
        public final boolean LIZ() {
            return true;
        }

        @Override // X.InterfaceC21095917aE
        public final boolean LIZIZ(KClass<?> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(C1643120skd.class));
        }

        @Override // X.InterfaceC21095917aE
        public final JsonObject LIZJ(Object obj, C21095717aC context) {
            C1643120skd obj2 = (C1643120skd) obj;
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("content_type", Integer.valueOf(obj2.LIZIZ()));
            Object objLIZ = obj2.LIZ();
            if (objLIZ != null) {
                if (objLIZ instanceof byte[]) {
                    byte[] input = (byte[]) objLIZ;
                    Intrinsics.checkNotNullParameter(input, "input");
                    String strEncodeToString = Base64.encodeToString(input, 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(input, Base64.NO_WRAP)");
                    jsonObject.addProperty(MiPushMessage.KEY_CONTENT, strEncodeToString);
                } else {
                    if (objLIZ instanceof JsonElement) {
                        jsonObject.add(MiPushMessage.KEY_CONTENT, (JsonElement) objLIZ);
                        return jsonObject;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown type of content: ");
                    sb.append(objLIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
            return jsonObject;
        }

        @Override // X.InterfaceC21095917aE
        public final void LJ(C1643250skq c1643250skq, Object obj, C21095717aC context) {
            C1643120skd obj2 = (C1643120skd) obj;
            Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            C1643250skq c1643250skq2 = new C1643250skq(c1643250skq.LIZ);
            c1643250skq2.LIZJ(obj2.LIZIZ(), 1);
            Object objLIZ = obj2.LIZ();
            if (objLIZ != null) {
                if (objLIZ instanceof byte[]) {
                    c1643250skq2.LIZIZ(2, (byte[]) objLIZ);
                } else if (objLIZ instanceof JsonElement) {
                    String string = ((JsonElement) objLIZ).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c1643250skq2.LIZLLL(2, string);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown type of content: ");
                    sb.append(objLIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
            C21251717zM c21251717zMLIZ = c1643250skq2.LIZ(4);
            if (!c1643250skq.LIZ || c21251717zMLIZ.LIZLLL()) {
                ((ArrayList) c1643250skq.LIZIZ).add(c21251717zMLIZ);
            }
        }

        @Override // X.InterfaceC21095917aE
        public final Object LIZLLL(KClass type, JsonObject jsonObject, C21095717aC context) {
            Object objLIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(context, "context");
            C1643120skd c1643120skd = new C1643120skd();
            JsonElement jsonElement = jsonObject.get("content_type");
            if (jsonElement != null) {
                c1643120skd.LIZLLL(jsonElement.getAsInt());
            }
            JsonElement jsonElement2 = jsonObject.get(MiPushMessage.KEY_CONTENT);
            if (jsonElement2 != null) {
                int iLIZIZ = c1643120skd.LIZIZ();
                if (iLIZIZ == IDynamicHostNetworkService.ContentType.JSON.ordinal()) {
                    String asString = jsonElement2.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    JsonElement jsonElement3 = GsonProtectorUtils.parse(new JsonParser(), asString);
                    Intrinsics.checkNotNullExpressionValue(jsonElement3, "JsonParser().parse(string)");
                    objLIZ = jsonElement3.getAsJsonObject();
                } else if (iLIZIZ == IDynamicHostNetworkService.ContentType.PROTOBUF.ordinal()) {
                    String asString2 = jsonElement2.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                    objLIZ = C1643100skb.LIZ(asString2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown content type ");
                    sb.append(c1643120skd.LIZIZ());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
                c1643120skd.LIZJ(objLIZ);
            }
            return c1643120skd;
        }
    };

    @SerializedName("content_type")
    public int LIZ = IDynamicHostNetworkService.ContentType.JSON.ordinal();

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Object LIZIZ;

    public final Object LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ(Object obj) {
        this.LIZIZ = obj;
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }
}
