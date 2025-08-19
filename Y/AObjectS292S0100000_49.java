package Y;

import X.C08VT;
import X.C1339120kqJ;
import X.C2282911EHe;
import X.C689040Qtf;
import X.C700330RSi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AObjectS292S0100000_49 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(TYPE type) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, type);
                break;
            case 1:
                onChanged$1(this, type);
                break;
            case 2:
                onChanged$2(this, type);
                break;
        }
    }

    public static final void onChanged$0(AObjectS292S0100000_49 aObjectS292S0100000_49, Object obj) {
        ((Function1) aObjectS292S0100000_49.l0).invoke(obj);
    }

    public AObjectS292S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$2(AObjectS292S0100000_49 aObjectS292S0100000_49, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2282911EHe) aObjectS292S0100000_49.l0).setState(AFLambdaS377S0000000_19.get$arr$(486));
        }
    }

    public static final void onChanged$1(AObjectS292S0100000_49 aObjectS292S0100000_49, Object obj) {
        boolean zAreEqual;
        if (!((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeInStickerEnable.LIZ.getValue()).booleanValue()) {
            boolean z = obj instanceof C700330RSi;
            boolean zLJLLLL = ((RecordIconsRotateAnimComponent) aObjectS292S0100000_49.l0).getShortVideoContext().LJLLLL();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RecordIconsRotateAnimApiComponent -> stickerHandleSession: isStickerChosen: ");
            sb.append(z);
            sb.append(", hasRecordSegment: ");
            C689040Qtf<Boolean> c689040Qtf = ((RecordIconsRotateAnimComponent) aObjectS292S0100000_49.l0).f11482m;
            if (c689040Qtf != null) {
                zAreEqual = Intrinsics.areEqual(c689040Qtf.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            sb.append(zAreEqual);
            sb.append(", isSupportDuetModule: ");
            sb.append(zLJLLLL);
            ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
            C689040Qtf<Boolean> c689040Qtf2 = ((RecordIconsRotateAnimComponent) aObjectS292S0100000_49.l0).f11482m;
            if (c689040Qtf2 != null && Intrinsics.areEqual(c689040Qtf2.getValue(), Boolean.TRUE)) {
                return;
            }
            if (z) {
                ((RecordIconsRotateAnimComponent) aObjectS292S0100000_49.l0).A0(0);
            } else {
                if (zLJLLLL) {
                    return;
                }
                RecordIconsRotateAnimComponent recordIconsRotateAnimComponent = (RecordIconsRotateAnimComponent) aObjectS292S0100000_49.l0;
                recordIconsRotateAnimComponent.A0(recordIconsRotateAnimComponent.l);
            }
        }
    }
}
