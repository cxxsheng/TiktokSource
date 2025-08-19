package X;

import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0scB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637880scB {
    public final List<SeriesTrayInfo> LIZ;
    public final InterfaceC1637930scG LIZIZ;
    public int LIZJ;

    public final void LIZ() {
        if (this.LIZJ >= this.LIZ.size()) {
            return;
        }
        SeriesTrayInfo seriesTrayInfo = this.LIZ.get(this.LIZJ);
        boolean z = true;
        int i = this.LIZJ + 1;
        this.LIZJ = i;
        InterfaceC1637930scG interfaceC1637930scG = this.LIZIZ;
        if (i - 1 != 0) {
            z = false;
        }
        interfaceC1637930scG.LIZ(seriesTrayInfo, z);
    }

    public C1637880scB(List seriesTrayList, C1637850sc8 seriesTrayCallback) {
        Intrinsics.checkNotNullParameter(seriesTrayList, "seriesTrayList");
        Intrinsics.checkNotNullParameter(seriesTrayCallback, "seriesTrayCallback");
        this.LIZ = seriesTrayList;
        this.LIZIZ = seriesTrayCallback;
    }
}
