package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332980kgP extends RecyclerView.ViewHolder {
    public final BehaviorSubject<LiveCircleItem> a;
    public final CompositeDisposable b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final FrameLayout f;
    public final DmtTextView g;
    public Disposable h;

    public final void h2(boolean z) {
        if (z) {
            C0IED.LIZJ(this.g, this.itemView.getContext().getString(R.string.__res_0x7f1110b8));
            this.g.setBackground(null);
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f060040));
            return;
        }
        C0IED.LIZJ(this.g, this.itemView.getContext().getString(R.string.__res_0x7f1110b7));
        this.g.setBackgroundResource(R.drawable.__res_0x7f080f3a);
        this.itemView.setBackground(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1332980kgP(View iteView, BehaviorSubject<LiveCircleItem> currentCircleSubject, CompositeDisposable compositeDisposable) {
        super(iteView);
        Intrinsics.checkNotNullParameter(iteView, "iteView");
        Intrinsics.checkNotNullParameter(currentCircleSubject, "currentCircleSubject");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.a = currentCircleSubject;
        this.b = compositeDisposable;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1xm_res_0x7f0ab579);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1xn_res_0x7f0ab57a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n_k_res_0x7f0a5fb0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cex);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        smartImageView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(C08SH.LIZ(2)));
    }
}
