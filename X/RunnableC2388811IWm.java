package X;

import Y.ADListenerS730S0100000_53;
import android.app.Activity;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.TimePicker;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpTimePickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpTimePickerConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1IWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class RunnableC2388811IWm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ BdpTimePickerConfig b;
    public final /* synthetic */ BdpTimePickerCallback c;
    public final /* synthetic */ PickerStyleConfig d;

    @Override // java.lang.Runnable
    public final void run() {
        TimePicker timePicker = new TimePicker(this.a);
        BdpTimePickerConfig bdpTimePickerConfig = this.b;
        timePicker.setRangeStart(bdpTimePickerConfig.startHour, bdpTimePickerConfig.startMinute);
        BdpTimePickerConfig bdpTimePickerConfig2 = this.b;
        timePicker.setRangeEnd(bdpTimePickerConfig2.endHour, bdpTimePickerConfig2.endMinute);
        BdpTimePickerConfig bdpTimePickerConfig3 = this.b;
        timePicker.setSelectedItem(bdpTimePickerConfig3.currentHour, bdpTimePickerConfig3.currentMinute);
        timePicker.setOnCancelListener(new OnCancelListener() { // from class: X.1IWn
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener
            public final void onCancel() {
                this.LIZ.c.onCancel();
            }
        });
        timePicker.setOnDismissListener(new ADListenerS730S0100000_53(this, 5));
        timePicker.setOnTimePickListener(new TimePicker.OnTimePickListener() { // from class: X.1IWo
            @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.TimePicker.OnTimePickListener
            public final void onTimePicked(String str, String str2) {
                this.LIZ.c.onTimePicked(str, str2);
            }
        });
        timePicker.setPickerStyle(this.d);
        timePicker.show();
    }

    public RunnableC2388811IWm(Activity activity, BdpTimePickerConfig bdpTimePickerConfig, BdpTimePickerCallback bdpTimePickerCallback, PickerStyleConfig pickerStyleConfig) {
        this.a = activity;
        this.b = bdpTimePickerConfig;
        this.c = bdpTimePickerCallback;
        this.d = pickerStyleConfig;
    }
}
