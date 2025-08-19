package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautyListViewHolder;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390760mBb extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1391150mCE a;
    public final InterfaceC1390750mBa b;
    public final List<C1391680mD5> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<C1391680mD5> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isEmpty()) {
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).addAll(data);
            notifyDataSetChanged();
        }
    }

    public C1390760mBb(C1391150mCE config, InterfaceC1390750mBa listViewAction) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listViewAction, "listViewAction");
        this.a = config;
        this.b = listViewAction;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0298, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        final C1391150mCE c1391150mCE = this.a;
        return new CKBeautyListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1391150mCE) { // from class: X.0mBd
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1391150mCE);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                Intrinsics.checkNotNullParameter(c1391150mCE, "config");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        CKBeautyListViewHolder cKBeautyListViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c1391680mD5 != null) {
            if ((holder instanceof C1390780mBd) && (cKBeautyListViewHolder = (CKBeautyListViewHolder) holder) != null) {
                if (c1391680mD5.LJ.LIZ) {
                    cKBeautyListViewHolder.h2().setVisibility(0);
                    cKBeautyListViewHolder.l2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cKBeautyListViewHolder.l2().getContext(), R.color.__res_0x7f0604ff));
                } else {
                    cKBeautyListViewHolder.h2().setVisibility(8);
                    cKBeautyListViewHolder.l2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cKBeautyListViewHolder.l2().getContext(), R.color.__res_0x7f060501));
                }
                C1391680mD5 c1391680mD52 = C1390800mBf.LIZ;
                if (!Intrinsics.areEqual(c1391680mD5, c1391680mD52) && c1391680mD5.LJ.LIZ) {
                    cKBeautyListViewHolder.m2().setVisibility(0);
                } else {
                    cKBeautyListViewHolder.m2().setVisibility(8);
                }
                cKBeautyListViewHolder.l2().setText(c1391680mD5.LIZ.LIZ);
                Object value = cKBeautyListViewHolder.g.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((View) value).setVisibility(8);
                cKBeautyListViewHolder.i2().setVisibility(8);
                if (Intrinsics.areEqual(c1391680mD5, c1391680mD52)) {
                    cKBeautyListViewHolder.k2().setActualImageResource(R.drawable.__res_0x7f080a0a);
                } else {
                    SimpleDraweeView simpleDraweeViewK2 = cKBeautyListViewHolder.k2();
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUri(c1391680mD5.LIZIZ.LIZJ());
                    urlModel.setUrlList(c1391680mD5.LIZ.LIZJ);
                    AVFrescoHelper.bindImage(simpleDraweeViewK2, urlModel);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mBc
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    this.d.b.LIZJ(c1391680mD5);
                }
            });
        }
    }
}
