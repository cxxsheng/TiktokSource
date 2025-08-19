package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0VDH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VDH extends RecyclerView.Adapter<C0VDK> {
    public final C05CM a;
    public final TrustedEnvViewModel b;
    public final C0VDR c;
    public List<TrustedEnvFragmentConfig> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03e1, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0VDK(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        final C0VDK holder = (C0VDK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final TrustedEnvFragmentConfig item = this.d.get(i);
        C05CM clickListener = this.a;
        TrustedEnvViewModel trustedViewModel = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(trustedViewModel, "trustedViewModel");
        TimonTransmit.android_view_View_post(holder.c, new Runnable() { // from class: X.0VDM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxTextView duxTextView = holder.c;
                duxTextView.setText(C799930VJk.LIZLLL(C799930VJk.LIZ, duxTextView, item.b));
            }
        });
        holder.b.setVisibility(0);
        if (item.f) {
            float f = 3;
            holder.b.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.f.c.LJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.f.c.LJFF);
            holder.b.setVisibility(0);
        } else {
            holder.b.setVisibility(8);
        }
        DuxAvatar duxAvatar = holder.a;
        C0VDH c0vdh = holder.f;
        duxAvatar.getLayoutParams().width = c0vdh.c.LIZ;
        duxAvatar.getLayoutParams().height = c0vdh.c.LIZ;
        ViewGroup.LayoutParams layoutParams = duxAvatar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c0vdh.c.LIZIZ;
        ViewGroup.LayoutParams layoutParams2 = duxAvatar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (item.f) {
            i2 = c0vdh.c.LIZLLL;
        } else {
            i2 = c0vdh.c.LIZJ;
        }
        marginLayoutParams.bottomMargin = i2;
        duxAvatar.setAvatarInset(0);
        if (item.c.length() > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(item.c);
            lightenImageRequestBuilderLoad.LIZLLL = holder.e;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0VDQ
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
        MutableLiveData<Pair<Integer, String>> mutableLiveData = trustedViewModel.e;
        BaseAccountFlowActivity baseAccountFlowActivity = holder.e;
        Intrinsics.checkNotNull(baseAccountFlowActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe(baseAccountFlowActivity, new C861803If(new ALambdaS489S0200000_16(item, holder, 10)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(clickListener, item, 275));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.d, new ACListenerS16S0200000_2(clickListener, item, 276));
    }

    public C0VDH(C05CM clickListener, TrustedEnvViewModel trustedViewModel, C0VDR viewHolderConfig) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(trustedViewModel, "trustedViewModel");
        Intrinsics.checkNotNullParameter(viewHolderConfig, "viewHolderConfig");
        this.a = clickListener;
        this.b = trustedViewModel;
        this.c = viewHolderConfig;
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }
}
