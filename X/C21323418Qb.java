package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.xbridges.OpenScenePermissionsSettingsResultModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21323418Qb extends AbstractC1415090moq<JsonObject, OpenScenePermissionsSettingsResultModel> {
    public static final /* synthetic */ int d = 0;
    public Lifecycle.Event a;
    public Context b;
    public final C21323518Qc c = new GenericLifecycleObserver() { // from class: X.18Qc
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
            ComponentActivity componentActivity;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            C21323418Qb c21323418Qb = this.a;
            Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
            if (event != event2 && event != Lifecycle.Event.ON_PAUSE) {
                return;
            }
            if (c21323418Qb.a == Lifecycle.Event.ON_PAUSE && event == event2) {
                c21323418Qb.a = null;
                Context context = c21323418Qb.b;
                if (context == null) {
                    c21323418Qb.finishWithFailure();
                    return;
                }
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                    componentActivity.getLifecycle().removeObserver(this);
                }
                SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                if (companion.isLocationEnabled()) {
                    OpenScenePermissionsSettingsResultModel openScenePermissionsSettingsResultModel = new OpenScenePermissionsSettingsResultModel();
                    C0PFB c0pfb = new C0PFB();
                    c0pfb.LIZ("permitted");
                    openScenePermissionsSettingsResultModel.LIZ(c0pfb);
                    c21323418Qb.finishWithResult(openScenePermissionsSettingsResultModel);
                    return;
                }
                if (!companion.isLocationServiceEnabled()) {
                    OpenScenePermissionsSettingsResultModel openScenePermissionsSettingsResultModel2 = new OpenScenePermissionsSettingsResultModel();
                    C0PFB c0pfb2 = new C0PFB();
                    c0pfb2.LIZ("restricted");
                    openScenePermissionsSettingsResultModel2.LIZ(c0pfb2);
                    c21323418Qb.finishWithResult(openScenePermissionsSettingsResultModel2);
                    return;
                }
                OpenScenePermissionsSettingsResultModel openScenePermissionsSettingsResultModel3 = new OpenScenePermissionsSettingsResultModel();
                C0PFB c0pfb3 = new C0PFB();
                c0pfb3.LIZ("denied");
                openScenePermissionsSettingsResultModel3.LIZ(c0pfb3);
                c21323418Qb.finishWithResult(openScenePermissionsSettingsResultModel3);
                return;
            }
            c21323418Qb.a = event;
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        ComponentActivity componentActivity;
        Context context = this.b;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().removeObserver(this.c);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) throws Resources.NotFoundException {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context.getContext();
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            OpenScenePermissionsSettingsResultModel openScenePermissionsSettingsResultModel = new OpenScenePermissionsSettingsResultModel();
            C0PFB c0pfb = new C0PFB();
            c0pfb.LIZ("permitted");
            openScenePermissionsSettingsResultModel.LIZ(c0pfb);
            finishWithResult(openScenePermissionsSettingsResultModel);
            return;
        }
        Context context2 = this.b;
        if ((context2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context2) != null) {
            componentActivity.getLifecycle().addObserver(this.c);
        }
        if (!companion.isLocationServiceEnabled()) {
            Context context3 = this.b;
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.addFlags(268435456);
            if (context3 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context3, intent);
            return;
        }
        Context context4 = this.b;
        if (PermissionKeeperBusinessService.LIZ().isEnable()) {
            Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
            if (intentLIZIZ != null) {
                if (context4 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context4, intentLIZIZ);
                return;
            } else {
                C0HDC.LIZIZ.getClass();
                C0HDC.LJFF(context4);
                return;
            }
        }
        C0HDC.LIZIZ.getClass();
        C0HDC.LJFF(context4);
    }
}
