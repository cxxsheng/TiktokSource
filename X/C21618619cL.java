package X;

import X.C0YU2;
import X.C21618619cL;
import android.animation.AnimatorSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateVM;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.19cL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21618619cL extends C21620219cb {
    public final CoCreateActionPresenter a;
    public final FragmentActivity b;
    public final RelativeLayout c;
    public final SmartAvatarImageView d;
    public final AvatarImageWithLive e;
    public final LiveCircleView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxButton i;
    public final DuxButton j;
    public final DuxButton k;
    public final DuxButton l;

    /* renamed from: m, reason: collision with root package name */
    public CoCreatorStruct f4533m;
    public C0YU2 n;
    public final Lazy o;
    public final Lazy p;
    public Job q;

    public boolean k2(CoCreatorStruct coCreatorStruct) {
        throw null;
    }

    public static final void j2(C21618619cL c21618619cL) {
        AvatarImageWithLive avatarImageWithLive = c21618619cL.e;
        if (avatarImageWithLive != null) {
            avatarImageWithLive.LIZJ();
        }
        c21618619cL.d.setVisibility(0);
        AvatarImageWithLive avatarImageWithLive2 = c21618619cL.e;
        if (avatarImageWithLive2 != null) {
            avatarImageWithLive2.setVisibility(8);
        }
        C0YU2 c0yu2 = c21618619cL.n;
        if (c0yu2 != null) {
            c0yu2.LJII();
        }
        C0YU2 c0yu22 = c21618619cL.n;
        if (c0yu22 != null) {
            c0yu22.LIZJ();
            AnimatorSet animatorSet = c0yu22.LJIIIZ;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            View view = c0yu22.LJ;
            if (view != null) {
                view.removeOnAttachStateChangeListener(c0yu22.LJIIZILJ);
                c0yu22.LJ.setScaleX(1.0f);
                c0yu22.LJ.setScaleY(1.0f);
            }
        }
    }

    public static void i2(SmartCircleImageView smartCircleImageView, UrlModel urlModel) {
        if (smartCircleImageView == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(301));
        lightenImageRequestBuilderLoad.LJJIZ = false;
        lightenImageRequestBuilderLoad.into(smartCircleImageView);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21618619cL(LayoutInflater inflater, ViewGroup parent, CoCreateActionPresenter presenter) {
        super(R.layout.__res_0x7f0d0815, inflater, parent);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.b = presenter.LIZ;
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_container);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = (AvatarImageWithLive) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d02);
        this.f = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zx_res_0x7f0ac272);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d03);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d06);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.i = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0w);
        this.j = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0x);
        this.k = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0v);
        this.l = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0y);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 295));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 229));
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.ss.android.ugc.aweme.feed.cocreate.panel.BaseCoCreatorItem$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Job job = this.a.q;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                C0YU2 c0yu2 = this.a.n;
                if (c0yu2 != null) {
                    c0yu2.LIZJ();
                }
                ((CoCreateVM) this.a.o.getValue()).b.removeObserver((Observer) this.a.p.getValue());
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C21618619cL c21618619cL = this.a;
                c21618619cL.q = CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(FlowKt.asSharedFlow(((CoCreateVM) c21618619cL.o.getValue()).e), new BaseCoCreatorItem$1$onViewAttachedToWindow$1(this.a, null)), LifecycleOwnerKt.getLifecycleScope(this.a.b));
                QLiveData<CoCreatorStruct> qLiveData = ((CoCreateVM) this.a.o.getValue()).b;
                C21618619cL c21618619cL2 = this.a;
                qLiveData.observe(c21618619cL2.b, (Observer) c21618619cL2.p.getValue());
            }
        });
    }
}
