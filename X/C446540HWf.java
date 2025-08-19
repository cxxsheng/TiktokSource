package X;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.alliance.base.component.BaseProvider;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.alliance.settings.AllianceLocalSetting$$SettingImpl;
import com.bytedance.alliance.settings.AllianceOnlineSettings$$SettingImpl;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.SmpProcessInitCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.partner.Service1;
import com.bytedance.push.settings.Migration;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0HWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446540HWf implements WeakHandler.IHandler, C0HLJ {
    public final Context a;
    public final WeakHandler b;
    public int c;
    public boolean d;
    public Runnable e;
    public final Set<InterfaceC447010HYa> f;
    public boolean g;

    public static String LIZLLL(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(468303050);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0597 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final int r46, final X.C446690HWu r47, java.lang.String r48, boolean r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C446540HWf.LJ(int, X.0HWu, java.lang.String, boolean):void");
    }

    public static boolean LJIIJ(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("alliance.mainprovider")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        int i = message.what;
        if (i == 3) {
            LJFF((C446850HXk) message.obj, true);
        } else {
            if (i != 4) {
                return;
            }
            LJFF((C446850HXk) message.obj, false);
        }
    }

    public C446540HWf(Context context) {
        new AtomicBoolean(false);
        this.f = new HashSet();
        this.g = false;
        this.a = context;
        WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler, "WakeUpService_<init>_mHandler");
        this.b = weakHandler;
    }

    public final boolean LIZIZ(String str) {
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
            intent.setClassName(str, Service1.class.getName());
        }
        try {
            Context context = this.a;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, new ServiceConnectionC440690H9s(context.getApplicationContext(), intent), 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService", "bindServiceResult", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJIIJJI(C446850HXk c446850HXk) {
        Message messageObtain = Message.obtain();
        int i = c446850HXk.LJI - 1;
        c446850HXk.LJI = i;
        if (i > 0) {
            messageObtain.what = 3;
            messageObtain.obj = c446850HXk;
            this.b.sendMessageDelayed(messageObtain, TimeUnit.SECONDS.toMillis(c446850HXk.LJIIJ));
        } else {
            if (TextUtils.isEmpty(c446850HXk.LJIIIZ)) {
                return;
            }
            messageObtain.what = 4;
            messageObtain.obj = c446850HXk;
            this.b.sendMessageDelayed(messageObtain, TimeUnit.SECONDS.toMillis(c446850HXk.LJIIJ));
        }
    }

    public static Uri LIZ(Uri uri, Map map) {
        if (uri == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        return builderBuildUpon.build();
    }

    public static void LJIIIIZZ(Intent intent, Map map) {
        if (intent != null && map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    intent.putExtra((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    public static boolean LIZJ(String str, List list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("check ");
                    sb.append(str);
                    sb.append("'s ");
                    sb.append(str2);
                    sb.append(" process alive status");
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
                    boolean zLJJIII = ((C0HWI) C443700HLh.LIZ.LJI()).LJJIII(str, str2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check ");
                    sb2.append(str);
                    sb2.append("'s ");
                    sb2.append(str2);
                    sb2.append(" process alive status result: ");
                    sb2.append(zLJJIII);
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb2));
                    if (zLJJIII) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append("'s ");
                        sb3.append(str2);
                        sb3.append(" process is alive, checkFilterActiveProcess failed");
                        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb3));
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void LJFF(C446850HXk c446850HXk, boolean z) {
        String str;
        Class cls;
        Object objLIZ;
        if (c446850HXk != null && c446850HXk.LIZIZ != null) {
            try {
                if (!z) {
                    str = c446850HXk.LJIIIZ;
                } else {
                    str = c446850HXk.LJIIIIZZ;
                }
                if (TextUtils.isEmpty(str)) {
                    C0HTH.LIZIZ("WakeUpService", "AbsWakeup.doXmStartHook pkg is null or empty");
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIJI(c446850HXk.LIZIZ, c446850HXk.LIZJ, c446850HXk.LJII, c446850HXk.LIZLLL, c446850HXk.LJ, c446850HXk.LJFF);
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    Method methodLIZLLL = C02ZJ.LIZLLL(ActivityManager.class, "getService", new Class[0]);
                    methodLIZLLL.setAccessible(true);
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZLLL, null, new Object[0]);
                    if (i >= 30) {
                        Intent intent = c446850HXk.LIZ;
                        objLIZ = C02ZJ.LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, null, intent, intent.resolveTypeIfNeeded(this.a.getContentResolver()), Boolean.TRUE, str, "", 0);
                    } else {
                        Intent intent2 = c446850HXk.LIZ;
                        objLIZ = C02ZJ.LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, null, intent2, intent2.resolveTypeIfNeeded(this.a.getContentResolver()), Boolean.TRUE, str, 0);
                    }
                    if ((objLIZ instanceof ComponentName) && !TextUtils.isEmpty(c446850HXk.LJIIIIZZ) && c446850HXk.LJIIIIZZ.equals(LIZLLL((ComponentName) objLIZ))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AbsWakeup.doXmStartHook android 26+ success, currentTimes=");
                        sb.append(c446850HXk.LJI);
                        sb.append(", isSelf=");
                        sb.append(z);
                        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
                        JSONObject jSONObject = c446850HXk.LJFF;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.put("is_real_success", ProfileManager.VERSION);
                        ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZJ(c446850HXk.LIZIZ, c446850HXk.LIZJ, "start_service", c446850HXk.LJII, c446850HXk.LIZLLL, c446850HXk.LJ, jSONObject));
                        return;
                    }
                    JSONObject jSONObject2 = c446850HXk.LJFF;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    jSONObject2.put("is_real_success", "0");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AbsWakeup.doXmStartHook android 26+ failed, currentTimes=");
                    sb2.append(c446850HXk.LJI);
                    sb2.append(", isSelf=");
                    sb2.append(z);
                    C0HTH.LIZIZ("WakeUpService", StringBuilderCache.release(sb2));
                    if (z) {
                        LJIIJJI(c446850HXk);
                    }
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(c446850HXk.LIZIZ, c446850HXk.LIZJ, "start_service", c446850HXk.LJII, "miui ret is not componentname or pkg not match", c446850HXk.LIZLLL, c446850HXk.LJ, jSONObject2));
                    return;
                }
                Method method = C02ZJ.LIZIZ;
                if (method != null) {
                    try {
                        cls = (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"android.app.ActivityManagerNative"});
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.ut.DoubleReflector", "getClass", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    cls = null;
                }
                Method methodLIZLLL2 = C02ZJ.LIZLLL(cls, "getDefault", new Class[0]);
                methodLIZLLL2.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZLLL2, null, new Object[0]);
                Intent intent3 = c446850HXk.LIZ;
                Object objLIZ2 = C02ZJ.LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, null, intent3, intent3.resolveTypeIfNeeded(this.a.getContentResolver()), str, 0);
                if ((objLIZ2 instanceof ComponentName) && !TextUtils.isEmpty(c446850HXk.LJIIIIZZ) && c446850HXk.LJIIIIZZ.equals(LIZLLL((ComponentName) objLIZ2))) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("AbsWakeup.doXmStartHook android 26- success, currentTimes=");
                    sb3.append(c446850HXk.LJI);
                    sb3.append(", isSelf=");
                    sb3.append(z);
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb3));
                    JSONObject jSONObject3 = c446850HXk.LJFF;
                    if (jSONObject3 == null) {
                        jSONObject3 = new JSONObject();
                    }
                    jSONObject3.put("is_real_success", ProfileManager.VERSION);
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZJ(c446850HXk.LIZIZ, c446850HXk.LIZJ, "start_service", c446850HXk.LJII, c446850HXk.LIZLLL, c446850HXk.LJ, jSONObject3));
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("AbsWakeup.doXmStartHook android 26- failed, currentTimes=");
                sb4.append(c446850HXk.LJI);
                sb4.append(", isSelf=");
                sb4.append(z);
                C0HTH.LIZIZ("WakeUpService", StringBuilderCache.release(sb4));
                JSONObject jSONObject4 = c446850HXk.LJFF;
                if (jSONObject4 == null) {
                    jSONObject4 = new JSONObject();
                }
                jSONObject4.put("is_real_success", "0");
                if (z) {
                    LJIIJJI(c446850HXk);
                }
                ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(c446850HXk.LIZIZ, c446850HXk.LIZJ, "start_service", c446850HXk.LJII, "miui ret is not componentname or pkg not match", c446850HXk.LIZLLL, c446850HXk.LJ, jSONObject4));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.WakeUpService", "doXmStartServiceHook", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("AbsWakeup.doXmStartHook failed, currentTimes=");
                sb5.append(c446850HXk.LJI);
                sb5.append(", isSelf=");
                sb5.append(z);
                C0HTH.LIZIZ("WakeUpService", StringBuilderCache.release(sb5));
                if (z) {
                    LJIIJJI(c446850HXk);
                }
                ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(c446850HXk.LIZIZ, c446850HXk.LIZJ, "start_service", c446850HXk.LJII, th2.toString(), c446850HXk.LIZLLL, c446850HXk.LJ, c446850HXk.LJFF));
            }
        }
    }

    public static Intent LJIIIZ(C446690HWu c446690HWu, String str, String str2, Map map) {
        Intent intent = new Intent();
        if (c446690HWu == null) {
            return intent;
        }
        intent.setAction(str);
        if (!TextUtils.isEmpty(c446690HWu.LIZ)) {
            intent.setPackage(c446690HWu.LIZ);
            if (!TextUtils.isEmpty(str2)) {
                intent.setClassName(c446690HWu.LIZ, str2);
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    intent.putExtra((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        return intent;
    }

    public final void LJII(Context context, PassData passData, WakeUpLog wakeUpLog, WakeupComponentType wakeupComponentType, SmpProcessInitCallback smpProcessInitCallback) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeProcessIsolate: process isolate is ");
        sb.append(passData.f5231m);
        sb.append(" wakeupComponentType is ");
        sb.append(wakeupComponentType.name());
        sb.append(" passthroughData is ");
        sb.append(passData.k);
        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
        synchronized (this) {
            if (!this.d) {
                String str = passData.n;
                if (!passData.f5231m) {
                    z = true;
                } else {
                    z = false;
                }
                if (TextUtils.equals(str, ProfileManager.VERSION)) {
                    if (passData.f5231m) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("set allow start process to false,disableReportTerminateEvent to ");
                        sb2.append(passData.o);
                        sb2.append(" because processIsolateMode is ISOLATION_MODE_DEVICE and processIsolate is true");
                        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb2));
                        ((C446590HWk) C443700HLh.LIZ.LIZLLL()).LIZJ = false;
                        PushMultiProcessSharedProvider.setAllowStartOthersProcess(false);
                        C442440HGl.LIZIZ().LJ(context, false, passData.o);
                    } else {
                        C0HTH.LIZ("WakeUpService", "not set allow start process to true because processIsolateMode is ISOLATION_MODE_DEVICE");
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("set allow start process to ");
                    sb3.append(z);
                    sb3.append(" ,disableReportTerminateEvent to ");
                    sb3.append(passData.o);
                    sb3.append(" because processIsolateMode is ISOLATION_MODE_PROCESS");
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb3));
                    ((C446590HWk) C443700HLh.LIZ.LIZLLL()).LIZJ = z;
                    PushMultiProcessSharedProvider.setAllowStartOthersProcess(z);
                    C442440HGl.LIZIZ().LJ(context, z, passData.o);
                }
                this.d = true;
            }
        }
        if (smpProcessInitCallback != null) {
            smpProcessInitCallback.onFinishInit();
        }
    }

    public final void LJIIL(final Context context, Object obj, final String str, final SmpProcessInitCallback smpProcessInitCallback, JSONObject jSONObject) {
        int i;
        C0HCH c0hch;
        String str2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onSmpProcessStart]context:");
        sb.append(context);
        sb.append(" startReason:");
        sb.append(str);
        sb.append(" componentObj:");
        sb.append(obj);
        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
        if (!ToolUtils.LJJIIZ(context)) {
            C0HTH.LIZ("WakeUpService", "[onSmpProcessStart]cur is not smp  process,do nothing");
            return;
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILL(context);
        final PassData passData = new PassData();
        passData.f5231m = true;
        passData.n = ProfileManager.VERSION;
        passData.o = true;
        passData.d = String.valueOf(30917);
        passData.e = "3.9.17-rc.0-bugfix";
        passData.a = ((C446590HWk) c0hwx.LIZLLL()).LIZIZ();
        C446590HWk c446590HWk = (C446590HWk) c0hwx.LIZLLL();
        if (TextUtils.isEmpty(c446590HWk.LIZJ()) && c446590HWk.LIZ() != null) {
            C0HLS c0hlsLJIIJJI = c0hwx.LJIIJJI();
            Context contextLIZ = c446590HWk.LIZ();
            c0hlsLJIIJJI.getClass();
            AllianceLocalSetting$$SettingImpl allianceLocalSetting$$SettingImpl = new AllianceLocalSetting$$SettingImpl(contextLIZ, new C0HCM(contextLIZ, "alliance_sp_local"));
            C0HCH c0hch2 = allianceLocalSetting$$SettingImpl.LIZ;
            if (c0hch2 != null && c0hch2.contains("self_app_id")) {
                i = allianceLocalSetting$$SettingImpl.LIZ.getInt("self_app_id");
            } else {
                Iterator<Migration> it = allianceLocalSetting$$SettingImpl.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Migration next = it.next();
                        if (next.contains("self_app_id") && (c0hch = allianceLocalSetting$$SettingImpl.LIZ) != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            i = next.getInt("self_app_id");
                            editorEdit.putInt("self_app_id", i);
                            editorEdit.apply();
                            break;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            c446590HWk.LIZ = String.valueOf(i);
        }
        String strLIZJ = c446590HWk.LIZJ();
        passData.c = Utils.LJIIJ(strLIZJ, passData.a);
        passData.b = strLIZJ;
        passData.i = context.getPackageName();
        C0HWX c0hwx2 = C443700HLh.LIZ;
        C446590HWk c446590HWk2 = (C446590HWk) c0hwx2.LIZLLL();
        if (!TextUtils.isEmpty(c446590HWk2.LIZIZ)) {
            str2 = c446590HWk2.LIZIZ;
        } else {
            if (c446590HWk2.LIZ() != null) {
                C0HLS c0hlsLJIIJJI2 = c0hwx2.LJIIJJI();
                Context contextLIZ2 = c446590HWk2.LIZ();
                c0hlsLJIIJJI2.getClass();
                c446590HWk2.LIZIZ = new AllianceLocalSetting$$SettingImpl(contextLIZ2, new C0HCM(contextLIZ2, "alliance_sp_local")).LJJLIIIJLLLLLLLZ();
            }
            if (TextUtils.isEmpty(c446590HWk2.LIZIZ) && TextUtils.isEmpty(c446590HWk2.LIZIZ) && c446590HWk2.LIZ() != null) {
                c446590HWk2.LIZIZ = c446590HWk2.LIZ().getApplicationInfo().loadLabel(c446590HWk2.LIZ().getPackageManager()).toString();
            }
            str2 = c446590HWk2.LIZIZ;
        }
        passData.j = str2;
        final WakeUpLog wakeUpLog = new WakeUpLog();
        wakeUpLog.c = passData.j;
        wakeUpLog.d = passData.c;
        wakeUpLog.e = obj.getClass().getName();
        wakeUpLog.b = context.getPackageName();
        wakeUpLog.f = jSONObject;
        final boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        final WakeupComponentType wakeupComponentType = WakeupComponentType.UNKNOWN;
        if (obj instanceof Activity) {
            wakeupComponentType = WakeupComponentType.ACTIVITY;
            str3 = "start_activity";
        } else if (obj instanceof Service) {
            wakeupComponentType = WakeupComponentType.SERVICE;
            str3 = "start_service";
        } else if (obj instanceof ContentProvider) {
            wakeupComponentType = WakeupComponentType.PROVIDER;
            str3 = "get_type_provider";
        } else if (obj instanceof BroadcastReceiver) {
            wakeupComponentType = WakeupComponentType.RECEIVER;
            str3 = "send_receiver";
        } else {
            if (obj instanceof String) {
                wakeUpLog.e = (String) obj;
            }
            str3 = "unknown_method";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_");
        sb2.append(str3);
        wakeUpLog.a = StringBuilderCache.release(sb2);
        this.b.post(new Runnable() { // from class: X.0HWo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                C0HCH c0hch3;
                this.h.LJII(context, passData, wakeUpLog, wakeupComponentType, smpProcessInitCallback);
                C0HLS c0hlsLJIIJJI3 = C443700HLh.LIZ.LJIIJJI();
                Context context2 = context;
                c0hlsLJIIJJI3.getClass();
                AllianceOnlineSettings$$SettingImpl allianceOnlineSettings$$SettingImpl = new AllianceOnlineSettings$$SettingImpl(new C0HCM(context2, "alliance_sp_online"));
                C0HCH c0hch4 = allianceOnlineSettings$$SettingImpl.LIZJ;
                if (c0hch4 != null && c0hch4.contains("allow_host_depths_scene_list")) {
                    string = allianceOnlineSettings$$SettingImpl.LIZJ.getString("allow_host_depths_scene_list");
                } else {
                    Iterator<Migration> it2 = allianceOnlineSettings$$SettingImpl.LIZLLL.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Migration next2 = it2.next();
                            if (next2.contains("allow_host_depths_scene_list") && (c0hch3 = allianceOnlineSettings$$SettingImpl.LIZJ) != null) {
                                SharedPreferences.Editor editorEdit2 = c0hch3.edit();
                                string = next2.getString("allow_host_depths_scene_list");
                                editorEdit2.putString("allow_host_depths_scene_list", string);
                                editorEdit2.apply();
                                break;
                            }
                        } else {
                            string = "hw_fence";
                            break;
                        }
                    }
                }
                this.h.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[onSmpProcessStart]allowHostDepthsSceneListStr: ");
                sb3.append(string);
                C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb3));
                if (!TextUtils.isEmpty(string)) {
                    if (Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)).contains(str)) {
                        this.h.getClass();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[onSmpProcessStart]executeDepths because ");
                        sb4.append(string);
                        sb4.append(" contains ");
                        sb4.append(str);
                        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb4));
                        this.h.LJI(context, passData, wakeUpLog, andSetFirstProcess, null, wakeupComponentType);
                        return;
                    }
                    this.h.getClass();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[onSmpProcessStart]not executeDepths because ");
                    sb5.append(string);
                    sb5.append(" not contains ");
                    sb5.append(str);
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb5));
                    return;
                }
                this.h.getClass();
                C0HTH.LIZ("WakeUpService", "[onSmpProcessStart]not executeDepths because allowHostDepthsSceneListStr is empty");
            }
        });
    }

    public final void LJIILIIL(final Context context, final PassData passData, final WakeUpLog wakeUpLog, final boolean z, final JSONObject jSONObject, final WakeupComponentType wakeupComponentType) {
        this.b.post(new Runnable() { // from class: X.0HWe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C446540HWf c446540HWf = this.g;
                Context context2 = context;
                PassData passData2 = passData;
                WakeUpLog wakeUpLog2 = wakeUpLog;
                boolean z2 = z;
                JSONObject jSONObject2 = jSONObject;
                WakeupComponentType wakeupComponentType2 = wakeupComponentType;
                c446540HWf.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWakedUpInternal: process isolate is ");
                sb.append(passData2.f5231m);
                sb.append(" wakeupComponentType is ");
                sb.append(wakeupComponentType2.name());
                sb.append(" passthroughData is ");
                sb.append(passData2.k);
                C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
                c446540HWf.LJII(context2, passData2, wakeUpLog2, wakeupComponentType2, null);
                ((C0HLE) C0HLE.LJJII()).LJJIIZ();
                PushServiceManager.get().getIPushStatisticsExternalService().onProcessStart();
                PushServiceManager.get().getPullExternalService().initOnApplication();
                C0HWX c0hwx = C443700HLh.LIZ;
                ((C447170HYq) c0hwx.LJIIL()).LJJIIJ(context2);
                ((C0HXE) c0hwx.LIZ()).LJJIIJ("depths_launch");
                c446540HWf.LJI(context2, passData2, wakeUpLog2, z2, jSONObject2, wakeupComponentType2);
            }
        });
    }

    public final void LJI(Context context, final PassData passData, WakeUpLog wakeUpLog, boolean z, JSONObject jSONObject, WakeupComponentType wakeupComponentType) {
        final boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeDepths: process isolate is ");
        sb.append(passData.f5231m);
        sb.append(" wakeupComponentType is ");
        sb.append(wakeupComponentType.name());
        sb.append(" passthroughData is ");
        sb.append(passData.k);
        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
            this.e = null;
        }
        if (wakeupComponentType == WakeupComponentType.INSTRUMENTATION) {
            C443700HLh.LIZ.LJIIIIZZ().onInstrumentationCreate(context);
        }
        if (!TextUtils.isEmpty(passData.b) && !TextUtils.isEmpty(passData.a)) {
            C0HWX c0hwx = C443700HLh.LIZ;
            C0HLI c0hliLJ = c0hwx.LJ();
            String str = passData.b;
            String str2 = passData.a;
            C446500HWb c446500HWb = (C446500HWb) c0hliLJ;
            synchronized (c446500HWb) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !c446500HWb.LIZJ) {
                    c446500HWb.LIZLLL = new Pair<>(str, str2);
                    c446500HWb.LIZJ = true;
                }
            }
            ((C0HWM) c0hwx.LJIIJJI()).LIZ(context, passData.b, passData.a);
        }
        if (ProfileManager.VERSION.equals(passData.f)) {
            String str3 = passData.h;
            if (C0HRF.LIZ(str3, passData.g)) {
                C446510HWc.LIZ(context, passData.b, passData.a, str3, false);
                C0HWO.LIZIZ(context, "success", "success", false);
            } else {
                ((C446500HWb) C443700HLh.LIZ.LJ()).LIZ(false);
                C0HWO.LIZIZ(context, "failed", "verify sign failed", true);
            }
            z2 = true;
        } else {
            ((C446500HWb) C443700HLh.LIZ.LJ()).LJFF = passData;
            z2 = false;
        }
        this.d = true;
        if (Utils.LIZLLL) {
            Utils.LJIIJJI(context);
        }
        final PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class);
        final int iLLIIII = pushOnlineSettings.LLIIII();
        PushCommonSupport.getInstance().getPushConfigurationService().runAfterInit(new Runnable() { // from class: X.0HWd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zLIZIZ;
                this.e.getClass();
                C0HTH.LIZ("WakeUpService", "onWakedUpInternal.runAfterInit executed");
                if (!ProfileManager.VERSION.equals(passData.f)) {
                    String strLJIIIZ = pushOnlineSettings.LJIIIZ();
                    this.e.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("apiStrategy from  pushOnlineSettings is  ");
                    sb2.append(iLLIIII);
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb2));
                    if (PushServiceManager.get().getPullExternalService().isUseNewApi(iLLIIII)) {
                        int i = iLLIIII;
                        PassData passData2 = passData;
                        zLIZIZ = C446510HWc.LIZIZ(strLJIIIZ, passData2.b, i, null, passData2.a);
                    } else {
                        zLIZIZ = true;
                    }
                    this.e.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("needRequestOldApi is  ");
                    sb3.append(zLIZIZ);
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb3));
                    if (zLIZIZ) {
                        ((C446500HWb) C443700HLh.LIZ.LJ()).LIZ(false);
                    }
                } else {
                    ((C446500HWb) C443700HLh.LIZ.LJ()).LIZ(z2);
                }
                PushServiceManager.get().getPushExternalService().triggerSignalReport("depths");
                ((C0HXE) C443700HLh.LIZ.LIZ()).LJJIIJZLJL(null);
                C446540HWf c446540HWf = this.e;
                synchronized (c446540HWf.f) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[callbackInitResult]mInitResultCallback size:");
                    sb4.append(((HashSet) c446540HWf.f).size());
                    C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb4));
                    Iterator it = ((HashSet) c446540HWf.f).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC447010HYa) it.next()).initSuccess();
                    }
                    ((HashSet) c446540HWf.f).clear();
                    c446540HWf.g = true;
                }
            }
        });
        C0HWX c0hwx2 = C443700HLh.LIZ;
        c0hwx2.LJIILL(context);
        ((C0HWL) c0hwx2.LJII()).LJIILIIL(wakeUpLog, z, jSONObject);
        PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onKeepAliveFrom(wakeUpLog.c, wakeUpLog.a, iLLIIII);
    }
}
