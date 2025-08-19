package X;

import Y.ACListenerS7S0101000_2;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.frescomonitor.AmeCameraEnableAccWebImageSwitch;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421380GXl extends RecyclerView.Adapter<C421390GXm> {
    public static final /* synthetic */ int d = 0;
    public final List<C0GV4> a = new ArrayList();
    public int b = -1;
    public Function2<? super Integer, ? super C0GV4, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public final void LLLLJI(int i, boolean z) {
        Function2<? super Integer, ? super C0GV4, Unit> function2;
        int i2 = this.b;
        this.b = i;
        if (z) {
            notifyItemChanged(i2);
            notifyItemChanged(i);
        }
        if (i != i2 && (function2 = this.c) != null) {
            function2.invoke(Integer.valueOf(i), CollectionsKt___CollectionsKt.getOrNull(this.a, i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02c7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C421390GXm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void LLLLIL(Integer num, List list) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(list);
        if (num != null) {
            if (list.isEmpty()) {
                iIntValue = -1;
            } else {
                iIntValue = num.intValue();
            }
            LLLLJI(iIntValue, false);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C421390GXm holder = (C421390GXm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0GV4 c0gv4 = (C0GV4) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c0gv4 != null) {
            if (i == this.b) {
                z = true;
            } else {
                z = false;
            }
            if (c0gv4 instanceof C0GV5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, null);
                SmartImageView smartImageView = holder.a;
                smartImageView.setImageDrawable(ContextCompat.getDrawable(smartImageView.getContext(), R.drawable.__res_0x7f0804b7));
                holder.c.setVisibility(4);
                return;
            }
            if (c0gv4 instanceof C0GV3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 44));
                if (AmeCameraEnableAccWebImageSwitch.LIZ()) {
                    SmartImageView smartImageView2 = holder.a;
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(((C0GV3) c0gv4).LIZ.getIcon_url().getUrl_list());
                    AVFrescoHelper.bindImage(smartImageView2, urlModel, new AbstractC1380720lvP() { // from class: X.0lvW
                    });
                    SmartImageView smartImageView3 = holder.a;
                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(smartImageView3.getContext().getResources());
                    genericDraweeHierarchyBuilderNewInstance.setRoundingParams(RoundingParams.fromCornersRadius(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    smartImageView3.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(((C0GV3) c0gv4).LIZ.getIcon_url().getUrl_list()));
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.cornersRadius(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                    lightenImageRequestBuilderLoad.LJJJJIZL = true;
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.LJIIZILJ = ContextCompat.getDrawable(holder.a.getContext(), R.drawable.__res_0x7f0804b7);
                    lightenImageRequestBuilderLoad.into(holder.a);
                    lightenImageRequestBuilderLoad.display();
                }
                holder.c.setVisibility(0);
                holder.c.setText(((C0GV3) c0gv4).LIZ.getName());
                if (z) {
                    TextView textView = holder.c;
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060317));
                    holder.b.setVisibility(0);
                    return;
                } else {
                    TextView textView2 = holder.c;
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f06032b));
                    holder.b.setVisibility(4);
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
