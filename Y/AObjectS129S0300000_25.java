package Y;

import X.C1102220egD;
import X.C1127960fLj;
import X.C1127970fLk;
import X.InterfaceC1127930fLg;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AObjectS129S0300000_25 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS129S0300000_25 aObjectS129S0300000_25, Object obj) {
        String str;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (Intrinsics.areEqual(((InterfaceC1127930fLg) aObjectS129S0300000_25.l0).getCurrentActivity(), (Activity) aObjectS129S0300000_25.l1)) {
            ((C1127960fLj) aObjectS129S0300000_25.l2).LJFF(cleanModeCommand);
            return;
        }
        String str2 = ((C1127960fLj) aObjectS129S0300000_25.l2).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not current activity:");
        Boolean boolValueOf = null;
        if (cleanModeCommand != null) {
            str = cleanModeCommand.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("  ");
        if (cleanModeCommand != null) {
            boolValueOf = Boolean.valueOf(cleanModeCommand.LIZ);
        }
        sb.append(boolValueOf);
        sb.append((char) 65292);
        sb.append(((Activity) aObjectS129S0300000_25.l1).getClass().getSimpleName());
        C1102220egD.LIZJ(str2, StringBuilderCache.release(sb));
    }

    public static final void onChanged$1(AObjectS129S0300000_25 aObjectS129S0300000_25, Object obj) {
        String str;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (Intrinsics.areEqual(((InterfaceC1127930fLg) aObjectS129S0300000_25.l0).getCurrentActivity(), (Activity) aObjectS129S0300000_25.l1)) {
            ((C1127970fLk) aObjectS129S0300000_25.l2).LJFF(cleanModeCommand);
            return;
        }
        String str2 = ((C1127970fLk) aObjectS129S0300000_25.l2).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not current activity:");
        Boolean boolValueOf = null;
        if (cleanModeCommand != null) {
            str = cleanModeCommand.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("  ");
        if (cleanModeCommand != null) {
            boolValueOf = Boolean.valueOf(cleanModeCommand.LIZ);
        }
        sb.append(boolValueOf);
        sb.append((char) 65292);
        sb.append(((Activity) aObjectS129S0300000_25.l1).getClass().getSimpleName());
        C1102220egD.LIZJ(str2, StringBuilderCache.release(sb));
    }

    public AObjectS129S0300000_25(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
