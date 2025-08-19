package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19459410xx extends AmeBaseFragment implements InterfaceC19394510nU {
    public static final /* synthetic */ int j = 0;
    public String c;
    public User d;
    public String e;
    public boolean f;
    public DmtStatusView.Builder g;
    public boolean h;

    public int AV() {
        return 0;
    }

    public int BV() {
        return 0;
    }

    public abstract void FV(int i);

    public String getEnterFrom() {
        return "";
    }

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/BaseRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseRelationFragment";
    }

    public abstract int vV();

    public abstract int wV();

    public abstract int xV();

    @Override // X.InterfaceC19394510nU
    public boolean LJJJZ() {
        return this.f;
    }

    public final boolean EV() {
        return C10W6.LJIJ(this.d);
    }

    public final boolean CV() {
        return TextUtils.equals(this.c, AccountProxyService.userService().getCurUserId());
    }

    @Override // X.InterfaceC19394510nU
    public void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        FV(0);
        this.f = false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19353610gt.LIZIZ(getEnterFrom());
    }

    public boolean uV() {
        return !C10W6.LJIILLIIL(this.d);
    }

    public final DmtStatusView.Builder zV() {
        DmtStatusView.Builder builder = this.g;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStatusViewBuilder");
        return null;
    }

    @Override // X.InterfaceC19394510nU
    public void Mw(boolean z) {
        this.f = z;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.c = arguments.getString("uid");
            this.e = arguments.getString("fans_count");
        }
        this.d = C1321460kNp.LIZLLL;
    }

    public final boolean HV(DmtStatusView statusView) throws Throwable {
        User user;
        User user2;
        User user3;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if (CV() || (user = this.d) == null || (!user.isBlock && !user.isBlocked() && uV() && (!C10W6.LJIJJ(this.d) || (((user2 = this.d) == null || user2.getFollowStatus() != 0) && ((user3 = this.d) == null || user3.getFollowStatus() != 4))))) {
            return false;
        }
        JV(statusView, null);
        statusView.showError();
        return true;
    }

    public final void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        this.g = builderCreateDefaultBuilder;
        Context context = getContext();
        if (context != null) {
            String string = getString(wV());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(vV());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            View viewLIZIZ = C2191608bX.LIZIZ(context, R.drawable.__res_0x7f083486, string, string2, null);
            if (viewLIZIZ != null) {
                zV().setEmptyView(viewLIZIZ);
            }
        }
        Context context2 = getContext();
        if (context2 != null) {
            String string3 = getString(R.string.__res_0x7f116154);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = getString(R.string.__res_0x7f11134a);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            View viewLIZIZ2 = C2191608bX.LIZIZ(context2, R.drawable.__res_0x7f08348a, string3, string4, new ACListenerS40S0100000_2(this, 2236));
            if (viewLIZIZ2 != null) {
                zV().setErrorView(viewLIZIZ2);
            }
        }
        statusView.setBuilder(zV());
    }

    public final void JV(DmtStatusView statusView, Exception exc) throws Throwable {
        String errorMsg;
        String string;
        String errorMsg2;
        String string2;
        String errorMsg3;
        String string3;
        String string4;
        User user;
        User user2;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if (getContext() == null) {
            return;
        }
        if (!CV()) {
            User user3 = this.d;
            if (user3 != null && user3.isBlock) {
                string4 = getString(R.string.__res_0x7f110e23);
            } else if (C10W6.LJIJJ(user3) && (((user = this.d) != null && user.getFollowStatus() == 0) || ((user2 = this.d) != null && user2.getFollowStatus() == 4))) {
                string4 = getString(BV());
            } else if (!uV()) {
                string4 = getString(AV());
            } else {
                User user4 = this.d;
                if (user4 != null && user4.isBlocked()) {
                    string4 = getString(R.string.__res_0x7f114f5b);
                }
            }
            Intrinsics.checkNotNull(string4);
            GV(statusView, R.drawable.__res_0x7f083477, getString(xV()), string4, null);
            return;
        }
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            int errorCode = apiServerException.getErrorCode();
            AbstractC19459510xy abstractC19459510xy = new AbstractC19459510xy() { // from class: X.10xz
                {
                    Integer.valueOf(R.string.__res_0x7f11320f);
                }
            };
            if (errorCode != abstractC19459510xy.LIZ) {
                abstractC19459510xy = new AbstractC19459510xy() { // from class: X.10y1
                    {
                        Integer.valueOf(R.string.__res_0x7f113283);
                    }
                };
                if (errorCode != abstractC19459510xy.LIZ) {
                    abstractC19459510xy = new AbstractC19459510xy() { // from class: X.10y0
                        {
                            Integer.valueOf(R.string.__res_0x7f113264);
                            Integer.valueOf(R.string.__res_0x7f113265);
                        }
                    };
                    if (errorCode != abstractC19459510xy.LIZ) {
                        abstractC19459510xy = new AbstractC19459510xy() { // from class: X.10y2
                            {
                                Integer.valueOf(R.string.__res_0x7f11328b);
                                Integer.valueOf(R.string.__res_0x7f11328c);
                            }
                        };
                        if (errorCode != abstractC19459510xy.LIZ) {
                            abstractC19459510xy = new AbstractC19459510xy() { // from class: X.10y3
                            };
                        }
                    }
                }
            }
            String str = "";
            if (abstractC19459510xy instanceof C19459710y0) {
                int i = abstractC19459510xy.LIZIZ;
                Integer num = abstractC19459510xy.LIZJ;
                if (num == null || (errorMsg3 = getString(num.intValue())) == null) {
                    errorMsg3 = apiServerException.getErrorMsg();
                }
                Integer num2 = abstractC19459510xy.LIZLLL;
                if (num2 != null && (string3 = getString(num2.intValue())) != null) {
                    str = string3;
                }
                GV(statusView, i, errorMsg3, str, new ACListenerS40S0100000_2(this, 2237));
                return;
            }
            if (abstractC19459510xy instanceof C19459910y2) {
                int i2 = abstractC19459510xy.LIZIZ;
                Integer num3 = abstractC19459510xy.LIZJ;
                if (num3 == null || (errorMsg2 = getString(num3.intValue())) == null) {
                    errorMsg2 = apiServerException.getErrorMsg();
                }
                Integer num4 = abstractC19459510xy.LIZLLL;
                if (num4 == null || (string2 = getString(num4.intValue())) == null) {
                    string2 = "";
                }
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2238);
                statusView.reset();
                Context context = statusView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (errorMsg2 != null) {
                    str = errorMsg2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d120b, null, false);
                ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nlg)).setImageResource(i2);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText(str);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_desc)).setText(string2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cov);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                DuxButton duxButton = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                duxButton.LIZ(R.style.__res_0x7f1203a5);
                duxButton.setText(R.string.__res_0x7f113207);
                UIUtils.setViewVisibility(duxButton, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, aCListenerS40S0100000_2);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                DmtStatusView.Builder builderZV = zV();
                if (builderZV == null) {
                    return;
                }
                builderZV.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                statusView.setBuilder(builderZV);
                return;
            }
            int i3 = abstractC19459510xy.LIZIZ;
            Integer num5 = abstractC19459510xy.LIZJ;
            if (num5 == null || (errorMsg = getString(num5.intValue())) == null) {
                errorMsg = apiServerException.getErrorMsg();
            }
            Integer num6 = abstractC19459510xy.LIZLLL;
            if (num6 != null && (string = getString(num6.intValue())) != null) {
                str = string;
            }
            GV(statusView, i3, errorMsg, str, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public final void IV(DmtStatusView statusView, String title, String des) {
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(des, "des");
        if (title.length() == 0) {
            title = getString(R.string.__res_0x7f11b658);
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
        }
        if (des.length() == 0) {
            des = "因该用户未授权抖音读取您在火山产生的关注/粉丝数据，暂不支持查看";
        }
        statusView.reset();
        Context context = statusView.getContext();
        if (context != null && (viewLIZIZ = C2191608bX.LIZIZ(context, R.drawable.__res_0x7f083477, title, des, null)) != null) {
            zV().setErrorView(viewLIZIZ);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        statusView.setBuilder(zV());
        statusView.showError();
    }

    public final void GV(DmtStatusView dmtStatusView, int i, String str, String str2, View.OnClickListener onClickListener) {
        dmtStatusView.reset();
        Context context = dmtStatusView.getContext();
        if (context != null) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            View viewLIZIZ = C2191608bX.LIZIZ(context, i, str, str2, onClickListener);
            if (viewLIZIZ != null) {
                zV().setErrorView(viewLIZIZ);
            }
        }
        dmtStatusView.setBuilder(zV());
    }
}
