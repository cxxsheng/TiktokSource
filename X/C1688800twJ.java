package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0twJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688800twJ {
    public final Context LIZ;
    public final Bundle LIZIZ;
    public Object LIZJ;
    public ILandscapeDataSource LIZLLL;
    public InterfaceC2373109Bm LJ;
    public InterfaceC2382109Ey LJFF;
    public String LJI;

    public final void LIZ(int i) {
        this.LIZIZ.putInt("landscape_play_mode", i);
    }

    public final void LJ(ILandscapeDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZLLL = dataSource;
    }

    public C1688800twJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new Bundle();
        this.LIZLLL = new C2380909Em();
        this.LJI = "click";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1688800twJ(C09EG otherPara) {
        this(otherPara.LIZ);
        Intrinsics.checkNotNullParameter(otherPara, "otherPara");
        this.LIZIZ.putAll(otherPara.LJII);
        this.LIZJ = otherPara.LIZJ;
        this.LIZLLL = otherPara.LIZLLL;
        this.LJ = otherPara.LJ;
        this.LJFF = otherPara.LJFF;
        this.LJI = otherPara.LJI;
    }

    public final C09EG LIZLLL(LandscapeListData inputListData) {
        Intrinsics.checkNotNullParameter(inputListData, "inputListData");
        C09EG c09eg = new C09EG(this.LIZ, inputListData);
        c09eg.LIZJ = this.LIZJ;
        ILandscapeDataSource iLandscapeDataSource = this.LIZLLL;
        Intrinsics.checkNotNullParameter(iLandscapeDataSource, "<set-?>");
        c09eg.LIZLLL = iLandscapeDataSource;
        c09eg.LJ = this.LJ;
        c09eg.LJFF = this.LJFF;
        String str = this.LJI;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c09eg.LJI = str;
        Bundle bundle = this.LIZIZ;
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        c09eg.LJII = bundle;
        c09eg.LIZLLL.setInputListData(inputListData);
        return c09eg;
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.putString(key, value);
    }

    public final void LIZJ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.putBoolean(key, z);
    }
}
