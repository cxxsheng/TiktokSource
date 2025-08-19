package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073420dvl {
    public final Context LIZ;
    public final InterfaceC1073430dvm LIZIZ;
    public ICommentInputManager LIZJ;
    public Aweme LIZLLL;

    public C1073420dvl(Context context, C1073480dvr spotCommentSuccessCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spotCommentSuccessCallback, "spotCommentSuccessCallback");
        this.LIZ = context;
        this.LIZIZ = spotCommentSuccessCallback;
    }
}
