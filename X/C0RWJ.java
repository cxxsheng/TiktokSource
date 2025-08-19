package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0RWJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RWJ implements InterfaceC708950Rkg {
    public final C0RWK LIZ;
    public final C0GDR LIZIZ;
    public final MutableLiveData<Map<String, Pair<CommonDataState, Integer>>> LIZJ;
    public final MutableLiveData<C702950Rb0<Effect>> LIZLLL;

    public C0RWJ() {
        this((C0RWK) null, 3);
    }

    @Override // X.InterfaceC708950Rkg
    public final MutableLiveData LIZIZ() {
        return this.LIZLLL;
    }

    public /* synthetic */ C0RWJ(C0RWK c0rwk, int i) {
        this((i & 1) != 0 ? null : c0rwk, (C0GDR) null);
    }

    public C0RWJ(C0RWK c0rwk, C0GDR c0gdr) {
        this.LIZ = c0rwk;
        this.LIZIZ = c0gdr;
        this.LIZJ = new MutableLiveData<>();
        this.LIZLLL = new MutableLiveData<>();
    }

    @Override // X.InterfaceC708950Rkg
    public final void LIZ(C702950Rb0<Effect> effectState, boolean z) {
        Intrinsics.checkNotNullParameter(effectState, "effectState");
        Map<String, Pair<CommonDataState, Integer>> value = this.LIZJ.getValue();
        if (value == null) {
            value = new ConcurrentHashMap<>();
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Pair<com.ss.android.ugc.tools.repository.api.CommonDataState, kotlin.Int?>>");
        Map<String, Pair<CommonDataState, Integer>> mapAsMutableMap = TypeIntrinsics.asMutableMap(value);
        mapAsMutableMap.put(GenericEffectPanelModelKt.getId(effectState.LIZ), TuplesKt.to(effectState.LIZIZ, effectState.LIZJ));
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            this.LIZJ.setValue(mapAsMutableMap);
        } else {
            this.LIZJ.postValue(mapAsMutableMap);
        }
        if (z) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                this.LIZLLL.setValue(effectState);
            } else {
                this.LIZLLL.postValue(effectState);
            }
        }
    }

    @Override // X.InterfaceC708950Rkg
    public final Pair<CommonDataState, Integer> LIZJ(Effect data, boolean z) {
        Pair<CommonDataState, Integer> pair;
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, Pair<CommonDataState, Integer>> value = this.LIZJ.getValue();
        if (value != null) {
            pair = value.get(GenericEffectPanelModelKt.getId(data));
        } else {
            pair = null;
        }
        if (pair == null) {
            if (z) {
                if (FileUtils.LIZJ(data.getUnzipPath())) {
                    return TuplesKt.to(CommonDataState.UNKNOWN, 0);
                }
                return TuplesKt.to(CommonDataState.NOT_DOWNLOAD, 0);
            }
            C0RWK c0rwk = this.LIZ;
            if (c0rwk != null && c0rwk.LIZJ(data, true)) {
                pair = TuplesKt.to(CommonDataState.UNKNOWN, 0);
            } else {
                C0GDR c0gdr = this.LIZIZ;
                if (c0gdr != null && StickerFileFunctions.checkEffectDownloaded(c0gdr, data, false, true, false)) {
                    pair = TuplesKt.to(CommonDataState.UNKNOWN, 0);
                } else {
                    pair = TuplesKt.to(CommonDataState.NOT_DOWNLOAD, 0);
                }
            }
            LIZ(new C702950Rb0<>(data, pair.getFirst(), pair.getSecond(), null), false);
        }
        return pair;
    }
}
