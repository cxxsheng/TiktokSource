package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392430mEI implements InterfaceC1391900mDR {
    public final C0GDR LIZ;
    public final String LIZIZ;
    public final C1391850mDM LIZJ;

    @Override // X.InterfaceC1391900mDR
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1391900mDR
    public final void LIZ() {
        LIZJ(new IFetchEffectChannelListener() { // from class: X.0mEN
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(EffectChannelResponse effectChannelResponse) {
            }
        });
    }

    public final Map<String, String> LJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = this.LIZJ.LIZ;
        if (i >= 0) {
            String str = String.format("beauty_%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            linkedHashMap.put("loki_tags", str);
        }
        if (this.LIZJ.LJIIZILJ) {
            linkedHashMap.put("is_on_success_current_thread", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1391900mDR
    public final void LIZLLL(IFetchEffectChannelListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CKBeautyLog.LIZ("OptimizeCKBeautyRequest fetchBeautyFromOnlyCache ing");
        this.LIZ.LJJLI(listener, this.LIZIZ, LJ(), true);
    }

    public final void LJFF(IFetchEffectChannelListener iFetchEffectChannelListener) {
        CKBeautyLog.LIZ("OptimizeCKBeautyRequest fetchBeautyOptimizeFromNet ing");
        this.LIZ.LJJLI(iFetchEffectChannelListener, this.LIZIZ, LJ(), false);
    }

    @Override // X.InterfaceC1391900mDR
    public final void LIZJ(final IFetchEffectChannelListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GDR c0gdr = this.LIZ;
        String str = this.LIZIZ;
        C0GDR.Z2.getClass();
        ICheckChannelListener iCheckChannelListener = new ICheckChannelListener() { // from class: X.0mEJ
            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult exceptionResult) {
                C1392430mEI c1392430mEI = this.LIZ;
                IFetchEffectChannelListener iFetchEffectChannelListener = listener;
                c1392430mEI.getClass();
                CKBeautyLog.LIZ("OptimizeCKBeautyRequest fetchBeautyFromCache ing");
                c1392430mEI.LIZ.LJJLI(new C1392460mEL(c1392430mEI, iFetchEffectChannelListener), c1392430mEI.LIZIZ, c1392430mEI.LJ(), true);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z) {
                if (z) {
                    this.LIZ.LJFF(listener);
                    return;
                }
                C1392430mEI c1392430mEI = this.LIZ;
                IFetchEffectChannelListener iFetchEffectChannelListener = listener;
                c1392430mEI.getClass();
                CKBeautyLog.LIZ("OptimizeCKBeautyRequest fetchBeautyFromCache ing");
                c1392430mEI.LIZ.LJJLI(new C1392460mEL(c1392430mEI, iFetchEffectChannelListener), c1392430mEI.LIZIZ, c1392430mEI.LJ(), true);
            }
        };
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.LIZJ.LJIIZILJ) {
            linkedHashMap.put("is_on_success_current_thread", ProfileManager.VERSION);
        }
        c0gdr.LJJJZ(str, null, 0, linkedHashMap, iCheckChannelListener);
    }

    public C1392430mEI(C0GDR effectPlatform, String panelName, C1391850mDM abBeautyConfig) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(abBeautyConfig, "abBeautyConfig");
        this.LIZ = effectPlatform;
        this.LIZIZ = panelName;
        this.LIZJ = abBeautyConfig;
    }
}
