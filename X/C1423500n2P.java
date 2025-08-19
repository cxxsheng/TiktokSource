package X;

import com.bytedance.android.live.browser.jsbridge.base.CheckAnchorEffectInUsedResultModel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.eventbus.CheckAnchorStickerStatusCallback;
import com.bytedance.android.livesdkapi.eventbus.CheckAnchorStickerStatusEvent;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n2P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423500n2P extends AbstractC1412040mjv<C1423510n2Q, CheckAnchorEffectInUsedResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZIZ;
        C1423510n2Q params = (C1423510n2Q) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ2 = params.LIZIZ();
        if (!Intrinsics.areEqual(strLIZIZ2, C1431860nFt.LJ) && !Intrinsics.areEqual(strLIZIZ2, C1431860nFt.LJFF)) {
            strLIZIZ = params.LIZIZ();
        } else {
            strLIZIZ = C1431860nFt.LIZJ;
        }
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        String strLIZ = params.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        rxBusLIZJ.LIZ(new CheckAnchorStickerStatusEvent(str, strLIZIZ, new CheckAnchorStickerStatusCallback() { // from class: X.0n2T
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0n2U] */
            @Override // com.bytedance.android.livesdkapi.eventbus.CheckAnchorStickerStatusCallback
            public final void onResult(boolean z) {
                C1423500n2P c1423500n2P = this.LIZ;
                CheckAnchorEffectInUsedResultModel checkAnchorEffectInUsedResultModel = new CheckAnchorEffectInUsedResultModel();
                checkAnchorEffectInUsedResultModel.LIZ(CheckAnchorEffectInUsedResultModel.Code.Success);
                ?? r1 = new Object() { // from class: X.0n2U

                    @SerializedName("isApplied")
                    public Boolean LIZ;

                    public final void LIZ(Boolean bool) {
                        this.LIZ = bool;
                    }
                };
                r1.LIZ(Boolean.valueOf(z));
                checkAnchorEffectInUsedResultModel.LIZIZ(r1);
                c1423500n2P.finishWithResult(checkAnchorEffectInUsedResultModel);
            }
        }));
    }
}
