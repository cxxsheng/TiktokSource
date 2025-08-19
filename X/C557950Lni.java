package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.IMShootTogetherFeedDetailDialog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Lni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557950Lni extends RecyclerView.Adapter<C557960Lnj> {
    public List<C20997084i> a;
    public GridLayoutManager b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C20997084i> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c55, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C557960Lnj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C557960Lnj holder = (C557960Lnj) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C20997084i> list = this.a;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            C20997084i c20997084i = list.get(i);
            IMShootTogetherFeedDetailDialog.Companion.getClass();
            int iRoundToInt = (IMShootTogetherFeedDetailDialog.SCREEN_WIDTH - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2;
            SimpleDraweeView simpleDraweeView = holder.b;
            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
            c555440Ljf.LIZ("cause_ShootTogetherFeedDetailAdapter");
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            c555440Ljf.LIZ.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            c555440Ljf.LIZ.setUrlModel(c20997084i.LIZ);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJFF = iRoundToInt;
            frescoLoadParams.LJI = iRoundToInt;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            ImFrescoHelper.LIZ(holder.c, c20997084i.LIZIZ, "ImFrescoHelper.bindAvatar1");
            if (this.b != null) {
                FrameLayout frameLayout = holder.a;
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                GridLayoutManager gridLayoutManager = this.b;
                Intrinsics.checkNotNull(gridLayoutManager);
                int width = gridLayoutManager.getWidth();
                GridLayoutManager gridLayoutManager2 = this.b;
                Intrinsics.checkNotNull(gridLayoutManager2);
                layoutParams.height = width / gridLayoutManager2.getSpanCount();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            }
        }
    }
}
