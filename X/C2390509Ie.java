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
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2390509Ie extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Fragment a;
    public String b;
    public List<? extends Object> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C2390509Ie(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C2390409Id(parent, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        EntItemStruct entItemStruct;
        String title;
        EntItemBaseInfo baseInfo;
        EntItemBaseInfo baseInfo2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C2390409Id) {
            final C2390409Id c2390409Id = (C2390409Id) holder;
            Object obj = this.c.get(i);
            UrlModel cover = null;
            if (obj instanceof EntItemStruct) {
                entItemStruct = (EntItemStruct) obj;
            } else {
                entItemStruct = null;
            }
            String str = this.b;
            c2390409Id.e = entItemStruct;
            c2390409Id.f = str;
            View itemView = c2390409Id.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0300000_4(itemView, entItemStruct, c2390409Id, 52));
            if (entItemStruct != null && (baseInfo2 = entItemStruct.getBaseInfo()) != null) {
                cover = baseInfo2.getCover();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            DisplayMetrics displayMetrics = C09IS.LIZ;
            DuxImageView image = c2390409Id.d;
            Intrinsics.checkNotNullExpressionValue(image, "image");
            lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(image));
            lightenImageRequestBuilderLoad.intoImageView(c2390409Id.d);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            AhaUtil.Companion.getClass();
            builderNewBuilder.cornersRadius(C1865690yXc.LIZ(16.0f));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.display();
            DuxTextView duxTextView = c2390409Id.c;
            if (entItemStruct == null || (baseInfo = entItemStruct.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
                title = "";
            }
            duxTextView.setText(title);
            ViewCompat.setAccessibilityDelegate(c2390409Id.itemView, new AccessibilityDelegateCompat() { // from class: X.09If
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setContentDescription(c2390409Id.c.getText().toString());
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }
}
