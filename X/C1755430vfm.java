package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEReverseCallback;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.runtime.VEEditorResManager;

/* renamed from: X.0vfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1755430vfm implements VECommonCallback {
    public final /* synthetic */ VEEditor LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ TEReverseCallback LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ VEEditorResManager LJI;
    public final /* synthetic */ InterfaceC1755670vgA LJII;

    @Override // com.ss.android.vesdk.VECommonCallback
    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(int i, int i2, float f, String str) {
        if (i != 4103) {
            if (i == 4105) {
                this.LJ.onProgressChanged(f * 0.5d);
            }
        } else {
            if (!this.LIZ.isValid()) {
                return;
            }
            if (this.LIZIZ) {
                TEVideoUtils.reverseAllIVideo(this.LIZJ, this.LIZLLL, this.LJ);
            } else {
                TEVideoUtils.reverseAllIVideoAndMuxAudio(this.LIZJ, this.LJFF, this.LIZLLL, this.LJ);
            }
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0vfl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.destroy();
                    C1755430vfm c1755430vfm = this.a;
                    VEEditorResManager vEEditorResManager = c1755430vfm.LJI;
                    vEEditorResManager.mVideoPaths = new String[]{c1755430vfm.LIZJ};
                    if (c1755430vfm.LIZIZ) {
                        vEEditorResManager.mReverseAudioPaths = new String[]{c1755430vfm.LJFF};
                    }
                    vEEditorResManager.mReverseVideoPath = new String[]{c1755430vfm.LIZLLL};
                    vEEditorResManager.mReverseDone = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reverse compileDone: needSeparateAudioPath = ");
                    sb.append(this.a.LIZIZ);
                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("reverse compileDone: mOriginalSoundTrackType = ");
                    sb2.append(this.a.LJI.mOriginalSoundTrackType);
                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                    InterfaceC1755670vgA interfaceC1755670vgA = this.a.LJII;
                    if (interfaceC1755670vgA != null) {
                        interfaceC1755670vgA.LIZIZ(0);
                    }
                }
            }));
        }
    }

    public C1755430vfm(VEEditor vEEditor, boolean z, String str, String str2, TEReverseCallback tEReverseCallback, String str3, VEEditorResManager vEEditorResManager, InterfaceC1755670vgA interfaceC1755670vgA) {
        this.LIZ = vEEditor;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = tEReverseCallback;
        this.LJFF = str3;
        this.LJI = vEEditorResManager;
        this.LJII = interfaceC1755670vgA;
    }
}
