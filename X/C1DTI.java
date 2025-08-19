package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DTI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DTI extends C1DTM {
    public final Map<String, Boolean> A;
    public boolean u;
    public boolean v;
    public IAIChooseMusicManager w;
    public final AnimatorSet x;
    public final List<Animator> y;
    public int z;

    @Override // X.C1DTM
    public final int LLLLLLLLLL(int i) {
        return i;
    }

    public final void LLLLLLLZIL() {
        if (this.x.isRunning()) {
            this.x.cancel();
        }
    }

    @Override // X.C1D2A, X.C1D2B
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        super.onBindFooterViewHolder(viewHolder);
    }

    @Override // X.C1D2B
    public final void setShowFooter(boolean z) {
        super.setShowFooter(z);
    }

    @Override // X.C1D2A
    public final int LLLLIL(View view) {
        Context context;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        return (int) UIUtils.dip2Px(context, 72.0f);
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
    }

    @Override // X.C1D2A, X.C1D2B
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<T> list;
        MusicBuzModel musicBuzModel;
        Music music;
        String mid;
        RecyclerView recyclerView;
        C1DRK c1drkLJIILIIL;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1DTD) {
            int adapterPosition = holder.getAdapterPosition();
            Collection collection = this.i;
            if (collection != null && !collection.isEmpty() && (list = this.i) != 0 && (musicBuzModel = (MusicBuzModel) list.get(adapterPosition)) != null && (music = musicBuzModel.getMusic()) != null && (mid = music.getMid()) != null && (recyclerView = this.p) != null && recyclerView.getLocalVisibleRect(new Rect())) {
                if (((LinkedHashMap) this.A).get(mid) == null || Intrinsics.areEqual(((LinkedHashMap) this.A).get(mid), Boolean.FALSE)) {
                    this.A.put(mid, Boolean.TRUE);
                    C1DSB.LJIIIIZZ(this.n, mid, -1, "favorite", adapterPosition + 1, null, null, null);
                    C1DU3 c1du3 = this.o;
                    if (c1du3 != null) {
                        IAIChooseMusicManager iAIChooseMusicManager = this.w;
                        if (iAIChooseMusicManager != null && (c1drkLJIILIIL = iAIChooseMusicManager.LJIILIIL()) != null && (numLIZ = c1drkLJIILIIL.LIZ()) != null) {
                            numLIZ.intValue();
                        }
                        c1du3.LLILLJJLI("favorite");
                    }
                }
            }
        }
    }

    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        return new C1DTD(C1DT1.LIZ(layoutInflaterFrom, viewGroup), this.l, this.f4699m, false);
    }

    @Override // X.C1D2B
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MusicBuzModel musicBuzModel;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C1DTD) {
            if (i >= 0) {
                this.v = false;
            }
            List<T> list = this.i;
            AbstractC1390720mBX abstractC1390720mBX = null;
            if (list != 0) {
                musicBuzModel = (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                musicBuzModel = null;
            }
            C1DTD c1dtd = (C1DTD) viewHolder;
            int i2 = this.q;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            int i3 = this.k;
            int i4 = this.r;
            if (i2 != i4 && i4 == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = this.u;
            boolean z4 = this.s;
            Object objLJ = this.l.LJ();
            if (objLJ instanceof AbstractC1390720mBX) {
                abstractC1390720mBX = (AbstractC1390720mBX) objLJ;
            }
            c1dtd.h2(musicBuzModel, z, i3, z2, z4, null, false, abstractC1390720mBX);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DTI(int i, int i2, InterfaceC2260511DTa musicPanelListConfig, C08NG itemClickListener) {
        super(i, i2, musicPanelListConfig, itemClickListener);
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.v = true;
        this.x = new AnimatorSet();
        this.y = new ArrayList();
        this.z = 1;
        this.A = new LinkedHashMap();
    }
}
