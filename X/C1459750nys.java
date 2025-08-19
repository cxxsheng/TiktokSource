package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.live.broadcast.network.InteractToolsNetWorkUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459750nys implements InterfaceC1460000nzH {
    public final InteractToolsBaseContext LIZ;

    public C1459750nys(InteractToolsBaseContext interactToolsContext) {
        Intrinsics.checkNotNullParameter(interactToolsContext, "interactToolsContext");
        this.LIZ = interactToolsContext;
    }

    @Override // X.InterfaceC1460000nzH
    public final C1459990nzG executeSync(JSONObject jSONObject) {
        return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
    }

    @Override // X.InterfaceC1460000nzH
    public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
        String strOptString;
        String string;
        String strOptString2;
        String str = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("dataType")) == null) {
            strOptString = "";
        }
        if (Intrinsics.areEqual(strOptString, "room_like_count")) {
            if (jSONObject != null && (strOptString2 = jSONObject.optString(Constants.APP_ID)) != null) {
                str = strOptString2;
            }
            if (!C1459680nyl.LIZJ(str, c1hip, 172804, 21314, "do not get room data before creating a live card")) {
                String roomId = String.valueOf(this.LIZ.e);
                InteractToolsBaseContext interactToolsBaseContext = this.LIZ;
                Lazy lazy = InteractToolsNetWorkUtils.LIZ;
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Disposable disposableSubscribe = InteractToolsNetWorkUtils.LIZ().getRoomLikeCount(str, roomId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(c1hip, 10), 88), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, c1hip, 13), 88));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                interactToolsBaseContext.LIZ(disposableSubscribe);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(strOptString, "gift_pool")) {
            return;
        }
        if (jSONObject != null && (string = JSONObjectProtectorUtils.getString(jSONObject, Constants.APP_ID)) != null) {
            str = string;
        }
        if (C1459680nyl.LIZJ(str, c1hip, 172904, 21324, "do not get room data before creating a live card")) {
            return;
        }
        String roomId2 = String.valueOf(this.LIZ.e);
        InteractToolsBaseContext interactToolsBaseContext2 = this.LIZ;
        Lazy lazy2 = InteractToolsNetWorkUtils.LIZ;
        Intrinsics.checkNotNullParameter(roomId2, "roomId");
        Disposable disposableSubscribe2 = InteractToolsNetWorkUtils.LIZ().getInteractGiftPool(str, roomId2, 5, 2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(c1hip, 9), 88), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, c1hip, 12), 88));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        interactToolsBaseContext2.LIZ(disposableSubscribe2);
    }

    public final void LIZIZ(Throwable th, String str, InterfaceC1459660nyj interfaceC1459660nyj) {
        String str2;
        int iLIZ = C1428350nAE.LIZ(th);
        String str3 = "D";
        int i = 172903;
        int i2 = 21323;
        if (iLIZ != 4005118) {
            if (iLIZ != 5002004) {
                if (Intrinsics.areEqual(str, "room_like_count")) {
                    i = 172803;
                    i2 = 21313;
                } else {
                    Intrinsics.areEqual(str, "gift_pool");
                }
                str2 = "fail to request open room data";
                str3 = "F";
            } else {
                if (Intrinsics.areEqual(str, "room_like_count")) {
                    i = 172802;
                    i2 = 21312;
                } else if (Intrinsics.areEqual(str, "gift_pool")) {
                    i = 172902;
                    i2 = 21322;
                }
                str2 = "frequent requests, please try again later";
            }
        } else {
            if (Intrinsics.areEqual(str, "room_like_count")) {
                i = 172801;
                i2 = 21311;
            } else if (Intrinsics.areEqual(str, "gift_pool")) {
                i = 172901;
                i2 = 21321;
            }
            str2 = "permission denied";
        }
        if (interfaceC1459660nyj != null) {
            interfaceC1459660nyj.LIZ(C1459980nzF.LIZ(i, i2, str3, str2));
        }
    }
}
