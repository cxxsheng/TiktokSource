package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl;
import com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.175c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210141175c implements C175Z, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C175Z
    public final C175Y xE() {
        DataCenter dataCenter;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (dataCenter = interfaceC1487320ohL.getDataCenter()) != null) {
            return new DataCenterEnvImpl(dataCenter);
        }
        return new C175Y() { // from class: X.175d
            @Override // X.C175Y
            public final Observable<KVData> LIZ(KProperty1<C175Y, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                return null;
            }

            @Override // X.C175Y
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C175Y
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.C175Y
            public final int LIZLLL() {
                return 0;
            }

            @Override // X.C175Y
            public final String LJ(KProperty1<C175Y, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                return "";
            }

            {
                new User();
                new Pair(0, 0);
            }
        };
    }

    @Override // X.C175Z
    public final InterfaceC20996416zH y01() {
        DataCenter dataCenter;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (dataCenter = interfaceC1487320ohL.getDataCenter()) != null) {
            return new LinkDataCenterEnvImpl(dataCenter);
        }
        return new InterfaceC20996416zH() { // from class: X.175b
            public int LIZ;
            public InterfaceC20880616gb LIZIZ;
            public String LIZJ = "";

            @Override // X.InterfaceC20996416zH
            public final Observable<KVData> LIZ(KProperty1<InterfaceC20996416zH, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                return null;
            }

            @Override // X.InterfaceC20996416zH
            public final void LIZIZ(String str) {
            }

            @Override // X.InterfaceC20996416zH
            public final void LIZJ(String str) {
            }

            @Override // X.InterfaceC20996416zH
            public final void LJ(Integer num) {
            }

            @Override // X.InterfaceC20996416zH
            public final void LJII(Bitmap bitmap) {
            }

            @Override // X.InterfaceC20996416zH
            public final InterfaceC20880616gb LJFF() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC20996416zH
            public final String LJIIIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC20996416zH
            public final int LJIJJLI() {
                return this.LIZ;
            }

            @Override // X.InterfaceC20996416zH
            public final void LIZLLL(InterfaceC20880616gb interfaceC20880616gb) {
                this.LIZIZ = null;
            }

            @Override // X.InterfaceC20996416zH
            public final void LJI(int i) {
                this.LIZ = i;
            }

            @Override // X.InterfaceC20996416zH
            public final void LJIIIIZZ(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LIZJ = str;
            }
        };
    }

    @Override // X.C175Z
    public final String HJ0(KProperty1<C175Y, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return xE().LJ(property);
    }
}
