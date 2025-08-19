package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1509505oo extends RecyclerView.Adapter<C1509605op> {
    public final Context a;
    public final double b;
    public final InterfaceC1508205ob c;
    public final List<Uri> d;
    public final List<String> e;
    public final int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final void LLLLJI(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.width;
            int i2 = this.f;
            if (i != i2) {
                int i3 = layoutParams.height;
                double d = this.b;
                if (i3 != ((int) (i2 * d))) {
                    layoutParams.width = i2;
                    layoutParams.height = (int) (i2 * d);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1509605op holder = (C1509605op) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder, i, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2917, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1509605op(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public C1509505oo(Context context, InterfaceC1508205ob interfaceC1508205ob) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = 1.0d;
        this.c = interfaceC1508205ob;
        this.d = new ArrayList();
        this.e = new ArrayList();
        context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070766);
        this.f = (UIUtils.getScreenWidth(context) - (3 * ((int) UIUtils.dip2Px(context, 1.5f)))) / 4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1509605op holder = (C1509605op) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            LLLLIL(holder, i, true);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        LLLLIL(holder, i, ((Boolean) obj).booleanValue());
    }

    public final void LLLLIL(C1509605op c1509605op, int i, boolean z) {
        String string;
        float f;
        LLLLJI(c1509605op.a);
        LLLLJI(c1509605op.d);
        Uri uri = (Uri) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        List<String> list = this.e;
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, string);
        float f2 = 1.0f;
        if (iIndexOf >= 0) {
            c1509605op.b.setImageResource(R.drawable.__res_0x7f084d28);
            c1509605op.d.setVisibility(0);
            f = 1.1f;
        } else {
            c1509605op.b.setImageResource(R.drawable.__res_0x7f084d29);
            c1509605op.d.setVisibility(4);
            if (((ArrayList) this.e).size() >= 12) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            f = 1.0f;
        }
        if (c1509605op.a.getAlpha() != f2) {
            c1509605op.a.setAlpha(f2);
        }
        if (c1509605op.a.getScaleX() != f) {
            c1509605op.a.setScaleX(f);
            c1509605op.a.setScaleY(f);
        }
        if (z) {
            int screenWidth = UIUtils.getScreenWidth(this.a) / 4;
            FrescoHelper.LJIILIIL(c1509605op.a, String.valueOf(uri), screenWidth, screenWidth);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1509605op.itemView, new ACListenerS7S0101000_2(i, this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1509605op.c, new ACListenerS16S0200000_2(c1509605op, this, 889));
    }
}
