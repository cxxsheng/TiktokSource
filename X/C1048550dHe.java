package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048550dHe extends C1038850d20 {
    public final C1047690dGG g;

    public C1048550dHe(C1047690dGG cmtListContext) {
        InterfaceC1041800d6l interfaceC1041800d6l;
        C1043430d9O c1043430d9OZd;
        InterfaceC1060040daB interfaceC1060040daB;
        InterfaceC1060040daB interfaceC1060040daB2;
        Intrinsics.checkNotNullParameter(cmtListContext, "cmtListContext");
        this.g = cmtListContext;
        ActivityResultCaller activityResultCaller = cmtListContext.e;
        if ((activityResultCaller instanceof InterfaceC1060040daB) && (interfaceC1060040daB2 = (InterfaceC1060040daB) activityResultCaller) != null) {
            C1059960da3.LIZJ(interfaceC1060040daB2, new ALambdaS908S0100000_24(this, 263));
        }
        ActivityResultCaller activityResultCaller2 = cmtListContext.e;
        if ((activityResultCaller2 instanceof InterfaceC1060040daB) && (interfaceC1060040daB = (InterfaceC1060040daB) activityResultCaller2) != null) {
            C1059960da3.LJ(interfaceC1060040daB, C1053810dQ8.class, AFLambdaS382S0000000_24.get$arr$(51));
        }
        Fragment fragment = cmtListContext.e;
        if (fragment != null && (interfaceC1041800d6l = (InterfaceC1041800d6l) C1056400dUJ.LIZ(InterfaceC1041800d6l.class, fragment)) != null && (c1043430d9OZd = interfaceC1041800d6l.zd()) != null) {
            CustomEventDispatcherKt.LIZIZ(c1043430d9OZd, C1054060dQX.class, fragment, new Consumer() { // from class: X.0dHd
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    C1063530dfo.LJ(this.LIZ.g.b, new C1063660dg1("comment_list", "jump_other_page"));
                }
            });
        }
    }
}
