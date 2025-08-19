package Y;

import X.C0M4X;
import X.C1064503zE;
import X.C1DXK;
import X.C2255381D9h;
import X.C2261651DXk;
import X.C2261661DXl;
import X.C821320W3r;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.service.MainPageExperimentService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class AObjectS206S0200000_48 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) {
        int i;
        C2255381D9h c2255381D9h = (C2255381D9h) aObjectS206S0200000_48.l0;
        Map<String, String> map = (Map) aObjectS206S0200000_48.l1;
        C821320W3r c821320W3r = (C821320W3r) obj;
        if (c2255381D9h.b != 3) {
            i = c2255381D9h.i;
        } else {
            i = 5;
        }
        c821320W3r.LIZLLL = i;
        c821320W3r.LJI = map;
        return null;
    }

    public static final Object invoke$1(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) throws Resources.NotFoundException {
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS206S0200000_48.l0;
        C0M4X c0m4x = (C0M4X) aObjectS206S0200000_48.l1;
        Boolean bool = (Boolean) obj;
        headerDetailActivity.getClass();
        headerDetailActivity.j4(c0m4x, bool.booleanValue());
        headerDetailActivity.N = bool.booleanValue();
        return null;
    }

    public static final Object invoke$3(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) {
        SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aObjectS206S0200000_48.l0;
        IExternalService iExternalService = (IExternalService) aObjectS206S0200000_48.l1;
        CallScope callScope = (CallScope) obj;
        settingCommonProtocolActivity.getClass();
        callScope.on(4, new ARunnableS384S0100000_48(settingCommonProtocolActivity, 11));
        callScope.on(6, new ARunnableS384S0100000_48(settingCommonProtocolActivity, 13));
        return callScope.onDefault(new ARunnableS179S0200000_48(settingCommonProtocolActivity, iExternalService, 2));
    }

    public static final Object invoke$4(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) {
        C1DXK c1dxk = (C1DXK) aObjectS206S0200000_48.l0;
        AwemeStatistics awemeStatistics = (AwemeStatistics) aObjectS206S0200000_48.l1;
        CallScope callScope = (CallScope) obj;
        c1dxk.getClass();
        callScope.on(3, new ARunnableS179S0200000_48(c1dxk, awemeStatistics, 3));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$5(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) {
        C2261651DXk c2261651DXk = (C2261651DXk) aObjectS206S0200000_48.l0;
        Aweme aweme = (Aweme) aObjectS206S0200000_48.l1;
        CallScope callScope = (CallScope) obj;
        c2261651DXk.getClass();
        callScope.on(2, new ARunnableS179S0200000_48(c2261651DXk, aweme, 4));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$6(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) {
        C2261661DXl c2261661DXl = (C2261661DXl) aObjectS206S0200000_48.l0;
        MainPageExperimentService mainPageExperimentService = (MainPageExperimentService) aObjectS206S0200000_48.l1;
        CallScope callScope = (CallScope) obj;
        c2261661DXl.getClass();
        callScope.on(2, new AObjectS347S0200000_48(c2261661DXl, mainPageExperimentService, 5));
        return callScope.onDefault(new AObjectS50S0000000_48(18));
    }

    public static final Object invoke$2(AObjectS206S0200000_48 aObjectS206S0200000_48, Object obj) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aObjectS206S0200000_48.l0;
        User user = (User) aObjectS206S0200000_48.l1;
        CallScope callScope = (CallScope) obj;
        douYinSettingNewVersionActivity.getClass();
        C1064503zE.LIZ(callScope, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 4));
        callScope.on(3, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 6));
        callScope.on(1, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 8));
        callScope.on(2, new ARunnableS384S0100000_48(douYinSettingNewVersionActivity, 9));
        return callScope.onDefault(new ARunnableS179S0200000_48(douYinSettingNewVersionActivity, user, 1));
    }

    public AObjectS206S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
