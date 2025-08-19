package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DTH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DTH extends C1DTM {
    public final Map<String, Boolean> A;
    public final Set<String> B;
    public boolean C;
    public RecommendForChooseMusic u;
    public IAIChooseMusicManager v;
    public final AnimatorSet w;
    public final List<Animator> x;
    public boolean y;
    public boolean z;

    @Override // X.AbstractC2258921DMx, X.C1D2B
    public final int getBasicItemCount() {
        if (C2381809Ev.LIZ(this.i)) {
            int i = C2260721DTv.a;
            return 9;
        }
        return super.getBasicItemCount();
    }

    @Override // X.C1D2B
    public final int getBasicItemViewType(int i) {
        if (C2381809Ev.LIZ(this.i)) {
            return 1;
        }
        return 2;
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<T> list;
        MusicBuzModel musicBuzModel;
        Music music;
        String mid;
        Boolean boolValueOf;
        int iIntValue;
        C1DRK c1drkLJIILIIL;
        Integer numLIZ;
        C1DRK c1drkLJIILIIL2;
        Integer numLIZ2;
        MusicBuzModel musicBuzModel2;
        MusicBuzModel musicBuzModel3;
        Music music2;
        String extra;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1DTD) {
            int adapterPosition = holder.getAdapterPosition();
            Collection collection = this.i;
            boolean z = false;
            if (collection != null && !collection.isEmpty() && (list = this.i) != 0 && (musicBuzModel = (MusicBuzModel) list.get(adapterPosition)) != null && (music = musicBuzModel.getMusic()) != null && (mid = music.getMid()) != null) {
                List<T> list2 = this.i;
                String imprId = null;
                if (list2 != 0 && (musicBuzModel3 = (MusicBuzModel) list2.get(adapterPosition)) != null && (music2 = musicBuzModel3.getMusic()) != null && (extra = music2.getExtra()) != null) {
                    boolValueOf = Boolean.valueOf(new JSONObject(extra).optBoolean("from_replace_similar", false));
                } else {
                    boolValueOf = null;
                }
                if (((LinkedHashMap) this.A).get(mid) == null || Intrinsics.areEqual(((LinkedHashMap) this.A).get(mid), Boolean.FALSE)) {
                    this.A.put(mid, Boolean.TRUE);
                    MusicEditMobParams musicEditMobParams = this.n;
                    IAIChooseMusicManager iAIChooseMusicManager = this.v;
                    if (iAIChooseMusicManager != null && (c1drkLJIILIIL2 = iAIChooseMusicManager.LJIILIIL()) != null && (numLIZ2 = c1drkLJIILIIL2.LIZ()) != null) {
                        iIntValue = numLIZ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int i = adapterPosition + 1;
                    Boolean boolValueOf2 = Boolean.valueOf(Intrinsics.areEqual(mid, (Object) null));
                    if (Intrinsics.areEqual(mid, (Object) null) && this.C) {
                        z = true;
                    }
                    C1DSB.LJIIIIZZ(musicEditMobParams, mid, iIntValue, "recommend", i, boolValueOf2, Boolean.valueOf(z), boolValueOf);
                    C1DU3 c1du3 = this.o;
                    if (c1du3 != null) {
                        IAIChooseMusicManager iAIChooseMusicManager2 = this.v;
                        if (iAIChooseMusicManager2 != null && (c1drkLJIILIIL = iAIChooseMusicManager2.LJIILIIL()) != null && (numLIZ = c1drkLJIILIIL.LIZ()) != null) {
                            numLIZ.intValue();
                        }
                        c1du3.LLILLJJLI("recommend");
                    }
                }
                if (!this.B.contains(mid)) {
                    List<T> list3 = this.i;
                    if (list3 != 0 && (musicBuzModel2 = (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list3, adapterPosition)) != null && musicBuzModel2.getComeFrom() == 1) {
                        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                        HashMap map = new HashMap();
                        String mid2 = musicBuzModel2.getMusic().getMid();
                        if (mid2 == null) {
                            mid2 = "";
                        }
                        map.put("item_id", mid2);
                        map.put("channel_id", IMusicExternalServiceKt.LIZ().LIZIZ().LIZ());
                        LogPbBean logPb = musicBuzModel2.getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        }
                        map.put("req_id", String.valueOf(imprId));
                        c1dqsLJIIJ.onEventV3("jarvis_item_show", map);
                    }
                    this.B.add(mid);
                }
            }
        }
    }

    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        Context context = null;
        if (i == 1) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            return new C2260721DTv(C2260671DTq.LIZ(layoutInflaterFrom, viewGroup));
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
        return new C1DTD(C1DT1.LIZ(layoutInflaterFrom2, viewGroup), this.l, this.f4699m, true);
    }

    @Override // X.C1D2B
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MusicBuzModel musicBuzModel;
        boolean z;
        boolean z2;
        String mid;
        String mid2;
        Music music;
        Music music2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C1DTD) {
            boolean z3 = false;
            if (i >= 0) {
                this.z = false;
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
            boolean z4 = this.y;
            boolean z5 = this.s;
            RecommendForChooseMusic recommendForChooseMusic = this.u;
            if (musicBuzModel != null && (music2 = musicBuzModel.getMusic()) != null) {
                mid = music2.getMid();
            } else {
                mid = null;
            }
            Intrinsics.areEqual(mid, (Object) null);
            if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                mid2 = music.getMid();
            } else {
                mid2 = null;
            }
            if (Intrinsics.areEqual(mid2, (Object) null)) {
                z3 = this.C;
            }
            Object objLJ = this.l.LJ();
            if (objLJ instanceof AbstractC1390720mBX) {
                abstractC1390720mBX = (AbstractC1390720mBX) objLJ;
            }
            c1dtd.h2(musicBuzModel, z, i3, z2, z5, recommendForChooseMusic, z3, abstractC1390720mBX);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DTH(RecommendForChooseMusic recommendForChooseMusic, int i, int i2, InterfaceC2260511DTa musicPanelListConfig, C08NG itemClickListener) {
        super(i, i2, musicPanelListConfig, itemClickListener);
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.u = recommendForChooseMusic;
        this.w = new AnimatorSet();
        this.x = new ArrayList();
        this.z = true;
        this.A = new LinkedHashMap();
        this.B = new LinkedHashSet();
    }
}
