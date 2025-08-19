package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073610dw4 {
    public final Aweme LIZ;
    public final Context LIZIZ;
    public final InterfaceC1073640dw7 LIZJ;
    public ICommentInputManager LIZLLL;

    public C1073610dw4(Aweme aweme, Context context, C1073660dw9 spotCommentSuccessCallback) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spotCommentSuccessCallback, "spotCommentSuccessCallback");
        this.LIZ = aweme;
        this.LIZIZ = context;
        this.LIZJ = spotCommentSuccessCallback;
    }
}
