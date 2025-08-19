package com.bytedance.android.gamecp.business.downloadview;

import O.O;
import X.C11R0;
import X.C11R2;
import X.C11RY;
import X.C11RZ;
import X.C11S7;
import X.C11SJ;
import X.C11SK;
import X.C11U6;
import X.C1296290jjE;
import X.C19545211Sd;
import X.C19546111Sm;
import X.C19603511g6;
import X.C19603611g7;
import X.C19603811g9;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.downloadview.hande.DownloadEventListenerWrapper;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameDownloadEngine implements C11SK {
    public final Context a;
    public final C11SJ b;
    public final Lazy c;
    public C19603611g7 d;
    public C19546111Sm e;
    public C19603811g9 f;
    public C19545211Sd g;
    public C11SK h;
    public final Lazy i;
    public final Lazy j;
    public final AtomicBoolean k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f5398m;
    public ProgressData n;
    public DownloadEventListenerWrapper o;
    public boolean p;
    public final Lazy q;
    public Disposable r;

    public final int LIZIZ() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void LIZ() {
        Integer num = this.l;
        if (num == null) {
            return;
        }
        C11SJ c11sj = this.b;
        Intrinsics.checkNotNull(num);
        c11sj.LIZ(num.intValue(), this.n, this.f5398m);
    }

    @Override // X.C11SK
    public final void m1() {
        this.l = -2;
        this.f5398m = null;
        this.n = null;
        LJIJJ(-2);
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.m1();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onCancel() {
        this.l = 4;
        this.f5398m = null;
        this.n = null;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.onCancel();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onReady() {
        this.l = 0;
        this.f5398m = null;
        this.n = null;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.onReady();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
        this.l = 7;
        this.f5398m = null;
        this.n = null;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.onUpdate();
        }
    }

    @Override // X.C11SK
    public final void u1() {
        this.l = -1;
        this.f5398m = null;
        this.n = null;
        LJIJJ(-1);
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.u1();
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [X.11S7] */
    public final void LIZJ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        if (this.k.get()) {
            LJ("initState binding complete");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initState downloadUIStyle is null ? ");
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("---downloadText is null ? ");
        if (this.e == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("---downloadButtonConfig is null ? ");
        if (this.f == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append("currentDownloadInfo is null ? ");
        if (this.g == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        sb.append(z4);
        LJ(StringBuilderCache.release(sb));
        if ((this.d == null || this.e == null) && this.f == null) {
            return;
        }
        ProgressData progressData = null;
        if (this.p && this.g == null) {
            this.b.LIZ(-3, null, null);
            return;
        }
        if (this.g != null && this.k.compareAndSet(false, true)) {
            C19545211Sd c19545211Sd = this.g;
            Intrinsics.checkNotNull(c19545211Sd);
            c19545211Sd.LJIJI = Integer.valueOf(LIZIZ());
            C19545211Sd c19545211Sd2 = this.g;
            Intrinsics.checkNotNull(c19545211Sd2);
            if (C11U6.LJII(c19545211Sd2.LJJJIL)) {
                C19545211Sd c19545211Sd3 = this.g;
                Intrinsics.checkNotNull(c19545211Sd3);
                if (!LIZLLL(c19545211Sd3)) {
                    C19545211Sd c19545211Sd4 = this.g;
                    Intrinsics.checkNotNull(c19545211Sd4);
                    if (this.l != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("new dispatch by defaultState ");
                        sb2.append(this.l);
                        GameCPLogger.LIZJ("download_status", StringBuilderCache.release(sb2));
                        LIZ();
                    } else {
                        String str = c19545211Sd4.LJJJLL;
                        String str2 = c19545211Sd4.LJJLIIIJLLLLLLLZ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        C11R2 c11r2LIZ = C11R0.LIZ(c19545211Sd4.LJJLIIIJILLIZJL, c19545211Sd4.LJJJIL, str, str2, c19545211Sd4.LJJLIIIJJIZ, c19545211Sd4.LJIJ, c19545211Sd4.LIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("new dispatch by getState ");
                        if (c11r2LIZ != null) {
                            num = c11r2LIZ.LIZ;
                        } else {
                            num = null;
                        }
                        sb3.append(num);
                        GameCPLogger.LIZJ("download_status", StringBuilderCache.release(sb3));
                        if (c11r2LIZ != null) {
                            num2 = c11r2LIZ.LIZ;
                        } else {
                            num2 = null;
                        }
                        this.l = num2;
                        if (c11r2LIZ != null) {
                            num3 = c11r2LIZ.LIZJ;
                        } else {
                            num3 = null;
                        }
                        this.f5398m = num3;
                        if (c11r2LIZ != null && (num4 = c11r2LIZ.LIZIZ) != null) {
                            progressData = new ProgressData(num4.intValue(), "0Kb/s", 0, "0Kb/s", num4.intValue(), 0L, 0L, 0.0f, "", "0", false);
                        }
                        this.n = progressData;
                        if (this.l == null) {
                            u1();
                        } else {
                            LIZ();
                        }
                    }
                    C19545211Sd c19545211Sd5 = this.g;
                    Intrinsics.checkNotNull(c19545211Sd5);
                    this.o = new DownloadEventListenerWrapper(this, c19545211Sd5);
                    C19545211Sd c19545211Sd6 = this.g;
                    Intrinsics.checkNotNull(c19545211Sd6);
                    final C11RZ c11rz = new C11RZ(c19545211Sd6.LJIIJ, this.o);
                    final C19545211Sd c19545211Sd7 = this.g;
                    Intrinsics.checkNotNull(c19545211Sd7);
                    ?? r3 = new C11RY(c11rz, c19545211Sd7) { // from class: X.11S7
                        public final C19545211Sd b;
                        public ProgressData c;
                        public boolean d;
                        public String e;

                        @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                        public final void onCancel() {
                            this.c = null;
                            super.onCancel();
                        }

                        @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                        public final void onReady() {
                            this.c = null;
                            super.onReady();
                        }

                        @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                        public final void LJIJJ(int i) {
                            super.LJIJJ(i);
                            if (i != 2) {
                                this.d = false;
                                this.e = "";
                            }
                        }

                        @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                        public final void LJJLIIIJJI(ProgressData progressData2) {
                            Intrinsics.checkNotNullParameter(progressData2, "progressData");
                            ProgressData progressDataLIZ = LIZ(progressData2);
                            this.c = progressDataLIZ;
                            super.LJJLIIIJJI(progressDataLIZ);
                        }

                        public final ProgressData LIZ(ProgressData progressData2) {
                            if (this.c != null) {
                                int progress = progressData2.getProgress();
                                ProgressData progressData3 = this.c;
                                Intrinsics.checkNotNull(progressData3);
                                int iMax = Math.max(progress, progressData3.getProgress());
                                int disguisedProgress = progressData2.getDisguisedProgress();
                                ProgressData progressData4 = this.c;
                                Intrinsics.checkNotNull(progressData4);
                                return new ProgressData(iMax, progressData2.getSpeed(), progressData2.getProgressTransformed(), progressData2.getSpeedTransformed(), Math.max(disguisedProgress, progressData4.getDisguisedProgress()), progressData2.getRealCurrentBytes(), progressData2.getTotalBytes(), progressData2.getLastRealSpeed(), "", progressData2.getDisguisedOptProgress(), false);
                            }
                            return progressData2;
                        }

                        @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                        public final void LJJLIIIIJ(ProgressData progressData2) {
                            boolean z5;
                            boolean z6;
                            Intrinsics.checkNotNullParameter(progressData2, "progressData");
                            ProgressData progressDataLIZ = LIZ(progressData2);
                            this.c = progressDataLIZ;
                            String str3 = "";
                            try {
                                C11S9 value = C11S6.LIZ.getValue();
                                long jCurrentTimeMillis = System.currentTimeMillis() - DownloadPauseManager.LIZJ;
                                if (UtilsKt.LIZIZ(this.b.LJJLIIIJLLLLLLLZ) && ((value.LIZIZ() == 1 || value.LIZIZ() == 2) && jCurrentTimeMillis <= value.LJ() && Intrinsics.areEqual(DownloadPauseManager.LIZLLL, "game_ad"))) {
                                    String strC = O.C("gamecp.key.DOWNLOAD_PAUSE_TEXT_SHOW_", this.b.LJJLIIIJLLLLLLLZ);
                                    if (C826890WPc.LIZIZ().getInt(strC, 0) == 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    GameCPLogger.LIZJ("download_pause_dialog", O.C("game_cp_service key =", strC, ", needShow=", Boolean.valueOf(z5), ", from = ", this.b.LJFF, ",clickFromPage=", DownloadPauseManager.LIZLLL));
                                    if (HostProxy.getHostService().getHostContext().isLocalTest() && value.LJI()) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z5 || z6) {
                                        String strLIZIZ = DownloadPauseManager.LIZIZ(Long.valueOf(this.b.LJLJJLL.LJIILIIL), progressDataLIZ, false);
                                        if (strLIZIZ.length() == 0) {
                                            strLIZIZ = C826900WPd.LJIIJ(R.string.__res_0x7f113524);
                                            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                                        }
                                        str3 = strLIZIZ;
                                        C826890WPc.LIZ().putInt(strC, 1).apply();
                                    }
                                    Objects.toString(progressDataLIZ);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.han21.fix13", "opau", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            if (!this.d || (str3.length() > 0 && !Intrinsics.areEqual(this.e, str3))) {
                                this.e = str3;
                            }
                            progressDataLIZ.setDownloadRedeemText(this.e);
                            super.LJJLIIIIJ(progressDataLIZ);
                            this.d = true;
                        }

                        {
                            Intrinsics.checkNotNullParameter(c19545211Sd7, "downloadInfo");
                            this.b = c19545211Sd7;
                            this.e = "";
                        }
                    };
                    LJ("initState subscribeDownloadListener");
                    this.r = Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (C11S7) r3, 15), 22), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 46), 22));
                    return;
                }
            }
            m1();
            LJ("initState onUnsupported");
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.LJIJJ(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LLJJ(int i) {
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.LLJJ(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void R(int i) {
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.R(i);
        }
    }

    public static boolean LIZLLL(C19545211Sd c19545211Sd) {
        if (!TextUtils.isEmpty(c19545211Sd.LJJJLL) && !TextUtils.isEmpty(c19545211Sd.LJIJ) && !TextUtils.isEmpty(c19545211Sd.LJJLIIIJLLLLLLLZ)) {
            return false;
        }
        return true;
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadEngine ");
        sb.append(str);
        C1296290jjE.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        this.l = 3;
        this.f5398m = null;
        this.n = null;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.LJJI(str);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        this.l = 2;
        this.f5398m = null;
        this.n = progressData;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.LJJLIIIIJ(progressData);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        this.l = 1;
        this.f5398m = null;
        this.n = progressData;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.LJJLIIIJJI(progressData);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        this.l = 5;
        this.f5398m = Integer.valueOf(i);
        this.n = null;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.onError(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        this.l = 6;
        this.f5398m = null;
        this.n = null;
        LIZ();
        C11SK c11sk = this.h;
        if (c11sk != null) {
            c11sk.onInstalled(installedFinishData);
        }
    }

    public final void LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadEngine ");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msg);
        sb2.append("---");
        sb2.append(C1296290jjE.LIZIZ());
        GameCPLogger.LIZIZ("DownloadComponent", StringBuilderCache.release(sb2));
    }

    public GameDownloadEngine(Context context, C19603511g6 downloadRender) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadRender, "downloadRender");
        this.a = context;
        this.b = downloadRender;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(3));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 64));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(51));
        this.k = new AtomicBoolean(false);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(65));
    }

    public final void LJI(C19545211Sd downloadInfo, C11R2 c11r2) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        if (this.g == null) {
            this.g = downloadInfo;
            ProgressData progressData = null;
            if (c11r2 != null) {
                num = c11r2.LIZ;
            } else {
                num = null;
            }
            this.l = num;
            if (c11r2 != null) {
                num2 = c11r2.LIZJ;
            } else {
                num2 = null;
            }
            this.f5398m = num2;
            if (c11r2 != null && c11r2.LIZIZ != null) {
                Integer num3 = c11r2.LIZIZ;
                Intrinsics.checkNotNull(num3);
                int iIntValue = num3.intValue();
                Integer num4 = c11r2.LIZIZ;
                Intrinsics.checkNotNull(num4);
                progressData = new ProgressData(iIntValue, "0Kb/s", 0, "0Kb/s", num4.intValue(), 0L, 0L, 0.0f, "", "0", false);
            }
            this.n = progressData;
            LIZJ();
        }
    }
}
