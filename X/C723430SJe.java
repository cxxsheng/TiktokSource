package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioItemViewHolderNew;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723430SJe extends AbstractC723540SJp implements C0SK3 {
    public final AppCompatActivity c;
    public final C0S1H d;
    public final IAudioEffectParam e;
    public final C0SJ8 f;
    public int g;
    public int h;
    public final C723490SJk i;
    public C0SK0 j;
    public long k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<Effect> list = this.a;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return size + 1;
    }

    public final void LLLLL() {
        List<Effect> list;
        Effect effect;
        int i = this.h;
        if (i >= 1 && (list = this.a) != null && (effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && C0SFF.LIZ(effect)) {
            if (this.f.LLZZ(effect)) {
                LLLLIL(this.h, 1);
            } else {
                LLLLIL(this.h, 0);
            }
        }
    }

    public final void LLLLLIL(int i) {
        boolean z;
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int itemCount = getItemCount();
        int i3 = this.g;
        if (i3 >= 0 && i3 < itemCount) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
        if (z) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i3);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof AudioItemViewHolderNew) {
                ((AudioItemViewHolderNew) viewHolderFindViewHolderForAdapterPosition).k2(false);
            } else {
                notifyItemChanged(this.g);
            }
        }
        this.g = i;
        if (i < getItemCount() && (i2 = this.g) >= 0) {
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(i2);
            }
            if (viewHolderFindViewHolderForAdapterPosition2 instanceof AudioItemViewHolderNew) {
                ((AudioItemViewHolderNew) viewHolderFindViewHolderForAdapterPosition2).k2(true);
            }
        }
        ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "------------setSelectedPosition:" + this.g);
        VEApiComponentProxy.a.Kb(LLLLJI(this.g));
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C723490SJk c723490SJk = this.i;
        if (c723490SJk != null) {
            c723490SJk.LIZ(i, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        List<Effect> list;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof AudioItemViewHolderNew) {
            Effect effect = null;
            if (i > 0 && (list = this.a) != null) {
                effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
            }
            AudioItemViewHolderNew audioItemViewHolderNew = (AudioItemViewHolderNew) viewHolder;
            audioItemViewHolderNew.h2(effect);
            if (i == this.g) {
                z = true;
            } else {
                z = false;
            }
            audioItemViewHolderNew.k2(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d02bb, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return new AudioItemViewHolderNew((ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    public C723430SJe(AppCompatActivity context, C0S1H c0s1h, VideoPublishEditModel mModel, AudioEffectParam audioEffectParam) {
        VEApiComponentProxy voiceEffectApi = VEApiComponentProxy.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(voiceEffectApi, "voiceEffectApi");
        this.c = context;
        this.d = c0s1h;
        this.e = audioEffectParam;
        this.f = voiceEffectApi;
        this.i = new C723490SJk(this);
    }
}
