package X;

import android.app.Activity;
import android.content.DialogInterface;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnMultiPickerOneWheelSelectedListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0x3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808430x3G implements InterfaceC1803810wvo, IMultiPicker {
    public final Activity a;
    public AddressInfo b;
    public String[] c;
    public AddressInfo d = new AddressInfo("", "", "");
    public AddressInfo e = new AddressInfo("", "", "");
    public AddressInfo f = new AddressInfo("", "", "");
    public int g = -2;
    public int h = -2;
    public final IMultiPicker i;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.CustomPicker
    public final void setPickerStyle(PickerStyleConfig pickerStyleConfig) {
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final List<List> getItems() {
        return this.i.getItems();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final List<IWheelView> getWheelViews() {
        return this.i.getWheelViews();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void show() {
        this.i.show();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void setItems(List list) {
        this.i.setItems(list);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void setOnCancelListener(OnCancelListener onCancelListener) {
        this.i.setOnCancelListener(onCancelListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void setOnConfirmListener(onConfirmListener onconfirmlistener) {
        this.i.setOnConfirmListener(onconfirmlistener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.i.setOnDismissListener(onDismissListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void setOnMultiPickerOneWheelSelectedListener(OnMultiPickerOneWheelSelectedListener onMultiPickerOneWheelSelectedListener) {
        this.i.setOnMultiPickerOneWheelSelectedListener(onMultiPickerOneWheelSelectedListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void setOnWheelListener(OnWheelListener onWheelListener) {
        this.i.setOnWheelListener(onWheelListener);
    }

    public final List<AddressInfo> LIZ(List<AddressInfo> list) {
        if (this.b != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.b);
            if (list != null) {
                arrayList.addAll(list);
            }
            return arrayList;
        }
        return list;
    }

    public C1808430x3G(Activity activity) {
        this.a = activity;
        this.i = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).createMultiPicker(activity);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ArrayList());
        arrayList.add(new ArrayList());
        arrayList.add(new ArrayList());
        setItems(arrayList);
        setOnMultiPickerOneWheelSelectedListener(new OnMultiPickerOneWheelSelectedListener() { // from class: X.0x3F
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnMultiPickerOneWheelSelectedListener
            public final void onOneWheelSelected(IWheelView iWheelView, int i) {
                int iIntValue = ((Integer) iWheelView.getTag()).intValue();
                C1808430x3G c1808430x3G = this.LIZ;
                if (i == c1808430x3G.h && iIntValue == c1808430x3G.g) {
                    return;
                }
                c1808430x3G.g = iIntValue;
                c1808430x3G.h = i;
                if (i == 0 && c1808430x3G.b != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(this.LIZ.b);
                    if (iIntValue == 0) {
                        C1808430x3G c1808430x3G2 = this.LIZ;
                        AddressInfo addressInfo = c1808430x3G2.b;
                        c1808430x3G2.d = addressInfo;
                        c1808430x3G2.e = addressInfo;
                        c1808430x3G2.f = addressInfo;
                        c1808430x3G2.updateMultiPickerView(1, arrayList2, 0);
                        this.LIZ.updateMultiPickerView(2, arrayList2, 0);
                        return;
                    }
                    if (iIntValue == 1) {
                        C1808430x3G c1808430x3G3 = this.LIZ;
                        AddressInfo addressInfo2 = c1808430x3G3.b;
                        c1808430x3G3.e = addressInfo2;
                        c1808430x3G3.f = addressInfo2;
                        c1808430x3G3.updateMultiPickerView(2, arrayList2, 0);
                        return;
                    }
                    if (iIntValue != 2) {
                        return;
                    }
                    C1808430x3G c1808430x3G4 = this.LIZ;
                    c1808430x3G4.f = c1808430x3G4.b;
                    return;
                }
                AsyncTaskC1803800wvn asyncTaskC1803800wvn = new AsyncTaskC1803800wvn(this.LIZ.a, this.LIZ);
                synchronized (this.LIZ.getItems()) {
                    List list = this.LIZ.getItems().get(iIntValue);
                    if (!list.isEmpty() && list.size() >= i) {
                        AddressInfo addressInfo3 = (AddressInfo) list.get(i);
                        List<AddressInfo> listLIZ = this.LIZ.LIZ(asyncTaskC1803800wvn.loadDivisionFromCache(addressInfo3.getAddrHashCode()));
                        if (iIntValue != 0) {
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    this.LIZ.f = addressInfo3;
                                }
                            } else {
                                this.LIZ.getWheelViews().get(2).setSelectedIndex(0);
                                this.LIZ.f = listLIZ.get(0);
                                C1808430x3G c1808430x3G5 = this.LIZ;
                                c1808430x3G5.e = addressInfo3;
                                c1808430x3G5.updateMultiPickerView(asyncTaskC1803800wvn.k, listLIZ, 0);
                            }
                        } else {
                            C1808430x3G c1808430x3G6 = this.LIZ;
                            c1808430x3G6.d = addressInfo3;
                            c1808430x3G6.getWheelViews().get(1).setSelectedIndex(0);
                            this.LIZ.e = listLIZ.get(0);
                            int i2 = asyncTaskC1803800wvn.k;
                            this.LIZ.updateMultiPickerView(i2, listLIZ, 0);
                            List<AddressInfo> listLIZ2 = this.LIZ.LIZ(asyncTaskC1803800wvn.loadDivisionFromCache(this.LIZ.e.getAddrHashCode()));
                            this.LIZ.f = listLIZ2.get(0);
                            this.LIZ.updateMultiPickerView(i2 + 1, listLIZ2, 0);
                        }
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1803810wvo
    public final void onLoaded(String str, List<AddressInfo> list, int i) {
        updateMultiPickerView(i, list, 0);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public final void updateMultiPickerView(int i, List list, int i2) {
        this.i.updateMultiPickerView(i, list, i2);
    }
}
