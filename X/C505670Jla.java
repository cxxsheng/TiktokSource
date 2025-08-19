package X;

import Y.AConsumerS99S0100000_12;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaAnchorCacheApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaAnchorRequest;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS17S1201000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Jla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505670Jla implements InterfaceC505590JlS {
    public final C0TF3 LIZ = new C0TF3("DreaminaCacheHandle");

    @Override // X.InterfaceC505590JlS
    public final void LJ(JSONObject dataJ) {
        Intrinsics.checkNotNullParameter(dataJ, "dataJ");
    }

    @Override // X.InterfaceC505590JlS
    public final boolean LIZIZ(String str) {
        return Intrinsics.areEqual(str, "dreamina");
    }

    public static final boolean LJFF(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str) || Intrinsics.areEqual("0", str)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC505590JlS
    public final boolean LIZJ(CommerceModel commerceModel) {
        String id;
        Anchor anchor;
        if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null) {
            id = anchor.getId();
        } else {
            id = null;
        }
        return Intrinsics.areEqual(id, "awtevpmmurz2w6kh");
    }

    @Override // X.InterfaceC505590JlS
    public final void LIZ(LinkedHashMap fieldmap, JSONObject dataJson, String str) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        if (VegaAnchorConfig.LIZIZ() && str != null && !StringsKt__StringsKt.isBlank(str)) {
            fieldmap.put("open_platform_share_id", str);
        }
    }

    @Override // X.InterfaceC505590JlS
    public final void LIZLLL(Function3 handleShareIdDataInfo, String sourceInfo, int i, Function2 handleVegaHashTag, Function1 requestEnd) {
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(requestEnd, "requestEnd");
        Intrinsics.checkNotNullParameter(handleShareIdDataInfo, "handleShareIdDataInfo");
        Intrinsics.checkNotNullParameter(handleVegaHashTag, "handleVegaHashTag");
        ArrayList arrayList = new ArrayList();
        String strOptString3 = null;
        try {
            JSONObject jSONObjectLIZJ = C0TQV.LIZJ(sourceInfo);
            if (jSONObjectLIZJ != null) {
                strOptString = jSONObjectLIZJ.optString("templateId");
            } else {
                strOptString = null;
            }
            if (!LJFF(strOptString)) {
                strOptString = null;
            }
            if (jSONObjectLIZJ == null) {
                strOptString2 = null;
            } else {
                try {
                    strOptString2 = jSONObjectLIZJ.optString("pictureId");
                } catch (Throwable th) {
                    th = th;
                    strOptString3 = strOptString;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.vega.DreaminaCacheHandle", "requestShareId", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    if (!VegaAnchorConfig.LIZIZ()) {
                    }
                    requestEnd.invoke(Integer.valueOf(i));
                }
            }
            if (!LJFF(strOptString2)) {
                if (jSONObjectLIZJ != null) {
                    strOptString3 = jSONObjectLIZJ.optString("videoId");
                }
                strOptString2 = strOptString3;
            }
            if (LJFF(strOptString2) && strOptString2 != null) {
                arrayList.add(strOptString2);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            strOptString3 = strOptString;
        } catch (Throwable th2) {
            th = th2;
        }
        if (!VegaAnchorConfig.LIZIZ() && strOptString3 == null && (!arrayList.isEmpty())) {
            Object value = VegaAnchorRequest.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((VegaAnchorCacheApi) value).getDreaminaShareIdInfo("https://dreamina-app.jianying.com/luckycat/cn/dreamina/anchors/v1/gen_share_id", new C505730Jlg(arrayList, strOptString3, 2)).timeout(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS17S1201000_12(handleShareIdDataInfo, (Function3<? super String, ? super Integer, ? super C505610JlU, Unit>) "dreamina", (String) i, (int) requestEnd, (Function1<? super Integer, Unit>) 3), 89), new AConsumerS99S0100000_12((Function1) new ALambdaS17S1201000_12(this, (C505670Jla) "dreamina", (String) requestEnd, (Function1<? super Integer, Unit>) i, 4), 89));
            return;
        }
        requestEnd.invoke(Integer.valueOf(i));
    }
}
