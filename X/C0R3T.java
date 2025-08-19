package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.VideoDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R3T, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R3T extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final DraftPreviewViewModel a;
    public final ObjectContainer b;
    public ArrayList<AwemeDraft> c;
    public final HashMap<String, VideoPublishEditModel> d;
    public final HashMap<String, Boolean> e;
    public boolean f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList<AwemeDraft> arrayList = this.c;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final boolean LLLLJI(int i) {
        if (C410370FwG.LIZ(this.c) || i < 0) {
            return false;
        }
        ArrayList<AwemeDraft> arrayList = this.c;
        Intrinsics.checkNotNull(arrayList);
        if (i >= arrayList.size()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        VideoPublishEditModel videoPublishEditModelLLLLIL = LLLLIL(i);
        if (videoPublishEditModelLLLLIL != null && videoPublishEditModelLLLLIL.isImageEditMode()) {
            return 10001;
        }
        return BuildConfig.VERSION_CODE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AbsPreviewViewHolder) {
            AbsPreviewViewHolder absPreviewViewHolder = (AbsPreviewViewHolder) holder;
            absPreviewViewHolder.stopVideo();
            absPreviewViewHolder.f = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof AbsPreviewViewHolder) {
            ((AbsPreviewViewHolder) holder).recyclerItem();
        }
    }

    public final VideoPublishEditModel LLLLIL(int i) {
        ArrayList<AwemeDraft> arrayList;
        AwemeDraft awemeDraft;
        if (!LLLLJI(i) || (arrayList = this.c) == null || (awemeDraft = arrayList.get(i)) == null) {
            return null;
        }
        VideoPublishEditModel videoPublishEditModel = this.d.get(awemeDraft.LJJIJIIJI());
        if (videoPublishEditModel == null) {
            VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(awemeDraft, null, "DraftInternalService");
            this.d.put(awemeDraft.LJJIJIIJI(), videoPublishEditModelLJJJI);
            return videoPublishEditModelLJJJI;
        }
        return videoPublishEditModel;
    }

    public C0R3T(DraftPreviewViewModel viewModel, ObjectContainer objectContainer) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = objectContainer;
        this.d = new HashMap<>();
        this.e = new HashMap<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        AwemeDraft awemeDraft;
        Intrinsics.checkNotNullParameter(holder, "holder");
        VideoPublishEditModel videoPublishEditModelLLLLIL = LLLLIL(i);
        if (videoPublishEditModelLLLLIL != null) {
            videoPublishEditModelLLLLIL.setFromDraft(true);
        }
        AwemeDraft awemeDraft2 = null;
        if (this.f) {
            ArrayList<AwemeDraft> arrayList = this.c;
            if (arrayList != null && (awemeDraft = arrayList.get(i)) != null) {
                this.a.Yk1(awemeDraft);
            }
            if (videoPublishEditModelLLLLIL != null) {
                this.a.Zk1(videoPublishEditModelLLLLIL);
            }
        }
        if (holder instanceof AbsPreviewViewHolder) {
            AbsPreviewViewHolder absPreviewViewHolder = (AbsPreviewViewHolder) holder;
            ArrayList<AwemeDraft> arrayList2 = this.c;
            if (arrayList2 != null) {
                awemeDraft2 = arrayList2.get(i);
            }
            absPreviewViewHolder.o2(awemeDraft2, videoPublishEditModelLLLLIL);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 10001) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1de4, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C2308341FGz(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1def, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new VideoDraftPreviewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a);
    }
}
