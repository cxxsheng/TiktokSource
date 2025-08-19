package X;

import android.text.method.LinkMovementMethod;
import android.view.View;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242771CjY {
    public final MentionTextView LIZ;
    public final View LIZIZ;
    public final INoticeMobParams LIZJ;
    public final InterfaceC2242901Cjl LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public C2242771CjY(MentionTextView contentTextView, View nameTextView, INoticeMobParams iNoticeMobParams, C2242881Cjj listener) {
        Intrinsics.checkNotNullParameter(contentTextView, "contentTextView");
        Intrinsics.checkNotNullParameter(nameTextView, "nameTextView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = contentTextView;
        this.LIZIZ = nameTextView;
        this.LIZJ = iNoticeMobParams;
        this.LIZLLL = listener;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 801));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(631));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 545));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 544));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 800));
        contentTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
