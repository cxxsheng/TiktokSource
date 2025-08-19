package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityGsExperiment;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientLifeCycleParams;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientShowParams;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177430gdW implements InterfaceC1177820ge9 {
    public final View a;
    public boolean b;
    public FragmentActivity c;
    public SearchBackgroundConfig d;

    @Override // X.InterfaceC1177820ge9
    public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
    }

    public C1177430gdW(View view) {
        this.a = view;
    }

    @Override // X.InterfaceC1177820ge9
    public final void bX0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        LIZ(false);
    }

    @Override // X.InterfaceC1177820ge9
    public final void nN0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        LIZ(true);
    }

    @Override // X.InterfaceC1177820ge9
    public final void L51(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        this.c = lifeCycleParams.getContext();
        this.b = C0Z8X.LIZ(lifeCycleParams.getContext());
        this.d = lifeCycleParams.getSearchBackgroundConfig();
    }

    public final void LIZ(boolean z) {
        FragmentActivity fragmentActivity;
        SearchBackgroundConfig searchBackgroundConfig = this.d;
        String lightColorEnd = null;
        if (searchBackgroundConfig != null && searchBackgroundConfig.getSearchResultAnimationBackgroundConfig() != null && (fragmentActivity = this.c) != null) {
            if (z) {
                if (C860140Xhx.LIZ()) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f06013d);
                    View viewLJ = C893090Yu0.LIZ(fragmentActivity).ul1().LJ(PropertyHolderViewTag.QUALITY_UPGRADE_BG);
                    SearchUiQualityGsExperiment searchUiQualityGsExperiment = SearchUiQualityGsExperiment.INSTANCE;
                    if (searchUiQualityGsExperiment.getEnable()) {
                        try {
                            if (this.b) {
                                SearchUiQualityGsExperiment.Config value = searchUiQualityGsExperiment.getValue();
                                if (value != null) {
                                    lightColorEnd = value.getDarkColorEnd();
                                }
                            } else {
                                SearchUiQualityGsExperiment.Config value2 = searchUiQualityGsExperiment.getValue();
                                if (value2 != null) {
                                    lightColorEnd = value2.getLightColorEnd();
                                }
                            }
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorEnd);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.amb.lif.com.qua", "useani1quaupgbg", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    if (viewLJ != null) {
                        viewLJ.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    View view = this.a;
                    if (view != null) {
                        view.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (C860140Xhx.LIZ()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f06013d);
                View viewLJ2 = C893090Yu0.LIZ(fragmentActivity).ul1().LJ(PropertyHolderViewTag.QUALITY_UPGRADE_BG);
                SearchUiQualityGsExperiment searchUiQualityGsExperiment2 = SearchUiQualityGsExperiment.INSTANCE;
                if (searchUiQualityGsExperiment2.getEnable()) {
                    try {
                        if (this.b) {
                            SearchUiQualityGsExperiment.Config value3 = searchUiQualityGsExperiment2.getValue();
                            if (value3 != null) {
                                lightColorEnd = value3.getDarkColorEnd();
                            }
                        } else {
                            SearchUiQualityGsExperiment.Config value4 = searchUiQualityGsExperiment2.getValue();
                            if (value4 != null) {
                                lightColorEnd = value4.getLightColorEnd();
                            }
                        }
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorEnd);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.h.amb.lif.com.qua", "usefrcon4bg", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                View view2 = this.a;
                if (view2 != null) {
                    view2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                if (viewLJ2 != null) {
                    viewLJ2.setBackgroundColor(0);
                }
            }
        }
    }
}
