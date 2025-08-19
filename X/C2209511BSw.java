package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.experiment.HpLandTabUrlAllowListConfig;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.1BSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209511BSw implements InterfaceC1146810fq8 {
    public Bundle a;
    public final IHomePageRouteService b = HomePageRouteServiceImpl.LJIIIIZZ();

    @Override // X.InterfaceC1146810fq8
    public final Bundle getRouteParams() {
        return this.a;
    }

    @Override // X.InterfaceC1146810fq8
    public final boolean yk0() {
        String string;
        Bundle bundle = this.a;
        if (bundle != null) {
            string = bundle.getString("tabid");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "homepage_left_sidebar")) {
            this.a = null;
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1146810fq8
    public final String ba0(HomePageTouteBundleKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = C20191613sl.LIZ[key.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "";
                }
                return "activityid";
            }
            return "url";
        }
        return "tabid";
    }

    @Override // X.InterfaceC1146810fq8
    public final void z81(Bundle params, LifecycleOwner lifecycleOwner) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        PR(params, lifecycleOwner, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02c8  */
    @Override // X.InterfaceC1146810fq8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PR(android.os.Bundle r20, androidx.lifecycle.LifecycleOwner r21, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209511BSw.PR(android.os.Bundle, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(final String str, final String str2, final boolean z, LifecycleOwner lifecycleOwner, final IRouteListener.FailType failType, final Function1<? super String, Unit> function1) throws JSONException {
        boolean z2;
        Activity activity;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            C1BSE.LIZ("HomePageRouteAbility", "url is null or empty,return");
            Iterator<T> it = this.b.LIZ().iterator();
            while (it.hasNext()) {
                ((IRouteListener) it.next()).onFailed(str, "", failType);
            }
            C2209521BSx.LIZJ.LIZJ(failType.getValue(), str, str2, z, this.a, "");
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        Lazy lazy = HpLandTabUrlAllowListConfig.LIZIZ;
        if (((String[]) lazy.getValue()).length != 0) {
            try {
                Uri uri = Uri.parse(str2);
                if (!Intrinsics.areEqual(uri.getScheme(), "https") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
                    Intrinsics.checkNotNull(uri);
                    String str3 = C5772026t.LIZ(uri) + uri.getPath();
                    for (String str4 : (String[]) lazy.getValue()) {
                        if (!Intrinsics.areEqual(str3, str4)) {
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.lan20.ro.HomePageRouteAbility", "isUrlValid", "java/lang/Exception", ProfileManager.VERSION);
                C1BSH.LIZIZ.LIZIZ("HomePageRouteAbility", "", e);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url is not valid. url:");
            sb.append(str2);
            C1BSE.LIZ("HomePageRouteAbility", StringBuilderCache.release(sb));
            Iterator<T> it2 = this.b.LIZ().iterator();
            while (it2.hasNext()) {
                ((IRouteListener) it2.next()).onFailed(str, "", IRouteListener.FailType.URL_NOT_VALID);
            }
            C2209521BSx.LIZJ.LIZJ(IRouteListener.FailType.URL_NOT_VALID.getValue(), str, str2, z, this.a, "");
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
        C21337318Vk value = C03HC.LIZ().LIZJ.getValue();
        if (value != null && value.LIZ && StringUtilsKt.isNonNullOrEmpty(str2)) {
            C1BSE.LIZ("HomePageRouteAbility", "NormalSplash is open,return");
            Iterator<T> it3 = this.b.LIZ().iterator();
            while (it3.hasNext()) {
                ((IRouteListener) it3.next()).onFailed(str, "", IRouteListener.FailType.URL_CONFLICT_SPLASH);
            }
            C2209521BSx.LIZJ.LIZJ(IRouteListener.FailType.URL_CONFLICT_SPLASH.getValue(), str, str2, z, this.a, "");
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse(str2));
        IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
        if ((lifecycleOwner instanceof Activity) && (activity = (Activity) lifecycleOwner) != null) {
            iDeepLinkServiceLIZ.deeplink(activity, intent, DeepLinkEnv$FromScene.LANDING, new IDeepLinkService.OpenResult() { // from class: X.1BSz
                @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService.OpenResult
                public final void onResult(boolean z3) throws JSONException {
                    if (z3) {
                        List<IRouteListener> listLIZ = this.LIZ.b.LIZ();
                        String str5 = str2;
                        Iterator<T> it4 = listLIZ.iterator();
                        while (it4.hasNext()) {
                            ((IRouteListener) it4.next()).onSuccess(str5, IRouteListener.SuccessType.URL);
                        }
                        C2209521BSx.LIZJ.LIZLLL(str, str2, z, this.LIZ.a);
                        Function1<String, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(str);
                            return;
                        }
                        return;
                    }
                    C1BSE.LIZ("HomePageRouteAbility", "url routing is fail");
                    List<IRouteListener> listLIZ2 = this.LIZ.b.LIZ();
                    String str6 = str;
                    String str7 = str2;
                    IRouteListener.FailType failType2 = failType;
                    Iterator<T> it5 = listLIZ2.iterator();
                    while (it5.hasNext()) {
                        ((IRouteListener) it5.next()).onFailed(str6, str7, failType2);
                    }
                    C2209521BSx.LIZJ.LIZJ(failType.getValue(), str, str2, z, this.LIZ.a, "");
                    Function1<String, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(null);
                    }
                }
            });
        }
    }
}
