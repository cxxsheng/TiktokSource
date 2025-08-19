package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332730CuK extends RecyclerView.Adapter<C332830CuU> {
    public final List<C332850CuW> a;
    public final GalleryContext b;
    public final Function1<Integer, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C332830CuU(new C332560Cu3(context));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C332830CuU holder = (C332830CuU) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C332850CuW c332850CuW = this.a.get(i);
        int iLIZ = 0;
        if (c332850CuW.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            holder.a.c.setVisibility(8);
        } else {
            holder.a.c.setVisibility(0);
            holder.a.c.setText(c332850CuW.LIZ);
        }
        String str = c332850CuW.LIZIZ;
        if (str != null) {
            ECFrescoHelper.bindImage(holder.a.d, str);
        }
        C332560Cu3 c332560Cu3 = holder.a;
        Integer num = (Integer) this.b.LJ.d.getValue();
        if (num != null && i == num.intValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c332560Cu3.setSelected(z2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS16S0200000_2(this, c332850CuW, 155));
        C332560Cu3 c332560Cu32 = holder.a;
        ViewGroup.LayoutParams layoutParams = c332560Cu32.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        if (i != 0) {
            iLIZ = C357840Dtj.LIZ(8);
        }
        marginLayoutParams.leftMargin = iLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c332560Cu32, marginLayoutParams);
        C331280Crz c331280Crz = this.b.LJFF;
        c331280Crz.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("more_video_item_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("a1.b34986.c503191.d47097_i");
        sb2.append(i + 1);
        C331280Crz.LIZLLL(c331280Crz, "pdp_module_show", null, strRelease, StringBuilderCache.release(sb2), 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C332730CuK(List<C332850CuW> items, GalleryContext galleryCtx, Function1<? super Integer, Unit> trySelectPosition) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(galleryCtx, "galleryCtx");
        Intrinsics.checkNotNullParameter(trySelectPosition, "trySelectPosition");
        this.a = items;
        this.b = galleryCtx;
        this.c = trySelectPosition;
    }
}
