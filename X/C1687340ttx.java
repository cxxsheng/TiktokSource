package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggClickPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687340ttx extends C1687390tu2 {

    /* renamed from: m, reason: collision with root package name */
    public final C1687330ttw f3646m;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DiggCntPresenter());
        if (this.f3646m.LIZIZ) {
            arrayList.add(new DiggClickPresenter());
        }
        return arrayList;
    }

    @Override // X.AbstractC1687380tu1
    public final List<C085O<? extends View>> LJJIJIIJI() {
        ArrayList arrayList = new ArrayList();
        if (this.f3646m.LIZJ) {
            arrayList.add(new C08SC());
            return arrayList;
        }
        arrayList.add(new C085O<ViewGroup>() { // from class: X.07xc
            @Override // X.C085O
            public final void getId() {
            }

            @Override // X.C085O
            public final void LIZ(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                TextView textView;
                if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_text)) != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextSecondary));
                }
                ViewGroup.LayoutParams layoutParams = null;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                }
            }
        });
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1687340ttx(C1687330ttw diggConfig) {
        super(diggConfig.LIZLLL);
        Intrinsics.checkNotNullParameter(diggConfig, "diggConfig");
        this.f3646m = diggConfig;
    }
}
