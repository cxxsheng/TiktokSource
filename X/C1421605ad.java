package X;

import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1421605ad extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final boolean a;
    public final CommentColorMode b;
    public InterfaceC1421005aX c;
    public final List<ImageModel> d = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.a && ((ArrayList) this.d).size() < 9 && ((ArrayList) this.d).size() != 0) {
            return ((ArrayList) this.d).size() + 1;
        }
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (((ArrayList) this.d).size() < 9 && i == ((ArrayList) this.d).size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C0X30 c0x30;
        InterfaceC1421005aX interfaceC1421005aX;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C0X30) && (c0x30 = (C0X30) holder) != null && (interfaceC1421005aX = c0x30.b) != null) {
            interfaceC1421005aX.LJ();
        }
    }

    public C1421605ad(CommentColorMode commentColorMode, boolean z) {
        this.a = z;
        this.b = commentColorMode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0449, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C0X30 c0x30 = new C0X30(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            c0x30.b = this.c;
            return c0x30;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d044a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        C1421505ac c1421505ac = new C1421505ac(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        c1421505ac.a = this.c;
        return c1421505ac;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1421505ac c1421505ac;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ImageModel imageModel = (ImageModel) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (imageModel != null && (holder instanceof C1421505ac) && (c1421505ac = (C1421505ac) holder) != null && (urlList = imageModel.getUrlList()) != null && !urlList.isEmpty()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(urlList.get(0));
            lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
            lightenImageRequestBuilderLoad.resize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            lightenImageRequestBuilderLoad.into(c1421505ac.b);
            lightenImageRequestBuilderLoad.display();
            c1421505ac.b.setImageURI(urlList.get(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1421505ac.b, new ACListenerS16S0200000_2(c1421505ac, imageModel, 1224));
            DuxImageView duxImageView = c1421505ac.c;
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(c1421505ac, imageModel, 1225));
            }
            if (imageModel.getLiveVideo() != null) {
                DuxImageView duxImageView2 = c1421505ac.d;
                if (duxImageView2 != null) {
                    duxImageView2.setImageResource(R.drawable.__res_0x7f082d70);
                }
                DuxImageView duxImageView3 = c1421505ac.d;
                if (duxImageView3 != null) {
                    ViewExtentionKt.LIZIZ(duxImageView3, true);
                    return;
                }
                return;
            }
            if (imageModel.getOriginLiveVideo() != null) {
                DuxImageView duxImageView4 = c1421505ac.d;
                if (duxImageView4 != null) {
                    duxImageView4.setImageResource(R.drawable.__res_0x7f0833a4);
                }
                DuxImageView duxImageView5 = c1421505ac.d;
                if (duxImageView5 == null) {
                    return;
                }
                ViewExtentionKt.LIZIZ(duxImageView5, true);
                return;
            }
            DuxImageView duxImageView6 = c1421505ac.d;
            if (duxImageView6 == null) {
                return;
            }
            ViewExtentionKt.LIZIZ(duxImageView6, false);
        }
    }
}
