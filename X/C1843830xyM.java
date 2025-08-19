package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843830xyM extends BaseAdapter<C1844660xzh> implements InterfaceC1843750xyE<C1844660xzh> {
    public final Map<String, String> A;
    public final C1843780xyH<C1844660xzh> B;
    public final String x;
    public final IMShareProfileDialog y;
    public final RecyclerView z;

    @Override // X.InterfaceC1843750xyE
    public final C1843780xyH<C1844660xzh> getMDiffer() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.B.LIZ();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    public final void LLLLZIL(int i) {
        if (this.z.getVisibility() != i) {
            this.z.setVisibility(i);
        }
    }

    public final void submitList(List<C1844660xzh> list, Function0<Unit> function0) {
        C1843770xyG.LIZ(this, list, function0);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.z.getContext()), R.layout.__res_0x7f0d1c43, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1843850xyO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.A, this.y);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1844660xzh c1844660xzh;
        UrlModel urlModelLIZ;
        List<? extends C1844660xzh> list = this.B.LJ;
        String strLIZIZ = null;
        if (list != null && i < list.size() && i >= 0) {
            c1844660xzh = list.get(i);
        } else {
            c1844660xzh = null;
        }
        C1844660xzh c1844660xzh2 = c1844660xzh;
        if (viewHolder instanceof C1843850xyO) {
            C1843850xyO c1843850xyO = (C1843850xyO) viewHolder;
            String str = this.x;
            c1843850xyO.d = c1844660xzh2;
            c1843850xyO.e = str;
            if (c1844660xzh2 != null && (urlModelLIZ = c1844660xzh2.LIZ()) != null) {
                ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1843850xyO.a, R.id.avatar_iv), urlModelLIZ, "IMShareProfileViewHolder.bind");
            } else {
                IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("no value ,position is ");
                sb.append(i);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1843850xyO.a, R.id.si5);
            if (c1844660xzh2 != null) {
                strLIZIZ = c1844660xzh2.LIZIZ();
            }
            textView.setText(strLIZIZ);
            c1843850xyO.h2(c1844660xzh2);
        }
    }

    public C1843830xyM(String conversationId, IMShareProfileDialog fragment, RecyclerView recyclerView, Map map) {
        C1843820xyL config = C1847790y4k.LIZ(new DiffUtil.ItemCallback<C1844660xzh>() { // from class: X.0xyN
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C1844660xzh c1844660xzh, C1844660xzh c1844660xzh2) {
                C1844660xzh p0 = c1844660xzh;
                C1844660xzh p1 = c1844660xzh2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0.LIZ.getUid(), p1.LIZ.getUid());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C1844660xzh c1844660xzh, C1844660xzh c1844660xzh2) {
                C1844660xzh p0 = c1844660xzh;
                C1844660xzh p1 = c1844660xzh2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                if (Intrinsics.areEqual(p0.LIZ.getUid(), p1.LIZ.getUid()) && Intrinsics.areEqual(p0.LIZ(), p1.LIZ()) && p0.LIZIZ == p1.LIZIZ && Intrinsics.areEqual(p0.LIZIZ(), p1.LIZIZ())) {
                    return true;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.x = conversationId;
        this.y = fragment;
        this.z = recyclerView;
        this.A = map;
        this.B = new C1843780xyH<>(new C0DXD(this, AFLambdaS353S0000000_1.get$arr$(311)), config);
        submitList(CollectionsKt__CollectionsKt.emptyList(), null);
    }
}
