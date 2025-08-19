package X;

import Y.ADListenerS730S0100000_53;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpDatePickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpDatePickerConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1IWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class RunnableC2388911IWw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpDatePickerConfig a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ BdpDatePickerCallback c;
    public final /* synthetic */ PickerStyleConfig d;

    @Override // java.lang.Runnable
    public final void run() {
        DatePicker datePicker;
        if (TextUtils.equals(this.a.fields, "year")) {
            datePicker = new DatePicker(this.b, 5);
            BdpDatePickerConfig bdpDatePickerConfig = this.a;
            datePicker.setRange(bdpDatePickerConfig.startYear, bdpDatePickerConfig.endYear);
            datePicker.setSelectedItem(this.a.currentYear, 0, 0);
        } else if (TextUtils.equals(this.a.fields, "month")) {
            datePicker = new DatePicker(this.b, 1);
            BdpDatePickerConfig bdpDatePickerConfig2 = this.a;
            datePicker.setRangeStart(bdpDatePickerConfig2.startYear, bdpDatePickerConfig2.startMonth);
            BdpDatePickerConfig bdpDatePickerConfig3 = this.a;
            datePicker.setRangeEnd(bdpDatePickerConfig3.endYear, bdpDatePickerConfig3.endMoth);
            BdpDatePickerConfig bdpDatePickerConfig4 = this.a;
            datePicker.setSelectedItem(bdpDatePickerConfig4.currentYear, bdpDatePickerConfig4.currentMonth, 0);
        } else if (TextUtils.equals(this.a.fields, "day")) {
            datePicker = new DatePicker(this.b, 0);
            BdpDatePickerConfig bdpDatePickerConfig5 = this.a;
            datePicker.setRangeStart(bdpDatePickerConfig5.startYear, bdpDatePickerConfig5.startMonth, bdpDatePickerConfig5.startDay);
            BdpDatePickerConfig bdpDatePickerConfig6 = this.a;
            datePicker.setRangeEnd(bdpDatePickerConfig6.endYear, bdpDatePickerConfig6.endMoth, bdpDatePickerConfig6.endDay);
            BdpDatePickerConfig bdpDatePickerConfig7 = this.a;
            datePicker.setSelectedItem(bdpDatePickerConfig7.currentYear, bdpDatePickerConfig7.currentMonth, bdpDatePickerConfig7.currentDay);
        } else {
            return;
        }
        datePicker.setOnCancelListener(new OnCancelListener() { // from class: X.1IWx
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener
            public final void onCancel() {
                this.LIZ.c.onCancel();
            }
        });
        datePicker.setOnDismissListener(new ADListenerS730S0100000_53(this, 6));
        if (TextUtils.equals(this.a.fields, "year")) {
            datePicker.setOnDatePickListener(new DatePicker.OnYearPickListener() { // from class: X.1IWy
                @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.OnYearPickListener
                public final void onDateTimePicked(String str) {
                    this.LIZ.c.onDatePicked(str, null, null);
                }
            });
        } else if (TextUtils.equals(this.a.fields, "month")) {
            datePicker.setOnDatePickListener(new DatePicker.OnYearMonthPickListener() { // from class: X.1IWz
                @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.OnYearMonthPickListener
                public final void onDatePicked(String str, String str2) {
                    this.LIZ.c.onDatePicked(str, str2, null);
                }
            });
        } else if (TextUtils.equals(this.a.fields, "day")) {
            datePicker.setOnDatePickListener(new DatePicker.OnYearMonthDayPickListener() { // from class: X.1IX0
                @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.OnYearMonthDayPickListener
                public final void onDatePicked(String str, String str2, String str3) {
                    this.LIZ.c.onDatePicked(str, str2, str3);
                }
            });
        }
        datePicker.setPickerStyle(this.d);
        datePicker.show();
    }

    public RunnableC2388911IWw(BdpDatePickerConfig bdpDatePickerConfig, Activity activity, BdpDatePickerCallback bdpDatePickerCallback, PickerStyleConfig pickerStyleConfig) {
        this.a = bdpDatePickerConfig;
        this.b = activity;
        this.c = bdpDatePickerCallback;
        this.d = pickerStyleConfig;
    }
}
