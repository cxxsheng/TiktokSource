package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.exp.CopyRightLVideoMidAdsExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14K1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14K1 implements IManageRoomService, AnonymousClass1475 {
    public static String b;
    public static Integer c;
    public static Aweme d;
    public static long e;
    public static String f;
    public static String h;
    public static Integer i;
    public static Aweme j;
    public static final C14K1 a = new C14K1();
    public static Integer g = Integer.valueOf(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.getValue());

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService
    public final InterfaceC202564147r LIZLLL(Object obj) {
        return LJII(obj);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService
    public final void LJ(Context context) {
        if (context != null) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f1130f4).show();
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1130f4).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService
    public final boolean LJFF(Fragment fragment) {
        Context context;
        if (fragment != 0 && (context = fragment.getContext()) != null && (fragment instanceof InterfaceC202564147r)) {
            C147H c147h = C147H.LIZ;
            InterfaceC202564147r interfaceC202564147r = (InterfaceC202564147r) fragment;
            if (c147h.LLLIIIIL(interfaceC202564147r.n3()) || c147h.LLLFF(interfaceC202564147r.n3())) {
                a.LJ(context);
                return true;
            }
            return false;
        }
        return false;
    }

    public static InterfaceC202564147r LJII(Object obj) {
        List<Fragment> fragments;
        if (obj instanceof InterfaceC202564147r) {
            return (InterfaceC202564147r) obj;
        }
        if (obj instanceof FragmentActivity) {
            fragments = ((FragmentActivity) obj).getSupportFragmentManager().getFragments();
        } else {
            if (obj instanceof Fragment) {
                Fragment fragment = (Fragment) obj;
                if (fragment.isAdded()) {
                    fragments = fragment.getChildFragmentManager().getFragments();
                }
            }
            return null;
        }
        if (fragments != null && !fragments.isEmpty()) {
            for (Object obj2 : fragments) {
                a.getClass();
                InterfaceC202564147r interfaceC202564147rLJII = LJII(obj2);
                if (interfaceC202564147rLJII != null) {
                    return interfaceC202564147rLJII;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService
    public final void LIZ(Aweme aweme, String str) {
        Integer numValueOf;
        if (!C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            if (AnonymousClass1477.LJIIIZ(aweme)) {
                if (aweme != null && (aweme.getAwemeType() == 128 || aweme.getAwemeType() == 127)) {
                    return;
                }
                b = str;
                d = aweme;
                Integer numValueOf2 = null;
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.getAwemeType());
                } else {
                    numValueOf = null;
                }
                c = numValueOf;
                e = 0L;
                g = Integer.valueOf(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.getValue());
                h = str;
                j = aweme;
                if (aweme != null) {
                    numValueOf2 = Integer.valueOf(aweme.getAwemeType());
                }
                i = numValueOf2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService
    public final void LIZJ(final Context context, C14K2 c14k2) {
        long jLongValue;
        String str;
        Activity currentActivity;
        C20679215pD.a.LIZ();
        if (context != null && CopyRightLVideoMidAdsExperiment.LIZ() && C1693090u3E.LJIIZILJ(c14k2.LJ)) {
            final C14K7 c14k7 = c14k2.LJIIZILJ;
            c14k2.LJIIZILJ = new C14K7() { // from class: X.14K5
                @Override // X.C14K7
                public final void LIZ(Boolean bool) {
                    FragmentActivity fragmentActivity;
                    C14K7 c14k72 = c14k7;
                    if (c14k72 != null) {
                        c14k72.LIZ(bool);
                    }
                    AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                    Context context2 = context;
                    if (context2 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context2;
                    } else {
                        fragmentActivity = null;
                    }
                    anonymousClass1454.LJIILJJIL(fragmentActivity, "feed_share");
                }
            };
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C14K7 c14k72 = c14k2.LJIIZILJ;
            if (c14k72 != null) {
                c14k72.LIZ(Boolean.FALSE);
                return;
            }
            return;
        }
        if (context == null) {
            C14K7 c14k73 = c14k2.LJIIZILJ;
            if (c14k73 != null) {
                c14k73.LIZ(Boolean.FALSE);
                return;
            }
            return;
        }
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        String str2 = null;
        if (iAccountServiceLIZLLL != null && !iAccountServiceLIZLLL.userService().isLogin()) {
            C19273510Lq c19273510Lq = c14k2.LIZIZ;
            if (c19273510Lq != null) {
                str2 = c19273510Lq.LIZ;
            }
            IAccountService iAccountServiceLIZLLL2 = AccountService.LIZLLL();
            if (iAccountServiceLIZLLL2 != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                ILoginService iLoginServiceLoginService = iAccountServiceLIZLLL2.loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                loginParamBuilder.setActivity(currentActivity);
                loginParamBuilder.setEnterFrom(str2);
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            }
            C14K7 c14k74 = c14k2.LJIIZILJ;
            if (c14k74 != null) {
                c14k74.LIZ(Boolean.FALSE);
                return;
            }
            return;
        }
        IXrtcProxyService iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ();
        Intrinsics.checkNotNull(iXrtcProxyServiceLJJIJ);
        if (!c14k2.LJJIIJ) {
            C19273510Lq c19273510Lq2 = c14k2.LIZIZ;
            if (c19273510Lq2 != null) {
                str = c19273510Lq2.LIZ;
            } else {
                str = null;
            }
            boolean zLJIILJJIL = iXrtcProxyServiceLJJIJ.LJIILJJIL(str);
            if (c19273510Lq2 != null) {
                str2 = c19273510Lq2.LJIIIZ;
            }
            if (!Intrinsics.areEqual(str2, "invite_panel") && !Intrinsics.areEqual(str2, "more_page")) {
                if (!zLJIILJJIL) {
                    return;
                }
            } else if (!zLJIILJJIL) {
                return;
            } else {
                iXrtcProxyServiceLJJIJ.LJIJJ();
            }
        }
        Aweme aweme = c14k2.LJ;
        if (aweme != null || c14k2.LIZJ != null) {
            b = c14k2.LIZJ;
            d = aweme;
            c = c14k2.LIZLLL;
            Long l = c14k2.LJFF;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            e = jLongValue;
        }
        g = Integer.valueOf(c14k2.LJI);
        Integer num = c;
        if (num != null && num.intValue() == 128 && !XrtcProxyServiceImpl.LJJIJ().LIZIZ()) {
            g = Integer.valueOf(AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO.getValue());
        }
        ALambdaS565S0200000_40 aLambdaS565S0200000_40 = new ALambdaS565S0200000_40(c14k2, iXrtcProxyServiceLJJIJ, 19);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            aLambdaS565S0200000_40.invoke();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[PHI: r11
      0x0027: PHI (r11v4 java.lang.String) = (r11v1 java.lang.String), (r11v5 java.lang.String) binds: [B:14:0x0025, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[PHI: r11
      0x002b: PHI (r11v3 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:14:0x0025, B:16:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037 A[PHI: r13
      0x0037: PHI (r13v4 java.lang.String) = (r13v0 java.lang.String), (r13v6 java.lang.String) binds: [B:19:0x002f, B:21:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5 A[PHI: r4
      0x00d5: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:50:0x00d3, B:48:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C14K2 r26, java.util.List r27, com.bytedance.android.xrtc.api.proxy.IXrtcProxyService r28) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14K1.LJI(X.14K2, java.util.List, com.bytedance.android.xrtc.api.proxy.IXrtcProxyService):void");
    }
}
