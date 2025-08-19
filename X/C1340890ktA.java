package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340890ktA {
    public final NoticeExtra LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public DuxPopupNotice LIZLLL;
    public final C1340880kt9 LJ;
    public final C1340910ktC LJFF;

    public C1340890ktA() {
        throw null;
    }

    public final void LIZ(final Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxPopupNotice duxPopupNoticeBuild = this.LIZLLL;
        if (duxPopupNoticeBuild == null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, this.LIZ);
            builder.setLeftTitle(context.getString(this.LIZIZ));
            builder.setRightTitle(context.getString(this.LIZJ));
            builder.setLeftIconAttrs(AFLambdaS386S0000000_28.get$arr$(117));
            builder.setRightIconAttrs(new ALambdaS885S0100000_1(context, 235));
            builder.setPopViewClickAction(new ALambdaS501S0200000_28(this, context, 65));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0ktB
                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    this.LIZ.LJ.getClass();
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Function1<? super Context, Unit> function1 = this.LIZ.LJ.LIZ;
                    if (function1 != null) {
                        function1.invoke(context);
                    }
                }
            });
            getClass();
            builder.setOutsideTouchable(true);
            duxPopupNoticeBuild = builder.build();
            this.LIZLLL = duxPopupNoticeBuild;
        }
        duxPopupNoticeBuild.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ktC, java.lang.Object] */
    public C1340890ktA(NoticeExtra extra, int i, Function1 callback) {
        AFLambdaS386S0000000_28 sizeSetter = AFLambdaS386S0000000_28.get$arr$(116);
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(sizeSetter, "sizeSetter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = extra;
        this.LIZIZ = i;
        this.LIZJ = R.string.__res_0x7f1115b6;
        C1340880kt9 c1340880kt9 = new C1340880kt9();
        callback.invoke(c1340880kt9);
        this.LJ = c1340880kt9;
        ?? r0 = new Object() { // from class: X.0ktC
        };
        sizeSetter.invoke(r0);
        this.LJFF = r0;
    }
}
