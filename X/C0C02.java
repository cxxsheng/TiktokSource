package X;

import Y.ACListenerS18S0200000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDummyEmoji;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C02, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C02 extends RecyclerView.Adapter<C0C03> {
    public final int a;
    public final int b;
    public final boolean c;
    public final String d;
    public final int e;
    public InterfaceC2168008Up f;
    public List<TalkRoomBaseDynamicEmoji> g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.g.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C0C03 holder = (C0C03) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = holder.c;
        if (iTalkRoomDynamicEmojiFlex != null) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJIIIZ(iTalkRoomDynamicEmojiFlex, this.d, this.c, true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c9f, parent, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = C1621630sBy.LJJI() / this.b;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0C03(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0C03 holder = (C0C03) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = (TalkRoomBaseDynamicEmoji) ((ArrayList) this.g).get(i);
        if (talkRoomBaseDynamicEmoji != null) {
            if (talkRoomBaseDynamicEmoji instanceof TalkRoomDummyEmoji) {
                holder.itemView.setVisibility(4);
                return;
            }
            holder.getClass();
            holder.c = talkRoomBaseDynamicEmoji;
            ImageUtil.LJ(holder.a, talkRoomBaseDynamicEmoji.getEmojiImage(), R.drawable.__res_0x7f086c69);
            holder.b.setText(talkRoomBaseDynamicEmoji.getEmojiName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS18S0200000_4(this, talkRoomBaseDynamicEmoji, 8));
        }
    }

    public C0C02(int i, int i2, boolean z, String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = requestPage;
        this.e = i * i2;
        this.g = new ArrayList();
    }
}
