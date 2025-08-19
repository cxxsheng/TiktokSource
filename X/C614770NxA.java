package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614770NxA extends RecyclerView.Adapter<ViewOnClickListenerC614760Nx9> {
    public final ShopSearchViewModel a;
    public final QContext b;
    public final List<C614790NxC> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C614770NxA(ShopSearchViewModel viewModel, QContext qContext) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.a = viewModel;
        this.b = qContext;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = ViewOnClickListenerC614760Nx9.i;
        ShopSearchViewModel viewModel = this.a;
        QContext qContext = this.b;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewOnClickListenerC614760Nx9(IAsyncInflater.DefaultImpls.getView$default(companion.get(context), R.layout.__res_0x7f0d0ed1, parent, false, 4, null), viewModel, qContext);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        ViewOnClickListenerC614760Nx9 holder = (ViewOnClickListenerC614760Nx9) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C614790NxC c614790NxC = (C614790NxC) ((ArrayList) this.c).get(i);
        int i2 = 0;
        if (((ArrayList) this.c).size() == i + 1) {
            z = true;
        } else {
            z = false;
        }
        c614790NxC.LJI = z;
        holder.getClass();
        holder.d = c614790NxC;
        holder.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.y7_);
        holder.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.y7__res_0x7f0aa42f);
        holder.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.y78);
        holder.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.a7l);
        C614790NxC c614790NxC2 = holder.d;
        C614790NxC c614790NxC3 = null;
        if (c614790NxC2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC2 = null;
        }
        SpannableString spannableString = new SpannableString(c614790NxC2.LIZIZ);
        C614790NxC c614790NxC4 = holder.d;
        if (c614790NxC4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC4 = null;
        }
        List<C2580909xE> list = c614790NxC4.LIZ;
        if (list != null) {
            for (C2580909xE c2580909xE : list) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-50350), c2580909xE.LIZ(), c2580909xE.LIZIZ() + 1, 33);
            }
        }
        TextView textView = holder.e;
        if (textView != null) {
            textView.setText(spannableString);
        }
        C614790NxC c614790NxC5 = holder.d;
        if (c614790NxC5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC5 = null;
        }
        if (C337620D5h.LIZJ(c614790NxC5.LIZJ)) {
            SimpleDraweeView simpleDraweeView = holder.f;
            if (simpleDraweeView != null) {
                C614790NxC c614790NxC6 = holder.d;
                if (c614790NxC6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sugItem");
                    c614790NxC6 = null;
                }
                ImageHelper.LJ(simpleDraweeView, c614790NxC6.LIZJ, holder.b.p, null, null, 120);
                ExtensionsKt.visible(simpleDraweeView);
            }
        } else {
            SimpleDraweeView simpleDraweeView2 = holder.f;
            if (simpleDraweeView2 != null) {
                ExtensionsKt.gone(simpleDraweeView2);
            }
        }
        View view = holder.h;
        if (view != null) {
            C614790NxC c614790NxC7 = holder.d;
            if (c614790NxC7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            } else {
                c614790NxC3 = c614790NxC7;
            }
            if (c614790NxC3.LJI) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, holder);
        ImageView imageView = holder.g;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, holder);
        }
        holder.i2("trending_words_show");
    }
}
