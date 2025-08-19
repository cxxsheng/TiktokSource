package X;

import Y.AConsumerS133S0100000_46;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.fund.base.model.PromotionInfoResponse;
import com.ss.android.ugc.aweme.fund.base.utils.FeelGoodApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS33S0100100_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZ6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZ6 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.1AZC] */
    public static void LIZ(final String biz, String str, final Map map, int i) {
        String uniqueId = str;
        if ((i & 4) != 0) {
            map = null;
        }
        final Function2 function2 = null;
        Intrinsics.checkNotNullParameter(biz, "biz");
        C0MRZ.LIZ("zs-feel good", "feel good start");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (uniqueId == null || uniqueId.length() == 0) {
            uniqueId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "toString(...)");
        }
        FeelGoodApi.Companion companion = FeelGoodApi.LIZ;
        final long jLJI = C23435090c.LJI(C0FQE.LIZ());
        final String str2 = uniqueId;
        Function1<PromotionInfoResponse, Unit> function1 = new Function1<PromotionInfoResponse, Unit>() { // from class: com.ss.android.ugc.aweme.fund.base.utils.FeelGoodUtils$queryPromotionInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x015c  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.fund.base.model.PromotionInfoResponse r13) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 361
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.base.utils.FeelGoodUtils$queryPromotionInfo$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        ALambdaS33S0100100_4 aLambdaS33S0100100_4 = new ALambdaS33S0100100_4((Function2) null, (Function2<? super Boolean, ? super String, Unit>) jCurrentTimeMillis, 2);
        companion.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        FeelGoodApi value = FeelGoodApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PlaceNo", "PP202406251455001")));
        final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("unique_id", uniqueId));
        final int appId = AppContextManager.INSTANCE.getAppId();
        final long jLJI2 = C23435090c.LJI(DeviceRegisterManager.getDeviceId());
        final String bussinessVersionName = AppContextManager.INSTANCE.getBussinessVersionName();
        final String str3 = "android";
        Single.fromObservable(value.queryPromotionInfo(new Object(appId, jLJI, jLJI2, biz, bussinessVersionName, str3, listListOf, mapMapOf) { // from class: X.1AZC

            @SerializedName("Aid")
            public final int LIZ;

            @SerializedName("Uid")
            public final long LIZIZ;

            @SerializedName("Did")
            public final long LIZJ;

            @SerializedName("Biz")
            public final String LIZLLL;

            @SerializedName("AppVersion")
            public final String LJ;

            @SerializedName("SystemType")
            public final String LJFF;

            @SerializedName("PlaceDisplayInfos")
            public final List<Map<String, String>> LJI;

            @SerializedName("ExtParams")
            public final Map<String, String> LJII;

            {
                Intrinsics.checkNotNullParameter(biz, "biz");
                Intrinsics.checkNotNullParameter(bussinessVersionName, "appVersion");
                Intrinsics.checkNotNullParameter(str3, "systemType");
                Intrinsics.checkNotNullParameter(listListOf, "placeInfos");
                Intrinsics.checkNotNullParameter(mapMapOf, "ext");
                this.LIZ = appId;
                this.LIZIZ = jLJI;
                this.LIZJ = jLJI2;
                this.LIZLLL = biz;
                this.LJ = bussinessVersionName;
                this.LJFF = str3;
                this.LJI = listListOf;
                this.LJII = mapMapOf;
            }
        })).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) function1, 66), new AConsumerS133S0100000_46((Function1) aLambdaS33S0100100_4, 66));
    }
}
