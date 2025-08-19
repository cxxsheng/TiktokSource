package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite;
import com.ss.android.ugc.luckybird.pendant.core.data.source.PendantTaskDataSourceForDouyin;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134360fW3 implements InterfaceC1137420faz {
    public static final C1134360fW3 LIZ = new C1134360fW3();
    public static final Map<String, C1137290fam> LIZIZ = new LinkedHashMap();
    public static List<String> LIZJ;
    public static final PendantDataSourceForDylite LIZLLL;
    public static final PendantTaskDataSourceForDouyin LJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0fVE] */
    static {
        ?? r1 = new InterfaceC1134140fVh<Object, Object>() { // from class: X.0fVE
            public final C1133680fUx LIZ = new C1133680fUx();

            @Override // X.InterfaceC1134140fVh
            public final Object LIZ(Object obj) {
                if (obj != null) {
                    this.LIZ.getClass();
                    C1133670fUw c1133670fUwLIZIZ = C1133680fUx.LIZIZ(obj);
                    if (c1133670fUwLIZIZ != null) {
                        return c1133670fUwLIZIZ;
                    }
                }
                return GsonUtil.toJson(obj);
            }
        };
        LIZLLL = new PendantDataSourceForDylite(r1);
        LJ = new PendantTaskDataSourceForDouyin(r1);
    }

    public static void LIZJ() {
        IncentivePendantPresenter incentivePendantPresenter = IncentivePendantPresenter.LIZ;
        ArrayList arrayList = new ArrayList();
        Pair pairLIZIZ = C3307019y.LIZIZ();
        arrayList.add(new C1134810fWm(PendantAnimationViewType.CENTER_LOTTIE.getViewType(), new C1135710fYE(new C1135880fYV(new C1135700fYD(null, null, null, new C1135970fYe((String) pairLIZIZ.getFirst(), (String) pairLIZIZ.getSecond()), false), null, 30), null, null, false, null, null, null, 494)));
        arrayList.add(new C1134810fWm(PendantAnimationViewType.CENTER_TEXT.getViewType(), new C1135710fYE(null, C1135690fYC.LIZJ, null, false, null, null, new C1134380fW5(C817760Vvn.LJFF(R.string.__res_0x7f116b3c), null, 11, null, null, Boolean.TRUE, null, null, null, null, null, null, null, true, null), 253)));
        incentivePendantPresenter.getClass();
        IncentivePendantPresenter.LJIILL(arrayList);
    }

    @Override // X.InterfaceC1137420faz
    public final void updatePendantData(Object obj, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJ.updatePendantData(obj, callback);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1137420faz
    public final void LIZ(String str, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getData: from:");
        sb.append(str);
        C1137170faa.LIZ(4, "DefaultPendantTaskDataSources", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJ.LIZ(str, callback);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1137420faz
    public final void LIZIZ(JsonObject requestInfo, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1137170faa.LIZ(4, "VideoTaskDataSources", "updateData");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJ.LIZIZ(requestInfo, callback);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
