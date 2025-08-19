package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903230zWA implements InterfaceC1903220zW9 {
    public final /* synthetic */ C1903240zWB LIZ;
    public final /* synthetic */ C0R93 LIZIZ;

    @Override // X.InterfaceC1903220zW9
    public final void onFailed(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1903240zWB c1903240zWB = this.LIZ;
        c1903240zWB.b.LIZ.invoke(c1903240zWB.a.LJ.invoke());
        this.LIZIZ.LIZIZ(null, false);
        String str = this.LIZ.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LoadGeckoResourceTask] useBackup, onFailed: ");
        sb.append(errorMsg);
        C0RLB.LIZ(str, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1903220zW9
    public final void LIZ(C1355880lHL result) throws Throwable {
        String text;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = new C403310Fks(result.LIZ).LIZ;
        Throwable th = null;
        if (FileUtils.LIZJ(str)) {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            try {
                text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("geckoContent: ");
                sb.append(text);
                C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.aic.ge.cre42", "gres2con2", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th;
                }
            }
        } else {
            text = "";
        }
        if (text.length() == 0) {
            C1903240zWB c1903240zWB = this.LIZ;
            c1903240zWB.b.LIZ.invoke(c1903240zWB.a.LJ.invoke());
            this.LIZIZ.LIZIZ(null, false);
            C0RLB.LIZ(this.LIZ.c, "[LoadGeckoResourceTask] useBackup, onSuccess: content is empty");
            return;
        }
        this.LIZ.b.LIZ.invoke(text);
        this.LIZIZ.LIZIZ(null, false);
    }

    public C1903230zWA(C1903240zWB c1903240zWB, WaveNode.StartNodeCallback startNodeCallback) {
        this.LIZ = c1903240zWB;
        this.LIZIZ = startNodeCallback;
    }
}
