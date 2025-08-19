package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119820f8b implements InterfaceC1402580mUf {
    public static final C1119820f8b LIZ = new C1119820f8b();
    public static volatile boolean LIZIZ;
    public static C443280HJr LIZJ;

    @Override // X.InterfaceC1402580mUf
    public final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CloseFriendsWidgetManager.LIZ.getClass();
        return CloseFriendsWidgetManager.LIZLLL(context);
    }

    public static boolean LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C1119940f8n.LIZ;
        if (context.getPackageManager().hasSystemFeature("android.software.app_widgets") && !C1119940f8n.LIZLLL) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C1119940f8n.LIZ;
        if (Build.VERSION.SDK_INT < 26 || !AppWidgetManager.getInstance(context).isRequestPinAppWidgetSupported() || C1119940f8n.LIZJ) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1119940f8n.LIZ()) {
            C1119880f8h.LIZIZ("CloseFriendsWidgetFacade init unable close friends widget");
            return;
        }
        if (!LIZLLL(context)) {
            C1119880f8h.LIZIZ("CloseFriendsWidgetFacade init, not support widget");
            return;
        }
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        C1119880f8h.LIZIZ("CloseFriendsWidgetFacade init");
        CloseFriendsWidgetManager.LIZ.getClass();
        if (!CloseFriendsSettings.LIZ().getEnableLoadWidgetStoreWhenInit()) {
            try {
                CloseFriendsWidgetManager.LJIIIIZZ.clear();
                Set<String> stringSet = CloseFriendsWidgetManager.LIZ().getStringSet("widgetIDsKey", new LinkedHashSet());
                Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stringSet, 10));
                for (String str : stringSet) {
                    Intrinsics.checkNotNull(str);
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
                CloseFriendsWidgetManager.LJIIIIZZ.addAll(arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.w.clo14", "init$moment_impl_release", "java/lang/Exception", ProfileManager.VERSION);
                CloseFriendsWidgetManager.LIZ().erase("widgetIDsKey");
            }
        }
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0f8c
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "CloseFriendsWidgetFacade";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C1119820f8b c1119820f8b = C1119820f8b.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                c1119820f8b.getClass();
                C1119820f8b.LIZJ(applicationContext, "onUserLogin");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C1119820f8b c1119820f8b = C1119820f8b.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                c1119820f8b.getClass();
                C1119820f8b.LIZJ(applicationContext, "onUserLogout");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                C1119820f8b c1119820f8b = C1119820f8b.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                c1119820f8b.getClass();
                C1119820f8b.LIZJ(applicationContext, "onUserSwitched");
            }
        });
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0f8d
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                if (z) {
                    C1119820f8b c1119820f8b = C1119820f8b.LIZ;
                    Context context2 = context;
                    c1119820f8b.getClass();
                    C1119820f8b.LIZJ(context2, "onReceiveServerStatus teenModeOn=on");
                }
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                C1119820f8b c1119820f8b = C1119820f8b.LIZ;
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTeenModeStatusChange teenModeOn=");
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                c1119820f8b.getClass();
                C1119820f8b.LIZJ(context2, strRelease);
            }
        }, true);
        ActivityStack.addAppBackGroundListener(new ActivityStack.OnAppBackGroundListener() { // from class: X.0f8e
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                C1119880f8h.LIZIZ("onAppBackground");
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                C1119880f8h.LIZIZ("onAppForeground");
                C1119820f8b c1119820f8b = C1119820f8b.LIZ;
                Context context2 = context;
                c1119820f8b.getClass();
                C1119820f8b.LIZJ(context2, "onAppForeground");
            }
        });
    }

    public static void LIZJ(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsWidgetFacade refreshWidget [");
        sb.append(enterFrom);
        sb.append(']');
        C1119880f8h.LIZIZ(StringBuilderCache.release(sb));
        CloseFriendsWidgetManager.LIZ.LJI(context);
    }
}
