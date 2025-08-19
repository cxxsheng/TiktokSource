package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.cover.change.CoverChangeThumbsScene;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1377005Kj extends RecyclerView.Adapter<C1376905Ki> {
    public List<C752010TVc> a = new ArrayList(0);
    public final /* synthetic */ CoverChangeThumbsScene b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1377005Kj(CoverChangeThumbsScene coverChangeThumbsScene) {
        this.b = coverChangeThumbsScene;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0aa5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        final FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return new RecyclerView.ViewHolder(frameLayout) { // from class: X.05Ki
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(frameLayout);
                Intrinsics.checkNotNullParameter(frameLayout, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1376905Ki holder = (C1376905Ki) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lim);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        if (!Intrinsics.areEqual(this.a.get(i), simpleDraweeView.getTag())) {
            simpleDraweeView.setTag(this.a.get(i));
            Context context = holder.itemView.getContext();
            int i2 = C1377105Kk.LIZ[this.a.get(i).LIZIZ.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundDrawable(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f082a20));
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundDrawable(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f082a21));
            }
            Intrinsics.checkNotNull(context);
            int iDip2Px = (int) UIUtils.dip2Px(context, this.b.c);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, this.b.c);
            if (TextUtils.isEmpty(this.a.get(i).LIZ)) {
                simpleDraweeView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
            } else {
                String str = this.a.get(i).LIZ;
                if (str != null) {
                    AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File(str)).toString(), iDip2Px, iDip2Px2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS16S0200000_2(holder, this.b, 1132));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List payloads) {
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (i != ((Integer) obj).intValue() || (view = this.b.d) == null) {
            return;
        }
        View view2 = holder.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view2;
        ViewParent parent = view.getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        viewGroup.addView(view);
    }
}
