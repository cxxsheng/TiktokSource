package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357840lKV implements IEffectDownloadProgressListener, InterfaceC1359280lMp {
    public final C701120RVj LIZ;
    public final InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ> LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile int LJFF;
    public volatile int LJI;
    public long LJII;
    public long LJIIIIZZ;

    @Override // X.InterfaceC1359280lMp
    public final void onFailed() {
        this.LIZLLL = true;
        String effectId = this.LIZ.LIZ.getEffectId();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C0RBG.LIZ.put(effectId, null);
        LIZIZ();
    }

    public final void LIZIZ() {
        if (this.LIZLLL) {
            if (this.LIZJ) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJII;
                InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ> interfaceC1357730lKK = this.LIZIZ;
                C701120RVj c701120RVj = this.LIZ;
                interfaceC1357730lKK.LIZIZ(c701120RVj, c701120RVj.LIZ, new C1357880lKZ(this.LJIIIIZZ, 3), jCurrentTimeMillis);
                return;
            }
            if (!this.LJ) {
                return;
            }
            InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ> interfaceC1357730lKK2 = this.LIZIZ;
            C701120RVj c701120RVj2 = this.LIZ;
            interfaceC1357730lKK2.LIZLLL(c701120RVj2, c701120RVj2.LIZ);
        }
    }

    public final void LIZLLL() {
        int i;
        if (!this.LIZJ && !this.LIZLLL) {
            i = (this.LJI + this.LJFF) / 2;
        } else if (!this.LIZLLL) {
            i = (this.LJI + 100) / 2;
        } else if (!this.LIZJ) {
            i = (this.LJFF + 100) / 2;
        } else {
            i = 100;
        }
        this.LIZIZ.LIZ(i, this.LIZ);
    }

    @Override // X.InterfaceC1359280lMp
    public final void onProgress(int i) {
        this.LJI = i;
        LIZLLL();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectDownloadTrace IEffectDownloadProgressListener onStart effect:");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        this.LJII = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        String name;
        Effect effect2 = effect;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectDownloadTrace IEffectDownloadProgressListener onSuccess  effect:");
        if (effect2 != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        this.LIZJ = true;
        LIZIZ();
    }

    public C1357840lKV(C701120RVj key, C1357820lKT delegate) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = key;
        this.LIZIZ = delegate;
        this.LJII = System.currentTimeMillis();
    }

    public final void LIZJ(C701120RVj key, Effect result) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LJ = true;
        LIZIZ();
    }

    @Override // X.InterfaceC1359280lMp
    public final void LIZ(InterfaceC1357850lKW avMusic, String str) {
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        this.LIZLLL = true;
        String effectId = this.LIZ.LIZ.getEffectId();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        avMusic.setMusicPriority(-1);
        C0RBG.LIZ.put(effectId, avMusic);
        C0RBG.LIZIZ.put(effectId, str);
        if (str != null) {
            StickerBindMusicKeva.LIZ(avMusic.getMusicId(), str);
        }
        LIZIZ();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        String name;
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectDownloadTrace IEffectDownloadProgressListener onFail  effect:");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJII;
        this.LIZIZ.LIZJ(this.LIZ, e.getException(), new C1357880lKZ(this.LJIIIIZZ, Integer.valueOf(e.getErrorCode()), e.getMsg()), jCurrentTimeMillis);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
    public final void onProgress(Effect effect, int i, long j) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectDownloadDetail IEffectDownloadProgressListener onProgress:");
        sb.append(i);
        sb.append(" effect:");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        this.LJIIIIZZ = j;
        this.LJFF = i;
        LIZLLL();
    }
}
