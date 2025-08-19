package X;

import Y.ACListenerS2S0500000_13;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557860LnZ extends RecyclerView.Adapter<AbstractC557910Lne> {
    public List<C557930Lng> a;
    public GridLayoutManager b;
    public Message c;
    public Function0<Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C557930Lng> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C557930Lng c557930Lng;
        List<C557930Lng> list = this.a;
        if (list != null && (c557930Lng = list.get(i)) != null) {
            return c557930Lng.LIZ;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FrameLayout frameLayout;
        AbstractC557910Lne holder = (AbstractC557910Lne) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C557930Lng> list = this.a;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            holder.h2(list.get(i), this.c, this.d);
            if (this.b != null && (frameLayout = holder.a) != null) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c51, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new AbstractC557910Lne(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Lnd
                        @Override // X.AbstractC557910Lne
                        public final void h2(C557930Lng data, Message message, Function0<Unit> function0) {
                            Intrinsics.checkNotNullParameter(data, "data");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                            this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rmz);
                        }
                    };
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c53, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new AbstractC557910Lne(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0Lnb
                    public final SimpleDraweeView b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.rmz);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._31q_res_0x7f0ac2bb);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // X.AbstractC557910Lne
                    public final void h2(C557930Lng data, Message message, Function0<Unit> function0) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        ImFrescoHelper.LIZ(this.b, data.LIZJ, "ImFrescoHelper.bindAvatar1");
                    }
                };
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c55, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new AbstractC557910Lne(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0Lnc
                public final SimpleDraweeView b;
                public final SimpleDraweeView c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
                    this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.rmz);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._31r_res_0x7f0ac2bc);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._31q_res_0x7f0ac2bb);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    this.c = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                }

                @Override // X.AbstractC557910Lne
                public final void h2(C557930Lng data, Message message, Function0<Unit> function0) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    SimpleDraweeView simpleDraweeView = this.b;
                    IMShootTogetherCardDetailDialog.Companion.getClass();
                    int dp = (IMShootTogetherCardDetailDialog.SCREEN_WIDTH - ECDensityUtil.INSTANCE.getDp(48)) / 2;
                    C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                    c555440Ljf.LIZ("cause_ShootTogetherCardDetailJoinedVH");
                    c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    c555440Ljf.LIZ.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                    c555440Ljf.LIZ.setUrlModel(data.LIZIZ);
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LJFF = dp;
                    frescoLoadParams.LJI = dp;
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(r2.getDp(8)));
                    }
                    ImFrescoHelper.LIZ(this.c, data.LIZJ, "ImFrescoHelper.bindAvatar1");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c52, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new AbstractC557910Lne(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4) { // from class: X.0Lna
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "view");
                this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.rmz);
            }

            @Override // X.AbstractC557910Lne
            public final void h2(C557930Lng data, Message message, Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(data, "data");
                Activity activityLJ = C1740710vI2.LJ();
                new C0MXZ().LJIIJ(this.a);
                FrameLayout frameLayout = this.a;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS2S0500000_13(frameLayout, activityLJ, message, function0, data, 2));
                }
            }
        };
    }
}
