package X;

import Y.ACListenerS54S0200000_42;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.CollectionListFragment;
import com.ss.android.ugc.aweme.mix.publish.ui.CollectionListViewHolder;
import com.ss.android.ugc.aweme.payment.MixNewPaymentStatusType;
import com.ss.ugc.aweme.MixChargeStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.16aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20843316aa extends C14CV<RecyclerView.ViewHolder> {
    public final Fragment b;
    public final InterfaceC20843616ad c;
    public final String d;
    public final Aweme e;
    public final boolean f;
    public final Lazy g;
    public List<? extends MixStruct> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends MixStruct> list = this.h;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<? extends MixStruct> list = this.h;
        if (list == null || list.size() != i) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a0f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new CollectionListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c, this.d, this.e, this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        List<? extends MixStruct> list;
        MixStruct mixStruct;
        MixChargeStruct mixChargeStruct;
        long j;
        AddCompilationViewModel addCompilationViewModel;
        MixStruct mixStruct2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof CollectionListViewHolder) && (list = this.h) != null && (mixStruct = list.get(i)) != null) {
            CollectionListViewHolder collectionListViewHolder = (CollectionListViewHolder) holder;
            collectionListViewHolder.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(collectionListViewHolder.a, new ACListenerS54S0200000_42(mixStruct, collectionListViewHolder, 35));
            FrescoHelper.LJIIJJI(mixStruct.cover, (RemoteImageView) collectionListViewHolder.g.getValue());
            MaterialButton materialButton = (MaterialButton) collectionListViewHolder.h.getValue();
            Intrinsics.checkNotNullExpressionValue(materialButton, "<get-cornerTag>(...)");
            materialButton.setText("付费");
            materialButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(materialButton.getContext(), R.color.__res_0x7f061251));
            materialButton.setBackgroundTintList(ContextCompat.getColorStateList(materialButton.getContext(), R.color.__res_0x7f061250));
            MixChargeStruct mixChargeStruct2 = mixStruct.chargeInfo;
            if ((mixChargeStruct2 != null && mixChargeStruct2.chargeType == MixNewPaymentStatusType.PAYMENT_MIX.getValue()) || ((mixChargeStruct = mixStruct.chargeInfo) != null && mixChargeStruct.chargeType == MixNewPaymentStatusType.FREE_MIX_HAS_PAYMENT_VIDEO.getValue())) {
                ViewExtensionsKt.LJIIIIZZ(materialButton);
            } else {
                ViewExtensionsKt.makeGone(materialButton);
            }
            if (C1694890u68.LIZJ(mixStruct)) {
                collectionListViewHolder.a.setAlpha(0.34f);
            } else {
                collectionListViewHolder.a.setAlpha(1.0f);
            }
            C1698990uCk.LIZJ().LIZ((DuxTextView) collectionListViewHolder.i.getValue(), mixStruct);
            C1698990uCk.LIZJ().LIZJ(collectionListViewHolder.h.getValue(), collectionListViewHolder.i.getValue());
            Drawable drawable = ContextCompat.getDrawable(collectionListViewHolder.a.getContext(), R.drawable.__res_0x7f0848ab);
            if (drawable != null) {
                float f = 16;
                if (!C094Z.LIZ(drawable, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 12)) {
                    float f2 = 16;
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            ((AppCompatTextView) collectionListViewHolder.j.getValue()).setCompoundDrawables(drawable, null, null, null);
            ((TextView) collectionListViewHolder.j.getValue()).setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ((TextView) collectionListViewHolder.j.getValue()).setText(mixStruct.mixName);
            TextView textView = (TextView) collectionListViewHolder.k.getValue();
            Resources resources = collectionListViewHolder.a.getResources();
            Object[] objArr = new Object[1];
            MixStatisStruct mixStatisStruct = mixStruct.statis;
            if (mixStatisStruct != null) {
                j = mixStatisStruct.updatedToEpisode;
            } else {
                j = 0;
            }
            objArr[0] = C1HGI.LIZ(j);
            textView.setText(resources.getString(R.string.__res_0x7f115d47, objArr));
            C094Z.LIZLLL((TextView) collectionListViewHolder.j.getValue(), 15.0f, 1.15f, 1.3f);
            C094Z.LIZLLL((TextView) collectionListViewHolder.k.getValue(), 14.0f, 1.15f, 1.3f);
            AddCompilationViewModel addCompilationViewModelI2 = collectionListViewHolder.i2();
            if (addCompilationViewModelI2 != null && (mixStruct2 = addCompilationViewModelI2.e) != null) {
                if (Intrinsics.areEqual(mixStruct2.mixId, mixStruct.mixId)) {
                    collectionListViewHolder.h2().setImageDrawable(ContextCompat.getDrawable(collectionListViewHolder.a.getContext(), R.drawable.__res_0x7f081856));
                    collectionListViewHolder.h2().setAlpha(1.0f);
                } else {
                    collectionListViewHolder.h2().setImageDrawable(ContextCompat.getDrawable(collectionListViewHolder.a.getContext(), R.drawable.__res_0x7f082e4c));
                    collectionListViewHolder.h2().setAlpha(0.34f);
                }
            }
            AddCompilationViewModel addCompilationViewModel2 = (AddCompilationViewModel) this.g.getValue();
            if (addCompilationViewModel2 != null && addCompilationViewModel2.e != null && i == 0 && (addCompilationViewModel = (AddCompilationViewModel) this.g.getValue()) != null) {
                addCompilationViewModel.f = collectionListViewHolder;
            }
        }
    }

    public C20843316aa(CollectionListFragment fragment, InterfaceC20843616ad interfaceC20843616ad, String str, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.c = interfaceC20843616ad;
        this.d = str;
        this.e = aweme;
        this.f = z;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 405));
    }
}
