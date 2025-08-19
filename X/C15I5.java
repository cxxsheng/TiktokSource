package X;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15I5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15I5 extends Fragment implements SceneInterface {
    public IPushPermissionRequestCallback c;
    public String d = "";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/OpenNotificationPermissionEmptyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OpenNotificationPermissionEmptyFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (Build.VERSION.SDK_INT >= 26) {
            final Application application = ApplicationUtil.INSTANCE.getApplication();
            NotificationManager notificationManager = (NotificationManager) application.getSystemService(NotificationManager.class);
            List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
            ArrayList<NotificationChannel> arrayList = C15GI.LIZIZ;
            arrayList.clear();
            arrayList.addAll(notificationChannels);
            final Function1<NotificationChannel, Boolean> function1 = new Function1<NotificationChannel, Boolean>() { // from class: com.ss.android.ugc.push.permission_dialog.PermissionDialogUtils$clearNotificationChannels$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(NotificationChannel notificationChannel) {
                    NotificationChannel it = notificationChannel;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String id = it.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    boolean z = false;
                    if (StringsKt__StringsKt.contains$default((CharSequence) id, (CharSequence) "mipush", false, 2, (Object) null) || Intrinsics.areEqual(it.getId(), application.getPackageName())) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            };
            arrayList.removeIf(new Predicate(function1) { // from class: X.15I6
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.LIZ = function1;
                }

                @Override // java.util.function.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
                }
            });
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            Intrinsics.checkNotNull(activeNotifications);
            if (activeNotifications.length == 0) {
                Iterator<NotificationChannel> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    NotificationChannel next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    try {
                        notificationManager.deleteNotificationChannel(next.getId());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.per18", "clenot2cha10", "java/lang/Exception", ProfileManager.VERSION);
                        it.remove();
                    }
                }
            }
        }
        C15GI.LIZLLL(1000, this, this.d);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1000) {
            if (C0HDD.LIZJ(getContext())) {
                IPushPermissionRequestCallback iPushPermissionRequestCallback = this.c;
                if (iPushPermissionRequestCallback != null) {
                    iPushPermissionRequestCallback.onPermissionGranted();
                }
            } else {
                IPushPermissionRequestCallback iPushPermissionRequestCallback2 = this.c;
                if (iPushPermissionRequestCallback2 != null) {
                    iPushPermissionRequestCallback2.onPermissionDenied();
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) ApplicationUtil.INSTANCE.getApplication().getSystemService(NotificationManager.class);
            Iterator<NotificationChannel> it = C15GI.LIZIZ.iterator();
            while (it.hasNext()) {
                notificationManager.createNotificationChannel(it.next());
            }
            C15GI.LIZIZ.clear();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        SceneContextTracker.pop(zPush);
    }
}
