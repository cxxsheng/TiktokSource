package X;

import Y.ARunnableS85S0300000_30;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedSparseArrayCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.1Drh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273301Drh {
    public static boolean LIZ = true;
    public static boolean LIZIZ = true;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Activity activity, InterfaceC2273311Dri interfaceC2273311Dri, String[] strArr) {
        FragmentManager fragmentManager;
        if (activity != null && !activity.isFinishing()) {
            try {
                if (!activity.isFinishing() && (fragmentManager = activity.getFragmentManager()) != null) {
                    FragmentC2273331Drk fragmentC2273331Drk = (FragmentC2273331Drk) fragmentManager.findFragmentByTag("JSBOpenSettingFragment");
                    FragmentC2273331Drk fragmentC2273331Drk2 = fragmentC2273331Drk;
                    if (fragmentC2273331Drk == null) {
                        Fragment fragment = new Fragment() { // from class: X.1Drk
                            public final RenamedSparseArrayCompat<C2273341Drl> a = new RenamedSparseArrayCompat<>();

                            public static Intent LIZ(Context context) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("package:");
                                sb.append(context.getPackageName());
                                return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
                            }

                            public final void LIZJ(C2273341Drl c2273341Drl, int i) {
                                try {
                                    getActivity();
                                    startActivityForResult(new Intent("android.settings.APPLICATION_SETTINGS"), i);
                                    this.a.put(i, c2273341Drl);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.per9.jsb10", "gotoriset", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }

                            public static boolean LIZLLL(Context context, Intent intent) {
                                ActivityInfo activityInfo;
                                String str;
                                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                                if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || ((str = activityInfo.name) != null && str.toLowerCase(Locale.getDefault()).contains("resolver"))) {
                                    return false;
                                }
                                String str2 = resolveInfoResolveActivity.activityInfo.permission;
                                if (!TextUtils.isEmpty(str2) && context.checkCallingOrSelfPermission(str2) != 0) {
                                    return false;
                                }
                                return true;
                            }

                            public final void LIZIZ(C2273341Drl c2273341Drl, int i) {
                                try {
                                    if (LIZLLL(getActivity(), LIZ(getActivity()))) {
                                        startActivityForResult(LIZ(getActivity()), i);
                                        this.a.put(i, c2273341Drl);
                                    } else {
                                        LIZJ(c2273341Drl, i);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.per9.jsb10", "gotappi", "java/lang/Exception", ProfileManager.VERSION);
                                    LIZJ(c2273341Drl, i);
                                }
                            }

                            public final void LJ(InterfaceC2273311Dri interfaceC2273311Dri2, String... strArr2) {
                                C2273341Drl c2273341Drl = new C2273341Drl(interfaceC2273311Dri2, strArr2);
                                if (C197309121o.LIZ(getActivity(), strArr2).length == 0) {
                                    interfaceC2273311Dri2.LIZJ(strArr2);
                                    return;
                                }
                                if (getActivity() == null) {
                                    return;
                                }
                                Activity activity2 = getActivity();
                                Activity activity3 = getActivity();
                                Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
                                C454900Hlt c454900Hlt = C454940Hlx.LIZ;
                                if (!LIZLLL(activity2, c454900Hlt.LIZ(activity3)) && !LIZLLL(getActivity(), LIZ(getActivity()))) {
                                    Activity activity4 = getActivity();
                                    getActivity();
                                    if (!LIZLLL(activity4, new Intent("android.settings.APPLICATION_SETTINGS"))) {
                                        interfaceC2273311Dri2.LIZ(strArr2);
                                        return;
                                    }
                                }
                                int iLIZ = (C2273321Drj.LIZ(strArr2) & (-65536)) >>> 16;
                                try {
                                    if (LIZLLL(getActivity(), c454900Hlt.LIZ(getActivity()))) {
                                        startActivityForResult(c454900Hlt.LIZ(getActivity()), iLIZ);
                                        this.a.put(iLIZ, c2273341Drl);
                                    } else {
                                        LIZIZ(c2273341Drl, iLIZ);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.per9.jsb10", "gotappset", "java/lang/Exception", ProfileManager.VERSION);
                                    LIZIZ(c2273341Drl, iLIZ);
                                }
                            }

                            @Override // android.app.Fragment
                            public final void onActivityResult(int i, int i2, Intent intent) {
                                boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
                                if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
                                    BackgroundStateDetectUtil.callOnActivityResult(FragmentC2273331Drk.class.getSimpleName());
                                }
                                super.onActivityResult(i, i2, intent);
                                C2273341Drl c2273341Drl = this.a.get(i);
                                this.a.remove(i);
                                if (c2273341Drl != null && getActivity() != null) {
                                    String[] strArr2 = c2273341Drl.LIZ;
                                    if (strArr2 != null && strArr2.length == 1 && "notification".equals(strArr2[0])) {
                                        if (C0HDE.LIZIZ(getActivity())) {
                                            c2273341Drl.LIZIZ.LIZJ(c2273341Drl.LIZ);
                                        } else {
                                            c2273341Drl.LIZIZ.LIZLLL(c2273341Drl.LIZ);
                                        }
                                    } else if (C197309121o.LJ(getActivity(), c2273341Drl.LIZ)) {
                                        c2273341Drl.LIZIZ.LIZJ(c2273341Drl.LIZ);
                                    } else if (C197309121o.LJFF(getActivity(), c2273341Drl.LIZ)) {
                                        c2273341Drl.LIZIZ.LIZLLL(c2273341Drl.LIZ);
                                    } else {
                                        c2273341Drl.LIZIZ.LIZ(c2273341Drl.LIZ);
                                    }
                                }
                                SceneContextTracker.pop(zPush);
                            }
                        };
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), fragment, "JSBOpenSettingFragment").commitAllowingStateLoss();
                        fragmentManager.executePendingTransactions();
                        fragmentC2273331Drk2 = fragment;
                    }
                    fragmentC2273331Drk2.LJ(interfaceC2273311Dri, strArr);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.per9.jsb14", "opset", "java/lang/Exception", ProfileManager.VERSION);
                if ((e instanceof IllegalStateException) && LIZIZ) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "JSBPermissionHelper_openSetting_handler");
                    transmitHandler.post(new ARunnableS85S0300000_30(activity, interfaceC2273311Dri, strArr, 1));
                    LIZIZ = false;
                    ALogger.e("JSBOpenSettingFragment", "try request in handler post");
                }
                ALogger.e("JSBOpenSettingFragment", e.toString());
            }
        }
    }

    public static void LIZIZ(Activity activity, InterfaceC2273311Dri interfaceC2273311Dri, String[] strArr) {
        FragmentManager fragmentManager;
        if (activity != null && !activity.isFinishing()) {
            try {
                if (!activity.isFinishing() && (fragmentManager = activity.getFragmentManager()) != null) {
                    FragmentC2273281Drf fragmentC2273281Drf = (FragmentC2273281Drf) fragmentManager.findFragmentByTag("JSBPermissionsRequestFragment");
                    if (fragmentC2273281Drf == null) {
                        fragmentC2273281Drf = new FragmentC2273281Drf();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), fragmentC2273281Drf, "JSBPermissionsRequestFragment").commitAllowingStateLoss();
                        fragmentManager.executePendingTransactions();
                    }
                    C2273291Drg c2273291Drg = new C2273291Drg(interfaceC2273311Dri, strArr);
                    if (fragmentC2273281Drf.getActivity() != null) {
                        String[] strArrLIZ = C197309121o.LIZ(fragmentC2273281Drf.getActivity(), strArr);
                        if (strArrLIZ.length == 0) {
                            interfaceC2273311Dri.LIZJ(strArr);
                            return;
                        }
                        c2273291Drg.LIZIZ = strArrLIZ;
                        int iLIZ = C2273321Drj.LIZ(strArr) & 65535;
                        fragmentC2273281Drf.a.put(iLIZ, c2273291Drg);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(fragmentC2273281Drf, c2273291Drg.LIZIZ, iLIZ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.per9.jsb14", "re", "java/lang/Exception", ProfileManager.VERSION);
                if ((e instanceof IllegalStateException) && LIZ) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "JSBPermissionHelper_request_handler");
                    transmitHandler.post(new ARunnableS85S0300000_30(activity, interfaceC2273311Dri, strArr, 0));
                    LIZ = false;
                    ALogger.e("JSBPermissionsRequestFragment", "try request in handler post");
                }
                ALogger.e("JSBPermissionsRequestFragment", e.toString());
            }
        }
    }
}
