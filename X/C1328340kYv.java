package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328340kYv {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public DuxPopupNotice LIZLLL;
    public final C1325360kU7 LJ;
    public final C1328360kYx LJFF;

    public final void LIZ(final Activity context, NoticeExtra extra) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        DuxPopupNotice duxPopupNoticeBuild = this.LIZLLL;
        if (duxPopupNoticeBuild == null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, extra);
            String string = this.LIZJ;
            if (string == null) {
                Integer num = this.LIZ;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = R.string.__res_0x7f1184ac;
                }
                string = context.getString(iIntValue2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            builder.setLeftTitle(string);
            Integer num2 = this.LIZIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = R.string.__res_0x7f1184ad;
            }
            builder.setRightTitle(context.getString(iIntValue));
            builder.setLeftIconAttrs(new ALambdaS885S0100000_1(context, 88));
            builder.setRightIconAttrs(new ALambdaS885S0100000_1(context, 89));
            builder.setPopViewClickAction(new ALambdaS501S0200000_28(this, context, 17));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0kYw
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
            Function1<? super Activity, Integer> function1 = this.LJFF.LIZ;
            if (function1 != null) {
                builder.setYOffset(function1.invoke(context).intValue());
            }
            builder.setOutsideTouchable(true);
            duxPopupNoticeBuild = builder.build();
            this.LIZLLL = duxPopupNoticeBuild;
        }
        duxPopupNoticeBuild.show();
    }

    public C1328340kYv(Function1 sizeSetter, Function1 callback, String str) {
        Intrinsics.checkNotNullParameter(sizeSetter, "sizeSetter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = str;
        C1325360kU7 c1325360kU7 = new C1325360kU7();
        callback.invoke(c1325360kU7);
        this.LJ = c1325360kU7;
        C1328360kYx c1328360kYx = new C1328360kYx();
        sizeSetter.invoke(c1328360kYx);
        this.LJFF = c1328360kYx;
    }
}
