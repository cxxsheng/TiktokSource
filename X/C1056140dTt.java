package X;

import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056140dTt extends OnKeyBoardService {
    public final C1056150dTu LIZ;

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void onKeyboardFullscreenChange(boolean z) {
        this.LIZ.getClass();
    }

    public C1056140dTt(C1056150dTu keyboardObserver) {
        Intrinsics.checkNotNullParameter(keyboardObserver, "keyboardObserver");
        this.LIZ = keyboardObserver;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void LJFF(int[] location) {
        Intrinsics.checkNotNullParameter(location, "location");
        Function1<? super int[], Unit> function1 = this.LIZ.LJFF;
        if (function1 != null) {
            function1.invoke(location);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void onClickPublishInternal(ClickPublishParams clickPublishParams) {
        Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
        Function1<? super ClickPublishParams, Unit> function1 = this.LIZ.LJ;
        if (function1 != null) {
            function1.invoke(clickPublishParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
        Function1<? super Boolean, Unit> function1 = this.LIZ.LIZLLL;
        if (function1 != null) {
            function1.invoke(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
        Function1<? super Boolean, Unit> function1 = this.LIZ.LIZJ;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }
}
