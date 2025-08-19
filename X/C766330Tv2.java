package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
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

/* renamed from: X.0Tv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766330Tv2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<String> a = new ArrayList(0);
    public int b;
    public C0TIR c;
    public C0TIS d;
    public View.OnClickListener e;
    public InterfaceC766370Tv6 f;
    public Integer g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0336, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C748420THh((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder holder, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lim);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lio);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lir);
        int i3 = 0;
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        if (i != this.b) {
            i3 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i3);
        String str = (String) ((ArrayList) this.a).get(i);
        if (!Intrinsics.areEqual(str, simpleDraweeView.getTag())) {
            simpleDraweeView.setTag(str);
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNull(context);
            int iDip2Px = (int) UIUtils.dip2Px(context, 72.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, 72.0f);
            if (TextUtils.isEmpty(str)) {
                simpleDraweeView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
            } else {
                AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File(str)).toString(), iDip2Px, iDip2Px2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0Tv5
            {
                super(600, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                View.OnClickListener onClickListener = this.f.e;
                if (onClickListener != null) {
                    onClickListener.onClick(v);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0Tv4
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0TIR c0tir = this.f.c;
                if (c0tir != null) {
                    SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                    Intrinsics.checkNotNull(simpleDraweeView2);
                    c0tir.LIZ(simpleDraweeView2, holder.getLayoutPosition());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(600, 2);
            }
        });
        InterfaceC766370Tv6 interfaceC766370Tv6 = this.f;
        if (interfaceC766370Tv6 != null) {
            interfaceC766370Tv6.LIZ(holder, i);
        }
    }
}
