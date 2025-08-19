package X;

import Y.ADListenerS730S0100000_53;
import android.app.Activity;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.SinglePicker;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpNormalPickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.1IWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class RunnableC2388771IWi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ List b;
    public final /* synthetic */ BdpNormalPickerCallback c;
    public final /* synthetic */ int d;
    public final /* synthetic */ PickerStyleConfig e;

    @Override // java.lang.Runnable
    public final void run() {
        SinglePicker singlePicker = new SinglePicker(this.a, this.b);
        singlePicker.setOnCancelListener(new OnCancelListener() { // from class: X.1IWg
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener
            public final void onCancel() {
                this.LIZ.c.onCancel();
            }
        });
        singlePicker.setOnDismissListener(new ADListenerS730S0100000_53(this, 4));
        singlePicker.setOnItemPickListener(new SinglePicker.OnItemPickListener<String>() { // from class: X.1IWe
            @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.SinglePicker.OnItemPickListener
            public final void onItemPicked(int i, String str) {
                this.LIZ.c.onItemPicked(i, str);
            }
        });
        singlePicker.setSelectedIndex(this.d);
        singlePicker.setPickerStyle(this.e);
        singlePicker.show();
    }

    public RunnableC2388771IWi(Activity activity, List list, BdpNormalPickerCallback bdpNormalPickerCallback, int i, PickerStyleConfig pickerStyleConfig) {
        this.a = activity;
        this.b = list;
        this.c = bdpNormalPickerCallback;
        this.d = i;
        this.e = pickerStyleConfig;
    }
}
