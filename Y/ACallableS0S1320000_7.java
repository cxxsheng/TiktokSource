package Y;

import X.C0D93;
import X.C0DAT;
import X.C0DAU;
import X.C330200CqF;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.ec.model.response.anchorv3.PromotionAdditionModulesInfoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS0S1320000_7 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;
    public boolean z5;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1320000_7 aCallableS0S1320000_7) {
        PromotionAdditionModulesInfoDTO additionModulesInfo;
        String str;
        PromotionProductExtraStruct extraInfo;
        C0DAU c0dau = new C0DAU();
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S1320000_7.l3;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
            additionModulesInfo = extraInfo.getAdditionModulesInfo();
        } else {
            additionModulesInfo = null;
        }
        if (additionModulesInfo != null) {
            c0dau.a = ProfileManager.VERSION;
        } else {
            c0dau.a = "0";
        }
        if (aCallableS0S1320000_7.z4) {
            str = "full_screen";
        } else {
            str = "half_screen";
        }
        c0dau.b = str;
        c0dau.c = aCallableS0S1320000_7.s0;
        if (aCallableS0S1320000_7.z5) {
            c0dau.d = "product_fullscreen_card";
        }
        Integer num = (Integer) aCallableS0S1320000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dau, (Context) aCallableS0S1320000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dau, (Context) aCallableS0S1320000_7.l2);
            }
        }
        c0dau.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dau.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dau;
    }

    public static final Object call$1(ACallableS0S1320000_7 aCallableS0S1320000_7) {
        PromotionAdditionModulesInfoDTO additionModulesInfo;
        String str;
        PromotionProductExtraStruct extraInfo;
        C0DAT c0dat = new C0DAT();
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S1320000_7.l3;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
            additionModulesInfo = extraInfo.getAdditionModulesInfo();
        } else {
            additionModulesInfo = null;
        }
        if (additionModulesInfo != null) {
            c0dat.a = ProfileManager.VERSION;
        } else {
            c0dat.a = "0";
        }
        if (aCallableS0S1320000_7.z4) {
            str = "full_screen";
        } else {
            str = "half_screen";
        }
        c0dat.b = str;
        c0dat.c = aCallableS0S1320000_7.s0;
        if (aCallableS0S1320000_7.z5) {
            c0dat.d = "product_fullscreen_card";
        }
        Integer num = (Integer) aCallableS0S1320000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dat, (Context) aCallableS0S1320000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dat, (Context) aCallableS0S1320000_7.l2);
            }
        }
        c0dat.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dat.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dat;
    }

    public ACallableS0S1320000_7(Integer num, Context context, PromotionProductStruct promotionProductStruct, boolean z, String str, boolean z2, int i) {
        this.$t = i;
        this.l1 = num;
        this.l2 = context;
        this.l3 = promotionProductStruct;
        this.z4 = z;
        this.s0 = str;
        this.z5 = z2;
    }
}
