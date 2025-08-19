package com.bytedance.android.gamecp.business.download.recovery;

import X.C19545211Sd;
import X.C19547511Ta;
import X.C19547911Te;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DisasterRecoveryStrategy {
    public static final /* synthetic */ int LIZJ = 0;
    public final C19547911Te LIZ;
    public final Lazy LIZIZ;

    public DisasterRecoveryStrategy(C19547911Te config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(11));
    }

    public final C19547511Ta LIZIZ(C19545211Sd c19545211Sd) {
        C19547511Ta c19547511Ta = (C19547511Ta) ((Map) this.LIZIZ.getValue()).get(c19545211Sd.LJJJLL);
        if (c19547511Ta == null) {
            C19547511Ta c19547511Ta2 = new C19547511Ta(this.LIZ);
            ((Map) this.LIZIZ.getValue()).put(c19545211Sd.LJJJLL, c19547511Ta2);
            return c19547511Ta2;
        }
        return c19547511Ta;
    }

    public final void LIZ(final C19545211Sd c19545211Sd, C19547511Ta c19547511Ta) {
        GameCPLogger.LIZ("DisasterRecoveryManager", "标记已经执行");
        c19547511Ta.LIZIZ = true;
        c19547511Ta.LIZJ.clear();
        if (!TextUtils.isEmpty(this.LIZ.LJIIL())) {
            ToastUtil.LIZIZ(this.LIZ.LJIIL(), 0);
        }
        if (this.LIZ.LJIIJ() == 1) {
            DisasterRecoveryManager.LIZJ.post(new Runnable() { // from class: X.11Qv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final Context context = (Context) DisasterRecoveryManager.LIZIZ.getValue();
                    final C19545211Sd c19545211Sd2 = c19545211Sd;
                    if (C19540711Qk.LJII(c19545211Sd2)) {
                        GamePromoteDownloaderOpt gamePromoteDownloaderOpt = GamePromoteDownloaderOpt.LIZ;
                        if (c19545211Sd2 != null) {
                            GamePromoteDownloaderOpt.LIZ(context);
                            return;
                        }
                        return;
                    }
                    GamePromoteDownloaderOld gamePromoteDownloaderOld = GamePromoteDownloaderOld.LIZ;
                    if (!gamePromoteDownloaderOld.LIZJ(context, c19545211Sd2)) {
                        return;
                    }
                    Intrinsics.checkNotNull(c19545211Sd2);
                    final String str = c19545211Sd2.LJJLIIIJLLLLLLLZ;
                    if (str == null) {
                        str = "";
                    }
                    final C19545211Sd c19545211Sd3 = GamePromoteDownloaderOld.LJFF.get(str);
                    final ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap = GamePromoteDownloaderOld.LJ.get(str);
                    final ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ.get(str);
                    GamePromoteDownloaderOld.LIZLLL.put(str, new Runnable() { // from class: X.11Qw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IGameDownloadListener iGameDownloadListener;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap3 = concurrentHashMap;
                            if (concurrentHashMap3 != null) {
                                GamePromoteDownloaderOld.LJ.put(str, concurrentHashMap3);
                            }
                            C19545211Sd c19545211Sd4 = c19545211Sd3;
                            if (c19545211Sd4 != null) {
                                GamePromoteDownloaderOld.LJFF.put(str, c19545211Sd4);
                            }
                            ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap4 = concurrentHashMap2;
                            if (concurrentHashMap4 != null) {
                                GamePromoteDownloaderOld.LIZJ.put(str, concurrentHashMap4);
                            }
                            ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap5 = concurrentHashMap2;
                            if (concurrentHashMap5 != null && (iGameDownloadListener = concurrentHashMap5.get(c19545211Sd2.LJIJI)) != null) {
                                GamePromoteDownloaderOld.LIZ.LJ(context, c19545211Sd2, iGameDownloadListener, false);
                            } else {
                                GamePromoteDownloaderOld gamePromoteDownloaderOld2 = GamePromoteDownloaderOld.LIZ;
                                Context context2 = context;
                                Intrinsics.checkNotNull(context2);
                                gamePromoteDownloaderOld2.LJFF(context2, c19545211Sd2);
                            }
                            GamePromoteDownloaderOld.LIZ.LIZ(context, c19545211Sd2);
                        }
                    });
                    gamePromoteDownloaderOld.LIZIZ(context, c19545211Sd2);
                }
            });
        }
    }
}
