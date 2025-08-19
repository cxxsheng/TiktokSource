package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.widget.genericbtn.Direction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHK, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HHK {
    public long LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public final String LIZ() {
        Aweme aweme = ((C1HHJ) this).LJII.LIZ.getAweme();
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final void LIZIZ(C1HHS c1hhs, String str) {
        C1HHN c1hhnLIZLLL;
        String strLJI;
        String strLJIIZILJ;
        String strLJIILLIIL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        c1hhs.getClass();
        String strLIZLLL = null;
        eventMapBuilderNewBuilder.appendParam("enter_from", (String) null);
        C1HHJ c1hhj = (C1HHJ) this;
        eventMapBuilderNewBuilder.appendParam("button_type", c1hhj.LJI.LIZIZ());
        String str2 = "";
        eventMapBuilderNewBuilder.appendParam("group_id", "");
        eventMapBuilderNewBuilder.appendParam("button_pattern", c1hhj.LJI.LIZ());
        if (Intrinsics.areEqual(c1hhj.LJI.LIZIZ(), "duet")) {
            eventMapBuilderNewBuilder.appendParam("original_group_id", (String) null);
        }
        if (Intrinsics.areEqual(str, "button_entrance_click")) {
            if (Direction.LEFT == null) {
                c1hhnLIZLLL = c1hhj.LJI.LIZJ();
            } else {
                c1hhnLIZLLL = c1hhj.LJI.LIZLLL();
            }
            if (c1hhnLIZLLL != null) {
                strLJI = c1hhnLIZLLL.LJI();
            } else {
                strLJI = null;
            }
            eventMapBuilderNewBuilder.appendParam("event_type", strLJI);
            if (C1020003s3.LIZIZ(null)) {
                if (c1hhnLIZLLL != null && (strLJIILLIIL = c1hhnLIZLLL.LJIILLIIL()) != null) {
                    str2 = strLJIILLIIL;
                }
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("button_name", str2);
            if (c1hhnLIZLLL != null) {
                strLJIIZILJ = c1hhnLIZLLL.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            eventMapBuilderNewBuilder.appendParam("text_color", strLJIIZILJ);
            if (c1hhnLIZLLL != null) {
                strLIZLLL = c1hhnLIZLLL.LIZLLL();
            }
            eventMapBuilderNewBuilder.appendParam("button_color", strLIZLLL);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.widget.genericbtn.ui.FeedBaseGenericButton", "com.ss.android.ugc.aweme.widget.genericbtn.ui.FeedBaseGenericButton", "mobDoubleButtonEvent", "(Lcom/ss/android/ugc/aweme/familiar/widget/genericbtn/GenericDoubleButtonEvent;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1080140e6b r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HHK.LIZJ(X.0e6b, java.lang.String):void");
    }

    public C1HHK(C1080030e6Q actionHandler, C1HHM config, C1080740e7Z param) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 374));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 373));
    }
}
