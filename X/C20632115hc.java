package X;

import Y.ACListenerS40S0100000_2;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailPerformanceMonitorKt;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20632115hc extends AbstractC1334170kiK {
    public LinkedList<C20631915ha> v;
    public InterfaceC13356054l x;
    public C20632915hk y;
    public final boolean w = true;
    public final RunnableC20629515hC z = RunnableC20629515hC.a;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int size;
        LinkedList<C20631915ha> linkedList = this.v;
        if (linkedList != null) {
            size = linkedList.size();
        } else {
            size = 0;
        }
        if (this.w) {
            return size + 1;
        }
        return size;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.w && i == 0) {
            return 1;
        }
        return 2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C782610UgC) {
            TagDetailPerformanceMonitorKt.LIZ().LIZLLL(null, "duration");
            TagDetailPerformanceMonitorKt.LIZ().LIZLLL(this.z, "render_duration_related_video");
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Aweme awemeLIZ;
        Video video;
        UrlModel dynamicCover;
        List<String> urlList;
        String str;
        C20631915ha c20631915ha;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != 1 && itemViewType == 2) {
            C782610UgC c782610UgC = (C782610UgC) holder;
            if (this.w) {
                i--;
            }
            LinkedList<C20631915ha> linkedList = this.v;
            if (linkedList != null && (c20631915ha = linkedList.get(i)) != null) {
                awemeLIZ = c20631915ha.LIZ();
            } else {
                awemeLIZ = null;
            }
            c782610UgC.itemView.setTag(R.id.nwq, Integer.valueOf(i));
            if (awemeLIZ != null && (video = awemeLIZ.getVideo()) != null && (dynamicCover = video.getDynamicCover()) != null && (urlList = dynamicCover.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                c782610UgC.a.setAnimation(null);
                c782610UgC.a.setController(abstractDraweeControllerBuild);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.15hk, androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0754, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            ?? r3 = new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.15hk
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
            this.y = r3;
            Intrinsics.checkNotNull(r3);
            FragmentTransaction fragmentTransactionBeginTransaction = ((C20632815hj) this).A.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(r3.itemView.getId(), new TageDetailHeaderFragment());
            fragmentTransactionBeginTransaction.commit();
            C20632915hk c20632915hk = this.y;
            Intrinsics.checkNotNull(c20632915hk);
            return c20632915hk;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0755, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS40S0100000_2(this, 1650));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "apply(...)");
        return new C782610UgC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
