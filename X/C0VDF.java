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
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VDF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VDF extends RecyclerView.Adapter<C0VDJ> {
    public final C0VDR a;
    public final C2036607rd b;
    public final Function1<AbstractC798110VCk, Unit> c;
    public List<IntegratedUser> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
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
        return new C0VDJ(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        ShareInfo shareInfo;
        int i3;
        final C0VDJ holder = (C0VDJ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IntegratedUser item = this.d.get(i);
        Function1<AbstractC798110VCk, Unit> intentHandler = this.c;
        C2036607rd viewModel = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        holder.c.setText(item.b);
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
            holder.b.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.h.a.LJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.h.a.LJFF);
            holder.b.setVisibility(0);
        } else {
            holder.b.setVisibility(8);
        }
        DuxAvatar duxAvatar = holder.a;
        C0VDF c0vdf = holder.h;
        duxAvatar.getLayoutParams().width = c0vdf.a.LIZ;
        duxAvatar.getLayoutParams().height = c0vdf.a.LIZ;
        ViewGroup.LayoutParams layoutParams = duxAvatar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c0vdf.a.LIZIZ;
        ViewGroup.LayoutParams layoutParams2 = duxAvatar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (item.f) {
            i2 = c0vdf.a.LIZLLL;
        } else {
            i2 = c0vdf.a.LIZJ;
        }
        marginLayoutParams.bottomMargin = i2;
        duxAvatar.setAvatarInset(0);
        if (item.c.length() > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(item.c);
            lightenImageRequestBuilderLoad.LIZLLL = holder.f;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0VDP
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
        final C0VDF c0vdf2 = holder.h;
        duxAccountActionButton.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0VD7
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                AccountLog.LIZJ("MultiUserAdapterNew", "onViewAttachedToWindow");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.c.invoke(C798130VCm.LIZ);
            }
        });
        MutableLiveData<Pair<Integer, String>> mutableLiveData = viewModel.a;
        BaseAccountFlowActivity baseAccountFlowActivity = holder.f;
        Intrinsics.checkNotNull(baseAccountFlowActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe(baseAccountFlowActivity, new C1167104ag(new ALambdaS489S0200000_16(item, holder, 9)));
        MutableLiveData<Boolean> mutableLiveData2 = viewModel.b;
        BaseAccountFlowActivity baseAccountFlowActivity2 = holder.f;
        Intrinsics.checkNotNull(baseAccountFlowActivity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData2.observe(baseAccountFlowActivity2, new C1167104ag(new ALambdaS903S0100000_19(holder, 90)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(intentHandler, item, 260));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.d, new ACListenerS16S0200000_2(intentHandler, item, 261));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0VDF(C0VDR multiUserViewHolderConfig, C2036607rd viewModel, Function1<? super AbstractC798110VCk, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(multiUserViewHolderConfig, "multiUserViewHolderConfig");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.a = multiUserViewHolderConfig;
        this.b = viewModel;
        this.c = intentHandler;
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }
}
