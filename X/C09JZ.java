package X;

import Y.ACListenerS6S0300000_4;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09JZ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09JZ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Fragment a;
    public String b;
    public List<? extends Object> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C09JZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C09JY(parent, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        BlockItem blockItem;
        String title;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C09JY) {
            final C09JY c09jy = (C09JY) holder;
            Object obj = this.c.get(i);
            UrlModel icon = null;
            if (obj instanceof BlockItem) {
                blockItem = (BlockItem) obj;
            } else {
                blockItem = null;
            }
            String str = this.b;
            c09jy.e = blockItem;
            c09jy.f = str;
            View itemView = c09jy.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0300000_4(itemView, blockItem, c09jy, 50));
            if (blockItem != null) {
                icon = blockItem.getIcon();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
            DisplayMetrics displayMetrics = C09IS.LIZ;
            DuxImageView image = c09jy.d;
            Intrinsics.checkNotNullExpressionValue(image, "image");
            lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(image));
            lightenImageRequestBuilderLoad.intoImageView(c09jy.d);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            AhaUtil.Companion.getClass();
            builderNewBuilder.cornersRadius(C1865690yXc.LIZ(16.0f));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            C2398109Lc c2398109Lc = new C2398109Lc(LVImageScene.THEATER_KING_KONG);
            c2398109Lc.LIZLLL = true;
            C2398209Ld.LIZ(lightenImageRequestBuilderLoad, c2398109Lc);
            DuxTextView duxTextView = c09jy.c;
            if (blockItem == null || (title = blockItem.getTitle()) == null) {
                title = "";
            }
            duxTextView.setText(title);
            ViewCompat.setAccessibilityDelegate(c09jy.itemView, new AccessibilityDelegateCompat() { // from class: X.09Jd
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setContentDescription(c09jy.c.getText().toString());
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }
}
