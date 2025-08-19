package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380850lvc extends RecyclerViewWithFooterAdapter {
    public final List<InterfaceC741680SwN> a = new ArrayList();
    public Integer b;
    public InterfaceC741680SwN c;
    public final /* synthetic */ InfiniThumbnailContainer d;

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1380850lvc(InfiniThumbnailContainer infiniThumbnailContainer) {
        this.d = infiniThumbnailContainer;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d028a, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.d, 346));
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lvd
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0288, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        InfiniThumbnailContainer.VideoCoverHolder videoCoverHolder = new InfiniThumbnailContainer.VideoCoverHolder(this.d, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        videoCoverHolder.h = this.d.getOnActionCallback();
        return videoCoverHolder;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InfiniThumbnailContainer.VideoCoverHolder videoCoverHolder;
        InfiniThumbnailContainer.VideoCoverHolder videoCoverHolder2;
        boolean z;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends InterfaceC741680SwN>) this.a, this.d.M);
            if ((viewHolder instanceof InfiniThumbnailContainer.VideoCoverHolder) && (videoCoverHolder2 = (InfiniThumbnailContainer.VideoCoverHolder) viewHolder) != null) {
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) ((ArrayList) this.a).get(i);
                boolean autoPlay = this.d.getAutoPlay();
                boolean showDeleteBtn = this.d.getShowDeleteBtn();
                boolean z2 = this.d.g;
                if (i > iIndexOf) {
                    z = true;
                } else {
                    z = false;
                }
                videoCoverHolder2.h2(interfaceC741680SwN, autoPlay, showDeleteBtn, z2, z);
                return;
            }
            return;
        }
        if (!(viewHolder instanceof InfiniThumbnailContainer.VideoCoverHolder) || (videoCoverHolder = (InfiniThumbnailContainer.VideoCoverHolder) viewHolder) == null) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) ((ArrayList) this.a).get(i);
        boolean autoPlay2 = this.d.getAutoPlay();
        boolean showDeleteBtn2 = this.d.getShowDeleteBtn();
        boolean z3 = this.d.g;
        int i2 = InfiniThumbnailContainer.VideoCoverHolder.k;
        videoCoverHolder.h2(interfaceC741680SwN2, autoPlay2, showDeleteBtn2, z3, false);
    }
}
