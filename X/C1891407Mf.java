package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog;
import com.bytedance.android.livesdk.dislike.preload.datamanager.LLPanelPreprocessor;
import com.bytedance.android.livesdk.dislike.preload.loader.LPPanelOriginDataLoader;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.07Mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1891407Mf implements C07N8 {
    public final /* synthetic */ LLPanelPreprocessor LIZ;

    public final Fragment LIZ() {
        DislikeOptionsBottomDialog dislikeOptionsBottomDialogLIZIZ = this.LIZ.LIZIZ();
        if (!dislikeOptionsBottomDialogLIZIZ.isShowing()) {
            return this.LIZ.LJII;
        }
        return dislikeOptionsBottomDialogLIZIZ;
    }

    @Override // X.C07N8
    public final void LJJJIL() {
        DislikeOptionsBottomDialog dislikeOptionsBottomDialogLIZIZ = this.LIZ.LIZIZ();
        LPPanelOriginDataLoader lPPanelOriginDataLoader = this.LIZ.LJIIJJI;
        boolean z = lPPanelOriginDataLoader.LJ;
        Boolean bool = lPPanelOriginDataLoader.LJFF;
        lPPanelOriginDataLoader.LJFF();
        dislikeOptionsBottomDialogLIZIZ.refreshData(z, bool, lPPanelOriginDataLoader.LJI, this.LIZ.LJIIL.LIZLLL(), (C07MS) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.LJIILIIL.LIZLLL()));
    }

    public C1891407Mf(LLPanelPreprocessor lLPanelPreprocessor) {
        this.LIZ = lLPanelPreprocessor;
    }
}
