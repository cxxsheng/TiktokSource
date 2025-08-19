package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0VDG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VDG extends RecyclerView.Adapter<C0VDI> {
    public final InterfaceC13364054t a;
    public final IntegratedLoginViewModel b;
    public final C0VDR c;
    public final C0VCX d;
    public List<IntegratedUser> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03e1, parent, false);
        C799930VJk c799930VJk = C799930VJk.LIZ;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c799930VJk.getClass();
        C799930VJk.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return new C0VDI(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        ShareInfo shareInfo;
        int i3;
        final C0VDI holder = (C0VDI) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final IntegratedUser item = this.e.get(i);
        InterfaceC13364054t clickListener = this.a;
        IntegratedLoginViewModel viewmodel = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(viewmodel, "viewmodel");
        TimonTransmit.android_view_View_post(holder.c, new Runnable() { // from class: X.0VDL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxTextView duxTextView = holder.c;
                duxTextView.setText(C799930VJk.LIZLLL(C799930VJk.LIZ, duxTextView, item.b));
            }
        });
        if (item.LIZ() && !item.LIZIZ() && (shareInfo = item.e) != null) {
            holder.e.setVisibility(0);
            DuxTextView duxTextView = holder.e;
            int i4 = shareInfo.a;
            if (i4 != 1128 && i4 == 2329) {
                i3 = R.string.__res_0x7f11084d;
            } else {
                i3 = R.string.__res_0x7f11084b;
            }
            duxTextView.setText(i3);
        }
        holder.b.setVisibility(0);
        if (item.f) {
            float f = 3;
            holder.b.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.h.c.LJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.h.c.LJFF);
            holder.b.setVisibility(0);
        } else {
            holder.b.setVisibility(8);
        }
        DuxTagNew duxTagNew = holder.b;
        C0VEN c0ven = C0VEN.LIZIZ;
        Context context = duxTagNew.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer num = c0ven.LJIIIIZZ(context).LIZJ;
        if (num != null) {
            duxTagNew.setSupportBackgroundTintList(ColorStateList.valueOf(num.intValue()));
        }
        Context context2 = duxTagNew.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Integer num2 = c0ven.LJIIIIZZ(context2).LIZLLL;
        if (num2 != null) {
            duxTagNew.setTextColor(num2.intValue());
        }
        DuxAvatar duxAvatar = holder.a;
        C0VDG c0vdg = holder.h;
        duxAvatar.getLayoutParams().width = c0vdg.c.LIZ;
        duxAvatar.getLayoutParams().height = c0vdg.c.LIZ;
        ViewGroup.LayoutParams layoutParams = duxAvatar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c0vdg.c.LIZIZ;
        ViewGroup.LayoutParams layoutParams2 = duxAvatar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (item.f) {
            i2 = c0vdg.c.LIZLLL;
        } else {
            i2 = c0vdg.c.LIZJ;
        }
        marginLayoutParams.bottomMargin = i2;
        duxAvatar.setAvatarInset(0);
        if (item.c.length() > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(item.c);
            lightenImageRequestBuilderLoad.LIZLLL = holder.f;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0VDO
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    holder.a.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        holder.a.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                    } else {
                        holder.a.setAvatar(bitmap);
                    }
                }
            });
        } else {
            holder.a.setAvatar(R.drawable.ic_img_signin_defaultavatar);
        }
        DuxAccountActionButton duxAccountActionButton = holder.d;
        final C0VDG c0vdg2 = holder.h;
        duxAccountActionButton.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0VCl
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.b.Zk1();
            }
        });
        c0ven.LJIILJJIL(holder.f);
        MutableLiveData<Pair<Integer, String>> mutableLiveData = viewmodel.b;
        BaseAccountFlowActivity baseAccountFlowActivity = holder.f;
        Intrinsics.checkNotNull(baseAccountFlowActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe(baseAccountFlowActivity, new C1167004af(new ALambdaS489S0200000_16(item, holder, 8)));
        MutableLiveData<Boolean> mutableLiveData2 = holder.h.d.b;
        BaseAccountFlowActivity baseAccountFlowActivity2 = holder.f;
        Intrinsics.checkNotNull(baseAccountFlowActivity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData2.observe(baseAccountFlowActivity2, new C1167004af(new ALambdaS903S0100000_19(holder, 89)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(clickListener, item, 258));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.d, new ACListenerS16S0200000_2(clickListener, item, 259));
    }

    public C0VDG(C0VCJ clickListener, IntegratedLoginViewModel viewmodel, C0VDR multiUserViewHolderConfig, C0VCX fragmentViewModel) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(viewmodel, "viewmodel");
        Intrinsics.checkNotNullParameter(multiUserViewHolderConfig, "multiUserViewHolderConfig");
        Intrinsics.checkNotNullParameter(fragmentViewModel, "fragmentViewModel");
        this.a = clickListener;
        this.b = viewmodel;
        this.c = multiUserViewHolderConfig;
        this.d = fragmentViewModel;
        this.e = CollectionsKt__CollectionsKt.emptyList();
    }
}
