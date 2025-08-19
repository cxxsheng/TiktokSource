package X;

import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS762S0100000_9;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849910XFq extends BaseSideBarCellComponent {
    public DuxTextView p;
    public List<C319270CWs> q;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        if (this.a.LJ.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        C849860XFl c849860XFl = this.a;
        if (c849860XFl.LIZIZ) {
            DuxTextView duxTextView = this.p;
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c849860XFl.LIZ.requireContext(), R.color.__res_0x7f060e04));
            }
        } else {
            DuxTextView duxTextView2 = this.p;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c849860XFl.LIZ.requireContext(), R.color.__res_0x7f060e05));
            }
        }
        DuxTextView duxTextView3 = this.p;
        if (duxTextView3 != null) {
            duxTextView3.setText(LJJJJL());
        }
    }

    public final String LJJJJL() {
        Date date = new Date(new ActivityTimeManager().LIZJ() * 1000);
        int hours = (date.getHours() * 3600) + (date.getMinutes() * 60) + date.getSeconds();
        List<C319270CWs> list = this.q;
        if (list != null) {
            for (C319270CWs c319270CWs : list) {
                long jLIZIZ = c319270CWs.LIZIZ();
                long jLIZ = c319270CWs.LIZ();
                long j = hours;
                if (jLIZIZ <= j && j <= jLIZ) {
                    return c319270CWs.LIZJ();
                }
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849910XFq(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) throws Throwable {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.LIZ.requireContext()), R.layout.__res_0x7f0d15a5, viewGroup, false);
        this.p = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_f_res_0x7f0aca94);
        if (Intrinsics.areEqual(bundle.getString("module_ui_type", ""), SideBarConst$ModuleUiType.TOP_AREA_HORIZONTAL_CAPSULE.getValue()) && (duxTextView = this.p) != null) {
            duxTextView.setTextSize(1, 17.0f);
        }
        C849930XFs.LIZ.LIZ(this.p, C849930XFs.LJIIIZ().LJIILIIL().LIZIZ());
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS762S0100000_9(this, 10)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 70));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
