package X;

import android.os.Handler;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.liveffect.EffectWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ogq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630130Ogq implements C1IXZ {
    public final LiveStreamBuilder LIZ;
    public final Handler LIZIZ;
    public EffectWrapper LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public IFilterManager.ContourDataCallBack LJIIL;
    public IFilterManager.FindContourListener LJIILIIL;
    public IFilterManager.EffectMsgListener LJIILJJIL;
    public InterfaceC630330OhA LJIILL;
    public List<C630050Ogi> LJIILLIIL;
    public IFilterManager LJIIZILJ;
    public C630000Ogd LJIJ;
    public FilterVideoBufferPool.Recycle LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;

    public final boolean LJFF() {
        EffectWrapper effectWrapper = this.LIZJ;
        if (effectWrapper != null && effectWrapper.valid()) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogv
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "";
            public final /* synthetic */ String c = "";

            @Override // java.lang.Runnable
            public final void run() {
                int effect;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        effect = effectWrapper.setEffect(this.b);
                        if (effect == 0) {
                            return;
                        }
                    } else {
                        effect = -1;
                    }
                    this.a.LJIILL.onError(effect, this.c);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void resetFrameCostStatistics() {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iResetFrameCostStatistics;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iResetFrameCostStatistics = effectWrapper.resetFrameCostStatistics();
                        if (iResetFrameCostStatistics == 0) {
                            return;
                        }
                    } else {
                        iResetFrameCostStatistics = -1;
                    }
                    this.a.LJIILL.onError(iResetFrameCostStatistics, null);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final int LIZIZ() {
        final int[] iArr = {-1};
        ThreadUtils.invokeAtFrontUninterruptibly(this.LIZIZ, new Runnable() { // from class: X.0Oh9
            public CallbackRunnable _d_p;
            public final /* synthetic */ int c = 0;

            @Override // java.lang.Runnable
            public final void run() {
                int iResetEventTrackingData;
                if (this.a.LJFF()) {
                    int[] iArr2 = iArr;
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iResetEventTrackingData = effectWrapper.resetEventTrackingData(this.c);
                    } else {
                        iResetEventTrackingData = -1;
                    }
                    iArr2[0] = iResetEventTrackingData;
                }
            }
        });
        return iArr[0];
    }

    @Override // X.C1IXZ
    public final C630050Ogi createEffectTrack() {
        if (!LJFF()) {
            return null;
        }
        final C630050Ogi[] c630050OgiArr = new C630050Ogi[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.LIZIZ, new Runnable() { // from class: X.0Ogp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int mWidth;
                int mHeight;
                C630050Ogi[] c630050OgiArr2 = c630050OgiArr;
                C630130Ogq c630130Ogq = this;
                EffectWrapper effectWrapper = c630130Ogq.LIZJ;
                Handler handler = c630130Ogq.LIZIZ;
                if (effectWrapper != null) {
                    mWidth = effectWrapper.getMWidth();
                } else {
                    mWidth = 0;
                }
                EffectWrapper effectWrapper2 = this.LIZJ;
                if (effectWrapper2 != null) {
                    mHeight = effectWrapper2.getMHeight();
                } else {
                    mHeight = 0;
                }
                c630050OgiArr2[0] = new C630050Ogi(effectWrapper, handler, mWidth, mHeight);
                C630130Ogq c630130Ogq2 = this;
                if (c630130Ogq2.LJIILLIIL == null) {
                    c630130Ogq2.LJIILLIIL = new ArrayList();
                }
                List<C630050Ogi> list = this.LJIILLIIL;
                if (list != null) {
                    ((ArrayList) list).add(c630050OgiArr[0]);
                }
            }
        });
        return c630050OgiArr[0];
    }

    @Override // X.C1IXZ
    public final void enableMockFace(boolean z) {
        this.LIZLLL = z;
    }

    @Override // X.C1IXZ
    public final void LIZ(int i) {
        EffectWrapper effectWrapper;
        if (LJFF() && (effectWrapper = this.LIZJ) != null) {
            effectWrapper.setRenderCacheInt("enable_gputurbo", i);
        }
    }

    @Override // X.C1IXZ
    public final void LIZJ(final C1IXX c1ixx) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C630050Ogi> list = this.a.LJIILLIIL;
                if (list != null) {
                    C1IXX c1ixx2 = c1ixx;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ArrayList arrayList = (ArrayList) list;
                        if (arrayList.get(i) == c1ixx2) {
                            C630050Ogi c630050Ogi = (C630050Ogi) arrayList.get(i);
                            if (c630050Ogi != null) {
                                c630050Ogi.release();
                            }
                            arrayList.remove(i);
                        }
                    }
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void setEffect(final String str) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogu
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = false;
            public final /* synthetic */ String d = "";

            @Override // java.lang.Runnable
            public final void run() {
                int effect;
                if (this.a.LJFF()) {
                    C630130Ogq c630130Ogq = this.a;
                    c630130Ogq.LIZLLL = this.b;
                    EffectWrapper effectWrapper = c630130Ogq.LIZJ;
                    if (effectWrapper != null) {
                        effect = effectWrapper.setEffect(str);
                        if (effect == 0) {
                            return;
                        }
                    } else {
                        effect = -1;
                    }
                    this.a.LJIILL.onError(effect, this.d);
                }
            }
        });
    }

    public final void LIZLLL(int i) {
        this.LJFF |= 8;
        if (i >= 0 && i < this.LJI) {
            this.LJI = i;
        }
        this.LJI = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableExtData ");
        sb.append(8L);
        sb.append(" gop ");
        sb.append(i);
        AVLog.iod("LiveEffectManager", StringBuilderCache.release(sb));
    }

    @Override // X.C1IXZ
    public final void composerRemoveNodes(final String[] strArr, final int i) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogs
            public CallbackRunnable _d_p;
            public final /* synthetic */ String d = "";

            @Override // java.lang.Runnable
            public final void run() {
                int iComposerRemoveNodes;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iComposerRemoveNodes = effectWrapper.composerRemoveNodes(strArr, i);
                        if (iComposerRemoveNodes == 0) {
                            return;
                        }
                    } else {
                        iComposerRemoveNodes = -1;
                    }
                    this.a.LJIILL.onError(iComposerRemoveNodes, this.d);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void composerSetMode(final int i, final int i2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogy
            public CallbackRunnable _d_p;
            public final /* synthetic */ String d = "";

            @Override // java.lang.Runnable
            public final void run() {
                int iComposerSetMode;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iComposerSetMode = effectWrapper.composerSetMode(i, i2);
                        if (iComposerSetMode == 0) {
                            return;
                        }
                    } else {
                        iComposerSetMode = -1;
                    }
                    this.a.LJIILL.onError(iComposerSetMode, this.d);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void composerSetNodes(final String[] strArr, final int i) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogt
            public CallbackRunnable _d_p;
            public final /* synthetic */ String d = "";

            @Override // java.lang.Runnable
            public final void run() {
                int iComposerSetNodes;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iComposerSetNodes = effectWrapper.composerSetNodes(strArr, i);
                        if (iComposerSetNodes == 0) {
                            return;
                        }
                    } else {
                        iComposerSetNodes = -1;
                    }
                    this.a.LJIILL.onError(iComposerSetNodes, this.d);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processDoubleClickEvent(final float f, final float f2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processDoubleClickEvent(f, f2);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processLongPressEvent(final float f, final float f2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processLongPressEvent(f, f2);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processScaleEvent(final float f, final float f2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processScaleEvent(f, f2);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processTouchEvent(final float f, final float f2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processTouchEvent(f, f2);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void setCustomEffect(final String str, final String str2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogx
            public CallbackRunnable _d_p;
            public final /* synthetic */ String d = "";

            @Override // java.lang.Runnable
            public final void run() {
                int customEffect;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        customEffect = effectWrapper.setCustomEffect(str, str2);
                        if (customEffect == 0) {
                            return;
                        }
                    } else {
                        customEffect = -1;
                    }
                    this.a.LJIILL.onError(customEffect, this.d);
                }
            }
        });
    }

    public C630130Ogq(LiveCore.Builder builder, Handler mHandler) {
        Intrinsics.checkNotNullParameter(mHandler, "mHandler");
        this.LIZ = builder;
        this.LIZIZ = mHandler;
        this.LJIIIIZZ = 1;
        this.LJIIIZ = 2;
        this.LJIIJJI = true;
        this.LJIILL = new InterfaceC630330OhA() { // from class: X.0OgX
            @Override // X.InterfaceC630330OhA
            public final void onError(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Effect api return error: ");
                sb.append(i);
                sb.append(". Calling info: ");
                sb.append(str);
                AVLog.ioe("LiveEffectManager", StringBuilderCache.release(sb));
            }
        };
        this.LJIJJLI = true;
        if (builder != null && builder.hasEffectProcessor()) {
            builder.getContext();
            ThreadUtils.invokeAtFrontUninterruptibly(mHandler, new Runnable() { // from class: X.0OgW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strName;
                    String effectVersion = null;
                    this.a.LIZJ = new EffectWrapper(false);
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null && effectWrapper.valid()) {
                        C630130Ogq c630130Ogq = this.a;
                        boolean zIsEnableFindContour = c630130Ogq.LIZ.isEnableFindContour();
                        c630130Ogq.LJIIJJI = zIsEnableFindContour;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setEnableVpassEnableFindContour. enable = ");
                        sb.append(zIsEnableFindContour);
                        AVLog.ioi("LiveEffectManager", StringBuilderCache.release(sb));
                        C630130Ogq c630130Ogq2 = this.a;
                        boolean zIsEnableAlgorithmSyncer = c630130Ogq2.LIZ.isEnableAlgorithmSyncer();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setEnableAlgorithmSyncer : ");
                        sb2.append(zIsEnableAlgorithmSyncer);
                        AVLog.logKibana(4, "LiveEffectManager", StringBuilderCache.release(sb2), null);
                        EffectWrapper effectWrapper2 = c630130Ogq2.LIZJ;
                        if (effectWrapper2 != null) {
                            effectWrapper2.setEnableAlgorithmSyncer(zIsEnableAlgorithmSyncer);
                        }
                        C630130Ogq c630130Ogq3 = this.a;
                        int effectLogLevel = c630130Ogq3.LIZ.getEffectLogLevel();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("setEffectLogLevel : ");
                        sb3.append(effectLogLevel);
                        AVLog.logKibana(4, "LiveEffectManager", StringBuilderCache.release(sb3), null);
                        EffectWrapper effectWrapper3 = c630130Ogq3.LIZJ;
                        if (effectWrapper3 != null) {
                            effectWrapper3.setEffectLogLevel(effectLogLevel);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Using Effect info ");
                        EffectWrapper effectWrapper4 = this.a.LIZJ;
                        if (effectWrapper4 != null) {
                            strName = effectWrapper4.name();
                        } else {
                            strName = null;
                        }
                        sb4.append(strName);
                        sb4.append(' ');
                        EffectWrapper effectWrapper5 = this.a.LIZJ;
                        if (effectWrapper5 != null) {
                            effectVersion = effectWrapper5.getEffectVersion();
                        }
                        sb4.append(effectVersion);
                        ALogger.i("LiveEffectManager", StringBuilderCache.release(sb4));
                        return;
                    }
                    EffectWrapper effectWrapper6 = this.a.LIZJ;
                    if (effectWrapper6 != null) {
                        effectWrapper6.release();
                    }
                    this.a.LIZJ = null;
                }
            });
        }
    }

    public final int LJ(boolean z, String str) {
        EffectWrapper effectWrapper;
        if (!this.LJIIJJI) {
            return -2;
        }
        if (LJFF() && str != null && (effectWrapper = this.LIZJ) != null) {
            int iEnableFindContour = effectWrapper.enableFindContour(z, str);
            if (iEnableFindContour == 0) {
                this.LJIIJ = z;
                LIZLLL(this.LJIIIIZZ - 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enableFindContour. enable = ");
                sb.append(z);
                AVLog.ioi("LiveEffectManager", StringBuilderCache.release(sb));
            }
            return iEnableFindContour;
        }
        return -1;
    }

    @Override // X.C1IXZ
    public final void composerAppendNodesWithTags(final String[] strArr, final int i, final String[] strArr2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogr
            public CallbackRunnable _d_p;
            public final /* synthetic */ String e = "";

            @Override // java.lang.Runnable
            public final void run() {
                int iComposerAppendNodesWithTags;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iComposerAppendNodesWithTags = effectWrapper.composerAppendNodesWithTags(strArr, i, strArr2);
                        if (iComposerAppendNodesWithTags == 0) {
                            return;
                        }
                    } else {
                        iComposerAppendNodesWithTags = -1;
                    }
                    this.a.LJIILL.onError(iComposerAppendNodesWithTags, this.e);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processTouchDownEvent(final float f, final float f2, final int i) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processTouchDownEvent(f, f2, i);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processTouchUpEvent(final float f, final float f2, final int i) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processTouchUpEvent(f, f2, i);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void sendEffectMsg(final int i, final int i2, final int i3, final String str) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogw
            public CallbackRunnable _d_p;
            public final /* synthetic */ String f = "";

            @Override // java.lang.Runnable
            public final void run() {
                int iSendEffectMsg;
                if (this.a.LJFF()) {
                    EffectWrapper effectWrapper = this.a.LIZJ;
                    if (effectWrapper != null) {
                        iSendEffectMsg = effectWrapper.sendEffectMsg(i, i2, i3, str);
                        if (iSendEffectMsg == 0) {
                            return;
                        }
                    } else {
                        iSendEffectMsg = -1;
                    }
                    this.a.LJIILL.onError(iSendEffectMsg, this.f);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processPanEvent(final float f, final float f2, final float f3, final float f4, final float f5) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processPanEvent(f, f2, f3, f4, f5);
                }
            }
        });
    }

    @Override // X.C1IXZ
    public final void processTouchEventWithTouchType(final long j, final float f, final float f2, final float f3, final float f4, final int i, final int i2) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Oh7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper;
                if (this.a.LJFF() && (effectWrapper = this.a.LIZJ) != null) {
                    effectWrapper.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
                }
            }
        });
    }
}
