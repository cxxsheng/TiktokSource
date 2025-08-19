package X;

import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QOB extends VideoImageMixedBaseAdapter {
    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLL(boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final boolean LLLLLILLIL(MyMediaModel myMediaModel) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final boolean LLLLLJIL(MyMediaModel myMediaModel) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLJLJLL(int i) {
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final CutSameVideoImageExtraData LLLLLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLLLZIL(ArrayList<CutSameVideoImageExtraData> arrayList) {
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final int LLLLLLJ() {
        return getItemCount();
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLZ(int i) {
        int i2 = this.b;
        if (i2 > -1 && i2 < getItemCount()) {
            notifyItemChanged(i2, "previewBorder");
        }
        this.b = i;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final Integer LLLLLLZZ(MyMediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        int i = this.b;
        this.b = this.e.indexOf(mediaModel);
        if (i > -1 && i < getItemCount()) {
            notifyItemChanged(i, "previewBorder");
        }
        int i2 = this.b;
        if (i2 > -1 && i2 < getItemCount()) {
            notifyItemChanged(this.b, "previewBorder");
            return Integer.valueOf(this.b);
        }
        return null;
    }
}
