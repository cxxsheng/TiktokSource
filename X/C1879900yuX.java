package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0yuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879900yuX {
    public static TarotPipelineProcessor LIZ(TarotProcessorScene tarotProcessorScene, final CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(tarotProcessorScene, "tarotProcessorScene");
        Intrinsics.checkNotNullParameter(scope, "scope");
        switch (C0REN.LIZ[tarotProcessorScene.ordinal()]) {
            case 1:
                return new SyncProcessor<C1879630yu6>(scope) { // from class: X.0yuW
                    public final String LJ;

                    @Override // X.InterfaceC376410Eia
                    public final TarotProcessorScene LIZ() {
                        return TarotProcessorScene.VideoToImageProcessorScene;
                    }

                    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
                    public final Unit LJ(C1880290yvA c1880290yvA) {
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        this.LJ = TarotProcessorScene.VideoToImageProcessorScene.getScene();
                    }

                    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
                    public final Object LIZLLL(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, InterfaceC376400EiZ<C1879630yu6> interfaceC376400EiZ, Continuation<? super C1879630yu6> continuation) {
                        C1879630yu6 c1879630yu62 = c1879630yu6;
                        if (c1879630yu62 != null) {
                            C1880570yvc c1880570yvc = c1880290yvA.LIZ;
                            if (!c1879630yu62.LIZIZ.LJIIL && r1.LJFF <= 1000) {
                                LIZIZ().LIZJ(c1880290yvA);
                                try {
                                    C756160Ted c756160Ted = c1879630yu62.LIZIZ;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Uri uriLIZ = C683030Qjy.LIZ(c1880570yvc, c756160Ted, c1880220yv3.LIZ);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("video2Image time = ");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    C1879660yu9.LIZ("shortVideo2Image", StringBuilderCache.release(sb));
                                    if (uriLIZ != null) {
                                        c1879630yu62.LIZLLL().LJIIJJI = uriLIZ;
                                        C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(c1880220yv3.LIZIZ, uriLIZ, false, null);
                                        if (c756160TedLIZJ != null) {
                                            c1879630yu62.LJI().LIZ(C421990GZu.LIZ(uriLIZ), c756160TedLIZJ);
                                            c1879630yu62.LJI().LIZJ = PageSessionHandleDelay.DEFAULT;
                                        }
                                        LIZIZ().LIZLLL(c1880290yvA);
                                        InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                                        if (interfaceC1880350yvG != null) {
                                            interfaceC1880350yvG.LIZ(c1880220yv3, this.LJ);
                                        }
                                        C754690TcG.LIZIZ(new ALambdaS562S0200000_37(c1880220yv3, c1879630yu62, 96));
                                        return c1879630yu62;
                                    }
                                    IllegalStateException illegalStateException = new IllegalStateException("shortVideo2Image error");
                                    InterfaceC1880350yvG interfaceC1880350yvG2 = c1880220yv3.LJFF;
                                    if (interfaceC1880350yvG2 != null) {
                                        interfaceC1880350yvG2.LIZLLL(c1880220yv3, this.LJ, illegalStateException);
                                        return c1879630yu62;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.processors.VideoToImageProcessor", "doSyncAfter", "java/lang/Exception", ProfileManager.VERSION);
                                    LIZIZ().LIZIZ(c1880290yvA, e);
                                    InterfaceC1880350yvG interfaceC1880350yvG3 = c1880220yv3.LJFF;
                                    if (interfaceC1880350yvG3 != null) {
                                        interfaceC1880350yvG3.LIZLLL(c1880220yv3, this.LJ, e);
                                        return c1879630yu62;
                                    }
                                }
                            } else {
                                InterfaceC1880350yvG interfaceC1880350yvG4 = c1880220yv3.LJFF;
                                if (interfaceC1880350yvG4 != null) {
                                    interfaceC1880350yvG4.LIZIZ(c1880220yv3, this.LJ);
                                }
                            }
                        }
                        return c1879630yu62;
                    }
                };
            case 2:
                return new AsyncProcessor<C1879630yu6>(scope) { // from class: X.0yuU
                    public final String LJ;

                    @Override // X.InterfaceC376410Eia
                    public final TarotProcessorScene LIZ() {
                        return TarotProcessorScene.MetaDataPreloadProcessorScene;
                    }

                    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
                    public final CoroutineDispatcher LJ() {
                        return ExecutorsKt.from(DefaultSchedules.LIZJ());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        this.LJ = TarotProcessorScene.MetaDataPreloadProcessorScene.getScene();
                    }

                    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
                    public final Object LIZLLL(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, Continuation continuation) {
                        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType;
                        C1879630yu6 c1879630yu62 = c1879630yu6;
                        if (c1879630yu62 == null) {
                            return Unit.INSTANCE;
                        }
                        try {
                            LIZIZ().LIZJ(c1880290yvA);
                            String string = c1879630yu62.LIZ.LIZ.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            C0TMX c0tmxLJLLILLLL = C2268221DjV.LIZ().LJLLILLLL();
                            if (c1879630yu62.LIZIZ.LJIIL) {
                                iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.IMAGE;
                            } else {
                                iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.VIDEO;
                            }
                            c0tmxLJLLILLLL.LIZLLL(new C0TMY(string, iMetadataCacheManager$MediaType, string));
                            InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                            if (interfaceC1880350yvG != null) {
                                interfaceC1880350yvG.LIZ(c1880220yv3, this.LJ);
                            }
                            LIZIZ().LIZLLL(c1880290yvA);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.processors.MetaDataPreLoadProcessor", "doAsync", "java/lang/Throwable", ProfileManager.VERSION);
                            LIZIZ().LIZIZ(c1880290yvA, th);
                            return Unit.INSTANCE;
                        }
                    }
                };
            case 3:
                return new VideoCompileProcessor(scope);
            case 4:
                return new C1880160yux(scope);
            case 5:
                return new LivePhotoDecodeProcessor(scope);
            case 6:
                return new ImagePreCopyProcessor(scope);
            case 7:
                return new ImagePreDecodeFirstMediaProcessor(scope);
            case 8:
                return new FilePickColorProcessor(scope);
            case 9:
                return new C1879970yue(scope);
            case 10:
                return new C1879790yuM(scope);
            case 11:
                return new C1879980yuf(scope);
            case 12:
                return new C1879780yuL(scope);
            default:
                return null;
        }
    }
}
