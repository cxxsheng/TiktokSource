package com.bytedance.android.gamecp.business.download;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C11QV;
import X.C1277650jFA;
import X.C19540711Qk;
import X.C19542011Qx;
import X.C19545211Sd;
import Y.AConsumerS126S0100000_39;
import Y.AOSubscribeS14S0001000_2;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.business.download.InstallTipsManager;
import com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS50S0001000_37;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadListManager {
    public static long LJ;
    public static int LJFF;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final C1277650jFA<C19545211Sd> LIZIZ = new C1277650jFA<>(new ArrayList());
    public static final CompositeDisposable LIZJ = new CompositeDisposable();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(35));
    public static long LJI = System.currentTimeMillis();

    public static C19545211Sd LIZIZ(String gameId) {
        C19545211Sd next;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Iterator<C19545211Sd> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LJIIJ, gameId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public static C19545211Sd LIZJ(String taskGroup) {
        C19545211Sd next;
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        Iterator<C19545211Sd> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LJJLIIIJLLLLLLLZ, taskGroup)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public static void LJ(C19545211Sd c19545211Sd) {
        HashMap map = new HashMap();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZLLL(map);
        map.putAll(c19545211Sd.LIZIZ);
        JSONObject jSONObject = new JSONObject();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (str.length() > 0 && value != null) {
                    jSONObject.put(str, value);
                }
            }
        }
        GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
        GamecpTracker.LJJII("download_progress", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dygame_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("current_download_progress", String.valueOf(LJFF)), TuplesKt.to("current_download_time", String.valueOf((System.currentTimeMillis() - LJ) / 1000))));
    }

    public static void LJFF(int i, C19545211Sd c19545211Sd) {
        Disposable disposableSubscribe;
        String str = c19545211Sd.LJII;
        int iIntValue = 0;
        if (str == null || str.length() <= 0) {
            str = "0";
        }
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
        String str2 = c19545211Sd.LJIIJ;
        String str3 = c19545211Sd.LJJJJZI;
        int i2 = c19545211Sd.LJIIL;
        if (i2 == 2) {
            i2 = 3;
        }
        String str4 = c19545211Sd.LJIIIIZZ;
        String str5 = c19545211Sd.LJIIZILJ;
        Integer num = c19545211Sd.LJJIZ;
        if (num != null) {
            iIntValue = num.intValue();
        }
        String str6 = c19545211Sd.LJIILJJIL;
        String str7 = "";
        if (str6 == null) {
            str6 = "";
        }
        String str8 = c19545211Sd.LJJJJIZL;
        if (str8 != null) {
            str7 = str8;
        }
        Observable<AbstractC19782212Lh<Object>> observableUpdateDownloadStatus = gamePromoteApi.updateDownloadStatus(str2, str3, str, i, 0, i2, str4, str5, iIntValue, str6, str7, c19545211Sd.LJJJJJ, c19545211Sd.LJJLIIIJJIZ);
        if (observableUpdateDownloadStatus != null && (disposableSubscribe = observableUpdateDownloadStatus.subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(84), 14), new AConsumerS126S0100000_39((Function1) new ALambdaS50S0001000_37(i, 0), 14))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, LIZJ);
        }
    }

    public static void LIZ(final Context context, C19545211Sd originInfo, boolean z) {
        int length;
        final C19545211Sd c19545211SdLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originInfo, "originInfo");
        if (!LIZ.get()) {
            return;
        }
        Iterator<C19545211Sd> it = LIZIZ.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            C19545211Sd next = it.next();
            C19545211Sd c19545211Sd = next;
            if (!TextUtils.isEmpty(c19545211Sd.LJJLIIIJLLLLLLLZ) && Intrinsics.areEqual(c19545211Sd.LJJLIIIJLLLLLLLZ, originInfo.LJJLIIIJLLLLLLLZ)) {
                if (next != null) {
                    return;
                }
            }
        }
        String str = originInfo.LJIJ;
        if (str != null) {
            length = str.length();
        }
        if (length == 0) {
            c19545211SdLJIIIZ = new C19545211Sd();
            c19545211SdLJIIIZ.LJJJJZ = originInfo.LJJJJZ;
            String str2 = originInfo.LJJJJZI;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c19545211SdLJIIIZ.LJJJJZI = str2;
            String str3 = originInfo.LJJJLIIL;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c19545211SdLJIIIZ.LJJJLIIL = str3;
            String str4 = originInfo.LJJJLL;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c19545211SdLJIIIZ.LJJJLL = str4;
            c19545211SdLJIIIZ.LJJLIIIJ = originInfo.LJJLIIIJ;
            c19545211SdLJIIIZ.LJJLIIIJILLIZJL = originInfo.LJJLIIIJILLIZJL;
            c19545211SdLJIIIZ.LJJLIIIJJIZ = originInfo.LJJLIIIJJIZ;
            c19545211SdLJIIIZ.LJJLIIIJL = originInfo.LJJLIIIJL;
            c19545211SdLJIIIZ.LJJLIIIJLJLI = originInfo.LJJLIIIJLJLI;
            c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ = originInfo.LJJLIIIJLLLLLLLZ;
            c19545211SdLJIIIZ.LJIJ = originInfo.LJIJ;
            c19545211SdLJIIIZ.LJJZZI = originInfo.LJJZZI;
            String str5 = originInfo.LJJJJIZL;
            Intrinsics.checkNotNullParameter(str5, "<set-?>");
            c19545211SdLJIIIZ.LJJJJIZL = str5;
        } else {
            try {
                DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                String str6 = originInfo.LJIJ;
                Intrinsics.checkNotNull(str6);
                c19545211SdLJIIIZ = DownloadInfoFactory.LJIIIZ(new JSONObject(str6));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow33", "clo1dowi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("status: ");
                sb.append(e.getMessage());
                GameCPLogger.LIZIZ("cloneDownloadInfo", StringBuilderCache.release(sb));
            }
            if (c19545211SdLJIIIZ == null) {
                c19545211SdLJIIIZ = originInfo;
            }
        }
        if (!Intrinsics.areEqual(c19545211SdLJIIIZ, originInfo)) {
            if (TextUtils.isEmpty(c19545211SdLJIIIZ.LJJJJIZL)) {
                String str7 = originInfo.LJJJJIZL;
                Intrinsics.checkNotNullParameter(str7, "<set-?>");
                c19545211SdLJIIIZ.LJJJJIZL = str7;
            }
            c19545211SdLJIIIZ.LJJZZIII = originInfo.LJJZZIII;
            c19545211SdLJIIIZ.LIZ.addAll(originInfo.LIZ);
            c19545211SdLJIIIZ.LJFF = originInfo.LJFF;
            c19545211SdLJIIIZ.LJII = originInfo.LJII;
            c19545211SdLJIIIZ.LJIIIIZZ = originInfo.LJIIIIZZ;
            c19545211SdLJIIIZ.LJIIIZ = originInfo.LJIIIZ;
            c19545211SdLJIIIZ.LJIIJ = originInfo.LJIIJ;
            c19545211SdLJIIIZ.LJIIJJI = originInfo.LJIIJJI;
            c19545211SdLJIIIZ.LJIJ = originInfo.LJIJ;
            c19545211SdLJIIIZ.LJJZZI = originInfo.LJJZZI;
            c19545211SdLJIIIZ.LJIIL = originInfo.LJIIL;
            c19545211SdLJIIIZ.LJIIZILJ = originInfo.LJIIZILJ;
            c19545211SdLJIIIZ.LJJJI = originInfo.LJJJI;
            c19545211SdLJIIIZ.LJIILIIL = originInfo.LJIILIIL;
            c19545211SdLJIIIZ.LJIJJ = originInfo.LJIJJ;
            c19545211SdLJIIIZ.LJIJJLI = originInfo.LJIJJLI;
            c19545211SdLJIIIZ.LJIILJJIL = originInfo.LJIILJJIL;
            c19545211SdLJIIIZ.LJJ = originInfo.LJJ;
            c19545211SdLJIIIZ.LJIL = originInfo.LJIL;
            c19545211SdLJIIIZ.LJLIIIL = originInfo.LJLIIIL;
            c19545211SdLJIIIZ.LJLIIL = originInfo.LJLIIL;
            c19545211SdLJIIIZ.LJLJI = originInfo.LJLJI;
            c19545211SdLJIIIZ.LJI = originInfo.LJI;
            c19545211SdLJIIIZ.LJJIJLIJ = originInfo.LJJIJLIJ;
            c19545211SdLJIIIZ.LJJI = originInfo.LJJI;
            c19545211SdLJIIIZ.LJIILLIIL = originInfo.LJIILLIIL;
            c19545211SdLJIIIZ.LJJIFFI = originInfo.LJJIFFI;
            c19545211SdLJIIIZ.LJJII = originInfo.LJJII;
            c19545211SdLJIIIZ.LJJIII = originInfo.LJJIII;
            c19545211SdLJIIIZ.LJJIIJ = originInfo.LJJIIJ;
            c19545211SdLJIIIZ.LJJIIJZLJL = originInfo.LJJIIJZLJL;
            c19545211SdLJIIIZ.LJJIIZ = originInfo.LJJIIZ;
            c19545211SdLJIIIZ.LJJIIZI = originInfo.LJJIIZI;
            String str8 = originInfo.LJJIJIIJI;
            Intrinsics.checkNotNullParameter(str8, "<set-?>");
            c19545211SdLJIIIZ.LJJIJIIJI = str8;
            c19545211SdLJIIIZ.LJJIJIIJIL = originInfo.LJJIJIIJIL;
            HashMap<String, String> map = originInfo.LIZIZ;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            c19545211SdLJIIIZ.LIZIZ = map;
            C19542011Qx c19542011Qx = c19545211SdLJIIIZ.LJLJJLL;
            C19542011Qx c19542011Qx2 = originInfo.LJLJJLL;
            c19542011Qx.LJIIL = c19542011Qx2.LJIIL;
            c19542011Qx.LJIILIIL = c19542011Qx2.LJIILIIL;
            HashMap<String, String> map2 = originInfo.LIZJ;
            Intrinsics.checkNotNullParameter(map2, "<set-?>");
            c19545211SdLJIIIZ.LIZJ = map2;
            c19545211SdLJIIIZ.LJJLIL = originInfo.LJJLIL;
            c19545211SdLJIIIZ.LJJLJ = originInfo.LJJLJ;
            c19545211SdLJIIIZ.LJJIZ = originInfo.LJJIZ;
            c19545211SdLJIIIZ.LJJJIL = originInfo.LJJJIL;
            c19545211SdLJIIIZ.LJJJJJ = originInfo.LJJJJJ;
            C19542011Qx c19542011Qx3 = c19545211SdLJIIIZ.LJLJJLL;
            C19542011Qx c19542011Qx4 = originInfo.LJLJJLL;
            c19542011Qx3.LIZIZ = c19542011Qx4.LIZIZ;
            c19542011Qx3.LJIIIIZZ = c19542011Qx4.LJIIIIZZ;
            c19542011Qx3.LJI = c19542011Qx4.LJI;
            String str9 = c19542011Qx4.LJII;
            Intrinsics.checkNotNullParameter(str9, "<set-?>");
            c19542011Qx3.LJII = str9;
            C19542011Qx c19542011Qx5 = c19545211SdLJIIIZ.LJLJJLL;
            C19542011Qx c19542011Qx6 = originInfo.LJLJJLL;
            c19542011Qx5.LJIIIZ = c19542011Qx6.LJIIIZ;
            c19542011Qx5.LJIIJ = c19542011Qx6.LJIIJ;
        }
        DownloadInfoFactory downloadInfoFactory2 = DownloadInfoFactory.LIZ;
        c19545211SdLJIIIZ.LJIJI = Integer.valueOf(DownloadInfoFactory.LJFF());
        C19540711Qk.LIZ.LJIIIZ(context, c19545211SdLJIIIZ, new C11QV() { // from class: X.11SQ
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJIJJ(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onCancel() throws JSONException {
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1007, 0, 0, null, 56);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onReady() throws JSONException {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ);
                sb2.append(' ');
                sb2.append(c19545211SdLJIIIZ.LJJZZIII);
                sb2.append(" onReady");
                GameCPLogger.LIZJ("DownloadClickResult", StringBuilderCache.release(sb2));
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1000, 0, 0, null, 56);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onUpdate() throws JSONException {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ);
                sb2.append(' ');
                sb2.append(c19545211SdLJIIIZ.LJJZZIII);
                sb2.append(" onUpdate");
                GameCPLogger.LIZJ("DownloadClickResult", StringBuilderCache.release(sb2));
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1006, 0, 0, null, 56);
            }

            @Override // X.C11QV
            public final void onDownloadStart() {
                C19545211Sd c19545211Sd2 = c19545211SdLJIIIZ;
                String str10 = c19545211Sd2.LJJLIIIJLLLLLLLZ;
                if (str10 == null) {
                    str10 = "";
                }
                String str11 = c19545211Sd2.LJJLIIIJJIZ;
                if (str11 == null) {
                    str11 = "";
                }
                DownloadInstallInfo installedAppInfo = ToolUtils.getInstalledAppInfo(str11, 0, "");
                if (!installedAppInfo.isInstall() && !installedAppInfo.isNeedUpgrade()) {
                    GameCPLogger.LIZJ("DownloadClickResult", "onDownloadEvent");
                    C11S0.LIZ(C11S0.LIZIZ.remove(str10), null, "download", null);
                } else {
                    GameCPLogger.LIZJ("DownloadClickResult", "onUpdateEvent");
                    C11S0.LIZ(C11S0.LIZIZ.remove(str10), null, "update", null);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ);
                sb2.append(' ');
                sb2.append(c19545211SdLJIIIZ.LJJZZIII);
                sb2.append(" onDownloadStart");
                GameCPLogger.LIZJ("DownloadClickResult", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) throws JSONException {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1002, 0, 0, null, 56);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void R(int i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInstallFailed failedCode:");
                sb2.append(i);
                GameCPLogger.LIZJ("DownloadListManager", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onError(int i) throws JSONException {
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1003, i, 0, null, 48);
                if (i == 1006) {
                    C11TO c11to = C11TO.LIZ;
                    C19545211Sd c19545211Sd2 = c19545211SdLJIIIZ;
                    c11to.getClass();
                    C11TO.LJI(c19545211Sd2, false);
                }
                C11TO c11to2 = C11TO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DownloadListManager onError: errorCode---");
                sb2.append(i);
                String strRelease = StringBuilderCache.release(sb2);
                c11to2.getClass();
                C11TO.LIZIZ(strRelease);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJI(String str10) throws JSONException {
                Set<String> set;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ);
                sb2.append(' ');
                sb2.append(c19545211SdLJIIIZ.LJJZZIII);
                sb2.append(" downloadFinish");
                GameCPLogger.LIZJ("DownloadClickResult", StringBuilderCache.release(sb2));
                C19545211Sd c19545211Sd2 = c19545211SdLJIIIZ;
                long j = c19545211Sd2.LJL | 2;
                c19545211Sd2.LJL = j;
                if ((1 & j) > 0) {
                    c19545211Sd2.LJL = j & (-2);
                    String str11 = c19545211Sd2.LJIIJ;
                    if (str11 != null && str11.length() > 0) {
                        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                        C19616511iC c19616511iC = C19616311iA.h;
                        Set<String> set2 = c19616511iC.LIZ().b;
                        if (set2 != null) {
                            set2.remove(str11);
                        }
                        Set<String> set3 = c19616511iC.LIZ().c;
                        if (set3 != null && !set3.contains(str11) && (set = c19616511iC.LIZ().c) != null) {
                            set.add(str11);
                        }
                    }
                    AtomicBoolean atomicBoolean2 = DownloadListManager.LIZ;
                    DownloadListManager.LJFF(1, c19545211SdLJIIIZ);
                    SharedPreferences.Editor editorLIZ = C826890WPc.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("live.pref.PREF_INSTALL_UPLOAD_");
                    sb3.append(c19545211SdLJIIIZ.LJIIJ);
                    editorLIZ.putInt(StringBuilderCache.release(sb3), 1).apply();
                    DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1004, 0, 0, str10, 24);
                    C19545211Sd c19545211Sd3 = c19545211SdLJIIIZ;
                    DownloadListManager.LJFF = 100;
                    if (DownloadListManager.LJ != 0) {
                        DownloadListManager.LJ(c19545211Sd3);
                        DownloadListManager.LJ = 0L;
                        DownloadListManager.LJFF = 0;
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIJJI(ProgressData progressData) throws JSONException {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C19545211Sd c19545211Sd2 = c19545211SdLJIIIZ;
                c19545211Sd2.LJL = 3L;
                String str10 = c19545211Sd2.LJIIJ;
                if (str10 != null && str10.length() > 0) {
                    AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                    C19616311iA c19616311iALIZ = C19616311iA.h.LIZ();
                    Set<String> set = c19616311iALIZ.b;
                    if (set != null && !set.contains(str10)) {
                        c19616311iALIZ.b.add(str10);
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19545211Sd c19545211Sd3 = c19545211SdLJIIIZ;
                if (jCurrentTimeMillis - c19545211Sd3.LJLJJLL.LJIILJJIL > 2000) {
                    AtomicBoolean atomicBoolean2 = DownloadListManager.LIZ;
                    DownloadListManager.LIZLLL(context, c19545211Sd3, 1008, 0, progressData.getProgress(), null, 40);
                    c19545211SdLJIIIZ.LJLJJLL.LJIILJJIL = jCurrentTimeMillis;
                }
                AtomicBoolean atomicBoolean3 = DownloadListManager.LIZ;
                C19545211Sd c19545211Sd4 = c19545211SdLJIIIZ;
                int iLJI = C11U6.LJI(progressData);
                if (DownloadListManager.LJ == 0) {
                    DownloadListManager.LJ = System.currentTimeMillis();
                }
                AnonymousClass1208.LIZ(Observable.create(new AOSubscribeS14S0001000_2(iLJI, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c19545211Sd4, 27), 14)), DownloadListManager.LIZJ);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LLJJ(int i) {
                Long roomId;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onJumpInstall jumpSource:");
                sb2.append(i);
                GameCPLogger.LIZJ("DownloadListManager", StringBuilderCache.release(sb2));
                C11S0 c11s0 = C11S0.LIZ;
                String str10 = c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ;
                if (str10 == null) {
                    str10 = "";
                }
                c11s0.onJumpInstallEvent(str10, i);
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                InstallTipsManager installTipsManager = (InstallTipsManager) DownloadListManager.LIZLLL.getValue();
                Context context2 = context;
                String str11 = c19545211SdLJIIIZ.LJIIJ;
                installTipsManager.getClass();
                if (!TextUtils.isEmpty(str11)) {
                    installTipsManager.a = context2;
                    Lifecycle lifecycleLIZ = installTipsManager.LIZ();
                    if (lifecycleLIZ != null) {
                        lifecycleLIZ.removeObserver(installTipsManager);
                    }
                    Lifecycle lifecycleLIZ2 = installTipsManager.LIZ();
                    if (lifecycleLIZ2 != null) {
                        lifecycleLIZ2.addObserver(installTipsManager);
                    }
                    if (C1884340z1h.LIZ.getValue().LIZJ()) {
                        Set<String> stringSet = ((Keva) installTipsManager.c.getValue()).getStringSet("gamecp.install_fail_tips_new", new LinkedHashSet());
                        if (!stringSet.contains(str11)) {
                            stringSet.add(str11);
                            ((Keva) installTipsManager.c.getValue()).storeStringSet("gamecp.install_fail_tips_new", stringSet);
                            String str12 = installTipsManager.b;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("下载未安装的游戏列表:");
                            sb3.append(stringSet);
                            C1EWE.LIZIZ(4, str12, StringBuilderCache.release(sb3));
                        }
                    } else {
                        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                        if (roomLIZJ != null) {
                            roomId = roomLIZJ.getRoomId();
                        } else {
                            roomId = null;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SharedPreferences.Editor editorLIZ = C826890WPc.LIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(roomId);
                        sb4.append('_');
                        sb4.append(str11);
                        sb4.append('_');
                        sb4.append(jCurrentTimeMillis);
                        editorLIZ.putString("gamecp.install_fail_tips", StringBuilderCache.release(sb4)).apply();
                    }
                }
                InstallGuideFloatWindowManager.LIZ.getClass();
                InstallGuideFloatWindowManager.LJI();
                C11TO c11to = C11TO.LIZ;
                C19545211Sd downloadInfo = c19545211SdLJIIIZ;
                c11to.getClass();
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                C11TO.LIZJ = downloadInfo;
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onInstalled(InstalledFinishData installedFinishData) throws JSONException {
                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                if (installedFinishData.isOtherChannelInstalled()) {
                    GameCPLogger.LIZ("DownloadListManager", "安装完成来源为其他渠道，不上报");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19545211SdLJIIIZ.LJJLIIIJLLLLLLLZ);
                sb2.append(' ');
                sb2.append(c19545211SdLJIIIZ.LJJZZIII);
                sb2.append(" onInstalled");
                GameCPLogger.LIZJ("DownloadClickResult", StringBuilderCache.release(sb2));
                C19545211Sd c19545211Sd2 = c19545211SdLJIIIZ;
                long j = c19545211Sd2.LJL;
                if ((2 & j) > 0) {
                    c19545211Sd2.LJL = j & (-3);
                    AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                    DownloadListManager.LJFF(2, c19545211Sd2);
                    SharedPreferences.Editor editorLIZ = C826890WPc.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("live.pref.PREF_INSTALL_UPLOAD_");
                    sb3.append(c19545211SdLJIIIZ.LJIIJ);
                    editorLIZ.remove(StringBuilderCache.release(sb3)).apply();
                    DownloadListManager.LIZLLL(context, c19545211SdLJIIIZ, 1005, 0, 0, null, 56);
                }
                AtomicBoolean atomicBoolean2 = DownloadListManager.LIZ;
                InstallTipsManager installTipsManager = (InstallTipsManager) DownloadListManager.LIZLLL.getValue();
                String str10 = c19545211SdLJIIIZ.LJIIJ;
                installTipsManager.getClass();
                if (str10 != null && str10.length() != 0 && C1884340z1h.LIZ.getValue().LIZJ()) {
                    Set<String> stringSet = ((Keva) installTipsManager.c.getValue()).getStringSet("gamecp.install_fail_tips_new", new LinkedHashSet());
                    String str11 = installTipsManager.b;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("安装完成的游戏：");
                    sb4.append(str10);
                    sb4.append(" 移除前->列表:");
                    sb4.append(stringSet);
                    C1EWE.LIZIZ(4, str11, StringBuilderCache.release(sb4));
                    if (stringSet.contains(str10)) {
                        boolean zRemove = stringSet.remove(str10);
                        ((Keva) installTipsManager.c.getValue()).storeStringSet("gamecp.install_fail_tips_new", stringSet);
                        String str12 = installTipsManager.b;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("安装完成的游戏：");
                        sb5.append(str10);
                        sb5.append(" 移除结果：");
                        sb5.append(zRemove);
                        sb5.append(" ,移除后->列表:");
                        sb5.append(stringSet);
                        C1EWE.LIZIZ(4, str12, StringBuilderCache.release(sb5));
                    }
                }
            }
        }, !z);
        LIZIZ.add(c19545211SdLJIIIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r11, X.C19545211Sd r12, int r13, int r14, int r15, java.lang.String r16, int r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadListManager.LIZLLL(android.content.Context, X.11Sd, int, int, int, java.lang.String, int):void");
    }
}
