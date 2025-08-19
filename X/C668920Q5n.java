package X;

import O.O;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668920Q5n extends RecyclerView.Adapter<C668930Q5o> {
    public List<String> a;
    public C260010A0u b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C668920Q5n(List<String> contentList, C260010A0u c260010A0u) {
        Intrinsics.checkNotNullParameter(contentList, "contentList");
        this.a = contentList;
        this.b = c260010A0u;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4094, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Q5o
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String text = this.a.get(i);
        C260010A0u c260010A0u = this.b;
        Intrinsics.checkNotNullParameter(text, "text");
        View view = holder.itemView;
        if (view instanceof TextView) {
            textView = (TextView) view;
            if (textView != null) {
                textView.setText(text);
            }
        } else {
            textView = null;
        }
        if (c260010A0u != null && textView != null) {
            textView.setGravity(c260010A0u.LIZ);
            try {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c260010A0u.LIZJ));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.v.rad3", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("RadioTextBoardView", O.C("set text color exception, color: ", c260010A0u.LIZJ));
            }
        }
    }
}
