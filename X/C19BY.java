package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import java.util.List;

/* renamed from: X.19BY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19BY extends BaseAdapter {
    public final Context a;
    public final List<AdFeedbackTag> b;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.b.get(i);
    }

    public C19BY(Context context, List<AdFeedbackTag> list) {
        this.a = context;
        this.b = list;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C19BZ c19bz;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d07c8, viewGroup, false);
            c19bz = new C19BZ();
            c19bz.LIZ = (DmtTextView) view;
            view.setTag(c19bz);
        } else {
            c19bz = (C19BZ) view.getTag();
        }
        c19bz.LIZ.setText(this.b.get(i).getName());
        c19bz.LIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060750));
        c19bz.LIZ.setBackgroundResource(R.drawable.__res_0x7f0812ae);
        return view;
    }
}
