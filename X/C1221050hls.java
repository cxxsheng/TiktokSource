package X;

import X.C1221070hlu;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221050hls implements InterfaceC1057950dWo {
    public static final /* synthetic */ int k = 0;
    public boolean a;
    public boolean b;
    public ImageView c;
    public View d;
    public TextView e;
    public View.OnClickListener f;
    public C1221070hlu g;
    public Function0<? extends FeedParam> h;
    public Function0<? extends Aweme> i;
    public Function0<String> j;

    @Override // X.InterfaceC1057950dWo
    public final void LJLJJI() {
    }

    @Override // X.InterfaceC1057950dWo
    public final C1057940dWn Sq0() {
        return null;
    }

    @Override // X.InterfaceC1057950dWo
    public final boolean dU() {
        return false;
    }

    @Override // X.InterfaceC1057950dWo
    public final void hz(String str) {
    }

    @Override // X.InterfaceC1057950dWo
    public final boolean se1() {
        return false;
    }

    @Override // X.InterfaceC1057950dWo
    public final void uP0() {
    }

    @Override // X.InterfaceC1057950dWo
    public final void vi0(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC1057950dWo
    public final C1057940dWn yt() {
        return null;
    }

    @Override // X.InterfaceC1057950dWo
    public final String kH() {
        if (this.a) {
            return "personal_comment_visitor";
        }
        return "personal_comment";
    }

    @Override // X.InterfaceC1057950dWo
    public final View kx() {
        if (this.a) {
            return this.d;
        }
        return this.c;
    }

    @Override // X.InterfaceC1057950dWo
    public final View uS() {
        if (this.a) {
            return this.d;
        }
        return this.c;
    }

    public final void LIZIZ(C1221070hlu searchPrefetchDataBean) {
        Intrinsics.checkNotNullParameter(searchPrefetchDataBean, "searchPrefetchDataBean");
        this.b = true;
        this.g = searchPrefetchDataBean;
        View.OnClickListener onClickListener = this.f;
        if (onClickListener != null) {
            onClickListener.onClick(this.c);
        }
    }

    public final void LIZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ka__res_0x7f0a4648);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ogy);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._28q_res_0x7f0abd86);
    }

    @Override // X.InterfaceC1057950dWo
    public final boolean dQ0(boolean z, View view, MotionEvent motionEvent) {
        FeedParam feedParamInvoke;
        Aweme awemeInvoke;
        Function0<? extends FeedParam> function0 = this.h;
        String strInvoke = null;
        if (function0 != null && (feedParamInvoke = function0.invoke()) != null) {
            C1IUN c1iun = C1IUN.LIZJ;
            Intrinsics.checkNotNull(view);
            Function0<? extends Aweme> function02 = this.i;
            if (function02 != null) {
                awemeInvoke = function02.invoke();
            } else {
                awemeInvoke = null;
            }
            Function0<String> function03 = this.j;
            if (function03 != null) {
                strInvoke = function03.invoke();
            }
            return c1iun.N(motionEvent, view, awemeInvoke, strInvoke, feedParamInvoke.getEventType(), true, true, new Function5<Boolean, Boolean, Boolean, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.detailpage.SearchEntranceAbilityDetailPage$onSearchTouch$1
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    boolean zBooleanValue3 = bool3.booleanValue();
                    boolean zBooleanValue4 = bool4.booleanValue();
                    bool5.booleanValue();
                    C1221070hlu c1221070hlu = new C1221070hlu();
                    c1221070hlu.LIZ = zBooleanValue;
                    c1221070hlu.LIZIZ = zBooleanValue2;
                    c1221070hlu.LIZJ = zBooleanValue3;
                    c1221070hlu.LJ = zBooleanValue4;
                    this.this$0.LIZIZ(c1221070hlu);
                    return Unit.INSTANCE;
                }
            });
        }
        return false;
    }

    @Override // X.InterfaceC1057950dWo
    public final void px0(C1221070hlu searchPrefetchDataBean, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(searchPrefetchDataBean, "searchPrefetchDataBean");
        this.b = true;
        View.OnClickListener onClickListener = this.f;
        if (onClickListener != null) {
            onClickListener.onClick(this.c);
        }
    }
}
