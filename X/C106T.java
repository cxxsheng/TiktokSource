package X;

import Y.ACListenerS33S0200000_20;
import Y.ACListenerS36S0300000_38;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ViewSwitcher;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.106T, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C106T<T, VH extends RecyclerView.ViewHolder> extends C0XF0<T, VH> {
    public final C106W b;
    public InterfaceC833770WgW<T> c;

    public C106T(C106W c106w) {
        this.b = c106w;
    }

    /* renamed from: X.106T$c */
    public class c extends RecyclerView.ViewHolder {
        public final String a;
        public final ViewSwitcher b;
        public final ImageView c;
        public final /* synthetic */ C106T<T, VH> d;

        public void h2(AnchorCell cell) {
            Intrinsics.checkNotNullParameter(cell, "cell");
            boolean zAreEqual = Intrinsics.areEqual(this.b.findViewWithTag("img_anchor_delete"), this.c);
            if (!cell.h && this.b.getChildCount() == 1 && zAreEqual) {
                this.b.setVisibility(8);
                return;
            }
            this.b.setVisibility(0);
            this.b.setDisplayedChild(cell.h ? 1 : 0);
            ImageView imageView = this.c;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS36S0300000_38(cell, this.d, this, 14));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C106T c106t, View itemView, String fragmentType) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
            this.d = c106t;
            this.a = fragmentType;
            ViewSwitcher viewSwitcher = (ViewSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zrx);
            this.b = viewSwitcher;
            ImageView imageView = new ImageView(itemView.getContext());
            this.c = imageView;
            if (viewSwitcher != null && Intrinsics.areEqual(fragmentType, "recently_Add")) {
                Context context = itemView.getContext();
                imageView.setTag("img_anchor_delete");
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f082608));
                int iDip2Px = (int) UIUtils.dip2Px(context, 24.0f);
                viewSwitcher.addView(imageView, new FrameLayout.LayoutParams(iDip2Px, iDip2Px, 8388613));
            }
        }
    }

    /* renamed from: X.106T$a */
    /* loaded from: classes14.dex */
    public class a extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C106T c106t, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS33S0200000_20(c106t, this, 91));
        }
    }
}
