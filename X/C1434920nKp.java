package X;

import Y.ACListenerS30S0300000_30;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0nKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434920nKp extends RecyclerView.Adapter<C1434930nKq> implements InterfaceC1435540nLp {
    public final InterfaceC1432340nGf a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public InterfaceC1434980nKv c;
    public Sticker d;
    public final List<Sticker> e;
    public Sticker f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (Lists.isEmpty(this.e)) {
            return 0;
        }
        return ((ArrayList) this.e).size();
    }

    @Override // X.InterfaceC1435540nLp
    public final void LLJJI(Sticker sticker) {
        if (LLLLJI(sticker) >= 0) {
            notifyDataSetChanged();
        }
    }

    public C1434920nKp(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        this.b = liveEffectContextFactoryDelegate$Type;
        List<String> list = LiveEffectContext.LJII;
        this.a = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().getLiveComposerPresenter();
        this.e = new ArrayList();
    }

    public final int LLLLJI(Sticker sticker) {
        for (int i = 0; i < ((ArrayList) this.e).size(); i++) {
            if (Sticker.equals(sticker, (Sticker) ((ArrayList) this.e).get(i))) {
                ((ArrayList) this.e).set(i, sticker);
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1434930nKq(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b20, viewGroup, false));
    }

    @Override // X.InterfaceC1435540nLp
    public final void LJZI(Sticker sticker, String str) {
        InterfaceC1434980nKv interfaceC1434980nKv;
        if (sticker.getId() == this.f.getId() && (interfaceC1434980nKv = this.c) != null) {
            interfaceC1434980nKv.LIZ(Boolean.FALSE, this.d);
            this.d = sticker;
            this.c.LIZ(Boolean.TRUE, sticker);
        }
        if (LLLLJI(sticker) >= 0) {
            notifyDataSetChanged();
        }
    }

    public final void LLLLIL(Sticker sticker, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        if (sticker != null && !Lists.isEmpty(sticker.getTags()) && sticker.getTags().contains("new")) {
            this.a.y4(sticker.getRealId(), sticker.getTagsUpdatedAt(), iIsTagNeedUpdatedListener);
        } else {
            iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        final C1434930nKq c1434930nKq = (C1434930nKq) viewHolder;
        Sticker sticker = (Sticker) ((ArrayList) this.e).get(i);
        int i3 = 0;
        ImageUtil.LJ(c1434930nKq.a, sticker.getIcon().LJ(), 0);
        Sticker sticker2 = this.d;
        if (sticker2 != null && Sticker.equals(sticker2, sticker)) {
            c1434930nKq.b.setVisibility(0);
        } else {
            c1434930nKq.b.setVisibility(8);
        }
        ProgressBar progressBar = c1434930nKq.d;
        if (sticker.isDownloading()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        progressBar.setVisibility(i2);
        View view = c1434930nKq.c;
        if (sticker.isDownloaded() || sticker.isDownloading()) {
            i3 = 8;
        }
        view.setVisibility(i3);
        LLLLIL(sticker, new IIsTagNeedUpdatedListener() { // from class: X.0nKt
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedNotUpdate() {
                c1434930nKq.e.setVisibility(8);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedUpdate() {
                c1434930nKq.e.setVisibility(0);
            }
        });
        StringBuilder sb = new StringBuilder();
        Sticker sticker3 = this.d;
        if (sticker3 != null && Sticker.equals(sticker3, sticker)) {
            sb.append("已选中 ");
        } else {
            sb.append("未选中 ");
        }
        sb.append(sticker.getName());
        c1434930nKq.itemView.setContentDescription(sb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1434930nKq.itemView, new ACListenerS30S0300000_30(this, sticker, c1434930nKq, 5));
    }

    @Override // X.InterfaceC1435540nLp
    public final void LJJLIIIJILLIZJL(String str, Sticker sticker, ExceptionResult exceptionResult) {
        ToastUtil.centerToast(R.string.__res_0x7f1195ed);
        if (LLLLJI(sticker) >= 0) {
            notifyDataSetChanged();
        }
    }
}
