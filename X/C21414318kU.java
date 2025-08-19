package X;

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

/* renamed from: X.18kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21414318kU extends BaseAdapter {
    public final InterfaceC21414018kR a;
    public final LayoutInflater b;
    public List<C21423118lu> c;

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

    public C21414318kU(Context context, InterfaceC21414018kR interfaceC21414018kR) {
        this.a = interfaceC21414018kR;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
        this.b = layoutInflaterFrom;
        this.c = new ArrayList();
    }

    @Override // android.widget.Adapter
    public final View getView(final int i, View view, ViewGroup viewGroup) throws Throwable {
        C21414418kV c21414418kV;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d20c4, viewGroup, false);
            c21414418kV = new C21414418kV();
            c21414418kV.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_i_res_0x7f0ab7ce);
            view.setTag(c21414418kV);
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.ad.reward.feedback.utils.FeedbackDislikeGridAdapter.FeedbackGridViewHolder");
            c21414418kV = (C21414418kV) tag;
        }
        TextView textView = c21414418kV.LIZ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.18kT
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C21414318kU this$0 = this.a;
                    int i2 = i;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Object item = this$0.getItem(i2);
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.bytedance.android.ad.reward.feedback.bean.AdDislikeItem");
                    C21423118lu c21423118lu = (C21423118lu) item;
                    InterfaceC21414018kR interfaceC21414018kR = this$0.a;
                    if (interfaceC21414018kR != null) {
                        interfaceC21414018kR.LIZ(0, "", c21423118lu);
                    }
                }
            });
        }
        if (i < this.c.size()) {
            C21423118lu c21423118lu = this.c.get(i);
            TextView textView2 = c21414418kV.LIZ;
            if (textView2 != null) {
                textView2.setText(c21423118lu.LIZIZ());
            }
        }
        return view;
    }
}
