package X;

import Y.ACListenerS18S0101000_46;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Ayf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201181Ayf extends BaseAdapter<Integer> {
    public final Map<Integer, Boolean> A = new HashMap();
    public boolean x;
    public int y;
    public InterfaceC2201171Aye z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        return new C2201191Ayg(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2ae0, viewGroup, false));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2201191Ayg c2201191Ayg = (C2201191Ayg) viewHolder;
        if (!CollectionUtils.isEmpty(c2201191Ayg.c.mItems) && i < c2201191Ayg.c.mItems.size()) {
            c2201191Ayg.a.setImageResource(((Integer) c2201191Ayg.c.mItems.get(i)).intValue());
        }
        C2201181Ayf c2201181Ayf = c2201191Ayg.c;
        int i2 = 0;
        if (c2201181Ayf.x) {
            if (c2201181Ayf.y != i) {
                c2201191Ayg.b.setVisibility(4);
            } else {
                Boolean bool = (Boolean) ((HashMap) c2201181Ayf.A).get(Integer.valueOf(i));
                ImageView imageView = c2201191Ayg.b;
                if (bool == null || !bool.booleanValue()) {
                    i2 = 4;
                }
                imageView.setVisibility(i2);
            }
        } else {
            ImageView imageView2 = c2201191Ayg.b;
            if (c2201181Ayf.y != i) {
                i2 = 4;
            }
            imageView2.setVisibility(i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2201191Ayg.itemView, new ACListenerS18S0101000_46(c2201191Ayg, i, 2));
    }
}
