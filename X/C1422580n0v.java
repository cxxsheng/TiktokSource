package X;

import Y.ACListenerS554S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.ShowModalResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422580n0v extends AbstractC1411060miL<C1422590n0w, ShowModalResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0n0u] */
    /* JADX WARN: Type inference failed for: r10v2, types: [X.0n1X] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0n1Y] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final String strLIZIZ;
        final String strLIZ;
        final ACListenerS554S0100000_30 aCListenerS554S0100000_30;
        C1422590n0w params = (C1422590n0w) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final Boolean boolLJ = params.LJ();
        String strLIZIZ2 = params.LIZIZ();
        if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
            strLIZIZ = params.LIZIZ();
        } else {
            strLIZIZ = "confirm";
        }
        final String strLIZJ = params.LIZJ();
        final String strLJFF = params.LJFF();
        final ACListenerS554S0100000_30 aCListenerS554S0100000_302 = new ACListenerS554S0100000_30(this, 7);
        Boolean boolLIZLLL = params.LIZLLL();
        Boolean bool = Boolean.TRUE;
        final DialogInterfaceOnCancelListenerC1422960n1X dialogInterfaceOnCancelListenerC1422960n1X = null;
        if (Intrinsics.areEqual(boolLIZLLL, bool)) {
            String strLIZ2 = params.LIZ();
            if (strLIZ2 != null && strLIZ2.length() != 0) {
                strLIZ = params.LIZ();
            } else {
                strLIZ = "cancel";
            }
            aCListenerS554S0100000_30 = new ACListenerS554S0100000_30(this, 6);
        } else {
            strLIZ = null;
            aCListenerS554S0100000_30 = null;
        }
        if (Intrinsics.areEqual(boolLJ, bool)) {
            dialogInterfaceOnCancelListenerC1422960n1X = new DialogInterface.OnCancelListener() { // from class: X.0n1X
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ShowModalResultModel showModalResultModel = new ShowModalResultModel();
                    showModalResultModel.LIZIZ(ShowModalResultModel.Code.Success);
                    showModalResultModel.LIZ("mask");
                    this.a.finishWithResult(showModalResultModel);
                }
            };
        }
        final Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        ((InterfaceC1422570n0u) Annie.LJIIIZ(InterfaceC1422570n0u.class, "host")).LJJJJ(new Object(context2, strLJFF, strLIZJ, strLIZIZ, aCListenerS554S0100000_302, strLIZ, aCListenerS554S0100000_30, dialogInterfaceOnCancelListenerC1422960n1X, boolLJ) { // from class: X.0n1Y
            public final Context LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;
            public final DialogInterface.OnClickListener LJ;
            public final String LJFF;
            public final DialogInterface.OnClickListener LJI;
            public final DialogInterface.OnCancelListener LJII;
            public final Boolean LJIIIIZZ;

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C1422970n1Y)) {
                    return false;
                }
                C1422970n1Y c1422970n1Y = (C1422970n1Y) obj2;
                return Intrinsics.areEqual(this.LIZ, c1422970n1Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1422970n1Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1422970n1Y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1422970n1Y.LIZLLL) && Intrinsics.areEqual(this.LJ, c1422970n1Y.LJ) && Intrinsics.areEqual(this.LJFF, c1422970n1Y.LJFF) && Intrinsics.areEqual(this.LJI, c1422970n1Y.LJI) && Intrinsics.areEqual(this.LJII, c1422970n1Y.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1422970n1Y.LJIIIIZZ);
            }

            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                String str = this.LIZIZ;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.LIZJ;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.LIZLLL;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                DialogInterface.OnClickListener onClickListener = this.LJ;
                int iHashCode5 = (iHashCode4 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
                String str4 = this.LJFF;
                int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
                DialogInterface.OnClickListener onClickListener2 = this.LJI;
                int iHashCode7 = (iHashCode6 + (onClickListener2 == null ? 0 : onClickListener2.hashCode())) * 31;
                DialogInterface.OnCancelListener onCancelListener = this.LJII;
                int iHashCode8 = (iHashCode7 + (onCancelListener == null ? 0 : onCancelListener.hashCode())) * 31;
                Boolean bool2 = this.LJIIIIZZ;
                return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ModalBuilder(context=");
                sb.append(this.LIZ);
                sb.append(", title=");
                sb.append(this.LIZIZ);
                sb.append(", message=");
                sb.append(this.LIZJ);
                sb.append(", positiveBtnText=");
                sb.append(this.LIZLLL);
                sb.append(", positiveClickListener=");
                sb.append(this.LJ);
                sb.append(", negativeBtnText=");
                sb.append(this.LJFF);
                sb.append(", negativeClickListener=");
                sb.append(this.LJI);
                sb.append(", cancelListener=");
                sb.append(this.LJII);
                sb.append(", cancelOnTouchOutside=");
                sb.append(this.LJIIIIZZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(context2, "context");
                this.LIZ = context2;
                this.LIZIZ = strLJFF;
                this.LIZJ = strLIZJ;
                this.LIZLLL = strLIZIZ;
                this.LJ = aCListenerS554S0100000_302;
                this.LJFF = strLIZ;
                this.LJI = aCListenerS554S0100000_30;
                this.LJII = dialogInterfaceOnCancelListenerC1422960n1X;
                this.LJIIIIZZ = boolLJ;
            }
        });
    }
}
