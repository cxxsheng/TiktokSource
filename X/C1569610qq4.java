package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.exp.AdLandPageAdjustBrightnessExp;
import com.ss.android.ugc.aweme.ad.container.api.exp.FragmentLandPageAdjustBrightnessExp;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.PlatformTrustDelegate;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.ServiceRecordGuidanceDelegate;
import com.ss.android.ugc.aweme.ad.container.settings.LandPageCommentTabConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569610qq4 {
    public final List<BaseProfilePageDelegate> LIZJ(C1569680qqB delegateModel) {
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1565270qj4(delegateModel));
        if (C1569620qq5.LIZJ(delegateModel)) {
            arrayList.add(new C190V(delegateModel));
        } else if (C1569620qq5.LJ(delegateModel)) {
            arrayList.add(new C1573520qwN(delegateModel));
        }
        if (C1569620qq5.LJFF(delegateModel)) {
            arrayList.add(new ServiceRecordGuidanceDelegate(delegateModel));
        }
        return arrayList;
    }

    public final boolean LIZLLL(Aweme aweme) {
        AdConvertCommentModel adConvertCommentModel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null && adConvertCommentModel.getLandingPageShow()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 == null || !awemeRawAdLIZIZ2.isRealAuthor()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final List<BaseProfilePageDelegate> LIZ(C1569680qqB delegateModel) {
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1565270qj4(delegateModel));
        if (AdLandPageAdjustBrightnessExp.LIZ()) {
            arrayList.add(new C1569640qq7(delegateModel));
        }
        if (C1569620qq5.LIZJ(delegateModel)) {
            arrayList.add(new C190V(delegateModel));
        } else if (C1569620qq5.LJ(delegateModel)) {
            arrayList.add(new C1573520qwN(delegateModel));
        }
        if (C1569620qq5.LIZIZ(delegateModel) && ((Boolean) LandPageCommentTabConfig.LIZ.getValue()).booleanValue()) {
            arrayList.add(new C1573840qwt(delegateModel));
        }
        if (C1569620qq5.LIZLLL(delegateModel)) {
            arrayList.add(new PlatformTrustDelegate(delegateModel));
        }
        if (C1569620qq5.LJFF(delegateModel)) {
            arrayList.add(new ServiceRecordGuidanceDelegate(delegateModel));
        }
        return arrayList;
    }

    public static List LIZIZ(final C1569680qqB delegateModel) {
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1565270qj4(delegateModel));
        if (AdLandPageAdjustBrightnessExp.LIZ() && ((Boolean) FragmentLandPageAdjustBrightnessExp.LIZ.getValue()).booleanValue()) {
            arrayList.add(new C1569640qq7(delegateModel));
        }
        String string = delegateModel.LIZIZ.getString("qpon_landing_bg_url");
        if (string != null && string.length() != 0) {
            arrayList.add(new BaseProfilePageDelegate(delegateModel) { // from class: X.0qLN
                public final String LIZJ;
                public C1553060qPN LIZLLL;
                public final Bundle LJ;
                public final Runnable LJFF;

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJ() {
                    InterfaceC1550590qLO interfaceC1550590qLO;
                    C1553060qPN c1553060qPN = this.LIZLLL;
                    if (c1553060qPN != null && (interfaceC1550590qLO = c1553060qPN.LIZIZ) != null) {
                        interfaceC1550590qLO.reset();
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIIZ() {
                    InterfaceC1550590qLO interfaceC1550590qLO;
                    C1553060qPN c1553060qPN = this.LIZLLL;
                    if (c1553060qPN != null && (interfaceC1550590qLO = c1553060qPN.LIZIZ) != null) {
                        interfaceC1550590qLO.show();
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIJJI() {
                    InterfaceC1550590qLO interfaceC1550590qLO;
                    C1553060qPN c1553060qPN = this.LIZLLL;
                    if (c1553060qPN != null && (interfaceC1550590qLO = c1553060qPN.LIZIZ) != null) {
                        interfaceC1550590qLO.onResume();
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIIIZZ(IKitViewService iKitViewService) {
                    InterfaceC1550590qLO interfaceC1550590qLO;
                    C1553060qPN c1553060qPN = this.LIZLLL;
                    if (c1553060qPN != null && (interfaceC1550590qLO = c1553060qPN.LIZIZ) != null) {
                        interfaceC1550590qLO.setKitInstanceApi(iKitViewService);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(delegateModel);
                    Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
                    String string2 = delegateModel.LIZIZ.getString("qpon_landing_bg_url");
                    this.LIZJ = string2;
                    new C1554480qRf(new C1554000qQt(null, null, string2), (String) null, (String) null);
                    this.LJ = delegateModel.LIZIZ;
                    this.LJFF = delegateModel.LJ;
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIILL(View view) {
                    C1553060qPN c1553060qPN;
                    if (TextUtils.isEmpty(this.LIZJ)) {
                        return;
                    }
                    C1569680qqB c1569680qqB = this.LIZ;
                    this.LIZLLL = new C1553060qPN(c1569680qqB);
                    ViewGroup viewGroupInvoke = c1569680qqB.LIZJ.invoke();
                    if (viewGroupInvoke != null && (c1553060qPN = this.LIZLLL) != null) {
                        Bundle bundle = this.LJ;
                        Runnable runnable = this.LJFF;
                        if (bundle != null) {
                            c1553060qPN.LJ = runnable;
                            Context context = viewGroupInvoke.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c1553060qPN.LIZ(context, viewGroupInvoke, bundle);
                        }
                    }
                }
            });
        }
        if (C1569620qq5.LIZJ(delegateModel)) {
            arrayList.add(new C190V(delegateModel));
        } else if (C1569620qq5.LJ(delegateModel)) {
            arrayList.add(new C1573520qwN(delegateModel));
        }
        C1569520qpv c1569520qpv = delegateModel.LIZLLL;
        if (c1569520qpv != null && c1569520qpv.LIZLLL > 0) {
            arrayList.add(new BaseProfilePageDelegate(delegateModel) { // from class: X.0qwJ
                public final C1573470qwI LIZJ;

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJ() {
                    C1573470qwI c1573470qwI = this.LIZJ;
                    c1573470qwI.LIZJ = true;
                    C556160Lkp.LIZ.LIZIZ(c1573470qwI.LIZLLL);
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIJ() {
                    C1573470qwI c1573470qwI = this.LIZJ;
                    C1569520qpv c1569520qpv2 = c1573470qwI.LIZ;
                    if (c1569520qpv2 != null && c1569520qpv2.LIZLLL > 0 && !TiktokSkinHelper.isNightMode()) {
                        StatusBarUtil.LJ(c1573470qwI.LIZIZ, false);
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIJJI() {
                    View view;
                    C1573470qwI c1573470qwI = this.LIZJ;
                    C1569520qpv c1569520qpv2 = c1573470qwI.LIZ;
                    if (c1569520qpv2 != null && (view = c1569520qpv2.LJII) != null) {
                        c1573470qwI.LIZJ(view);
                    }
                    this.LIZJ.LIZLLL();
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIILIIL() {
                    View view;
                    C1573470qwI c1573470qwI = this.LIZJ;
                    C1569520qpv c1569520qpv2 = c1573470qwI.LIZ;
                    if (c1569520qpv2 != null && (view = c1569520qpv2.LJII) != null) {
                        c1573470qwI.LIZJ(view);
                    }
                    C1573470qwI c1573470qwI2 = this.LIZJ;
                    c1573470qwI2.LIZJ = false;
                    c1573470qwI2.LIZLLL();
                    C556160Lkp.LIZ.LJJIII(c1573470qwI2.LIZLLL);
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIILJJIL(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    C1569680qqB c1569680qqB = this.LIZ;
                    C1569520qpv c1569520qpv2 = c1569680qqB.LIZLLL;
                    if (c1569520qpv2 != null) {
                        C1573470qwI c1573470qwI = this.LIZJ;
                        ViewGroup viewGroupInvoke = c1569680qqB.LIZJ.invoke();
                        c1573470qwI.getClass();
                        C1573470qwI.LIZIZ(user, viewGroupInvoke, c1569520qpv2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIILL(View view) throws Throwable {
                    ViewGroup viewGroupInvoke = this.LIZ.LIZJ.invoke();
                    if (viewGroupInvoke == null) {
                        return;
                    }
                    this.LIZJ.LIZ(viewGroupInvoke, this.LIZ.LJFF);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(delegateModel);
                    Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
                    C1573470qwI c1573470qwI = new C1573470qwI(delegateModel.LIZLLL, delegateModel.LIZ);
                    this.LIZJ = c1573470qwI;
                    Bundle bundle = delegateModel.LIZIZ;
                    C1569520qpv c1569520qpv2 = c1573470qwI.LIZ;
                    if (c1569520qpv2 != null && c1569520qpv2.LIZLLL > 0 && bundle != null) {
                        bundle.putBoolean("hide_nav_bar", true);
                    }
                    c1573470qwI.LJ = delegateModel.LJIIIZ;
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJI(SchemaModelUnion schemaModelUnion) {
                    View viewLIZIZ;
                    Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                    ViewGroup viewGroupInvoke = this.LIZ.LIZJ.invoke();
                    if (viewGroupInvoke == null) {
                        return;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupInvoke, R.id.v9v);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    InterfaceC1553110qPS interfaceC1553110qPS = this.LIZ.LJIIIZ;
                    if (interfaceC1553110qPS != null && (viewLIZIZ = interfaceC1553110qPS.LIZIZ()) != null) {
                        viewLIZIZ.setVisibility(8);
                    }
                }
            });
        }
        if (C1569620qq5.LIZIZ(delegateModel)) {
            arrayList.add(new C1573840qwt(delegateModel));
        }
        if (C1569620qq5.LIZLLL(delegateModel)) {
            arrayList.add(new PlatformTrustDelegate(delegateModel));
        }
        if (C1569620qq5.LJFF(delegateModel)) {
            arrayList.add(new ServiceRecordGuidanceDelegate(delegateModel));
        }
        return arrayList;
    }
}
