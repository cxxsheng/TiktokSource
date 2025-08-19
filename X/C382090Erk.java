package X;

import Y.AConsumerS96S0100000_8;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.DoubleCheckApi;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncMsgPayload;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Erk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382090Erk {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.01GF] */
    public static void LIZ(List params, Function1 onSuccess) {
        String strLIZIZ;
        final String str = "privacy_check";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(params, 10));
        Iterator it = params.iterator();
        while (it.hasNext()) {
            C382110Erm c382110Erm = (C382110Erm) it.next();
            String str2 = c382110Erm.LIZ;
            C383910Eug c383910Eug = c382110Erm.LIZIZ;
            C382100Erl c382100Erl = null;
            if (c383910Eug != null) {
                strLIZIZ = c383910Eug.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            MixRowData mixRowDataLIZ = C379880EoB.LIZ(str2, strLIZIZ);
            if (mixRowDataLIZ != null) {
                c382100Erl = new C382100Erl(new SyncMsgPayload(c382110Erm.LIZ, null, mixRowDataLIZ, null), c382110Erm.LIZIZ);
            }
            arrayList.add(c382100Erl);
        }
        final List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        DoubleCheckApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(DoubleCheckApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((DoubleCheckApi) objCreate).triggerDoubleCheck(new Object(str, listFilterNotNull) { // from class: X.01GF

            @SerializedName(Scene.SCENE_SERVICE)
            public final String LIZ;

            @SerializedName("check_datas")
            public final List<C382100Erl> LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C01GF) {
                    return CheckNpe.checkEqual(((C01GF) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("UCCheckRequestParam:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(str, "scene");
                Intrinsics.checkNotNullParameter(listFilterNotNull, "checkDatas");
                this.LIZ = str;
                this.LIZIZ = listFilterNotNull;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8(onSuccess, (Function1<? super C383920Euh, Unit>) params, (List<C382110Erm>) 107), 42), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(329), 42));
    }
}
