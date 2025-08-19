package X;

import com.bytedance.android.ec.model.ButtonTime;
import com.bytedance.android.ec.model.ButtonType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final ButtonTime LJ;
    public final ButtonType LJFF;
    public final Integer LJI;

    public C0DPO() {
        this(null, null, null, null, null, ButtonType.NORMAL, null);
    }

    public C0DPO(String str, String str2, String str3, Boolean bool, ButtonTime buttonTime, ButtonType buttonType, Integer num) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
        this.LJ = buttonTime;
        this.LJFF = buttonType;
        this.LJI = num;
    }
}
