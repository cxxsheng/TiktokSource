package X;

import Y.ACListenerS546S0100000_19;
import android.app.Activity;
import androidx.collection.RenamedArrayMap;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801700VQf implements C0VOG, IAccountService.OnLoginAndLogoutResult {
    public TaskCompletionSource<Boolean> a;
    public C0V18 b;
    public final ACListenerS546S0100000_19 c = new ACListenerS546S0100000_19(this, 32);
    public final ACListenerS546S0100000_19 d = new ACListenerS546S0100000_19(this, 30);
    public final ACListenerS546S0100000_19 e = new ACListenerS546S0100000_19(this, 31);

    @Override // X.C0VOG
    public final /* synthetic */ InterceptResult LIZIZ(String str, String str2, int i, Map map) {
        return C0VOP.LIZ(this, str, null, str2, i, map);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
    public final void onResult(int i, int i2, Object obj) {
        TaskCompletionSource<Boolean> taskCompletionSource = this.a;
        if (taskCompletionSource != null) {
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            taskCompletionSource.LIZJ(Boolean.valueOf(z));
        }
    }

    @Override // X.C0VOG
    public final Map<String, String> LIZ(String str, Request request, String str2, int i, Map<String, String> map) {
        Task<Boolean> task;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            AppContextManager.INSTANCE.getApplicationContext();
        }
        if (str2 != null) {
            this.a = new TaskCompletionSource<>();
            this.b = (C0V18) GsonUtil.fromJson(str2, C0V18.class);
            C0VO9.LIZLLL(new Runnable() { // from class: X.0VUg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C802770VUi c802770VUiLIZ;
                    C802760VUh c802760VUhLIZJ;
                    String strLIZJ;
                    String str3;
                    String strLJ;
                    String strLIZJ2;
                    String strLIZ;
                    C802770VUi c802770VUiLIZ2;
                    C802760VUh c802760VUhLIZJ2;
                    String strLIZIZ;
                    C802770VUi c802770VUiLIZ3;
                    C802760VUh c802760VUhLIZJ3;
                    C802770VUi c802770VUiLIZ4;
                    C802760VUh c802760VUhLIZJ4;
                    String strLIZLLL;
                    C802770VUi c802770VUiLIZ5;
                    C802760VUh c802760VUhLIZJ5;
                    C802770VUi c802770VUiLIZ6;
                    C802760VUh c802760VUhLIZJ6;
                    C802770VUi c802770VUiLIZ7;
                    C802760VUh c802760VUhLIZJ7;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        return;
                    }
                    C0V18 c0v18 = this.a.b;
                    String strLIZLLL2 = null;
                    if (c0v18 != null && (c802770VUiLIZ = c0v18.LIZ()) != null && (c802760VUhLIZJ = c802770VUiLIZ.LIZJ()) != null && (strLIZJ = c802760VUhLIZJ.LIZJ()) != null && strLIZJ.length() != 0) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("enter_from", "logout");
                        C0V18 c0v182 = this.a.b;
                        if (c0v182 != null && (c802770VUiLIZ7 = c0v182.LIZ()) != null && (c802760VUhLIZJ7 = c802770VUiLIZ7.LIZJ()) != null) {
                            strLIZLLL2 = c802760VUhLIZJ7.LIZLLL();
                        }
                        String str4 = "default";
                        if (Intrinsics.areEqual(strLIZLLL2, "default")) {
                            str3 = "left_right";
                        } else {
                            str3 = "up_down_3_button";
                        }
                        eventMapBuilder.appendParam("layout", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor$startAsyncProcess$1", "run", "()V", "0");
                        C05ZF c05zf = new C05ZF();
                        C0V18 c0v183 = this.a.b;
                        String str5 = "";
                        if (c0v183 == null || (c802770VUiLIZ6 = c0v183.LIZ()) == null || (c802760VUhLIZJ6 = c802770VUiLIZ6.LIZJ()) == null || (strLJ = c802760VUhLIZJ6.LJ()) == null) {
                            strLJ = "";
                        }
                        c05zf.LIZ = strLJ;
                        C0V18 c0v184 = this.a.b;
                        if (c0v184 == null || (c802770VUiLIZ5 = c0v184.LIZ()) == null || (c802760VUhLIZJ5 = c802770VUiLIZ5.LIZJ()) == null || (strLIZJ2 = c802760VUhLIZJ5.LIZJ()) == null) {
                            strLIZJ2 = "";
                        }
                        c05zf.LIZIZ = strLIZJ2;
                        C0V18 c0v185 = this.a.b;
                        if (c0v185 != null && (c802770VUiLIZ4 = c0v185.LIZ()) != null && (c802760VUhLIZJ4 = c802770VUiLIZ4.LIZJ()) != null && (strLIZLLL = c802760VUhLIZJ4.LIZLLL()) != null) {
                            str4 = strLIZLLL;
                        }
                        c05zf.LJ = str4;
                        C0V18 c0v186 = this.a.b;
                        if (c0v186 == null || (c802770VUiLIZ3 = c0v186.LIZ()) == null || (c802760VUhLIZJ3 = c802770VUiLIZ3.LIZJ()) == null || (strLIZ = c802760VUhLIZJ3.LIZ()) == null) {
                            strLIZ = "";
                        }
                        c05zf.LIZJ = strLIZ;
                        C0V18 c0v187 = this.a.b;
                        if (c0v187 != null && (c802770VUiLIZ2 = c0v187.LIZ()) != null && (c802760VUhLIZJ2 = c802770VUiLIZ2.LIZJ()) != null && (strLIZIZ = c802760VUhLIZJ2.LIZIZ()) != null) {
                            str5 = strLIZIZ;
                        }
                        c05zf.LIZLLL = str5;
                        ACListenerS546S0100000_19 listener = this.a.c;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        c05zf.LJFF = listener;
                        ACListenerS546S0100000_19 listener2 = this.a.d;
                        Intrinsics.checkNotNullParameter(listener2, "listener");
                        c05zf.LJI = listener2;
                        ACListenerS546S0100000_19 listener3 = this.a.e;
                        Intrinsics.checkNotNullParameter(listener3, "listener");
                        c05zf.LJII = listener3;
                        c05zf.LIZ(currentActivity).setCanceledOnTouchOutside(false);
                    }
                }
            });
            TaskCompletionSource<Boolean> taskCompletionSource = this.a;
            if (taskCompletionSource != null && (task = taskCompletionSource.getTask()) != null) {
                task.waitForCompletion();
                if (task.getResult().booleanValue()) {
                    renamedArrayMap.put("abn_block", ProfileManager.VERSION);
                }
                return renamedArrayMap;
            }
        }
        return renamedArrayMap;
    }
}
