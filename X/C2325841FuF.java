package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325841FuF {
    public final ShoppingGuideViewModel LIZ;
    public final TextRender LIZIZ;
    public final InterfaceC2325401FtX LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public Disposable LJFF;

    public C2325841FuF(ShoppingGuideViewModel shoppingGuideViewModel, TextRender textRender, InterfaceC2325401FtX uiListOperator, String text) {
        Intrinsics.checkNotNullParameter(textRender, "textRender");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = textRender;
        this.LIZJ = uiListOperator;
        this.LIZLLL = text;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(75));
    }
}
