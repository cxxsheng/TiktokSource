package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VA2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VA2 extends RecyclerView.Adapter<C0VA3> {
    public final Function2<C0VA1, Boolean, Unit> a;
    public final List<C0VA1> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0VA2(Function2<? super C0VA1, ? super Boolean, Unit> onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = onItemClickListener;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03b8, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0VA3(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0VA3 holder = (C0VA3) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0VA1 item = (C0VA1) ((ArrayList) this.b).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        View view = holder.itemView;
        C0VA2 c0va2 = holder.a;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w0m)).setText(item.LIZJ());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n99);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上次登录：");
        sb.append(item.LIZIZ());
        textView.setText(StringBuilderCache.release(sb));
        ((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b8a)).setChecked(item.LJ);
        C1258404pP.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view), new ALambdaS242S0300000_19(item, view, c0va2, 11));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) item.LIZ());
        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar));
        lightenImageRequestBuilderLoad.display();
    }
}
