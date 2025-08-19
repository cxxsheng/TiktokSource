package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423820n2v {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String panel, Sticker sticker, final InterfaceC1423830n2w interfaceC1423830n2w) {
        final AFLambdaS365S0000000_12 processAction = AFLambdaS365S0000000_12.get$arr$(24);
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(processAction, "processAction");
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        if (C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
            sticker.setDownloading(false);
            sticker.setDownloaded(true);
            interfaceC1423830n2w.LIZIZ(sticker);
        } else {
            sticker.setDownloading(true);
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1434110nJW() { // from class: X.0n2x
                @Override // X.InterfaceC1435540nLp
                public final void LLJJI(Sticker sticker2) {
                }

                @Override // X.InterfaceC1434110nJW
                public final void onProgress(int i, long j) {
                    processAction.invoke(Integer.valueOf(i));
                }

                @Override // X.InterfaceC1435540nLp
                public final void LJZI(Sticker sticker2, String str) {
                    if (sticker2 == null) {
                        ALogger.d("ResourceUtil", "sticker download fail response: sticker: null");
                        InterfaceC1423830n2w interfaceC1423830n2w2 = interfaceC1423830n2w;
                        if (interfaceC1423830n2w2 != null) {
                            interfaceC1423830n2w2.LIZ(new ExceptionResult(new Exception("sticker is null")));
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sticker download success ^_^,response: sticker: ");
                    sb.append(sticker2.getId());
                    sb.append(" path: ");
                    sb.append(sticker2.getUnzipPath());
                    ALogger.d("ResourceUtil", StringBuilderCache.release(sb));
                    C1425140n53.LIZ(sticker2, LiveEffectContextFactoryDelegate$Type.DEFAULT);
                    sticker2.setDownloading(false);
                    sticker2.setDownloaded(true);
                    InterfaceC1423830n2w interfaceC1423830n2w3 = interfaceC1423830n2w;
                    if (interfaceC1423830n2w3 == null) {
                        return;
                    }
                    interfaceC1423830n2w3.LIZIZ(sticker2);
                }

                @Override // X.InterfaceC1435540nLp
                public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                    Long lValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sticker download fail response: sticker: ");
                    String unzipPath = null;
                    if (sticker2 != null) {
                        lValueOf = Long.valueOf(sticker2.getId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(" path: ");
                    if (sticker2 != null) {
                        unzipPath = sticker2.getUnzipPath();
                    }
                    sb.append(unzipPath);
                    ALogger.d("ResourceUtil", StringBuilderCache.release(sb));
                    if (sticker2 != null) {
                        sticker2.setDownloading(false);
                    }
                    InterfaceC1423830n2w interfaceC1423830n2w2 = interfaceC1423830n2w;
                    if (interfaceC1423830n2w2 != null) {
                        interfaceC1423830n2w2.LIZ(exceptionResult);
                    }
                }
            }, sticker, panel);
        }
    }
}
