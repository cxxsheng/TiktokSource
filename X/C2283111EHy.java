package X;

import android.R;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283111EHy extends C14FC {
    public static final /* synthetic */ int n = 0;
    public final View b;
    public final InterfaceC1965107g6 c;
    public final boolean d;
    public final String e;
    public final String f;
    public final Function1<ViewGroup, Boolean> g;
    public final DialogShowingManager h;
    public View i;
    public View j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public AnimationImageView f4777m;

    static {
        new C2283081EHv();
    }

    public final View LIZIZ() {
        View view = this.i;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guideRoot");
        return null;
    }

    public static boolean LIZJ(MotionEvent motionEvent, View view) {
        float x = motionEvent.getX() - view.getLeft();
        float y = motionEvent.getY() - view.getTop();
        if (x >= 0.0f && y >= 0.0f && x < view.getRight() - view.getLeft() && y < view.getBottom() - view.getTop()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2283111EHy(ViewGroup viewContainer, View holderRoot, InterfaceC1965107g6 viewPager, String guideAnimSource, String guideHintText, Function1 handleView) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(holderRoot, "holderRoot");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(guideAnimSource, "guideAnimSource");
        Intrinsics.checkNotNullParameter(guideHintText, "guideHintText");
        Intrinsics.checkNotNullParameter(handleView, "handleView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer.getRootView(), R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.b = holderRoot;
        this.c = viewPager;
        this.d = true;
        this.e = guideAnimSource;
        this.f = guideHintText;
        this.g = handleView;
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.h = companion.getInstance(context);
    }
}
