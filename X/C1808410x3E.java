package X;

import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0x3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1808410x3E implements InterfaceC1803810wvo {
    public final /* synthetic */ C1808400x3D a;

    public C1808410x3E(C1808400x3D c1808400x3D) {
        this.a = c1808400x3D;
    }

    @Override // X.InterfaceC1803810wvo
    public final void onLoaded(String str, List<AddressInfo> list, int i) {
        C1808400x3D c1808400x3D = this.a;
        int i2 = c1808400x3D.b;
        List<AddressInfo> listLIZ = c1808400x3D.d.LIZ(list);
        int i3 = 0;
        while (true) {
            if (i3 >= listLIZ.size()) {
                break;
            }
            if (listLIZ.get(i3).name.equals(this.a.d.c[1])) {
                this.a.d.e = listLIZ.get(i3);
                i2 = i3;
                break;
            }
            C1808430x3G c1808430x3G = this.a.d;
            AddressInfo addressInfo = c1808430x3G.b;
            if (addressInfo != null && addressInfo.name.equals(c1808430x3G.c[1])) {
                C1808430x3G c1808430x3G2 = this.a.d;
                c1808430x3G2.e = c1808430x3G2.b;
            } else {
                this.a.d.e = listLIZ.get(0);
            }
            i3++;
        }
        C1808430x3G c1808430x3G3 = this.a.d;
        AddressInfo addressInfo2 = c1808430x3G3.b;
        if (addressInfo2 != null && (addressInfo2.name.equals(c1808430x3G3.c[1]) || this.a.d.c[1] == null)) {
            C1808430x3G c1808430x3G4 = this.a.d;
            c1808430x3G4.e = c1808430x3G4.b;
            c1808430x3G4.updateMultiPickerView(1, listLIZ, 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.a.d.b);
            this.a.d.updateMultiPickerView(2, arrayList, 0);
            return;
        }
        this.a.d.updateMultiPickerView(1, listLIZ, i2);
        String[] strArr = this.a.d.c;
        if (strArr != null && strArr.length >= 3) {
            AsyncTaskC1803800wvn asyncTaskC1803800wvn = new AsyncTaskC1803800wvn(this.a.d.a, new InterfaceC1803810wvo() { // from class: X.0x3H
                @Override // X.InterfaceC1803810wvo
                public final void onLoaded(String str2, List<AddressInfo> list2, int i4) {
                    C1808400x3D c1808400x3D2 = this.a.a;
                    int i5 = c1808400x3D2.c;
                    List<AddressInfo> listLIZ2 = c1808400x3D2.d.LIZ(list2);
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= listLIZ2.size()) {
                            break;
                        }
                        if (listLIZ2.get(i7).name.equals(this.a.a.d.c[2])) {
                            this.a.a.d.f = listLIZ2.get(i7);
                            i5 = i7;
                            break;
                        }
                        C1808430x3G c1808430x3G5 = this.a.a.d;
                        AddressInfo addressInfo3 = c1808430x3G5.b;
                        if (addressInfo3 != null && addressInfo3.name.equals(c1808430x3G5.c[2])) {
                            C1808430x3G c1808430x3G6 = this.a.a.d;
                            c1808430x3G6.f = c1808430x3G6.b;
                        } else {
                            this.a.a.d.f = listLIZ2.get(0);
                        }
                        i7++;
                    }
                    C1808430x3G c1808430x3G7 = this.a.a.d;
                    AddressInfo addressInfo4 = c1808430x3G7.b;
                    if (addressInfo4 != null && (addressInfo4.name.equals(c1808430x3G7.c[2]) || this.a.a.d.c[2] == null)) {
                        C1808430x3G c1808430x3G8 = this.a.a.d;
                        c1808430x3G8.f = c1808430x3G8.b;
                    } else {
                        i6 = i5;
                    }
                    this.a.a.d.updateMultiPickerView(2, listLIZ2, i6);
                }
            });
            if (this.a.d.b != null) {
                i2--;
            }
            AsyncTaskHook.execute(asyncTaskC1803800wvn, list.get(i2).getAddrHashCode());
        }
    }
}
