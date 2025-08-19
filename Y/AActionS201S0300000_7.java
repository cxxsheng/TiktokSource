package Y;

import X.C0OP6;
import X.InterfaceC20565515So;
import com.bytedance.android.ec.model.response.CommentSurveyDTO;
import com.bytedance.android.ec.model.response.SurveyEventRule;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.comment.PostSource;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.buynow.opt.BuyNowPrefetcher;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import io.reactivex.functions.Action;

/* loaded from: classes53.dex */
public class AActionS201S0300000_7 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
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

    public static final void run$1(AActionS201S0300000_7 aActionS201S0300000_7) {
        ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger").d("prefetchIfNeedWithDelay after 1s");
        BuyNowPrefetcher.LIZLLL((C0OP6) aActionS201S0300000_7.l0, (PrefetchExtraParams) aActionS201S0300000_7.l1, (BuyNowPrefetchType) aActionS201S0300000_7.l2);
    }

    public static final void run$0(AActionS201S0300000_7 aActionS201S0300000_7) {
        int times;
        ((CommentQuestionnaireLayout) aActionS201S0300000_7.l0).setVisibility(8);
        InterfaceC20565515So interfaceC20565515So = (InterfaceC20565515So) aActionS201S0300000_7.l1;
        PostSource postSource = PostSource.NOT_CLICK;
        SurveyEventRule eventRule = ((CommentSurveyDTO) aActionS201S0300000_7.l2).getEventRule();
        if (eventRule != null) {
            times = eventRule.getTimes();
        } else {
            times = 0;
        }
        interfaceC20565515So.LJIIZILJ(postSource, -1, times);
    }

    public AActionS201S0300000_7(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
