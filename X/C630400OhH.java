package X;

import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import com.bytedance.android.liveffect.EffectWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.utils.ThreadUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630400OhH implements InterfaceC630440OhL {
    public final LiveStreamBuilder LIZ;
    public final Handler LIZIZ;
    public EffectWrapper LIZJ;
    public int LIZLLL;
    public int LJ;
    public IRenderFilter LJFF;
    public C630390OhG LJI;

    @Override // X.InterfaceC630440OhL
    public final InterfaceC630350OhC getEffect() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC630440OhL
    public final void release() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.LIZIZ, new Runnable() { // from class: X.0OhM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EffectWrapper effectWrapper = this.a.LIZJ;
                if (effectWrapper != null) {
                    effectWrapper.release();
                }
                this.a.LIZJ = null;
            }
        });
        IRenderFilter iRenderFilter = this.LJFF;
        if (iRenderFilter != null) {
            iRenderFilter.release();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0OhG] */
    @Override // X.InterfaceC630440OhL
    public final void LIZ(final C630380OhF config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IRenderFilter.RenderFilterConfig renderFilterConfig = new IRenderFilter.RenderFilterConfig();
        renderFilterConfig.effectABInfo = config.LIZIZ;
        renderFilterConfig.effectPlatformConfig = config.LIZ;
        IRenderFilter iRenderFilter = this.LJFF;
        if (iRenderFilter != null) {
            iRenderFilter.init(renderFilterConfig);
        }
        IRenderFilter iRenderFilter2 = this.LJFF;
        if (iRenderFilter2 != null) {
            C630390OhG c630390OhG = this.LJI;
            C630390OhG c630390OhG2 = c630390OhG;
            if (c630390OhG == null) {
                ?? r0 = new IExternalEffectProcessor.IProcessorForRenderFilter(this) { // from class: X.0OhG
                    public final InterfaceC630440OhL LIZ;

                    @Override // com.ss.avframework.effect.IExternalEffectProcessor.IProcessorForRenderFilter
                    public final String getEffectVersion() {
                        String effectVersion;
                        InterfaceC630350OhC effect = this.LIZ.getEffect();
                        if (effect == null || (effectVersion = effect.getEffectVersion()) == null) {
                            return "";
                        }
                        return effectVersion;
                    }

                    @Override // com.ss.avframework.effect.IExternalEffectProcessor.IProcessorForRenderFilter
                    public final String name() {
                        String strName;
                        InterfaceC630350OhC effect = this.LIZ.getEffect();
                        if (effect == null || (strName = effect.name()) == null) {
                            return "";
                        }
                        return strName;
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "effectFilter");
                        this.LIZ = this;
                    }

                    @Override // com.ss.avframework.effect.IExternalEffectProcessor.IProcessorForRenderFilter
                    public final void setMixOutput(int i, int i2) {
                        this.LIZ.setSize(i, i2);
                    }

                    @Override // com.ss.avframework.effect.IExternalEffectProcessor.IProcessorForRenderFilter
                    public final void setRenderCacheString(String str, String str2) {
                        InterfaceC630350OhC effect = this.LIZ.getEffect();
                        if (effect != null) {
                            effect.setRenderCacheString(str, str2);
                        }
                    }

                    @Override // com.ss.avframework.effect.IExternalEffectProcessor.IProcessorForRenderFilter
                    public final int process(VideoFrame videoFrame, int i, int i2, int i3, long j, boolean z) {
                        return this.LIZ.LIZIZ(videoFrame, i, i2, j);
                    }
                };
                this.LJI = r0;
                c630390OhG2 = r0;
            }
            iRenderFilter2.setIProcessorForRenderFilter(c630390OhG2);
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.LIZIZ, new Runnable() { // from class: X.0OhI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveStreamBuilder liveStreamBuilder;
                EffectWrapper effectWrapper;
                EffectWrapper effectWrapper2;
                C630400OhH c630400OhH = this.a;
                if (c630400OhH.LIZJ == null && (liveStreamBuilder = c630400OhH.LIZ) != null) {
                    C630380OhF c630380OhF = config;
                    c630400OhH.LIZJ = new EffectWrapper(false);
                    Object effectResourceFinder = liveStreamBuilder.getEffectResourceFinder();
                    if (effectResourceFinder != null && (effectWrapper2 = c630400OhH.LIZJ) != null) {
                        effectWrapper2.setResourceFinder(effectResourceFinder);
                    }
                    Object assetManager = liveStreamBuilder.getAssetManager();
                    if ((assetManager instanceof AssetManager) && (effectWrapper = c630400OhH.LIZJ) != null) {
                        effectWrapper.setAssetManager((AssetManager) assetManager);
                    }
                    EffectWrapper effectWrapper3 = c630400OhH.LIZJ;
                    if (effectWrapper3 != null) {
                        effectWrapper3.setEffectABInfo(c630380OhF.LIZIZ, c630380OhF.LIZJ);
                    }
                    EffectWrapper effectWrapper4 = c630400OhH.LIZJ;
                    if (effectWrapper4 != null) {
                        effectWrapper4.insertEffectLicense(c630380OhF.LIZJ);
                    }
                    C630430OhK c630430OhK = new C630430OhK();
                    c630430OhK.LIZ = c630400OhH.LIZLLL;
                    c630430OhK.LIZIZ = c630400OhH.LJ;
                    String effectModePath = liveStreamBuilder.getEffectModePath();
                    String str = "";
                    if (effectModePath == null) {
                        effectModePath = "";
                    }
                    c630430OhK.LIZJ = effectModePath;
                    String str2 = Build.MODEL;
                    if (str2 != null) {
                        str = str2;
                    }
                    c630430OhK.LIZLLL = str;
                    c630430OhK.LJFF = true;
                    c630430OhK.LJI = liveStreamBuilder.isUseNewEffectEngine();
                    String str3 = c630380OhF.LIZ;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    c630430OhK.LJ = str3;
                    EffectWrapper effectWrapper5 = c630400OhH.LIZJ;
                    if (effectWrapper5 != null) {
                        effectWrapper5.init(c630430OhK);
                    }
                    EffectWrapper effectWrapper6 = c630400OhH.LIZJ;
                    if (effectWrapper6 != null) {
                        effectWrapper6.setEffectMsgListener(new IVideoEffectProcessor.EffectMsgListener() { // from class: X.0OhN
                            @Override // com.ss.avframework.effect.IVideoEffectProcessor.EffectMsgListener
                            public final void onMessageReceived(int i, int i2, int i3, String str4) {
                            }
                        });
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC630440OhL
    public final void setSize(int i, int i2) {
        this.LIZLLL = i;
        this.LJ = i2;
    }

    public C630400OhH(LiveCore.Builder builder, Handler mHandler) {
        Intrinsics.checkNotNullParameter(mHandler, "mHandler");
        this.LIZ = builder;
        this.LIZIZ = mHandler;
    }

    @Override // X.InterfaceC630440OhL
    public final int LIZIZ(VideoFrame videoFrame, int i, int i2, long j) {
        int rotatedWidth;
        int rotatedHeight;
        EffectWrapper effectWrapper = this.LIZJ;
        if (effectWrapper != null) {
            if (videoFrame != null) {
                rotatedWidth = videoFrame.getRotatedWidth();
                rotatedHeight = videoFrame.getRotatedHeight();
            } else {
                rotatedWidth = 0;
                rotatedHeight = 0;
            }
            return effectWrapper.process(i, rotatedWidth, rotatedHeight, i2, 0, j, false);
        }
        return -1;
    }
}
