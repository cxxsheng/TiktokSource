package X;

import O.O;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0njt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450460njt {
    public final C17NH LIZ;
    public WeakReference<FragmentActivity> LIZIZ;
    public InterfaceC1450570nk4 LIZJ;
    public final TransmitHandler LIZLLL;
    public final ArrayList<Fragment> LJ;
    public final C1450500njx LJFF;
    public final C1450490njw LJI;
    public final C1450480njv LJII;

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0njv] */
    public C1450460njt(LiveMode type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AudioAndVideoPermissionMonitor_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJ = new ArrayList<>();
        C1450500njx value = LiveInfraSettingKeys.LIVE_AV_PRIVACY_COVER_PAGE_AUTO_CLOSE.getValue();
        this.LJFF = value;
        if (Intrinsics.areEqual(type.getSceneName(), "audio")) {
            this.LJI = value.LIZ();
        } else if (Intrinsics.areEqual(type.getSceneName(), UGCMonitor.TYPE_VIDEO)) {
            this.LJI = value.LJFF();
        } else {
            this.LJI = value.LIZLLL();
        }
        this.LJII = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0njv
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) throws JSONException {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioAndVideoPermissionMonitor,fragment:");
                sb.append(f.getClass().getName());
                sb.append(',');
                sb.append(f.getTag());
                sb.append(" detached");
                ALogger.i("AudioAndVideoPrivacy", StringBuilderCache.release(sb));
                if (this.a.LJ.contains(f)) {
                    this.a.LJ.remove(f);
                    if (this.a.LJ.isEmpty()) {
                        this.a.LIZJ(f, null, false);
                        this.a.LIZIZ(false);
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm, final Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentResumed(fm, f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioAndVideoPermissionMonitor,fragment:");
                sb.append(f.getClass().getName());
                sb.append(",fragment tag:");
                sb.append(f.getTag());
                sb.append(" resumed");
                ALogger.i("AudioAndVideoPrivacy", StringBuilderCache.release(sb));
                if (this.a.LJ.contains(f)) {
                    return;
                }
                final C1450460njt c1450460njt = this.a;
                c1450460njt.LIZLLL.post(new Runnable() { // from class: X.0nju
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:16:0x003b A[PHI: r7
                      0x003b: PHI (r7v5 java.lang.String) = (r7v3 java.lang.String), (r7v2 java.lang.String) binds: [B:15:0x0039, B:7:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 410
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1450470nju.run():void");
                    }
                });
            }
        };
    }

    public final boolean LIZ(Fragment fragment) {
        Object objCreateFailure;
        JsonElement jsonElement;
        String path;
        C1450490njw c1450490njw;
        List<String> listLIZIZ;
        List<String> listLIZ;
        String tag = fragment.getTag();
        C1450490njw c1450490njw2 = this.LJI;
        if (c1450490njw2 != null && (listLIZ = c1450490njw2.LIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZ, tag)) {
            return true;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            String string = arguments.getString("url");
            Object obj = arguments.get("hybrid_pop_vo");
            if (obj != null) {
                try {
                    JsonObject asJsonObject = GsonHelper.get().toJsonTree(obj).getAsJsonObject().getAsJsonObject("common_hybrid_param");
                    if (asJsonObject != null && (jsonElement = asJsonObject.get("url")) != null) {
                        string = jsonElement.getAsString();
                    } else {
                        string = null;
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.im.aud21", "chisinblali", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            ALogger.i("AudioAndVideoPrivacy", O.C("AudioAndVideoPermissionMonitor,url=", string, " should detect"));
            if (string != null && string.length() != 0 && (path = Uri.parse(string).getPath()) != null && path.length() != 0 && (c1450490njw = this.LJI) != null && (listLIZIZ = c1450490njw.LIZIZ()) != null && listLIZIZ.contains(path)) {
                ALogger.i("AudioAndVideoPrivacy", O.C("AudioAndVideoPermissionMonitor,path=", path, " should detect"));
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ(boolean z) {
        InterfaceC1450570nk4 interfaceC1450570nk4;
        if (this.LJFF.LIZIZ() && (interfaceC1450570nk4 = this.LIZJ) != null) {
            C1450390njm c1450390njm = ((C1450540nk1) interfaceC1450570nk4).LIZ;
            Boolean boolValueOf = Boolean.valueOf(z);
            c1450390njm.getClass();
            if (boolValueOf.booleanValue()) {
                if (C1408890meq.LIZ()) {
                    InteractGameContext.o.getClass();
                    if (InteractGameContext.Companion.LIZ() && ((C1450070njG) c1450390njm.j).vG() != null && !c1450390njm.d) {
                        ((C1450070njG) c1450390njm.j).vG().pause("enter foreground");
                        c1450390njm.r = true;
                        C1450510njy.LIZ("AudioAndVideoPermissionMonitor,LiveStreamManager can pause");
                        return;
                    }
                    return;
                }
                return;
            }
            if (!c1450390njm.r) {
                return;
            }
            c1450390njm.r = false;
            if (((C1450070njG) c1450390njm.j).vG() == null || c1450390njm.d) {
                return;
            }
            InterfaceC639450Ovs interfaceC639450OvsVG = ((C1450070njG) c1450390njm.j).vG();
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450OvsVG)) {
                Object[] objArr = {"enter foreground"};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450OvsVG, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(1374995708);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450OvsVG, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450OvsVG.resume("enter foreground");
        }
    }

    public final void LIZJ(Fragment fragment, String str, boolean z) throws JSONException {
        Boolean boolValueOf;
        boolean zLIZ;
        if (!this.LJFF.LJ()) {
            ALogger.i("AudioAndVideoPrivacy", "AudioAndVideoPermissionMonitor,report disabled");
            return;
        }
        InterfaceC1450570nk4 interfaceC1450570nk4 = this.LIZJ;
        if (interfaceC1450570nk4 != null) {
            C1450390njm c1450390njm = ((C1450540nk1) interfaceC1450570nk4).LIZ;
            if (((C1450070njG) c1450390njm.j).vG() != null && ((C1450070njG) c1450390njm.j).vG().getStatus() != null) {
                zLIZ = ((C1450070njG) c1450390njm.j).vG().getStatus().LIZ();
            } else {
                zLIZ = false;
            }
            boolValueOf = Boolean.valueOf(zLIZ);
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioAndVideoPermissionMonitor,meet detect rule,fragment=");
        sb.append(fragment);
        sb.append(",newPageIsShowed=");
        sb.append(z);
        sb.append(",isRunning=");
        sb.append(boolValueOf);
        ALogger.i("AudioAndVideoPrivacy", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", fragment.getTag());
        jSONObject.put("name", fragment.getClass().getSimpleName());
        if (str != null && str.length() != 0) {
            jSONObject.put("url", str);
        }
        jSONObject.put("isRunning", boolValueOf);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("fragment_hash", fragment.hashCode());
        if (z) {
            LiveTracingMonitor.LJII("ttlive_av_check_full_screen_fragment_show", jSONObject, null, jSONObject2);
        } else {
            LiveTracingMonitor.LJII("ttlive_av_check_full_screen_fragment_hide", jSONObject, null, jSONObject2);
        }
    }
}
