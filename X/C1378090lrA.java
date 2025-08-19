package X;

import Y.ACListenerS552S0100000_28;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378090lrA implements InterfaceC1378070lr8 {
    @Override // X.InterfaceC1378070lr8
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeStyleToastFactory.LIZJ(context, C739390Ssg.LIZJ(R.string.__res_0x7f1121bb));
    }

    @Override // X.InterfaceC1378070lr8
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f115083);
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f1114a8), null);
        CreativeStyleDialogFactory.LIZ(context, 1213, c1drd).show();
    }

    @Override // X.InterfaceC1378070lr8
    public final void LIZIZ(Context context, C1378080lr9 dialogIntSet, Function0<Unit> negListener, Function0<Unit> posListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogIntSet, "dialogIntSet");
        Intrinsics.checkNotNullParameter(negListener, "negListener");
        Intrinsics.checkNotNullParameter(posListener, "posListener");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = context.getString(dialogIntSet.LIZ);
        c1drd.LIZ(context.getString(dialogIntSet.LIZIZ), new ACListenerS552S0100000_28(negListener, 28));
        c1drd.LIZIZ(context.getString(dialogIntSet.LIZJ), new ACListenerS552S0100000_28(posListener, 29));
        CreativeStyleDialogFactory.LIZ(context, 1213, c1drd).show();
    }
}
