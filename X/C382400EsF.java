package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorItemFactory$LoadMoreVH$onBind$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0EsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382400EsF extends C21620219cb {
    public final GetCoCreatorViewModel a;
    public final View b;
    public final View c;

    @Override // X.C21620219cb
    public final void h2(C21618719cM data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.a.a) {
            ViewExtensionsKt.LJIIJJI(this.b, true);
            ViewExtensionsKt.LJIIJJI(this.c, false);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.a), null, null, new CoCreatorItemFactory$LoadMoreVH$onBind$1(this, null), 3, null);
        } else {
            ViewExtensionsKt.LJIIJJI(this.b, false);
            ViewExtensionsKt.LJIIJJI(this.c, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C382400EsF(LayoutInflater inflater, ViewGroup parent, GetCoCreatorViewModel coCreatorLoader) {
        super(R.layout.__res_0x7f0d0813, inflater, parent);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(coCreatorLoader, "coCreatorLoader");
        this.a = coCreatorLoader;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
