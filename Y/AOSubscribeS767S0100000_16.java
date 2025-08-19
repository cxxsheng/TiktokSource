package Y;

import X.C0R8G;
import X.C1339120kqJ;
import X.C1762240vql;
import X.C1G59;
import X.InterfaceC678630Qcs;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AOSubscribeS767S0100000_16 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C0R8G> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS767S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AOSubscribeS767S0100000_16(C0R8G c0r8g, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = c0r8g;
        } else {
            this.l0 = c0r8g;
        }
    }

    public static final void subscribe$0(AOSubscribeS767S0100000_16 aOSubscribeS767S0100000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0R8G c0r8g = (C0R8G) aOSubscribeS767S0100000_16.l0;
        Bitmap bitmap = c0r8g.LIZLLL;
        if (bitmap != null) {
            C1762240vql.LIZ(bitmap, 100, c0r8g.LIZJ);
        }
        emitter.onNext((C0R8G) aOSubscribeS767S0100000_16.l0);
        emitter.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS767S0100000_16 aOSubscribeS767S0100000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Integer.valueOf(((InterfaceC678630Qcs) ((EditTitlebarScene) aOSubscribeS767S0100000_16.l0).B.getValue()).cY()));
    }

    public AOSubscribeS767S0100000_16(ShortVideoContext shortVideoContext, int i) {
        this.$t = i;
        if (1 - i != 0) {
            this.l0 = shortVideoContext;
        } else {
            this.l0 = shortVideoContext;
        }
    }

    public static final void subscribe$2(AOSubscribeS767S0100000_16 aOSubscribeS767S0100000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "finish_request", null, 4, null);
        CategoryEffectModel categoryEffectModel = ((PanelInfoModel) aOSubscribeS767S0100000_16.l0).getCategoryEffectModel();
        if (categoryEffectModel != null) {
            categoryEffectModel.getEffects();
        }
        emitter.onNext((PanelInfoModel) aOSubscribeS767S0100000_16.l0);
        emitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS767S0100000_16 aOSubscribeS767S0100000_16, ObservableEmitter observableEmitter) {
        ShortVideoContext shortVideoContext = (ShortVideoContext) aOSubscribeS767S0100000_16.l0;
        AVMusicWaveBean aVMusicWaveBean = shortVideoContext.F4;
        if (TextUtils.isEmpty(shortVideoContext.b.D)) {
            observableEmitter.onNext(Optional.absent());
            observableEmitter.onComplete();
        } else if (aVMusicWaveBean != null && TextUtils.equals(aVMusicWaveBean.getMusicPath(), shortVideoContext.b.D)) {
            observableEmitter.onNext(Optional.of(aVMusicWaveBean));
            observableEmitter.onComplete();
        } else {
            observableEmitter.onNext(Optional.fromNullable(null));
            observableEmitter.onComplete();
        }
    }

    public static final void subscribe$3(AOSubscribeS767S0100000_16 aOSubscribeS767S0100000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aOSubscribeS767S0100000_16.l0;
        AVMusicWaveBean aVMusicWaveBean = shortVideoContext.F4;
        if (TextUtils.isEmpty(shortVideoContext.b.D)) {
            emitter.onNext(Optional.absent());
            emitter.onComplete();
        } else if (aVMusicWaveBean != null && TextUtils.equals(aVMusicWaveBean.getMusicPath(), ((ShortVideoContext) aOSubscribeS767S0100000_16.l0).b.D)) {
            emitter.onNext(Optional.of(aVMusicWaveBean));
            emitter.onComplete();
        } else {
            emitter.onNext(Optional.fromNullable(null));
            emitter.onComplete();
        }
    }

    public static final void subscribe$5(AOSubscribeS767S0100000_16 aOSubscribeS767S0100000_16, ObservableEmitter observableEmitter) {
        C0R8G c0r8g = (C0R8G) aOSubscribeS767S0100000_16.l0;
        c0r8g.LJIIL = System.currentTimeMillis();
        if (c0r8g.LIZLLL != null) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bitmap save local start");
            sb.append(c0r8g.LIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c0r8g.LIZIZ);
            C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
            C1762240vql.LIZ(c0r8g.LIZLLL, 100, c0r8g.LIZJ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bitmap save local end");
            sb2.append(c0r8g.LIZ);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(c0r8g.LIZIZ);
            C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb2));
        }
        c0r8g.LJIILIIL = System.currentTimeMillis();
        observableEmitter.onNext(c0r8g);
        observableEmitter.onComplete();
    }
}
