package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Action;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Xjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861260Xjl {
    public Aweme LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final ViewOnAttachStateChangeListenerC861270Xjm LJ = new View.OnAttachStateChangeListener() { // from class: X.0Xjm
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            C861260Xjl c861260Xjl = this.a;
            c861260Xjl.getClass();
            EventBusWrapper.register(c861260Xjl);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            C861260Xjl c861260Xjl = this.a;
            c861260Xjl.LIZLLL = false;
            EventBusWrapper.unregister(c861260Xjl);
        }
    };

    @Subscribe
    public final void onAction(EndMultiPhotoConsumeEvent$Action endMultiPhotoConsumeEvent$Action) {
        Aweme aweme;
        String aid;
        if (endMultiPhotoConsumeEvent$Action == null || (aweme = this.LIZ) == null) {
            return;
        }
        Aweme aweme2 = endMultiPhotoConsumeEvent$Action.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, aweme.getAid()) && Intrinsics.areEqual(endMultiPhotoConsumeEvent$Action.getEnterFrom(), this.LIZIZ) && endMultiPhotoConsumeEvent$Action.getAction() == 1) {
            this.LIZLLL = true;
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity) {
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        Aweme aweme = this.LIZ;
        if (aweme == null || !C21629519e6.LJJJIL(aweme)) {
            return;
        }
        CommentService.LIZ.getClass();
        Pair<Integer, Integer> pairLLL = CommentServiceImpl.LLLL().LLL(fragmentActivity, this.LIZIZ, aweme.getAid());
        int iIntValue = pairLLL.getFirst().intValue() + pairLLL.getSecond().intValue();
        PhotosService photosService = PhotosService.LIZIZ;
        String str = this.LIZIZ;
        photosService.logEndMultiPhotoConsume(new EndMultiPhotoConsumeEvent$Params(aweme, str, C0G0D.LJI(photosService.getReadCount(aweme, str)), C0G0D.LJI(Integer.valueOf(aweme.photosCurPos)) + 1, this.LIZLLL, false, null, iIntValue, 224));
    }
}
