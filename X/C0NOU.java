package X;

import X.C0NPE;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.holder.WindowExtensionLynxModule;
import com.bytedance.android.window.shop.holder.WindowGenericHolderKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NOU, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NOU<T extends C0NPE> extends C0NL6<T> {
    public final Function1<T, QModel> r;
    public final QUIManager s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f1837t;
    public final Lazy u;
    public final Lazy v;

    public abstract QIPresenter q2(Fragment fragment);

    public boolean r2() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // X.C0NL6
    public final void p2() throws JSONException {
        C595900NIr.LIZIZ(this.s);
        if (r2()) {
            this.s.unbind(WindowExtensionLynxModule.class);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hb_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                List<View> children = ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                if (children != null) {
                    Iterator<T> it = children.iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setVisibility(8);
                    }
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // X.C0NL6
    public void l2(T vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.f1837t.getValue();
        if (r2()) {
            this.v.getValue();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hb_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            C0NJY c0njy = vo.b;
            if (c0njy != null && !c0njy.LIZLLL()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, C357840Dtj.LIZIZ(8), 0, 0);
                }
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
            }
            this.s.bind(WindowExtensionLynxModule.class, vo.b);
        }
        C595900NIr.LIZ(this.r.invoke(vo), this.s);
    }

    public /* synthetic */ C0NOU(Fragment fragment, View view) {
        this(view, fragment, WindowGenericHolderKt.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NOU(View view, Fragment fragment, Function1 modelTransformer) {
        super(view);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(modelTransformer, "modelTransformer");
        this.r = modelTransformer;
        this.s = new QUIManager();
        this.f1837t = LazyKt__LazyJVMKt.lazy(new ALambdaS288S0300000_14((C0NOU) this, (C0NOU<C0NPE>) view, (View) fragment, (Fragment) 32));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, (C0NOU<C0NPE>) 549));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14((C0NOU) this, (C0NOU<C0NPE>) fragment, (Fragment) 125));
    }
}
