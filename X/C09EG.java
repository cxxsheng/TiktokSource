package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09EG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EG {
    public final Context LIZ;
    public final LandscapeListData LIZIZ;
    public Object LIZJ;
    public ILandscapeDataSource LIZLLL;
    public InterfaceC2373109Bm LJ;
    public InterfaceC2382109Ey LJFF;
    public String LJI;
    public Bundle LJII;

    public C09EG(Context context, LandscapeListData inputListData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputListData, "inputListData");
        this.LIZ = context;
        this.LIZIZ = inputListData;
        this.LIZLLL = new C2380909Em();
        this.LJI = "click";
        this.LJII = new Bundle();
    }
}
