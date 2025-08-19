package X;

import Y.ACListenerS4S0300000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13354054j extends RecyclerView.Adapter<C13355054k> {
    public final List<Room> a = new ArrayList();
    public final /* synthetic */ C1404805Vb b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C13354054j(C1404805Vb c1404805Vb) {
        this.b = c1404805Vb;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String nickName;
        C13355054k p0 = (C13355054k) viewHolder;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Room room = (Room) ((ArrayList) this.a).get(i);
        this.b.k.put(Integer.valueOf(i), room);
        User owner = room.getOwner();
        String nickName2 = null;
        if (owner != null) {
            nickName = owner.getNickName();
        } else {
            nickName = null;
        }
        if (!TextUtils.isEmpty(nickName)) {
            TextView textView = p0.d;
            User owner2 = room.getOwner();
            if (owner2 != null) {
                nickName2 = owner2.getNickName();
            }
            UIUtils.setText(textView, nickName2);
        }
        ImageModel imageModelCover = room.cover();
        if (imageModelCover != null) {
            ImageLoader.LJFF(p0.c, imageModelCover);
        }
        p0.a.setVisibility(0);
        p0.d.setVisibility(8);
        p0.b.setVisibility(8);
        p0.a.LIZJ(room);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d422b, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C13355054k c13355054k = new C13355054k(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c13355054k.itemView.getLayoutParams().height = (int) UIUtils.dip2Px(p0.getContext(), 200.0f);
        c13355054k.itemView.getLayoutParams().width = (int) UIUtils.dip2Px(p0.getContext(), 170.5f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c13355054k.itemView, new ACListenerS4S0300000_2(c13355054k, this.b, this, 16));
        return c13355054k;
    }
}
