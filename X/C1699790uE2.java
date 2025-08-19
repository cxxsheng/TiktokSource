package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.holder.CompilationListItemHolder;
import com.ss.android.ugc.aweme.mix.refactor.dialog.holder.CompilationListRecHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699790uE2 extends AbstractC1698840uCV {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final C1699430uDS y;
    public final CompilationListFragment z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < this.A) {
            return 1;
        }
        return 2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof CompilationListItemHolder) && EventBusWrapper.isRegistered(holder)) {
            EventBusWrapper.unregister(holder);
        }
        boolean z = holder instanceof CompilationListRecHolder;
    }

    public final void LLLLZLLIL(RecyclerView recyclerView) {
        int basicItemCount = getBasicItemCount();
        for (int i = 0; i < basicItemCount; i++) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof CompilationListItemHolder) && viewHolderFindViewHolderForAdapterPosition != null && EventBusWrapper.isRegistered(viewHolderFindViewHolderForAdapterPosition)) {
                EventBusWrapper.unregister(viewHolderFindViewHolderForAdapterPosition);
            }
            boolean z = viewHolderFindViewHolderForAdapterPosition instanceof CompilationListRecHolder;
        }
    }

    @Override // X.AbstractC1698840uCV, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C1701980uHZ c1701980uHZ;
        InterfaceC1700010uEO interfaceC1700010uEO;
        CompilationListRecHolder compilationListRecHolder;
        String str;
        String mixId;
        String uid;
        Aweme aweme;
        MixStruct mixInfo;
        List<Aweme> list;
        MixStruct mixInfo2;
        User user;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof CompilationListRecHolder) && (compilationListRecHolder = (CompilationListRecHolder) holder) != null) {
            if (compilationListRecHolder.a.LIZ.isDialog()) {
                str = "compilation_play";
            } else if (compilationListRecHolder.a.LIZ.isDetail()) {
                str = "compilation_detail";
            } else {
                str = "";
            }
            Aweme aweme2 = compilationListRecHolder.s;
            if (aweme2 != null) {
                mixId = aweme2.getMixId();
            } else {
                mixId = null;
            }
            Aweme aweme3 = compilationListRecHolder.s;
            if (aweme3 != null && (mixInfo2 = aweme3.getMixInfo()) != null && (user = mixInfo2.author) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            Aweme aweme4 = compilationListRecHolder.s;
            if (aweme4 != null && (list = aweme4.recommendCompilationList) != null) {
                aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            } else {
                aweme = null;
            }
            Aweme aweme5 = compilationListRecHolder.s;
            if (aweme5 != null) {
                mixInfo = aweme5.getMixInfo();
            } else {
                mixInfo = null;
            }
            MixEventExportExtensionKt.LJ(str, mixId, uid, aweme, "more_compilation_tab", null, mixInfo, null, null, null, null, null, null, 8064);
        }
        if ((holder instanceof CompilationListItemHolder) && holder.getLayoutPosition() == this.mItems.size() - 1) {
            InterfaceC1697870uAw interfaceC1697870uAw = this.x;
            if ((interfaceC1697870uAw instanceof C1701980uHZ) && (c1701980uHZ = (C1701980uHZ) interfaceC1697870uAw) != null && (interfaceC1700010uEO = c1701980uHZ.LIZIZ) != null) {
                interfaceC1700010uEO.LLZL(2);
            }
        }
    }

    public C1699790uE2(C1699430uDS config, CompilationListFragment component) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.y = config;
        this.z = component;
        this.C = true;
        this.D = true;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a1b, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new CompilationListRecHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.z);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a16, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new CompilationListItemHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.y, this.z);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CompilationListRecHolder compilationListRecHolder;
        CompilationListItemHolder compilationListItemHolder;
        boolean z;
        String mixId;
        String mixId2;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        TreeSet treeSet = null;
        if (viewHolder instanceof CompilationListRecHolder) {
            compilationListRecHolder = (CompilationListRecHolder) viewHolder;
        } else {
            compilationListRecHolder = null;
        }
        int i5 = 8;
        if (compilationListRecHolder != null) {
            compilationListRecHolder.j2(LLLLZIL(i));
            if (!this.D && i == getItemCount() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            View view = (View) compilationListRecHolder.o.getValue();
            if (view != null) {
                if (z2) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                view.setVisibility(i4);
            }
            View view2 = (View) compilationListRecHolder.p.getValue();
            if (view2 != null) {
                if (z2) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                view2.setVisibility(i3);
            }
            if (i == this.A) {
                z3 = true;
            } else {
                z3 = false;
            }
            View view3 = (View) compilationListRecHolder.e.getValue();
            if (view3 != null) {
                if (z3) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view3.setVisibility(i2);
            }
        }
        if ((viewHolder instanceof CompilationListItemHolder) && (compilationListItemHolder = (CompilationListItemHolder) viewHolder) != null) {
            compilationListItemHolder.m2(LLLLZIL(i));
            if (!this.C && i == this.A - 1) {
                z = true;
            } else {
                z = false;
            }
            if (this.B) {
                Aweme aweme = compilationListItemHolder.x;
                if (aweme != null && (mixId2 = aweme.getMixId()) != null) {
                    treeSet = (TreeSet) ((LinkedHashMap) CompilationFlow.f11291J).get(mixId2);
                }
                if (C1696130u88.LIZ && treeSet != null && !treeSet.isEmpty()) {
                    compilationListItemHolder.j2().setText(R.string.__res_0x7f115d83);
                } else {
                    compilationListItemHolder.j2().setText(R.string.__res_0x7f115d5d);
                }
                C094Z.LIZLLL(compilationListItemHolder.j2(), 12.0f, 1.15f, 1.3f);
                DuxTextView duxTextViewJ2 = compilationListItemHolder.j2();
                if (z) {
                    i5 = 0;
                }
                duxTextViewJ2.setVisibility(i5);
                return;
            }
            Aweme aweme2 = compilationListItemHolder.x;
            if (aweme2 != null && (mixId = aweme2.getMixId()) != null) {
                treeSet = (TreeSet) ((LinkedHashMap) CompilationFlow.f11291J).get(mixId);
            }
            if (!C1696130u88.LIZ || treeSet == null || treeSet.isEmpty()) {
                return;
            }
            compilationListItemHolder.j2().setText(R.string.__res_0x7f115d5f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLZLL(RecyclerView recyclerView, final List<? extends Aweme> list, final List<? extends Aweme> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (recyclerView != null && !recyclerView.isComputingLayout()) {
            this.mItems = newData;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C2295608sJ(list, newData));
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(this);
            return;
        }
        ThreadUtils.LIZJ(C085300Do.LIZ, new Runnable() { // from class: X.08tc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1699790uE2 c1699790uE2 = this.a;
                List list2 = newData;
                c1699790uE2.mItems = list2;
                DiffUtil.DiffResult diffResultCalculateDiff2 = DiffUtil.calculateDiff(new C2295608sJ(list, list2));
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff2, "calculateDiff(...)");
                diffResultCalculateDiff2.dispatchUpdatesTo(this.a);
            }
        });
    }
}
