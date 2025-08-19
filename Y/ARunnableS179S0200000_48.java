package Y;

import X.C1DXK;
import X.C1DXQ;
import X.C2243731Cl6;
import X.C2261651DXk;
import X.C2381221I3h;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ShowTwoListInSettingsExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.ModuleDiffConf;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;

/* loaded from: classes44.dex */
public class ARunnableS179S0200000_48 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$0(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        ((BaseDialogFragment) aRunnableS179S0200000_48.l0).lambda$showIme$1((View) aRunnableS179S0200000_48.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$4(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        ((C2261651DXk) aRunnableS179S0200000_48.l0).LIZ((Aweme) aRunnableS179S0200000_48.l1);
    }

    public static final void run$5(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        C1DXQ c1dxq = (C1DXQ) aRunnableS179S0200000_48.l0;
        c1dxq.itemView.startAnimation((Animation) aRunnableS179S0200000_48.l1);
    }

    public static final void run$6(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        C2381221I3h c2381221I3h = (C2381221I3h) aRunnableS179S0200000_48.l0;
        c2381221I3h.LJIIJJI.LLLLIL((C2243731Cl6) aRunnableS179S0200000_48.l1);
    }

    public static final void run$7(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        C2381221I3h c2381221I3h = (C2381221I3h) aRunnableS179S0200000_48.l0;
        c2381221I3h.LJIJ.LLLLIL((C2243731Cl6) aRunnableS179S0200000_48.l1);
    }

    public static final void run$8(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        C2381221I3h c2381221I3h = (C2381221I3h) aRunnableS179S0200000_48.l0;
        c2381221I3h.LJIIJJI.LLLLIL((C2243731Cl6) aRunnableS179S0200000_48.l1);
    }

    public static final void run$3(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        C1DXK c1dxk = (C1DXK) aRunnableS179S0200000_48.l0;
        AwemeStatistics awemeStatistics = (AwemeStatistics) aRunnableS179S0200000_48.l1;
        c1dxk.getClass();
        String str = awemeStatistics.flameIncomeCountStr;
        if (TextUtils.isEmpty(str)) {
            c1dxk.LJIIZILJ.setText(str);
            c1dxk.LJIIZILJ.setVisibility(8);
        } else {
            c1dxk.LJIIZILJ.setText(str);
            c1dxk.LJIIZILJ.setVisibility(0);
        }
    }

    public static final void run$1(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        ModuleDiffConf moduleDiffConf;
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aRunnableS179S0200000_48.l0;
        User user = (User) aRunnableS179S0200000_48.l1;
        douYinSettingNewVersionActivity.getClass();
        if (!((Boolean) ShowTwoListInSettingsExp.LIZ.getValue()).booleanValue() || ((moduleDiffConf = user.moduleDiffConf) != null && moduleDiffConf.getForbidSettingsTwoList() != null && user.moduleDiffConf.getForbidSettingsTwoList().intValue() == 1)) {
            douYinSettingNewVersionActivity.G2.setVisibility(8);
            douYinSettingNewVersionActivity.C2.setVisibility(8);
        } else {
            douYinSettingNewVersionActivity.G2.setVisibility(0);
            douYinSettingNewVersionActivity.C2.setVisibility(0);
        }
    }

    public static final void run$2(ARunnableS179S0200000_48 aRunnableS179S0200000_48) {
        SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aRunnableS179S0200000_48.l0;
        IExternalService iExternalService = (IExternalService) aRunnableS179S0200000_48.l1;
        settingCommonProtocolActivity.C.setLeftText(settingCommonProtocolActivity.getResources().getString(R.string.__res_0x7f117ea3));
        settingCommonProtocolActivity.C.setVisibility(0);
        settingCommonProtocolActivity.C.setTag("switch_profile_memories_switch");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_new_agreement", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flashback_local_album_agreement_show_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "lambda$initView$2", "(Lcom/ss/android/ugc/aweme/services/IExternalService;)V", "0");
        boolean userMemoriesEntranceStatus = iExternalService.memoriesService().localMemoryHelper().getUserMemoriesEntranceStatus();
        settingCommonProtocolActivity.C.setChecked(userMemoriesEntranceStatus);
        ALog.d("Tools-Client.album.memo", "[SettingCommonProtocolActivity] switch status:" + userMemoriesEntranceStatus);
    }

    public ARunnableS179S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
