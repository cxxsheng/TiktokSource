package X;

import Y.ACallableS112S0200000_16;
import Y.AContinuationS665S0100000_16;
import android.app.Application;
import android.graphics.Bitmap;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.tools.extract.DefaultFrameExtractor$buildExtractTask$1;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS0S1101200_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ret, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705360Ret implements InterfaceC691920QyJ {
    public static final int[] LJJIIZ = {360, 640};
    public final Application LIZ;
    public final String LIZIZ;
    public final IMediaController LIZJ;
    public int LIZLLL;
    public int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final InterfaceC704890Re8 LJII;
    public final C0R1H LJIIIIZZ;
    public final C705370Reu LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final int LJIILJJIL;
    public Function0<Integer> LJIILL;
    public Function0<Boolean> LJIILLIIL;
    public ExtractFramesModel LJIIZILJ;
    public volatile boolean LJIJ;
    public String LJIJI;
    public final C705370Reu LJIJJ;
    public InterfaceC705040ReN LJIJJLI;
    public String LJIL;
    public ScheduledExecutorService LJJ;
    public final AtomicBoolean LJJI;
    public long LJJIFFI;
    public String LJJII;
    public AbstractC691900QyH LJJIII;
    public final Lazy LJJIIJ;
    public final int LJJIIJZLJL;

    public final void LJII() {
        InterfaceC705040ReN interfaceC705040ReN = this.LJIJJLI;
        if (interfaceC705040ReN != null) {
            ((C704380RdJ) interfaceC705040ReN).LIZ.i1();
        }
        this.LJIJ = false;
    }

    public final boolean LJI() {
        InterfaceC705040ReN interfaceC705040ReN = this.LJIJJLI;
        if (interfaceC705040ReN != null) {
            ((C704380RdJ) interfaceC705040ReN).LIZ.h1();
        }
        if (!this.LJFF || this.LJIILLIIL.invoke().booleanValue()) {
            return false;
        }
        if (this.LJIJ && (this.LJJIII instanceof C691870QyE)) {
            return false;
        }
        this.LJIJ = true;
        String str = this.LJJII;
        if (str != null && str.length() != 0) {
            this.LJIJJ.LIZIZ = LIZJ(this.LJJII, this.LIZIZ, this.LJIJI);
        } else {
            this.LJIJJ.LIZLLL(this.LIZIZ, this.LJIJI);
        }
        ExtractFramesModel extractFramesModel = this.LJIIZILJ;
        String str2 = this.LJIJJ.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "getCurrentDir(...)");
        extractFramesModel.setExtractFramesDir(str2);
        this.LJIL = UUID.randomUUID().toString();
        if ((this.LJJIII instanceof C691870QyE) && this.LJIIZILJ.getFrameSize() > 0) {
            this.LJIIZILJ.clearAllFrames();
        }
        this.LJIIZILJ.addFrameSegment(new ArrayList<>());
        LIZIZ(0, new DefaultFrameExtractor$buildExtractTask$1(this, this.LJIIZILJ.getAllFrames().size()));
        return true;
    }

    public final void LIZ(List<String> pathList) {
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        if (pathList.isEmpty()) {
            return;
        }
        Task.callInBackground(new ACallableS112S0200000_16(this, pathList, 7)).continueWith(new AContinuationS665S0100000_16(this, 8), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJFF(Function1 onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        String strLIZJ = this.LJIJJ.LIZJ("upload_sticker_frame");
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "generatePhotoPath(...)");
        int[] iArrLIZLLL = LIZLLL(false);
        this.LIZJ.LJJIJLIJ(strLIZJ, iArrLIZLLL[0], iArrLIZLLL[1], true, Bitmap.CompressFormat.JPEG, new ALambdaS98S1200000_16(strLIZJ, (String) onResult, (Function1<? super String, Unit>) this, (C705360Ret) 25), false, -1);
    }

    public final int[] LIZLLL(boolean z) {
        int i;
        int i2;
        if (this.LJIILIIL) {
            int i3 = this.LJ;
            int i4 = this.LIZLLL;
            if (i3 > i4) {
                int i5 = this.LJIILJJIL;
                return new int[]{i5, (int) ((i3 / i4) * i5)};
            }
            float f = i4 / i3;
            int i6 = this.LJIILJJIL;
            return new int[]{(int) (f * i6), i6};
        }
        if (z) {
            int i7 = this.LJ;
            int i8 = this.LIZLLL;
            if (i7 > i8) {
                i2 = OpenOptimizeTakePhotoMaxW.OPTION_W;
            } else {
                i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
            if (i8 > 720) {
                return new int[]{i2, (int) ((i7 / i8) * i2)};
            }
            return new int[]{i8, i7};
        }
        int i9 = this.LJ;
        int i10 = this.LIZLLL;
        int[] iArr = LJJIIZ;
        if (i9 > i10) {
            i = iArr[0];
        } else {
            i = iArr[1];
        }
        return new int[]{i, (int) ((i9 / i10) * i)};
    }

    public final void LIZIZ(int i, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService = this.LJJ;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.LJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        }
        try {
            ScheduledExecutorService scheduledExecutorService2 = this.LJJ;
            Intrinsics.checkNotNull(scheduledExecutorService2);
            scheduledExecutorService2.schedule(runnable, i, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.def46", "exeta", "java/util/concurrent/RejectedExecutionException", ProfileManager.VERSION);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extract schedule failed: ");
            sb.append(e.getMessage());
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
    }

    public final String LIZJ(String str, String str2, String str3) {
        String strRelease;
        C705370Reu c705370Reu = this.LJIIIZ;
        if (c705370Reu == null || (strRelease = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c705370Reu.LIZ).getAbsolutePath()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ));
            sb.append("/shortvideo/draft/");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strRelease);
        String str4 = File.separator;
        sb2.append(str4);
        sb2.append(str2);
        sb2.append(str4);
        sb2.append(str3);
        String string = sb2.toString();
        if (!FileUtils.LIZJ(string)) {
            FileUtils.LJII(string, false);
        }
        return string;
    }

    public final void LJ(int i, long j, long j2, int i2, int i3, String str) {
        this.LIZJ.LJJIJLIJ(str, i, i2, false, Bitmap.CompressFormat.JPEG, new ALambdaS0S1101200_16(this, j, i3, str, j2, 1), false, this.LJIILL.invoke().intValue());
    }

    public C705360Ret(Application app2, String extractType, IMediaController mediaController, int i, int i2, boolean z, boolean z2, InterfaceC704890Re8 stickerConfiguration, C703880RcV cameraApiComponent, int i3, boolean z3, boolean z4, boolean z5, boolean z6, int i4) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(extractType, "extractType");
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        Intrinsics.checkNotNullParameter(stickerConfiguration, "stickerConfiguration");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.LIZ = app2;
        this.LIZIZ = extractType;
        this.LIZJ = mediaController;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = stickerConfiguration;
        this.LJIIIIZZ = cameraApiComponent;
        this.LJIIIZ = null;
        this.LJIIJ = z3;
        this.LJIIJJI = z4;
        this.LJIIL = z5;
        this.LJIILIIL = z6;
        this.LJIILJJIL = i4;
        this.LJIILL = AFLambdaS314S0000000_16.get$arr$(761);
        this.LJIILLIIL = AFLambdaS314S0000000_16.get$arr$(762);
        this.LJIIZILJ = new ExtractFramesModel(extractType);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJIJI = string;
        this.LJIJJ = new C705370Reu(app2);
        this.LJJI = new AtomicBoolean(false);
        this.LJJIII = new C691880QyF(i3);
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(470));
        this.LJJIIJZLJL = i3;
    }
}
