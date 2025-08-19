package X;

import Y.AObjectS185S0100000_50;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FU3, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FU3<DATA> implements C1FU5<DATA> {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC568420MAz<DATA> LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final BehaviorSubject<AbstractC2311921FUt> LJFF;
    public ViewGroup LJI;
    public TextView LJII;
    public View LJIIIIZZ;

    @Override // X.C1FU5
    public final ViewGroup LIZ() {
        return LIZLLL();
    }

    public void LJFF() {
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LIZJ;
        if (interfaceC568420MAz != null) {
            interfaceC568420MAz.Z20();
        }
    }

    @Override // X.C1FU5
    public final Observable<AbstractC2311921FUt> LIZIZ() {
        Observable<AbstractC2311921FUt> observableHide = this.LJFF.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final ViewGroup LIZLLL() {
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public void LJ() {
        ViewGroup viewGroupLJIIIZ = LJIIIZ(this.LIZ);
        Intrinsics.checkNotNullParameter(viewGroupLJIIIZ, "<set-?>");
        this.LJI = viewGroupLJIIIZ;
        View viewLJIIIIZZ = LJIIIIZZ(LIZLLL());
        TextView textView = null;
        if (viewLJIIIIZZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIIIIZZ, new AbstractViewOnClickListenerC693200R0x(this) { // from class: X.1FU4
                public final /* synthetic */ C1FU3<Object> d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1100L);
                    this.d = this;
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    this.d.LJFF.onNext(C2311941FUv.LIZ);
                    this.d.LJFF();
                }
            });
        } else {
            viewLJIIIIZZ = null;
        }
        this.LJIIIIZZ = viewLJIIIIZZ;
        TextView textViewLJII = LJII(LIZLLL());
        if (textViewLJII != null) {
            textViewLJII.setText(this.LJ);
            textView = textViewLJII;
        }
        this.LJII = textView;
        ViewGroup content = LIZLLL();
        Intrinsics.checkNotNullParameter(content, "content");
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LIZJ;
        if (interfaceC568420MAz != null) {
            interfaceC568420MAz.Q71().observe(lifecycleOwner, new AObjectS185S0100000_50(this, 7));
            interfaceC568420MAz.kK0().observe(lifecycleOwner, new AObjectS185S0100000_50(this, 8));
        }
    }

    public void LJI(boolean z) {
        TextView textView = this.LJII;
        if (textView != null) {
            textView.setSelected(z);
        }
    }

    public TextView LJII(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zj3);
    }

    public View LJIIIIZZ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zj3);
    }

    public ViewGroup LJIIIZ(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3768, root, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public String LIZJ(int i, String confirmText) {
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        if (i > 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(confirmText);
            sb.append('(');
            sb.append(i);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return confirmText;
    }

    public C1FU3(ViewGroup root, LifecycleOwner lifecycleOwner, InterfaceC568420MAz<DATA> interfaceC568420MAz, boolean z, String confirmText) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = interfaceC568420MAz;
        this.LIZLLL = z;
        this.LJ = confirmText;
        BehaviorSubject<AbstractC2311921FUt> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJFF = behaviorSubjectCreate;
    }
}
