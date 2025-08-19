package X;

import Y.ADListenerS730S0100000_53;
import android.app.Activity;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.MultiPicker;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpMultiPickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.1IXB, reason: invalid class name */
/* loaded from: classes50.dex */
public class C1IXB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ PickerStyleConfig d;
    public final /* synthetic */ BdpMultiPickerCallback e;

    @Override // java.lang.Runnable
    public final void run() {
        MultiPicker multiPicker = new MultiPicker(this.a, this.b);
        multiPicker.setSelectedItem(this.c);
        multiPicker.setPickerStyle(this.d);
        multiPicker.show();
        multiPicker.setOnCancelListener(new OnCancelListener() { // from class: X.1IXD
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener
            public final void onCancel() {
                this.LIZ.e.onCancel();
            }
        });
        multiPicker.setOnDismissListener(new ADListenerS730S0100000_53(this, 3));
        multiPicker.setOnConfirmListener(new onConfirmListener() { // from class: X.1IXF
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener
            public final void onConfirm(int[] iArr) {
                this.LIZ.e.onConfirm(iArr);
            }
        });
        multiPicker.setOnWheelListener(new OnWheelListener() { // from class: X.1IXH
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener
            public final void onWheeled(int i, int i2, Object obj) {
                this.LIZ.e.onWheeled(i, i2, obj);
            }
        });
    }

    public C1IXB(Activity activity, List list, int[] iArr, PickerStyleConfig pickerStyleConfig, BdpMultiPickerCallback bdpMultiPickerCallback) {
        this.a = activity;
        this.b = list;
        this.c = iArr;
        this.d = pickerStyleConfig;
        this.e = bdpMultiPickerCallback;
    }
}
