package X;

import Y.ACListenerS1S0201000_2;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R3A, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R3A extends RecyclerView.Adapter<C0R3B> {
    public final InterfaceC1272404rf a;
    public String b;
    public List<C2187001Abn> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C0R3A(C0R39 eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.a = eventHandler;
        this.b = "";
        this.c = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b81, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0R3B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0R3B holder = (C0R3B) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2187001Abn c2187001Abn = this.c.get(i);
        InterfaceC1272404rf eventHandler = this.a;
        boolean zAreEqual = Intrinsics.areEqual(c2187001Abn.LIZ, this.b);
        holder.getClass();
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        String str = c2187001Abn.LJII;
        int i2 = 0;
        if (str != null && str.length() > 0) {
            holder.b.setImageURI(Uri.fromFile(new File(str)));
        }
        ImageView imageView = holder.b;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(c2187001Abn.LJIIIZ);
        imageView.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS1S0201000_2(i, eventHandler, c2187001Abn, 6));
        View view = holder.a;
        if (!zAreEqual) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }
}
