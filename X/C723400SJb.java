package X;

import X.C0SJ8;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.categorypanel.VcCategoryPanelViewHolder;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723400SJb extends AbstractC723540SJp implements C0SK3 {
    public final AppCompatActivity c;
    public final C0S1H d;
    public final VideoPublishEditModel e;
    public final IAudioEffectParam f;
    public final C0SJ8 g;
    public final Function1<String, Unit> h;
    public final Function0<Pair<String, String>> i;
    public boolean j;
    public int k;
    public final C723520SJn l;

    /* renamed from: m, reason: collision with root package name */
    public long f2171m;
    public int n;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Effect> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LLLLLIL() {
        Effect effect;
        int i = this.n;
        if (i < 0) {
            return;
        }
        List<Effect> list = this.a;
        if (list != null && (effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && C0SFF.LIZ(effect)) {
            if (this.g.LLZZ(effect)) {
                LLLLIL(this.n, 1);
            } else {
                LLLLIL(this.n, 0);
            }
        }
        this.n = -1;
    }

    public final void LLLLLILLIL() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int itemCount = getItemCount();
        int i = this.k;
        if (i >= 0 && i < itemCount) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof VcCategoryPanelViewHolder) {
                ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition).k2(false);
            } else {
                notifyItemChanged(this.k);
            }
        }
    }

    public final void LLLLLJLJLL(int i) {
        boolean z;
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int itemCount = getItemCount();
        int i3 = this.k;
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
            if (viewHolderFindViewHolderForAdapterPosition instanceof VcCategoryPanelViewHolder) {
                ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition).k2(false);
            } else {
                notifyItemChanged(this.k);
            }
        }
        this.k = i;
        if (i < getItemCount() && (i2 = this.k) >= 0) {
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(i2);
            }
            if (viewHolderFindViewHolderForAdapterPosition2 instanceof VcCategoryPanelViewHolder) {
                ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition2).k2(true);
            }
        }
        VEApiComponentProxy.a.Kb(LLLLJI(this.k));
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C723520SJn c723520SJn = this.l;
        if (c723520SJn != null) {
            c723520SJn.LIZ(i, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Effect effect;
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof VcCategoryPanelViewHolder) {
            List<Effect> list = this.a;
            if (list != null) {
                effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                effect = null;
            }
            VcCategoryPanelViewHolder vcCategoryPanelViewHolder = (VcCategoryPanelViewHolder) viewHolder;
            vcCategoryPanelViewHolder.h2(effect);
            if (i == this.k) {
                z = true;
            } else {
                z = false;
            }
            vcCategoryPanelViewHolder.k2(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d02ba, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return new VcCategoryPanelViewHolder((ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    public final void LLLLL(final int i, final boolean z) {
        String first;
        Pair<String, String> pairInvoke;
        String second;
        Pair<String, String> pairInvoke2;
        final Effect effectLLLLJI = LLLLJI(i);
        if (effectLLLLJI != null) {
            Function0<Pair<String, String>> function0 = this.i;
            String str = "";
            if (function0 == null || (pairInvoke2 = function0.invoke()) == null || (first = pairInvoke2.getFirst()) == null) {
                first = "";
            }
            Function0<Pair<String, String>> function02 = this.i;
            if (function02 != null && (pairInvoke = function02.invoke()) != null && (second = pairInvoke.getSecond()) != null) {
                str = second;
            }
            this.g.Zb(effectLLLLJI, first, str);
            LLLLLIL();
            this.g.Mb(this.c, effectLLLLJI, new ALambdaS121S0101000_17(this, i, 8), null, new Function2<Effect, C0SJ8, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.categorypanel.VcPageRecyclerViewAdapter$processClickAudioEffect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect, C0SJ8 c0sj8) {
                    Effect effect2 = effect;
                    C0SJ8 component = c0sj8;
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    Intrinsics.checkNotNullParameter(component, "component");
                    if (TextUtils.equals(effect2.getEffectId(), effectLLLLJI.getEffectId())) {
                        Task.call(new Callable(i, effect2, effectLLLLJI, z) { // from class: X.0SJi
                            public final /* synthetic */ int b;
                            public final /* synthetic */ Effect c;
                            public final /* synthetic */ boolean d;

                            {
                                this.d = z;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                RecyclerView recyclerView;
                                RecyclerView.LayoutManager layoutManager;
                                String second2;
                                Pair<String, String> pairInvoke3;
                                List<Effect> list = this.a.a;
                                if (list != null) {
                                    int i2 = this.b;
                                    Effect effect3 = this.c;
                                    if (effect3 == null) {
                                        effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                                    }
                                    list.set(i2, effect3);
                                }
                                this.a.LLLLIL(this.b, 1);
                                this.a.LLLLLJLJLL(this.b);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("voice_conversion_last_effect", 1).storeString("last_use_effect_id", this.c.getEffectId());
                                Function1<String, Unit> function1 = this.a.h;
                                if (function1 != null) {
                                    function1.invoke(this.c.getEffectId());
                                }
                                C723400SJb c723400SJb = this.a;
                                AudioEffectParam audioEffectParam = c723400SJb.e.veAudioEffectParam;
                                if (audioEffectParam != null) {
                                    Function0<Pair<String, String>> function03 = c723400SJb.i;
                                    if (function03 == null || (pairInvoke3 = function03.invoke()) == null || (second2 = pairInvoke3.getSecond()) == null) {
                                        second2 = "";
                                    }
                                    audioEffectParam.setSelectVoiceTab(second2);
                                }
                                this.a.getClass();
                                if (!this.d) {
                                    C723400SJb c723400SJb2 = this.a;
                                    if (c723400SJb2.k >= 0 && (recyclerView = c723400SJb2.b) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                                        layoutManager.scrollToPosition(c723400SJb2.k);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                    this.f2171m = System.currentTimeMillis();
                    this.n = i;
                    return Unit.INSTANCE;
                }
            }, new ALambdaS68S0201000_17(effectLLLLJI, this, i, 3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLLLLJIL(X.C723400SJb r8, java.util.List r9) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C723400SJb.LLLLLJIL(X.0SJb, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C723400SJb(AppCompatActivity context, C0S1H c0s1h, VideoPublishEditModel mModel, IAudioEffectParam iAudioEffectParam, C0SJ8 voiceEffectApi, Function1<? super String, Unit> function1, Function0<Pair<String, String>> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(voiceEffectApi, "voiceEffectApi");
        this.c = context;
        this.d = c0s1h;
        this.e = mModel;
        this.f = iAudioEffectParam;
        this.g = voiceEffectApi;
        this.h = function1;
        this.i = function0;
        this.k = -1;
        this.l = new C723520SJn(this);
        this.n = -1;
    }
}
