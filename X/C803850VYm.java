package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService;
import com.bytedance.caijing.sdk.infra.base.api.account.CJHostLoginParams;
import com.bytedance.caijing.sdk.infra.base.api.account.HostKickOutHandler;
import com.bytedance.caijing.sdk.infra.base.api.account.HostLoginResultCallback;
import com.bytedance.caijing.sdk.infra.base.api.account.HostLoginStatusChangeListener;
import com.bytedance.caijing.sdk.infra.base.api.account.HostUserInfo;
import com.bytedance.caijing.sdk.infra.base.api.account.ICJPaySwitchAccountCallback;
import com.bytedance.caijing.sdk.infra.base.api.account.IHostTokenInitListener;
import com.bytedance.caijing.sdk.infra.base.api.account.LoginDialogOutSideClickListener;
import com.bytedance.caijing.sdk.infra.base.api.account.LoginPageHeightCallback;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803850VYm implements CJAccountService {
    public final ConcurrentHashMap<WeakReference<Object>, WeakReference<Object>> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final boolean isTTTokenInit() {
        return TTTokenManager.LIZ;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final List<String> allUidList() {
        List<String> listAllUidList = AccountProxyService.userService().allUidList();
        Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
        return listAllUidList;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final String getUserId() {
        return AccountProxyService.userService().getCurUserId();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final List<String> switchAccountNeedKeepActivitys() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.cjpay.DyPayRooterActivity", "com.ss.android.ugc.aweme.cjpay.CJOuterPayRooterActivity", "com.android.ttcjpaysdk.bdpay.counter.outer.CJPayOuterCounterActivity", "com.android.ttcjpaysdk.outer.pay.view.OuterPayLoginContainerActivity", "com.android.ttcjpaysdk.bdpay.counter.outer.NewOuterCounterActivity"});
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final HostUserInfo getHostCurrentUserInfo() {
        List<String> urlList;
        String str;
        User curUser = AccountProxyService.userService().getCurUser();
        String uid = curUser.getUid();
        String str2 = "";
        if (uid == null) {
            uid = "";
        }
        String secUid = curUser.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        String nickname = curUser.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        String bindPhone = curUser.getBindPhone();
        if (bindPhone == null) {
            bindPhone = "";
        }
        UrlModel avatarThumb = curUser.getAvatarThumb();
        if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && (str = urlList.get(0)) != null) {
            str2 = str;
        }
        return new HostUserInfo(uid, nickname, secUid, bindPhone, str2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0VYp] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void addTokenInitListener(final IHostTokenInitListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C0VYM() { // from class: X.0VYp
            @Override // X.C0VYM
            public final void onInitComplete() {
                callback.onInit();
                AccountProxyService.get().removeTokenInitListener(objectRef.element);
            }
        };
        AccountProxyService.get().addTokenInitListener((C0VYM) objectRef.element);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void removeHostAccountKickOutHandler(HostKickOutHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Object objLIZ = LIZ(handler);
        if (objLIZ != null && (objLIZ instanceof InterfaceC801680VQd)) {
            AccountProxyService.get().unregisterKickLogoutHandler((InterfaceC801680VQd) objLIZ);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void removeHostLoginStatusChangeListener(HostLoginStatusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objLIZ = LIZ(listener);
        if (objLIZ != null && (objLIZ instanceof IAccountService.ILoginOrLogoutListener)) {
            AccountProxyService.get().removeLoginOrLogoutListener((IAccountService.ILoginOrLogoutListener) objLIZ);
        }
    }

    public final Object LIZ(Object obj) {
        Iterator<Map.Entry<WeakReference<Object>, WeakReference<Object>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Object>, WeakReference<Object>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<WeakReference<Object>, WeakReference<Object>> entry = next;
            Object obj2 = entry.getKey().get();
            if (obj2 == null) {
                it.remove();
            } else if (Intrinsics.areEqual(obj2, obj)) {
                return entry.getValue().get();
            }
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void addHostAccountKickOutHandler(final HostKickOutHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InterfaceC801680VQd interfaceC801680VQd = new InterfaceC801680VQd() { // from class: X.0VYr
            @Override // X.InterfaceC801680VQd
            public final AvoidRestartData LIZ() {
                return new AvoidRestartData(!r3.isEmpty(), handler.onKickOut(), false, false);
            }
        };
        this.a.put(new WeakReference<>(handler), new WeakReference<>(interfaceC801680VQd));
        AccountProxyService.get().registerKickLogoutHandler(interfaceC801680VQd);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void addHostLoginStatusChangeListener(final HostLoginStatusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.0VYs
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "CJAccountServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    HostLoginStatusChangeListener hostLoginStatusChangeListener = listener;
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                            if (i != 3) {
                                i3 = 4;
                                if (i != 4) {
                                    i3 = 5;
                                    if (i != 5) {
                                        i3 = i + 100;
                                    }
                                }
                            }
                        }
                    }
                    hostLoginStatusChangeListener.onLoginStatusChange(i3);
                }
            }
        };
        this.a.put(new WeakReference<>(listener), new WeakReference<>(iLoginOrLogoutListener));
        AccountProxyService.get().addLoginOrLogoutListener(iLoginOrLogoutListener);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void queryShareAccount(String accountType, final Function1<? super Boolean, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BDAccountDelegate.LIZ().LIZ(accountType, new InterfaceC461280HwB() { // from class: X.0VR1
            @Override // X.InterfaceC461280HwB
            public final void LIZ(C0VED c0ved) {
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryShareAccount-AccountReader read result, info: userName(");
                sb.append(c0ved.LIZIZ);
                sb.append(") userSession: ");
                sb.append(c0ved.LIZLLL);
                sb.append("errMsg: ");
                sb.append(c0ved.LJIIIIZZ);
                sb.append(", extra: ");
                sb.append(c0ved.LJII);
                aLogServiceLIZJ.i("CJAccountService", StringBuilderCache.release(sb));
                if (c0ved.LJFF == 1) {
                    callback.invoke(Boolean.TRUE);
                } else {
                    callback.invoke(Boolean.FALSE);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void showSwitchAccount(Activity activity, final ICJPaySwitchAccountCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AccountProxyService.loginService().LJIIIIZZ((LifecycleOwner) activity, IAccountSwitchRestartHandler.SwitchFrom.DOUYIN_PAY_SIGN, new IAccountSwitchRestartHandler() { // from class: X.0VSO
            @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
            public final AvoidRestartData LIZIZ() {
                return new AvoidRestartData(true, this.LIZ.switchAccountNeedKeepActivitys(), true, false);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
            public final void LIZ(C801430VPe result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onSwitchAccountResult();
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void getLatestUserInfoOpt(Function1<? super HostUserInfo, Unit> onSuc, Function0<Unit> onFail) {
        Object next;
        Intrinsics.checkNotNullParameter(onSuc, "onSuc");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        List listLJIILJJIL = AccountProxyService.loginService().LJIILJJIL();
        Intrinsics.checkNotNullExpressionValue(listLJIILJJIL, "getHistoryLoginInfo(...)");
        Iterator it = listLJIILJJIL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String strOptString = ((JSONObject) next).optString("secUid");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (strOptString.length() > 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        JSONObject jSONObject = (JSONObject) next;
        if (jSONObject != null) {
            String strOptString2 = jSONObject.optString("userId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = jSONObject.optString("showName");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = jSONObject.optString("secUid");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = jSONObject.optString("avatarUrl");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            onSuc.invoke(new HostUserInfo(strOptString2, strOptString3, strOptString4, "", strOptString5));
            return;
        }
        onFail.invoke();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void hostShowLogin(Activity activity, final CJHostLoginParams params, final HostLoginResultCallback callback) {
        InterfaceC803970VYy interfaceC803970VYy;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.getKeepCallback()) {
            AccountProxyService.loginService().LJJIZ();
        }
        InterfaceC803950VYw interfaceC803950VYw = null;
        if (params.getOutSideClickListener() != null) {
            interfaceC803970VYy = new InterfaceC803970VYy() { // from class: X.0VYt
                @Override // X.InterfaceC803970VYy
                public final boolean onDialogOutSideClick(int i, int i2) {
                    Boolean boolValueOf;
                    LoginDialogOutSideClickListener outSideClickListener = params.getOutSideClickListener();
                    if (outSideClickListener != null && (boolValueOf = Boolean.valueOf(outSideClickListener.onDialogOutSideClick(i, i2))) != null) {
                        return boolValueOf.booleanValue();
                    }
                    return false;
                }
            };
        } else {
            interfaceC803970VYy = null;
        }
        if (params.getHeightCallback() != null) {
            interfaceC803950VYw = new InterfaceC803950VYw() { // from class: X.0VYu
                @Override // X.InterfaceC803950VYw
                public final void onHeightObtained(int i) {
                    LoginPageHeightCallback heightCallback = params.getHeightCallback();
                    if (heightCallback != null) {
                        heightCallback.onHeightObtained(i);
                    }
                }
            };
        }
        AccountProxyService.get().loginService().LJJJJZ();
        String triggerFrom = params.getTriggerFrom();
        String enterMethod = params.getEnterMethod();
        Bundle bundle = new Bundle();
        bundle.putBoolean("only_login", params.getOnlyLogin());
        if (params.getLoginDesc().length() > 0) {
            bundle.putString("loginDesc", params.getLoginDesc());
        }
        bundle.putBoolean("show_half_page", params.getShowHalfPage());
        Boolean boolIsBGTransparent = params.isBGTransparent();
        if (boolIsBGTransparent != null) {
            bundle.putBoolean("is_dialog_bg_transparent", boolIsBGTransparent.booleanValue());
        }
        Boolean boolIsForbidOutsideTouch = params.isForbidOutsideTouch();
        if (boolIsForbidOutsideTouch != null) {
            bundle.putBoolean("is_dialog_forbid_outside_touch", boolIsForbidOutsideTouch.booleanValue());
        }
        String themeId = params.getThemeId();
        if (themeId.length() > 0) {
            bundle.putString("themeId", themeId);
        }
        String trackInfoJsonStr = params.getTrackInfoJsonStr();
        if (trackInfoJsonStr != null && trackInfoJsonStr.length() > 0) {
            bundle.putString("track_info", trackInfoJsonStr);
        }
        Boolean needOutlineShadow = params.getNeedOutlineShadow();
        if (needOutlineShadow != null) {
            bundle.putBoolean("need_outline_shadow", needOutlineShadow.booleanValue());
        }
        Boolean boolIsImmerseStatusBar = params.isImmerseStatusBar();
        if (boolIsImmerseStatusBar != null) {
            bundle.putBoolean("is_immerse_status_bar", boolIsImmerseStatusBar.booleanValue());
        }
        Boolean boolIsStatusBarDuckFontColor = params.isStatusBarDuckFontColor();
        if (boolIsStatusBarDuckFontColor != null) {
            bundle.putBoolean("is_duck_font_color", boolIsStatusBarDuckFontColor.booleanValue());
        }
        Boolean needThemeConfig = params.getNeedThemeConfig();
        if (needThemeConfig != null) {
            bundle.putBoolean("need_theme_config", needThemeConfig.booleanValue());
        }
        AccountProxyService.showLogin(activity, triggerFrom, enterMethod, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0VYv
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                callback.onResult(0, "");
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                callback.onResult(-2, "");
            }
        }, interfaceC803970VYy, interfaceC803950VYw);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public final void showSwitchAccount(LifecycleOwner lifecycleOwner, String enterFrom, final com.bytedance.caijing.sdk.infra.base.api.account.AvoidRestartData avoidRestartData, final ICJPaySwitchAccountCallback callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IAccountSwitchRestartHandler.SwitchFrom switchFrom = IAccountSwitchRestartHandler.SwitchFrom.DOUYIN_PAY_CCM_ENTRY_PAGE;
        if (!Intrinsics.areEqual(enterFrom, switchFrom.getValue())) {
            switchFrom = IAccountSwitchRestartHandler.SwitchFrom.DOUYIN_PAY_SIGN;
        }
        AccountProxyService.loginService().LJIIIIZZ(lifecycleOwner, switchFrom, new IAccountSwitchRestartHandler() { // from class: X.0VSN
            @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
            public final AvoidRestartData LIZIZ() {
                com.bytedance.caijing.sdk.infra.base.api.account.AvoidRestartData avoidRestartData2 = avoidRestartData;
                if (avoidRestartData2 != null) {
                    return new AvoidRestartData(avoidRestartData2.getAvoidRestart(), avoidRestartData2.getKeepActivities(), avoidRestartData2.getRecreateMainActivity(), avoidRestartData2.getKeepTopActivity());
                }
                return new AvoidRestartData(false, CollectionsKt__CollectionsKt.emptyList(), false, false);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
            public final void LIZ(C801430VPe result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onSwitchAccountResult();
            }
        });
    }
}
