package X;

import android.view.View;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0flA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1143730flA implements IOperator {
    public final OperateLevel LIZ;
    public final C1143700fl7 LIZIZ;
    public View.OnClickListener LIZJ;
    public boolean LIZLLL;
    public InterfaceC1143770flE LJ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
    public void LIZJ(C1143750flC c1143750flC) {
        this.LJ = c1143750flC;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
    public final void LIZ(boolean z, View.OnClickListener onClickListener) {
        this.LIZJ = onClickListener;
        this.LIZLLL = z;
    }

    public AbstractC1143730flA(OperateLevel level, C1143700fl7 proxy) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = level;
        this.LIZIZ = proxy;
    }
}
