package com.bytedance.android.gamecp.business.orderdownload.order.impl;

import X.C11MF;
import X.C11UL;
import X.C11UM;
import X.InterfaceC19539211Pv;
import android.content.SharedPreferences;
import com.bytedance.android.gamecp.business.orderdownload.order.cache.GameOrderTriggerDownloadRecordCacheImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GlobalGameOrderDownloadCompleteListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GlobalGameOrderDownloadCompleteListener implements InterfaceC19539211Pv {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(139));

    @Override // X.InterfaceC19539211Pv
    public final void LIZ(C11UM downloadMode) {
        Intrinsics.checkNotNullParameter(downloadMode, "downloadMode");
    }

    @Override // X.InterfaceC19539211Pv
    public final void LIZJ(DownloadInfo downloadInfo, BaseException baseException) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
    }

    @Override // X.InterfaceC19539211Pv
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    @Override // X.InterfaceC19539211Pv
    public final void LIZIZ(DownloadInfo downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        LIZLLL(downloadInfo);
    }

    @Override // X.InterfaceC19539211Pv
    public final void onCanceled(DownloadInfo downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        LIZLLL(downloadInfo);
    }

    public final void LIZLLL(final DownloadInfo downloadInfo) {
        try {
            C11UL c11ul = C11MF.LIZ;
            Runnable runnable = new Runnable() { // from class: X.11MD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strOptString;
                    JSONObject extra;
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 != null) {
                        GlobalGameOrderDownloadCompleteListener globalGameOrderDownloadCompleteListener = this;
                        globalGameOrderDownloadCompleteListener.getClass();
                        C11UM c11umLIZLLL = C11MF.LIZ.LIZLLL(downloadInfo2.getPackageName());
                        if (c11umLIZLLL != null && (extra = c11umLIZLLL.getExtra()) != null) {
                            strOptString = extra.optString("unified_game_id");
                        } else {
                            strOptString = null;
                        }
                        synchronized (globalGameOrderDownloadCompleteListener.LIZ.getValue()) {
                            if (strOptString != null) {
                                if (strOptString.length() != 0 && C19533811Nt.LJI()) {
                                    try {
                                        Set<String> set = GameOrderTriggerDownloadRecordCacheImpl.LIZJ;
                                        set.remove(strOptString);
                                        ((SharedPreferences) GameOrderTriggerDownloadRecordCacheImpl.LIZIZ.getValue()).edit().putString("game_ids", C11ME.LIZ(set)).apply();
                                        C11LO.LIZ("TriggerDownloadCache", "clear:key:" + strOptString + " after:" + set);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ca.GameOrderTriggerDownloadRecordCacheImpl", "cle", "java/lang/Exception", ProfileManager.VERSION);
                                        C11LO.LIZIZ("TriggerDownloadCache", "clear sp ", e);
                                    }
                                }
                            }
                        }
                    }
                }
            };
            c11ul.getClass();
            runnable.run();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.im.GlobalGameOrderDownloadCompleteListener", "clegaid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
