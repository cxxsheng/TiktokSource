package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service.MultifacetedCommentSplitServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068910doU implements IMultifacetedCommentSplitService {
    public static final C1068910doU LIZIZ = new C1068910doU();
    public final /* synthetic */ IMultifacetedCommentSplitService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LIZIZ(Context context) {
        return this.LIZ.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LIZJ(Context context) {
        return this.LIZ.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final String LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJFF(Context context) {
        return this.LIZ.LJFF(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final MutableLiveData<Boolean> LJI(FragmentActivity fragmentActivity) {
        return this.LIZ.LJI(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIIIZZ(boolean z) {
        this.LIZ.LJIIIIZZ(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIIZ(int i, boolean z) {
        this.LIZ.LJIIIZ(i, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJIIJ(int i) {
        return this.LIZ.LJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIJJI(FragmentActivity fragmentActivity, boolean z) {
        this.LIZ.LJIIJJI(fragmentActivity, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIL(Activity activity, boolean z) {
        this.LIZ.LJIIL(activity, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final long LJIILIIL(boolean z) {
        return this.LIZ.LJIILIIL(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, C1681970tlI splitStatus) {
        Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
        this.LIZ.LJIILJJIL(fragmentActivity, splitStatus);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final View LJIILL(Activity activity) {
        return this.LIZ.LJIILL(activity);
    }

    public C1068910doU() {
        IMultifacetedCommentSplitService iMultifacetedCommentSplitServiceLJIILLIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMultifacetedCommentSplitService.class, false);
        if (serviceFromMap != null) {
            iMultifacetedCommentSplitServiceLJIILLIIL = (IMultifacetedCommentSplitService) serviceFromMap;
        } else {
            iMultifacetedCommentSplitServiceLJIILLIIL = MultifacetedCommentSplitServiceImpl.LJIILLIIL();
        }
        this.LIZ = iMultifacetedCommentSplitServiceLJIILLIIL;
    }
}
