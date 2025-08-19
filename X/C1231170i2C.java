package X;

import Y.ACListenerS17S0400000_26;
import Y.AObjectS130S0300000_26;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0i2C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231170i2C extends RecyclerView.Adapter<C1231180i2D> {
    public final Fragment a;
    public List<C1231190i2E> b;
    public List<C1231190i2E> c;
    public final C1231200i2F d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0i2F] */
    public C1231170i2C(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = CollectionsKt__CollectionsKt.emptyList();
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = new DiffUtil.Callback() { // from class: X.0i2F
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.c.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(this.a.b, i), CollectionsKt___CollectionsKt.getOrNull(this.a.c, i2));
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        MutableLiveData<Boolean> mutableLiveData;
        C1231180i2D holder = (C1231180i2D) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AObjectS130S0300000_26 aObjectS130S0300000_26 = holder.b;
        if (aObjectS130S0300000_26 != null && (listenAwemeFragmentVM = (ListenAwemeFragmentVM) holder.c.getValue()) != null && (mutableLiveData = listenAwemeFragmentVM.j) != null) {
            mutableLiveData.removeObserver(aObjectS130S0300000_26);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d21d2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1231180i2D(this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iRoundToInt;
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        C1231180i2D holder = (C1231180i2D) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (this.c.size() < 3) {
            iRoundToInt = (ScreenUtils.getScreenWidth(holder.itemView.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.width = iRoundToInt;
        C1231190i2E c1231190i2E = (C1231190i2E) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c1231190i2E != null && (listenAwemeFragmentVM = (ListenAwemeFragmentVM) holder.c.getValue()) != null) {
            AObjectS130S0300000_26 aObjectS130S0300000_26 = new AObjectS130S0300000_26(listenAwemeFragmentVM, c1231190i2E, holder, 1);
            MutableLiveData<Boolean> mutableLiveData = listenAwemeFragmentVM.j;
            if (mutableLiveData != null) {
                mutableLiveData.observe(holder.a, aObjectS130S0300000_26);
            }
            holder.b = aObjectS130S0300000_26;
            View view = holder.itemView;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c1231190i2E.LIZ());
            lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5i));
            lightenImageRequestBuilderLoad.display();
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5k)).setText(c1231190i2E.LJ());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5j)).setText(c1231190i2E.LIZLLL());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS17S0400000_26(listenAwemeFragmentVM, c1231190i2E, holder, view, 0));
        }
    }
}
