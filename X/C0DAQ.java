package X;

import Y.ACallableS0S1320000_7;
import Y.ACallableS105S0200000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;

/* renamed from: X.0DAQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        if (BusinessSample.getAB_DETAIL_EVENT_ASYNC_POST() == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Context context) {
        if (!LIZLLL()) {
            C0D93.LIZJ(new C323650Cfg(), context, null);
        } else {
            Single.fromCallable(new ACallableS105S0200000_7(context, 2, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    public static void LIZ(PromotionProductStruct promotionProductStruct, Context context, boolean z, String str) {
        String str2;
        PromotionProductExtraStruct extraInfo;
        if (!LIZLLL()) {
            C0DAU c0dau = new C0DAU();
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && extraInfo.getAdditionModulesInfo() != null) {
                c0dau.a = ProfileManager.VERSION;
            } else {
                c0dau.a = "0";
            }
            if (z) {
                str2 = "full_screen";
            } else {
                str2 = "half_screen";
            }
            c0dau.b = str2;
            c0dau.c = str;
            C0D93.LIZJ(c0dau, context, null);
            return;
        }
        Single.fromCallable(new ACallableS0S1320000_7(2, context, promotionProductStruct, z, str, false, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LIZJ(PromotionProductStruct promotionProductStruct, Context context, boolean z, String str) {
        String str2;
        PromotionProductExtraStruct extraInfo;
        if (!LIZLLL()) {
            C0DAT c0dat = new C0DAT();
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && extraInfo.getAdditionModulesInfo() != null) {
                c0dat.a = ProfileManager.VERSION;
            } else {
                c0dat.a = "0";
            }
            if (z) {
                str2 = "full_screen";
            } else {
                str2 = "half_screen";
            }
            c0dat.b = str2;
            c0dat.c = str;
            C0D93.LIZJ(c0dat, context, null);
            return;
        }
        Single.fromCallable(new ACallableS0S1320000_7(2, context, promotionProductStruct, z, str, false, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }
}
