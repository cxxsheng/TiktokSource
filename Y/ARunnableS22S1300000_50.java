package Y;

import X.C1140840fgV;
import X.C1FDY;
import X.C1FE2;
import X.C1G1J;
import X.C1G1K;
import X.C1G1M;
import X.C2307541FDx;
import X.C2307551FDy;
import X.C2307561FDz;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUpdateType;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.FreeFlowToast.experiment.FreeFlowToastConfig;
import kotlin.Lazy;

/* loaded from: classes47.dex */
public class ARunnableS22S1300000_50 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS22S1300000_50 aRunnableS22S1300000_50) {
        C1G1M c1g1m = (C1G1M) aRunnableS22S1300000_50.l1;
        Context context = (Context) aRunnableS22S1300000_50.l2;
        String str = aRunnableS22S1300000_50.s0;
        C1G1K c1g1k = (C1G1K) aRunnableS22S1300000_50.l3;
        c1g1m.getClass();
        String strLIZJ = c1g1k.LIZJ();
        if (TextUtils.isEmpty(strLIZJ)) {
            strLIZJ = context.getString(R.string.__res_0x7f110532);
        }
        DuxToast.showText(context, strLIZJ);
        Lazy<Gson> lazy = FreeFlowToastConfig.LJ;
        C1G1J.LIZLLL(str);
        C1140840fgV.LIZIZ(strLIZJ);
    }

    public static final void run$1(ARunnableS22S1300000_50 aRunnableS22S1300000_50) {
        C1FDY c1fdy = (C1FDY) aRunnableS22S1300000_50.l1;
        String str = aRunnableS22S1300000_50.s0;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS22S1300000_50.l2;
        C1FE2 c1fe2 = (C1FE2) aRunnableS22S1300000_50.l3;
        U u = c1fdy.LIZIZ;
        if (u != 0) {
            u.updateValue(str, uIAnnotationUpdateType, new C2307551FDy(c1fe2));
        } else {
            C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr);
        }
        C2307561FDz.LIZIZ();
    }

    public ARunnableS22S1300000_50(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
