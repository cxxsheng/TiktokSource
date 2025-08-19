package Y;

import X.C1633160sUZ;
import X.C1639120seB;
import X.C1643120skd;
import X.C1643140skf;
import X.C21223317um;
import X.InterfaceC1487800oi7;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.Single;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class AObjectS125S0000000_32 implements Function1 {
    public final int $t;

    public static final Object invoke$7(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        return GiftGuideDialog.lambda$onSendGiftViewClick$2((InterfaceC1487800oi7) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public AObjectS125S0000000_32(int i) {
        this.$t = i;
    }

    public static final Object invoke$4(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS125S0000000_32 aObjectS125S0000000_32, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        ((C1639120seB) obj).LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        ((C1639120seB) obj).LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        ((C1639120seB) obj).LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        ((C1639120seB) obj).LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        Optional it = (Optional) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZIZ());
    }

    public static final Object invoke$5(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        C21223317um.LIZIZ("RechargeEventHandlerService", "on subscribe error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        RoomDataSync it = (RoomDataSync) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public static final Object invoke$11(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        boolean z;
        C1633160sUZ it = (C1633160sUZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$10(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        CronetIOException cronetIOException;
        Object objCreateFailure;
        String str;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof NetworkErrorException) {
            Throwable cause = throwable.getCause();
            Object obj2 = null;
            if (cause instanceof CronetIOException) {
                cronetIOException = (CronetIOException) cause;
            } else {
                cronetIOException = null;
            }
            C1643140skf c1643140skf = new C1643140skf();
            c1643140skf.LJFF(((NetworkErrorException) throwable).statusCode);
            if (cronetIOException != null) {
                try {
                    BaseHttpRequestInfo requestInfo = cronetIOException.getRequestInfo();
                    if (requestInfo != null && (str = requestInfo.responseHeaders) != null) {
                        objCreateFailure = new JSONObject(str);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.pla.n.dy.DynamicHostNetworkServiceImpl", "requestHttp$lambda$11", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj2 = objCreateFailure;
                }
                JSONObject jSONObject = (JSONObject) obj2;
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        c1643140skf.LIZIZ().put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                    }
                }
            }
            return Single.just(c1643140skf);
        }
        return Single.error(throwable);
    }

    public static final Object invoke$9(AObjectS125S0000000_32 aObjectS125S0000000_32, Object obj) {
        Pair pair;
        SsResponse httpResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        TypedInput body = httpResponse.raw().getBody();
        InputStream inputStreamIn = body.in();
        Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
        byte[] bytes = ByteStreamsKt.readBytes(inputStreamIn);
        if (Intrinsics.areEqual(body.mimeType(), "application/x-protobuf")) {
            pair = TuplesKt.to(IDynamicHostNetworkService.ContentType.PROTOBUF, bytes);
        } else {
            IDynamicHostNetworkService.ContentType contentType = IDynamicHostNetworkService.ContentType.JSON;
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), new String(bytes, Charsets.UTF_8));
            Intrinsics.checkNotNullExpressionValue(jsonElement, "JsonParser().parse(string)");
            pair = TuplesKt.to(contentType, jsonElement);
        }
        IDynamicHostNetworkService.ContentType contentType2 = (IDynamicHostNetworkService.ContentType) pair.getFirst();
        Object second = pair.getSecond();
        C1643140skf c1643140skf = new C1643140skf();
        c1643140skf.LJFF(httpResponse.code());
        List<Header> listHeaders = httpResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Header header : listHeaders) {
            Pair pair2 = TuplesKt.to(header.getName(), header.getValue());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        c1643140skf.LJ(linkedHashMap);
        C1643120skd c1643120skd = new C1643120skd();
        c1643120skd.LIZLLL(contentType2.ordinal());
        c1643120skd.LIZJ(second);
        c1643140skf.LIZLLL(c1643120skd);
        return c1643140skf;
    }
}
