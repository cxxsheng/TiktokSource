package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.ttm.player.PlaybackParams;
import java.util.List;

/* renamed from: X.18kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21412718kE extends RecyclerView.Adapter<C21412618kD> {
    public List<Integer> a;
    public final /* synthetic */ ViewOnClickListenerC21412218k9 b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Integer> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C21412718kE(ViewOnClickListenerC21412218k9 viewOnClickListenerC21412218k9) {
        this.b = viewOnClickListenerC21412218k9;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        return new C21412618kD(this.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b.getContext()), R.layout.__res_0x7f0d0678, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int speed;
        PlaybackParams playbackParams;
        List<Integer> list;
        C21412618kD c21412618kD = (C21412618kD) viewHolder;
        RecyclerView recyclerView = this.b.a;
        if (recyclerView != null && recyclerView.getHeight() > 0 && (list = this.a) != null && list.size() > 0) {
            c21412618kD.a.getLayoutParams().height = Math.max(((int) (this.b.a.getHeight() - (UIUtils.dip2Px(this.b.getContext(), 70.0f) * 2.0f))) / this.a.size(), (int) UIUtils.dip2Px(this.b.getContext(), 50.0f));
        } else {
            c21412618kD.a.getLayoutParams().height = (int) UIUtils.dip2Px(this.b.getContext(), 50.0f);
        }
        Object obj = this.b.e;
        if (obj != null) {
            VideoStateInquirer videoStateInquirer = ((BaseVideoLayer) obj).getVideoStateInquirer();
            if (videoStateInquirer != null && (playbackParams = videoStateInquirer.getPlaybackParams()) != null) {
                speed = (int) (playbackParams.getSpeed() * 100.0f);
            } else {
                speed = 100;
            }
        } else {
            speed = 0;
        }
        if (speed == this.a.get(i).intValue()) {
            c21412618kD.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f0616a2));
        } else {
            c21412618kD.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f061d1c));
        }
        c21412618kD.a.setTag(this.a.get(i));
        c21412618kD.a.setText(C637270OsM.LIZ(this.a.get(i).intValue()));
    }
}
