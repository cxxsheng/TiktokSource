package X;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.categorypanel.VcCategoryPanelViewHolder;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723390SJa extends FrameLayout {
    public final AppCompatActivity a;
    public final int b;
    public final EffectCategoryResponse c;
    public final Function1<String, Unit> d;
    public final C0SJ6 e;
    public RecyclerView f;
    public GridLayoutManager g;
    public C723410SJc h;
    public List<? extends Effect> i;
    public String j;
    public TextView k;

    public final String getCategoryName() {
        return this.j;
    }

    @Override // android.view.View
    public final AppCompatActivity getContext() {
        return this.a;
    }

    public final EffectCategoryResponse getEffectCategoryInfo() {
        return this.c;
    }

    public final int getPosition() {
        return this.b;
    }

    public final C0SJ6 getUiActions() {
        return this.e;
    }

    public final Function1<String, Unit> getUpdateFavoriteOnSelected() {
        return this.d;
    }

    public final void LIZJ() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C723410SJc c723410SJc = this.h;
        if (c723410SJc != null) {
            int itemCount = c723410SJc.getItemCount();
            int i = c723410SJc.g;
            int i2 = 0;
            if (i >= 0 && i < itemCount) {
                RecyclerView recyclerView = c723410SJc.b;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof VcCategoryPanelViewHolder) {
                    ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition).k2(false);
                } else {
                    c723410SJc.notifyItemChanged(c723410SJc.g);
                }
            }
            List<Effect> list = c723410SJc.a;
            int i3 = -1;
            if (list != null) {
                for (Object obj : list) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Effect effect = (Effect) obj;
                    if (effect.getUnzipPath() != null && c723410SJc.d.LJI.invoke(effect).booleanValue()) {
                        i3 = i2;
                    }
                    i2 = i4;
                }
            }
            c723410SJc.g = i3;
            if (i3 >= 0) {
                c723410SJc.LLLLLJIL(i3);
            }
        }
    }

    public final int LIZ(Effect effect) {
        List<Effect> list;
        Intrinsics.checkNotNullParameter(effect, "effect");
        C723410SJc c723410SJc = this.h;
        if (c723410SJc != null && (list = c723410SJc.a) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (!Intrinsics.areEqual(((Effect) obj).getEffectId(), effect.getEffectId())) {
                    i = i2;
                } else {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aud1.ui.cat4.InfiniVcPageRecyclerViewContainer", "com_ss_android_ugc_aweme_tools_infini_audioeffect_ui_categorypanel_InfiniVcPageRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(List<? extends Effect> list) {
        List mutableList;
        int i = 0;
        if (Intrinsics.areEqual(this.j, "收藏")) {
            if (list != null && !list.isEmpty()) {
                TextView textView = this.k;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
        }
        this.i = list;
        C723410SJc c723410SJc = this.h;
        if (c723410SJc != null) {
            if (list != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            if (!Intrinsics.areEqual(mutableList, c723410SJc.a)) {
                ArrayList arrayList = new ArrayList();
                if (mutableList != null) {
                    for (Object obj : mutableList) {
                        if (!((Boolean) c723410SJc.d.LJIIIIZZ.invoke(obj)).booleanValue()) {
                            arrayList.add(obj);
                        }
                    }
                }
                c723410SJc.a = arrayList;
                c723410SJc.j = -1;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Effect effect = (Effect) next;
                    if (effect.getUnzipPath() != null && c723410SJc.d.LJI.invoke(effect).booleanValue()) {
                        c723410SJc.j = i;
                    }
                    i = i2;
                }
                c723410SJc.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C723390SJa(AppCompatActivity context, int i, EffectCategoryResponse effectCategoryResponse, boolean z, Function1<? super String, Unit> function1, C0SJ6 uiActions) {
        List<Effect> totalEffects;
        String name;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiActions, "uiActions");
        this.a = context;
        this.b = i;
        this.c = effectCategoryResponse;
        this.d = function1;
        this.e = uiActions;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d20a3, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j1w);
        this.k = textView;
        if (textView != null) {
            textView.setText("你收藏的音色都会放在这里");
        }
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zv__res_0x7f0aa899);
        this.g = new GridLayoutManager(context, 4);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new C05WK());
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.g);
        }
        C723410SJc c723410SJc = new C723410SJc(context, uiActions, function1);
        this.h = c723410SJc;
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c723410SJc);
        }
        if (z) {
            this.j = "收藏";
            List<? extends Effect> list = this.i;
            if (list != null && !list.isEmpty()) {
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            } else {
                TextView textView3 = this.k;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
            C723410SJc c723410SJc2 = this.h;
            if (c723410SJc2 != null) {
                List<? extends Effect> list2 = this.i;
                C723410SJc.LLLLLILLIL(c723410SJc2, list2 != null ? CollectionsKt___CollectionsKt.toMutableList((Collection) list2) : null);
                return;
            }
            return;
        }
        if (effectCategoryResponse != null) {
            totalEffects = effectCategoryResponse.getTotalEffects();
        } else {
            totalEffects = null;
        }
        this.i = totalEffects;
        this.j = (effectCategoryResponse == null || (name = effectCategoryResponse.getName()) == null) ? "" : name;
        C723410SJc c723410SJc3 = this.h;
        if (c723410SJc3 == null) {
            return;
        }
        List<? extends Effect> list3 = this.i;
        C723410SJc.LLLLLILLIL(c723410SJc3, list3 != null ? CollectionsKt___CollectionsKt.toMutableList((Collection) list3) : null);
    }
}
