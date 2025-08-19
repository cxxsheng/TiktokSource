package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.C0X46;
import X.C1627510sLS;
import X.C183P;
import X.C189Q;
import X.C212795189e;
import X.C212803189m;
import Y.ACListenerS80S0100000_43;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.view.datapicker.DatePicker;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Calendar;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceExpireDateSettingDialog extends AnnounceBaseDialog {
    public static final C189Q Companion = new C189Q();
    public static final String TAG = "AnnounceExpireDateSettingDialog";
    public final int backIvVisible;
    public int curSelectDay;
    public int curSelectMonth;
    public int curSelectYear;
    public DatePicker datePicker;
    public long maxCanSelectTimestamp;
    public long minCanSelectTimestamp;
    public TextView saveButton;
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;

    @JvmStatic
    public static final void open(C212803189m c212803189m) {
        Companion.getClass();
        C189Q.LIZ(c212803189m);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        return "到期时间";
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackIvVisible() {
        return this.backIvVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackTextViewVisible() {
        return this.backTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    public final int getCurSelectDay() {
        return this.curSelectDay;
    }

    public final int getCurSelectMonth() {
        return this.curSelectMonth;
    }

    public final int getCurSelectYear() {
        return this.curSelectYear;
    }

    public final DatePicker getDatePicker() {
        return this.datePicker;
    }

    public final long getMaxCanSelectTimestamp() {
        return this.maxCanSelectTimestamp;
    }

    public final long getMinCanSelectTimestamp() {
        return this.minCanSelectTimestamp;
    }

    public final TextView getSaveButton() {
        return this.saveButton;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 19));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        int i = C212795189e.k;
        C183P.LIZLLL("AnnounceGlobalSettingViewModel", c1627510sLS);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        DatePicker datePicker;
        View contentView = getContentView();
        TextView textView = null;
        if (contentView != null) {
            datePicker = (DatePicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.fo__res_0x7f0a2918);
        } else {
            datePicker = null;
        }
        this.datePicker = datePicker;
        View contentView2 = getContentView();
        if (contentView2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.cne);
        }
        this.saveButton = textView;
        initDatePickerOpt();
        ImageView questionButton = getQuestionButton();
        if (questionButton != null) {
            questionButton.setVisibility(0);
        }
        TextView textView2 = this.saveButton;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS80S0100000_43(this, 8));
        }
    }

    private final void initDatePickerOpt() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.curSelectYear, this.curSelectMonth, this.curSelectDay);
        DatePicker datePicker = this.datePicker;
        if (datePicker != null) {
            Date time = calendar.getTime();
            if (datePicker.e == null) {
                datePicker.e = Calendar.getInstance();
            }
            datePicker.e.setTime(time);
            int i = datePicker.e.get(1);
            datePicker.E1(datePicker.a, i);
            datePicker.a.LIZLLL(i);
            int i2 = datePicker.e.get(2) + 1;
            datePicker.E1(datePicker.b, i2);
            datePicker.b.LIZLLL(i2);
            int i3 = datePicker.e.get(5);
            datePicker.E1(datePicker.c, i3);
            datePicker.c.LIZLLL(i3);
        }
        Calendar calendar2 = Calendar.getInstance();
        long j = 1000;
        calendar2.setTimeInMillis(this.minCanSelectTimestamp * j);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(this.maxCanSelectTimestamp * j);
        DatePicker datePicker2 = this.datePicker;
        if (datePicker2 != null) {
            datePicker2.setLowerBoundDate(calendar2);
        }
        DatePicker datePicker3 = this.datePicker;
        if (datePicker3 != null) {
            datePicker3.setUpperBoundDate(calendar3);
        }
        DatePicker datePicker4 = this.datePicker;
        if (datePicker4 != null) {
            datePicker4.h = new C0X46() { // from class: X.189k
                @Override // X.C0X46
                public final void LIZ(int i4, int i5, int i6) {
                    this.LIZ.setCurSelectYear(i4);
                    this.LIZ.setCurSelectMonth(i5 - 1);
                    this.LIZ.setCurSelectDay(i6);
                }
            };
        }
    }

    public final void setCurSelectDay(int i) {
        this.curSelectDay = i;
    }

    public final void setCurSelectMonth(int i) {
        this.curSelectMonth = i;
    }

    public final void setCurSelectYear(int i) {
        this.curSelectYear = i;
    }

    public final void setDatePicker(DatePicker datePicker) {
        this.datePicker = datePicker;
    }

    public final void setMaxCanSelectTimestamp(long j) {
        this.maxCanSelectTimestamp = j;
    }

    public final void setMinCanSelectTimestamp(long j) {
        this.minCanSelectTimestamp = j;
    }

    public final void setSaveButton(TextView textView) {
        this.saveButton = textView;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3920, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
