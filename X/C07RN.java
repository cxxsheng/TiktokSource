package X;

import X.C18495076c;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RN<T extends C18495076c> extends C0XF0<T, C07RO> {
    public final boolean b;
    public Function1<? super C07RO, Unit> c;

    public C07RN(boolean z) {
        this.b = z;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d34, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C07RO c07ro = new C07RO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Function1<? super C07RO, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(c07ro);
        }
        return c07ro;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
        ImageView imageView;
        C1905207Rn holder = (C1905207Rn) viewHolder;
        C18495076c item = (C18495076c) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.h2(item);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, item.n);
        if (this.b) {
            TextView textView = holder.a;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            }
            TextView textView2 = holder.b;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e87));
            }
            View view = holder.itemView;
            if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jb1)) != null) {
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fd8));
            }
        }
    }
}
