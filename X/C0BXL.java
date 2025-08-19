package X;

import android.app.Activity;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BXL, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BXL extends C0BWX<C0BXO> {
    public abstract void LIZLLL(boolean z, boolean z2);

    public abstract void LJ(boolean z);

    public abstract void LJFF();

    public abstract void LJI(LinkPlayerInfo linkPlayerInfo);

    public abstract void LJII(List list, C0BXK c0bxk);

    public abstract void LJIIIIZZ(Activity activity);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BXL(C0BXO view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
