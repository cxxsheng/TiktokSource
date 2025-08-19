package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mob.VideoLvShowEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092T, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092T extends RecyclerView.Adapter<C092U> {
    public final BottomSheetDialogFragment a;
    public final List<AnonymousClass0929> b;
    public final AnonymousClass0944 c;
    public final C2314108vI d;
    public final AlbumInfoStruct e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C092U holder = (C092U) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.onUnbind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 3) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                return new C092U(0, layoutInflaterFrom, parent);
            }
            String strLJFF = C2314008vH.LJFF(this.e);
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(parent.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
            return new C092Y(strLJFF, layoutInflaterFrom2, parent, R.layout.__res_0x7f0d2c95, this.d.LJI);
        }
        LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom3, "from(...)");
        boolean z = this.d.LJI;
        if (z) {
            i2 = R.layout.__res_0x7f0d2c56;
        } else {
            i2 = R.layout.__res_0x7f0d2c96;
        }
        return new C092V(layoutInflaterFrom3, i2, parent, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        Object obj;
        Integer numValueOf;
        long j;
        String strLJIIZILJ;
        String str3;
        String string;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        C092U holder = (C092U) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AnonymousClass0929 anonymousClass0929 = this.b.get(holder.getAdapterPosition());
        Aweme aweme = this.d.LIZ;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        EpisodeInfoStructNew episodeInfoStructNew2 = anonymousClass0929.LIZIZ;
        if (episodeInfoStructNew2 != null) {
            str2 = episodeInfoStructNew2.episodeId;
        } else {
            str2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, str2);
        if (holder.b != zAreEqual) {
            holder.i2(zAreEqual);
            holder.b = zAreEqual;
        }
        holder.getAdapterPosition();
        getItemCount();
        holder.h2(anonymousClass0929, new ACListenerS18S0200000_4(this, holder, 1));
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!anonymousClass0929.LIZJ) {
            anonymousClass0929.LIZJ = true;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C092D.LIZIZ(C300640Bjf.LIZ(context)).getClass();
            VideoLvShowEvent videoLvShowEvent = new VideoLvShowEvent();
            AnonymousClass0944 anonymousClass0944 = this.c;
            String str4 = "";
            if (anonymousClass0944 == null || (obj = anonymousClass0944.d) == null) {
                obj = "";
            }
            String json = GsonUtil.toJson(obj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            videoLvShowEvent.LJJIIZI(json);
            String str5 = this.d.LIZIZ;
            if (str5 == null) {
                str5 = "";
            }
            videoLvShowEvent.LJJIFFI(str5);
            String str6 = this.d.LIZJ;
            if (str6 != null) {
                str4 = str6;
            }
            videoLvShowEvent.LJJIJ(str4);
            Aweme aweme2 = this.d.LIZ;
            if (aweme2 != null) {
                numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme2));
            } else {
                numValueOf = null;
            }
            videoLvShowEvent.LJJIIJZLJL(numValueOf);
            EpisodeInfoStructNew episodeInfoStructNew3 = anonymousClass0929.LIZIZ;
            if (episodeInfoStructNew3 != null) {
                j = episodeInfoStructNew3.episodeType;
            } else {
                j = -1;
            }
            videoLvShowEvent.LJJIII(Long.valueOf(j));
            Aweme aweme3 = this.d.LIZ;
            if (aweme3 != null) {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme3);
            } else {
                strLJIIZILJ = null;
            }
            videoLvShowEvent.LJIJJLI(strLJIIZILJ);
            EpisodeInfoStructNew episodeInfoStructNew4 = anonymousClass0929.LIZIZ;
            if (episodeInfoStructNew4 != null) {
                str3 = episodeInfoStructNew4.episodeId;
            } else {
                str3 = null;
            }
            videoLvShowEvent.LJJII(str3);
            videoLvShowEvent.LJIJJLI = false;
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            videoLvShowEvent.LJJIIZ(0);
            videoLvShowEvent.LJJI("选集");
            Integer numValueOf2 = Integer.valueOf(this.d.LJIIIZ);
            if (numValueOf2 == null || (string = numValueOf2.toString()) == null) {
                string = "0";
            }
            videoLvShowEvent.LJIL("is_landscape_status", string);
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            videoLvShowEvent.LJIL("show_type", "number");
            videoLvShowEvent.LJIL("activity_id", null);
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            videoLvShowEvent.LJ("entrance", null, InterfaceC1992507kW.LIZ);
            C08F8.LIZ(videoLvShowEvent, itemView);
            videoLvShowEvent.post();
        }
    }

    public C092T(BottomSheetDialogFragment panel, List<AnonymousClass0929> contentData, AnonymousClass0944 longVideoInfoParams, C2314108vI panelParams) {
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(longVideoInfoParams, "longVideoInfoParams");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.a = panel;
        this.b = contentData;
        this.c = longVideoInfoParams;
        this.d = panelParams;
        LVideoBriefStruct lVideoBriefStruct = longVideoInfoParams.a;
        if (lVideoBriefStruct != null) {
            albumInfoStruct = lVideoBriefStruct.albumInfo;
        } else {
            albumInfoStruct = null;
        }
        this.e = albumInfoStruct;
    }
}
