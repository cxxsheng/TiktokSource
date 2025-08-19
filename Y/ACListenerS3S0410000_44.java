package Y;

import X.C19NF;
import X.C19NG;
import android.content.DialogInterface;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper;
import com.ss.ugc.aweme.RelatedVideoStruct;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS48S0010000_44;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ACListenerS3S0410000_44 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S0410000_44 aCListenerS3S0410000_44, DialogInterface dialogInterface, int i) {
        String str;
        dialogInterface.dismiss();
        XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper = (XiGuaRelativeVideoHelper) aCListenerS3S0410000_44.l0;
        RelatedVideoStruct relatedVideoStruct = ((Aweme) aCListenerS3S0410000_44.l1).relatedVideo;
        if (relatedVideoStruct != null) {
            str = relatedVideoStruct.awemeId;
        } else {
            str = null;
        }
        xiGuaRelativeVideoHelper.LIZ(str, "cancel", ((Ref.BooleanRef) aCListenerS3S0410000_44.l2).element);
        XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper2 = (XiGuaRelativeVideoHelper) aCListenerS3S0410000_44.l0;
        Aweme aweme = (Aweme) aCListenerS3S0410000_44.l1;
        boolean z = ((Ref.BooleanRef) aCListenerS3S0410000_44.l2).element;
        boolean z2 = aCListenerS3S0410000_44.z4;
        Function1 function1 = (Function1) aCListenerS3S0410000_44.l3;
        xiGuaRelativeVideoHelper2.getClass();
        Lazy<Keva> lazy = XiGuaRelativeVideoHelper.LJ;
        C19NF.LIZ().storeBoolean("xg_native_lv_diversion_checked", z);
        XiGuaDiversionCacheHelper.LJ(z);
        if (z) {
            C19NF.LIZ().storeInt("xg_native_lv_diversion_enter_type", 1);
            XiGuaDiversionCacheHelper.LIZLLL(1);
        } else if (z2) {
            C19NF.LIZ().storeInt("xg_native_lv_diversion_enter_type", 0);
            XiGuaDiversionCacheHelper.LIZLLL(0);
        }
        function1.invoke(1);
        C19NG.LIZJ(aweme, xiGuaRelativeVideoHelper2.LIZ, xiGuaRelativeVideoHelper2.LIZJ, xiGuaRelativeVideoHelper2.LIZLLL, new ALambdaS48S0010000_44(z, 5));
        XiGuaDiversionHelper.LJ(z2);
    }

    public static final void onClick$1(ACListenerS3S0410000_44 aCListenerS3S0410000_44, DialogInterface dialogInterface, int i) {
        String str;
        dialogInterface.dismiss();
        XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper = (XiGuaRelativeVideoHelper) aCListenerS3S0410000_44.l0;
        RelatedVideoStruct relatedVideoStruct = ((Aweme) aCListenerS3S0410000_44.l1).relatedVideo;
        if (relatedVideoStruct != null) {
            str = relatedVideoStruct.awemeId;
        } else {
            str = null;
        }
        xiGuaRelativeVideoHelper.LIZ(str, "confirm", ((Ref.BooleanRef) aCListenerS3S0410000_44.l2).element);
        XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper2 = (XiGuaRelativeVideoHelper) aCListenerS3S0410000_44.l0;
        Aweme aweme = (Aweme) aCListenerS3S0410000_44.l1;
        boolean z = ((Ref.BooleanRef) aCListenerS3S0410000_44.l2).element;
        boolean z2 = aCListenerS3S0410000_44.z4;
        Function1 function1 = (Function1) aCListenerS3S0410000_44.l3;
        xiGuaRelativeVideoHelper2.getClass();
        Lazy<Keva> lazy = XiGuaRelativeVideoHelper.LJ;
        C19NF.LIZ().storeBoolean("xg_native_lv_diversion_checked", z);
        XiGuaDiversionCacheHelper.LJ(z);
        if (z) {
            C19NF.LIZ().storeInt("xg_native_lv_diversion_enter_type", 2);
            XiGuaDiversionCacheHelper.LIZLLL(2);
        } else if (z2) {
            C19NF.LIZ().storeInt("xg_native_lv_diversion_enter_type", 0);
            XiGuaDiversionCacheHelper.LIZLLL(0);
        }
        function1.invoke(2);
        C19NG.LIZIZ(aweme, xiGuaRelativeVideoHelper2.LIZ, xiGuaRelativeVideoHelper2.LIZJ, xiGuaRelativeVideoHelper2.LIZLLL, new ALambdaS48S0010000_44(z, 4));
        XiGuaDiversionHelper.LJ(z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS3S0410000_44(XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper, XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper2, Aweme aweme, Ref.BooleanRef booleanRef, boolean z, Function1<? super Integer, Unit> function1) {
        this.$t = function1;
        this.l0 = xiGuaRelativeVideoHelper;
        this.l1 = xiGuaRelativeVideoHelper2;
        this.l2 = aweme;
        this.z4 = booleanRef;
        this.l3 = z;
    }
}
