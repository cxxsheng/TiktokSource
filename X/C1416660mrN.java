package X;

import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416660mrN implements InterfaceC1415490mpU {
    public final /* synthetic */ StartLiveWidgetBase LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;

    @Override // X.InterfaceC1415490mpU
    public final void LIZ(C1417240msJ certResult) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(certResult, "certResult");
        StartLiveWidgetBase startLiveWidgetBase = this.LIZ;
        C1417220msH c1417220msH = certResult.LIZ;
        if (c1417220msH != null) {
            numValueOf = Integer.valueOf(c1417220msH.LIZ);
        } else {
            numValueOf = null;
        }
        startLiveWidgetBase.yi(numValueOf, certResult.LIZJ, this.LIZIZ, null, this.LIZJ);
    }

    public C1416660mrN(StartLiveWidgetBase startLiveWidgetBase, String str, String str2) {
        this.LIZ = startLiveWidgetBase;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
