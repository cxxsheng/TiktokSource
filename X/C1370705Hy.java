package X;

import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1370705Hy extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int a;
    public List<String> b = new ArrayList(0);
    public InterfaceC1370605Hx c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d027d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        final FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return new RecyclerView.ViewHolder(frameLayout) { // from class: X.05Hz
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(frameLayout);
                Intrinsics.checkNotNullParameter(frameLayout, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lh5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b3b);
        if (i > ((ArrayList) this.b).size()) {
            simpleDraweeView.setImageBitmap(null);
            return;
        }
        if (i == this.a) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        String str = (String) ((ArrayList) this.b).get(i);
        if (!Intrinsics.areEqual(str, simpleDraweeView.getTag())) {
            simpleDraweeView.setTag(str);
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNull(context);
            AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File(str)).toString(), (int) UIUtils.dip2Px(context, 34.0f), (int) UIUtils.dip2Px(context, 46.0f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS1S0201000_2(i, this, simpleDraweeView, 49));
        simpleDraweeView.setFocusable(true);
        simpleDraweeView.setContentDescription(simpleDraweeView.getContext().getResources().getString(R.string.__res_0x7f118c50, Integer.valueOf(i + 1)));
    }
}
