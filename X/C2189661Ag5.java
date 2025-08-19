package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ag5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189661Ag5 extends AbstractC1334170kiK {
    public RecyclerView v;
    public final C2189681Ag7 w;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.w.LIZLLL.size();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.v = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.v = null;
    }

    public final void LLLLLZIL(Object obj) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        if (obj instanceof C2194521Anv) {
            int iLJI = this.w.LJI(obj);
            RecyclerView recyclerView = this.v;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJI);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C2190051Agi) {
                C2190051Agi c2190051Agi = (C2190051Agi) viewHolderFindViewHolderForAdapterPosition;
                CollectStatus collectStatus = ((C2194521Anv) obj).LJIILJJIL;
                if (collectStatus == null) {
                    collectStatus = CollectStatus.UNCOLLECTED;
                }
                c2190051Agi.h2(collectStatus);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Object obj = this.w.LIZLLL.get(i);
        if (obj instanceof C2194581Ao1) {
            return 1;
        }
        if (obj instanceof C1363620lTp) {
            return 0;
        }
        if (obj instanceof C301240Bkd) {
            return 2;
        }
        if (obj instanceof C2189921AgV) {
            return 3;
        }
        if (obj instanceof C2189911AgU) {
            return 4;
        }
        if (obj instanceof C2189901AgT) {
            return 5;
        }
        if (obj instanceof C2189731AgC) {
            return 6;
        }
        return -1;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C2190051Agi c2190051Agi;
        C2194521Anv c2194521Anv;
        PlaybackState playbackStateLu;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C2190051Agi) && (c2194521Anv = (c2190051Agi = (C2190051Agi) holder).l) != null) {
            ICollectClickListener iCollectClickListener = c2190051Agi.b;
            if (iCollectClickListener == null || (playbackStateLu = iCollectClickListener.Lu(c2194521Anv)) == null) {
                playbackStateLu = PlaybackState.PLAYBACK_STATE_STOPPED;
            }
            c2190051Agi.i2(playbackStateLu);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r4.LJ.add(new X.C2189911AgU());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLZ(java.util.ArrayList<java.lang.Object> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1Ag7 r4 = r5.w
            r4.getClass()
            int r0 = r4.LJIIJJI()
            r3 = -1
            if (r0 != r3) goto L3b
            java.util.ArrayList<java.lang.Object> r0 = r4.LJ
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L18:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r2.next()
            boolean r0 = r0 instanceof X.C2189911AgU
            if (r0 == 0) goto L38
            if (r1 != r3) goto L32
        L28:
            java.util.ArrayList<java.lang.Object> r1 = r4.LJ
            X.1AgU r0 = new X.1AgU
            r0.<init>()
            r1.add(r0)
        L32:
            java.util.ArrayList<java.lang.Object> r0 = r4.LJ
            r0.addAll(r6)
        L37:
            return
        L38:
            int r1 = r1 + 1
            goto L18
        L3b:
            java.util.ArrayList<java.lang.Object> r0 = r4.LIZLLL
            int r1 = r0.size()
            java.util.ArrayList<java.lang.Object> r0 = r4.LIZLLL
            r0.addAll(r6)
            if (r1 == r3) goto L37
            r5.notifyItemInserted(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2189661Ag5.LLLLLZ(java.util.ArrayList):void");
    }

    public final void LLLLLZL(boolean z) {
        try {
            List<Object> listLJII = this.w.LJII();
            if (z) {
                if (((ArrayList) listLJII).isEmpty()) {
                    C2189681Ag7 c2189681Ag7 = this.w;
                    Iterator<Object> it = c2189681Ag7.LIZLLL.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (!(it.next() instanceof C2189921AgV)) {
                                i++;
                            } else if (i >= 0) {
                                c2189681Ag7.LIZLLL.remove(i);
                                ICollectClickListener iCollectClickListener = c2189681Ag7.LIZJ;
                                if (iCollectClickListener != null) {
                                    iCollectClickListener.tM(false);
                                }
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    notifyItemRemoved(i);
                    return;
                }
                return;
            }
            if (((ArrayList) listLJII).size() == 1) {
                C2189681Ag7 c2189681Ag72 = this.w;
                int iLJIIL = c2189681Ag72.LJIIL() + 1;
                c2189681Ag72.LIZLLL.add(iLJIIL, new C2189921AgV());
                ICollectClickListener iCollectClickListener2 = c2189681Ag72.LIZJ;
                if (iCollectClickListener2 != null) {
                    iCollectClickListener2.tM(true);
                }
                notifyItemInserted(iLJIIL);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.col.col15", "noitempcha1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2189681Ag7 c2189681Ag7 = this.w;
        c2189681Ag7.LJ(i, holder, c2189681Ag7.LIZLLL, C1018110cUY.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder viewHolderLJFF = this.w.LJFF(viewGroup, i);
        Intrinsics.checkNotNullExpressionValue(viewHolderLJFF, "onCreateViewHolder(...)");
        return viewHolderLJFF;
    }

    public C2189661Ag5(ICollectClickListener collectListener, InterfaceC2161408Sb collectPageOtherDelegateListener) {
        Intrinsics.checkNotNullParameter(collectListener, "collectListener");
        Intrinsics.checkNotNullParameter(collectPageOtherDelegateListener, "collectPageOtherDelegateListener");
        this.w = new C2189681Ag7(collectListener, collectPageOtherDelegateListener, new RecyclerView.RecycledViewPool());
    }
}
