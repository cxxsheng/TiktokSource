package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.LiveReplayCover;

/* renamed from: X.08ZH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08ZH {
    public static C08ND LIZIZ(ViewGroup viewGroup) {
        return new C08ND(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b18, viewGroup, false));
    }

    public static void LIZ(RecyclerView.ViewHolder viewHolder, LiveReplayCover liveReplayCover) {
        C08ND c08nd = (C08ND) viewHolder;
        c08nd.getClass();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(liveReplayCover.LIZ());
        lightenImageRequestBuilderLoad.callerId("LiveReplayCoverViewHolder");
        lightenImageRequestBuilderLoad.into(c08nd.a);
        lightenImageRequestBuilderLoad.display();
    }
}
