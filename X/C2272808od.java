package X;

import android.animation.LayoutTransition;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2272808od extends C2377609Df {
    public final Lazy a = TeenQuickExtKt.LIZIZ(this, C2271808oT.class);
    public final Lazy b = TeenQuickExtKt.LIZ(this, TeenFeedActionVM.class);
    public C1309020k3l c;

    public final LinearLayout T() {
        return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.z7j);
    }

    public final int V() {
        LinearLayout linearLayoutT = T();
        if (linearLayoutT != null) {
            Iterator<View> it = new C02W4(linearLayoutT).iterator();
            int i = 0;
            while (it.hasNext()) {
                View next = it.next();
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual("SpeedPlaySelectorView", next.getTag())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final List<C2271708oS> U() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Float fLIZ = C2272208oX.LIZ(UiExtKt.LJIIJ(QPresenterKt.getContext(this)));
        List listLIZIZ = C2272208oX.LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator it = ((ArrayList) listLIZIZ).iterator();
        while (it.hasNext()) {
            C2271708oS c2271708oS = (C2271708oS) it.next();
            arrayList.add(new C2271708oS(Boolean.valueOf(Intrinsics.areEqual(fLIZ, c2271708oS.LIZIZ)), c2271708oS.LIZIZ, c2271708oS.LIZ));
        }
        return arrayList;
    }

    @Override // X.C2377609Df, com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C2273108og c2273108og;
        super.onBind(qModel);
        C1309020k3l c1309020k3l = null;
        if ((qModel instanceof C2273108og) && (c2273108og = (C2273108og) qModel) != null) {
            c1309020k3l = c2273108og.a;
        }
        this.c = c1309020k3l;
    }

    public static void W(LinearLayout linearLayout) {
        if (linearLayout.getLayoutTransition() == null) {
            LayoutTransition layoutTransition = new LayoutTransition();
            InterpolatorC291790BPa interpolatorC291790BPa = new InterpolatorC291790BPa(0.46f, 0.18f);
            layoutTransition.setInterpolator(0, interpolatorC291790BPa);
            layoutTransition.setInterpolator(1, interpolatorC291790BPa);
            layoutTransition.setAnimateParentHierarchy(false);
            linearLayout.setLayoutTransition(layoutTransition);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C2271808oT c2271808oT = (C2271808oT) this.a.getValue();
        if (c2271808oT != null) {
            c2271808oT.a.observe(getQContext().lifecycleOwner(), new C03M8(new ALambdaS888S0100000_4(this, 723)));
        }
    }
}
