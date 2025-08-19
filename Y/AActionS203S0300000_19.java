package Y;

import X.C0X1W;
import X.C1461305h2;
import X.C799180VGn;
import X.InterfaceC800920VNf;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.countrycode.ChooseCountryDialog;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.OnTwoStepFaceLiveAuthResult;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class AActionS203S0300000_19 implements Action {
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

    public static final void run$0(AActionS203S0300000_19 aActionS203S0300000_19) {
        ((ChooseCountryDialog) aActionS203S0300000_19.l0).countries.addAll((List) aActionS203S0300000_19.l1);
        List<CountryCode> list = ((ChooseCountryDialog) aActionS203S0300000_19.l0).countries;
        CountryCode countryCode = CountryCode.LJ;
        list.addAll(C799180VGn.LIZ());
        ((C1461305h2) aActionS203S0300000_19.l2).notifyDataSetChanged();
    }

    public static final void run$1(AActionS203S0300000_19 aActionS203S0300000_19) {
        String string;
        if (!((Ref.BooleanRef) aActionS203S0300000_19.l0).element) {
            DmtToast.makeNeutralToast((Context) aActionS203S0300000_19.l1, R.string.__res_0x7f116154).show();
            InterfaceC800920VNf interfaceC800920VNf = ((OnTwoStepFaceLiveAuthResult) aActionS203S0300000_19.l2).b;
            if (interfaceC800920VNf != null) {
                Context context = (Context) aActionS203S0300000_19.l1;
                if (context == null || (string = context.getString(R.string.__res_0x7f116154)) == null) {
                    string = "";
                }
                interfaceC800920VNf.onError(-1, string);
            }
        }
        C0X1W.LIZ(((OnTwoStepFaceLiveAuthResult) aActionS203S0300000_19.l2).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS203S0300000_19(Object obj, ChooseCountryDialog chooseCountryDialog, List<CountryCode> list, C1461305h2 c1461305h2) {
        this.$t = c1461305h2;
        this.l0 = obj;
        this.l1 = chooseCountryDialog;
        this.l2 = list;
    }
}
