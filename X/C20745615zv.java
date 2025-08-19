package X;

import Y.ACListenerS18S0200000_4;
import Y.ACallableS135S0200000_42;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.poi.model.PoiJoinActivityResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20745615zv extends RecyclerView.Adapter<C20745715zw> implements InterfaceC20745515zu {
    public final List<CouponInfo> a;
    public final Context b;
    public final String c;
    public final String d;
    public final String e;
    public final C20745415zt f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<CouponInfo> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.InterfaceC20745515zu
    public final void wR(PoiJoinActivityResponse poiJoinActivityResponse) {
        if (poiJoinActivityResponse != null) {
            Context context = this.b;
            DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f111f9b)).show();
            CouponInfo couponInfo = poiJoinActivityResponse.getCouponInfo();
            if (couponInfo != null) {
                LLLLIL(couponInfo);
            }
        }
    }

    public final void LLLLIL(CouponInfo couponInfo) {
        CouponInfo couponInfo2;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        if (!CollectionUtils.isEmpty(this.a)) {
            List<CouponInfo> list = this.a;
            Intrinsics.checkNotNull(list);
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (couponInfo.getCouponId() != 0 && (couponInfo2 = this.a.get(i)) != null && couponInfo.getCouponId() == couponInfo2.getCouponId()) {
                        this.a.set(i, couponInfo);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC20745515zu
    public final void h60(Exception exc) {
        if (exc instanceof ApiServerException) {
            DmtToast.makeNeutralToast(this.b, ((ApiServerException) exc).getErrorMsg()).show();
        } else {
            Context context = this.b;
            DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f111f82)).show();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2967, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C20745715zw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.f, this.b, this.c, this.d, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CouponInfo couponInfo;
        C20745715zw viewHolder2 = (C20745715zw) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        List<CouponInfo> list = this.a;
        if (list != null && (couponInfo = list.get(i)) != null) {
            FrescoHelper.LIZJ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.txg), couponInfo.getHeadImageUrl());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.txk)).setText(couponInfo.getTitle());
            if (couponInfo.isDefaultHeadImage()) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lky)).setVisibility(8);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lkz)).setVisibility(8);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.txk)).setShadowLayer(UIUtils.dip2Px(viewHolder2.a.getContext(), 1.5f), 0.0f, UIUtils.dip2Px(viewHolder2.a.getContext(), 0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewHolder2.a.getContext().getResources(), R.color.__res_0x7f060000));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.txk)).setShadowLayer(UIUtils.dip2Px(viewHolder2.a.getContext(), 1.5f), 0.0f, UIUtils.dip2Px(viewHolder2.a.getContext(), 0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewHolder2.a.getContext().getResources(), R.color.__res_0x7f060000));
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lky)).setVisibility(0);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lky)).setImageResource(R.drawable.__res_0x7f084c8c);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lky).setAlpha(1.0f);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lkz)).setVisibility(0);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lkz)).setImageResource(R.drawable.__res_0x7f084c8d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.lkz).setAlpha(1.0f);
            }
            if (!TextUtils.isEmpty(couponInfo.validDateText)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.e_j_res_0x7f0a2678).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.e_j_res_0x7f0a2678)).setText(couponInfo.validDateText);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.e_j_res_0x7f0a2678).setVisibility(8);
            }
            if (couponInfo.getStatus() == CouponCodeStatus.StatusUnReceived.value) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.txj)).setText(R.string.__res_0x7f111f9e);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.txj)).setText(R.string.__res_0x7f1169c6);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.divider).setVisibility(8);
            viewHolder2.a.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.a, new ACListenerS18S0200000_4(viewHolder2, couponInfo, 367));
            Task.call(new ACallableS135S0200000_42(viewHolder2, couponInfo, 9), MobClickHelper.getExecutorService());
            return;
        }
        viewHolder2.getClass();
    }

    public C20745615zv(Context mContext, String mPoiId, String anchorId, String roomId, List list) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPoiId, "mPoiId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = list;
        this.b = mContext;
        this.c = mPoiId;
        this.d = anchorId;
        this.e = roomId;
        C20745415zt c20745415zt = new C20745415zt();
        this.f = c20745415zt;
        c20745415zt.bindModel(new C411670FyM());
        c20745415zt.LJJ(this);
    }
}
