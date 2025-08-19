package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.notification.notificationsetting.api.NotificationSettingStatusApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441290nV6 implements InterfaceC1441300nV7 {
    public final C1441310nV8 LIZ;
    public final InterfaceC1441330nVA LIZIZ;
    public C849740XEz LIZJ;
    public Context LIZLLL;

    public final void LIZJ() {
        C1441310nV8 c1441310nV8 = this.LIZ;
        if (c1441310nV8 != null) {
            ((NotificationSettingStatusApi) LiveClient.get().getService(NotificationSettingStatusApi.class)).getFollowPushStatus(c1441310nV8.LJFF, c1441310nV8.LIZLLL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1441310nV8, 1159), 541), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1441310nV8, 1160), 541));
        }
    }

    public C1441290nV6(C1441310nV8 c1441310nV8, InterfaceC1441330nVA mView) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.LIZ = c1441310nV8;
        this.LIZIZ = mView;
        c1441310nV8.LIZJ = this;
    }

    @Override // X.InterfaceC1441300nV7
    public final void LIZ(List<? extends C1441350nVC> anchorList, boolean z) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        this.LIZIZ.jI(z);
        ArrayList arrayList = (ArrayList) anchorList;
        if (arrayList.isEmpty()) {
            C1407890mdE.LIZIZ();
        }
        C849740XEz c849740XEz = this.LIZJ;
        if (c849740XEz != null) {
            c849740XEz.a = arrayList;
            c849740XEz.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC1441300nV7
    public final void LIZIZ(List<? extends C1441350nVC> anchorList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        this.LIZIZ.H6(z, z2);
    }
}
