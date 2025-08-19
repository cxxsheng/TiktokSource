package X;

import Y.ACListenerS10S0101000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289460BGb extends BaseAdapter {
    public final InterfaceC289480BGd a;
    public final LayoutInflater b;
    public List<C289450BGa> c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        if (i < this.c.size()) {
            return this.c.get(i);
        }
        return null;
    }

    public C289460BGb(Context context, C21413918kQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
        this.b = layoutInflaterFrom;
        this.c = new ArrayList();
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C289470BGc c289470BGc;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d20c4, viewGroup, false);
            c289470BGc = new C289470BGc();
            c289470BGc.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_i_res_0x7f0ab7ce);
            view.setTag(c289470BGc);
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.ad.reward.feedback.FeedbackGridAdapter.FeedbackGridViewHolder");
            c289470BGc = (C289470BGc) tag;
        }
        TextView textView = c289470BGc.LIZ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS10S0101000_6(this, i, 12));
        }
        if (i < this.c.size()) {
            C289450BGa c289450BGa = this.c.get(i);
            TextView textView2 = c289470BGc.LIZ;
            if (textView2 != null) {
                textView2.setText(c289450BGa.LIZJ());
            }
        }
        Intrinsics.checkNotNull(view);
        return view;
    }
}
