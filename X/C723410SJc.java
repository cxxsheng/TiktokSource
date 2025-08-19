package X;

import X.C0SJ8;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.categorypanel.VcCategoryPanelViewHolder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS6S0200200_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723410SJc extends AbstractC723540SJp implements C0SK3 {
    public final AppCompatActivity c;
    public final C0SJ6 d;
    public final Function1<String, Unit> e;
    public boolean f;
    public int g;
    public final C723530SJo h;
    public long i;
    public int j;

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
        int i = this.j;
        if (i < 0) {
            return;
        }
        List<Effect> list = this.a;
        if (list != null && (effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && C0SFF.LIZ(effect)) {
            if (this.d.LIZLLL.invoke(effect).booleanValue()) {
                LLLLIL(this.j, 1);
            } else {
                LLLLIL(this.j, 0);
            }
        }
        this.j = -1;
    }

    public final void LLLLLJIL(int i) {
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
            if (viewHolderFindViewHolderForAdapterPosition instanceof VcCategoryPanelViewHolder) {
                ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition).k2(false);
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
            if (viewHolderFindViewHolderForAdapterPosition2 instanceof VcCategoryPanelViewHolder) {
                ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition2).k2(true);
            }
        }
        this.d.LJFF.invoke(LLLLJI(this.g));
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C723530SJo c723530SJo = this.h;
        if (c723530SJo != null) {
            c723530SJo.LIZ(i, view);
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
            if (i == this.g) {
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
        final Effect effectLLLLJI = LLLLJI(i);
        if (effectLLLLJI != null) {
            C0SJ6 c0sj6 = this.d;
            c0sj6.LIZIZ.invoke(effectLLLLJI, c0sj6.LJIIJJI.invoke().getFirst(), this.d.LJIIJJI.invoke().getSecond());
            LLLLLIL();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            this.d.LIZJ.invoke(effectLLLLJI, new ALambdaS68S0201000_17(booleanRef, this, i, 6), null, new Function2<Effect, C0SJ8, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.categorypanel.InfiniVcPageRecyclerViewAdapter$processClickAudioEffect$2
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
                        Task.call(new Callable(i, effect2, effectLLLLJI, z, jElapsedRealtime, booleanRef) { // from class: X.0SJh
                            public final /* synthetic */ int b;
                            public final /* synthetic */ Effect c;
                            public final /* synthetic */ boolean d;
                            public final /* synthetic */ long e;
                            public final /* synthetic */ Ref.BooleanRef f;

                            {
                                this.d = z;
                                this.e = j;
                                this.f = booleanRef;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                RecyclerView recyclerView;
                                RecyclerView.LayoutManager layoutManager;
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
                                this.a.LLLLLJIL(this.b);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("voice_conversion_last_effect", 1).storeString("last_use_effect_id", this.c.getEffectId());
                                C0SJ6 c0sj62 = this.a.d;
                                c0sj62.LJIIZILJ.invoke(c0sj62.LJIIJJI.invoke().getSecond());
                                Function1<String, Unit> function1 = this.a.e;
                                if (function1 != null) {
                                    function1.invoke(this.c.getEffectId());
                                }
                                this.a.getClass();
                                if (!this.d) {
                                    C723410SJc c723410SJc = this.a;
                                    if (c723410SJc.g >= 0 && (recyclerView = c723410SJc.b) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                                        layoutManager.scrollToPosition(c723410SJc.g);
                                    }
                                }
                                CreativeMonitorExperiment.LJII("tool_performance_change_voice_apply", new ALambdaS6S0200200_16(SystemClock.elapsedRealtime(), this.e, this.f, this.c, 2));
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                    this.i = System.currentTimeMillis();
                    this.j = i;
                    return Unit.INSTANCE;
                }
            }, new ALambdaS68S0201000_17(effectLLLLJI, this, i, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLLLLILLIL(C723410SJc c723410SJc, List list) {
        int i;
        if (!Intrinsics.areEqual(list, c723410SJc.a)) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (Object obj : list) {
                    if (!((Boolean) c723410SJc.d.LJIIIIZZ.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
            }
            c723410SJc.a = arrayList;
            c723410SJc.notifyDataSetChanged();
            if (!c723410SJc.f && c723410SJc.d.LJII.invoke().booleanValue()) {
                List<Effect> list2 = c723410SJc.a;
                if (list2 != null) {
                    int i2 = 0;
                    i = -1;
                    for (Object obj2 : list2) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Effect effect = (Effect) obj2;
                        if (effect.getUnzipPath() != null && c723410SJc.d.LJI.invoke(effect).booleanValue()) {
                            i = i2;
                        }
                        i2 = i3;
                    }
                } else {
                    i = -1;
                }
                c723410SJc.g = i;
                if (i >= 0) {
                    c723410SJc.LLLLLJIL(i);
                } else {
                    c723410SJc.LLLLLJIL(-1);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C723410SJc(AppCompatActivity context, C0SJ6 uiActions, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiActions, "uiActions");
        this.c = context;
        this.d = uiActions;
        this.e = function1;
        this.g = -1;
        this.h = new C723530SJo(this);
        this.j = -1;
    }
}
