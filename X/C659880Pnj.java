package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.ktv.common.view.adapter.SoloMvListVh;
import com.bytedance.android.live.soloktv.view.MvControlTabWrapper$onMvListUpdate$1;
import com.bytedance.android.livesdk.message.model.MVBaseInfo;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659880Pnj extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int c = C1621630sBy.LIZJ(66.0f);
    public static final int d = C1621630sBy.LIZJ(115.0f);
    public static final int e = C1621630sBy.LIZJ(5.0f);
    public static final int f = 1;
    public static final int g = 3;
    public final InterfaceC660020Pnx a;
    public List<? extends InterfaceC660150PoA> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends InterfaceC660150PoA> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C659880Pnj(MvControlTabWrapper$onMvListUpdate$1 adapterClickCb) {
        Intrinsics.checkNotNullParameter(adapterClickCb, "adapterClickCb");
        this.a = adapterClickCb;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        InterfaceC660150PoA interfaceC660150PoA;
        List<? extends InterfaceC660150PoA> list = this.b;
        if (list != null) {
            interfaceC660150PoA = list.get(i);
        } else {
            interfaceC660150PoA = null;
        }
        if (interfaceC660150PoA instanceof C659920Pnn) {
            return g;
        }
        if (interfaceC660150PoA instanceof C659990Pnu) {
            if (((C659990Pnu) interfaceC660150PoA).LIZ.isOfficial()) {
                return 0;
            }
            return f;
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == g) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4173, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C13427057e(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
        }
        if (i == 0) {
            final LinearLayout linearLayout = new LinearLayout(parent.getContext());
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(c, d);
            int i2 = e;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.rightMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
            linearLayout.setOrientation(1);
            final InterfaceC660020Pnx interfaceC660020Pnx = this.a;
            return new SoloMvListVh(linearLayout, interfaceC660020Pnx) { // from class: X.0Pnk
                public final TextView j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout, interfaceC660020Pnx);
                    Intrinsics.checkNotNullParameter(linearLayout, "itemView");
                    Intrinsics.checkNotNullParameter(interfaceC660020Pnx, "adapterClickCb");
                    TextView textView = new TextView(linearLayout.getContext());
                    textView.setTextColor(-1);
                    textView.setTextSize(2, 13.0f);
                    this.j = textView;
                    ViewGroup viewGroup = (ViewGroup) linearLayout;
                    FrameLayout frameLayout = this.e;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, SoloMvListVh.g);
                    layoutParams.gravity = 1;
                    viewGroup.addView(frameLayout, layoutParams);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 1;
                    layoutParams2.topMargin = SoloMvListVh.h;
                    viewGroup.addView(textView, layoutParams2);
                }

                @Override // com.bytedance.android.live.ktv.common.view.adapter.SoloMvListVh
                public final void h2(C659990Pnu data, int i3, boolean z) {
                    String title;
                    Intrinsics.checkNotNullParameter(data, "data");
                    super.h2(data, i3, z);
                    TextView textView = this.j;
                    MVBaseInfo baseInfo = data.LIZ.getBaseInfo();
                    if (baseInfo == null || (title = baseInfo.getTitle()) == null || !(!TextUtils.isEmpty(title))) {
                        title = null;
                    }
                    textView.setText(title);
                }
            };
        }
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        int i3 = C659910Pnm.j;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(C659910Pnm.j, C659910Pnm.k);
        int i4 = e;
        marginLayoutParams2.leftMargin = i4;
        marginLayoutParams2.rightMargin = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
        return new C659910Pnm(frameLayout, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C659990Pnu c659990Pnu;
        C659920Pnn c659920Pnn;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC660150PoA interfaceC660150PoA = null;
        if (holder instanceof C13427057e) {
            List<? extends InterfaceC660150PoA> list = this.b;
            if (list != null) {
                interfaceC660150PoA = list.get(i);
            }
            if ((interfaceC660150PoA instanceof C659920Pnn) && (c659920Pnn = (C659920Pnn) interfaceC660150PoA) != null) {
                C13427057e c13427057e = (C13427057e) holder;
                Bitmap bitmap = c659920Pnn.LIZ;
                if (bitmap == null) {
                    TextView textView = c13427057e.a;
                    if (textView != null) {
                        textView.setText(R.string.__res_0x7f11afbc);
                    }
                    ImageView imageView = c13427057e.b;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f087238);
                        KtvUtilsKt.LIZ(UtilityKotlinExtentionsKt.LJIIJ(32), imageView);
                    }
                    View view = c13427057e.c;
                    if (view != null) {
                        view.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f06204b));
                        return;
                    }
                    return;
                }
                TextView textView2 = c13427057e.a;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f11af8a);
                }
                ImageView imageView2 = c13427057e.b;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f086703);
                    KtvUtilsKt.LIZ(UtilityKotlinExtentionsKt.LJIIJ(32), imageView2);
                }
                View view2 = c13427057e.c;
                if (view2 == null) {
                    return;
                }
                view2.setBackground(new BitmapDrawable(bitmap));
                return;
            }
            return;
        }
        if (!(holder instanceof SoloMvListVh)) {
            return;
        }
        List<? extends InterfaceC660150PoA> list2 = this.b;
        if (list2 != null) {
            interfaceC660150PoA = list2.get(i);
        }
        if (!(interfaceC660150PoA instanceof C659990Pnu) || (c659990Pnu = (C659990Pnu) interfaceC660150PoA) == null) {
            return;
        }
        ((SoloMvListVh) holder).h2(c659990Pnu, i, c659990Pnu.LIZIZ);
    }
}
