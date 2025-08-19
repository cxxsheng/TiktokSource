package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.DefaultStickerDownloaderInternal$downloadMusic$1;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.DefaultStickerDownloaderInternal$downloadMusic$2;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.DefaultStickerDownloaderInternal$downloadMusic$3;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357860lKX implements InterfaceC1357800lKR {
    public final C0RWK LIZ;
    public final Function0<InterfaceC1357870lKY> LIZIZ;
    public final C0G7G LIZJ;
    public final Function0<C0GDR> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final HashMap<String, Effect> LJII;

    public final void LIZJ(C701120RVj c701120RVj, IEffectDownloadProgressListener iEffectDownloadProgressListener) {
        RequestSource requestSource;
        if (this.LJ) {
            C700680RTr c700680RTr = c701120RVj.LIZJ;
            if (c700680RTr != null) {
                requestSource = c700680RTr.LIZJ;
            } else {
                requestSource = null;
            }
            if (requestSource == RequestSource.UI_CLICK) {
                this.LIZLLL.invoke().LJIL(c701120RVj.LIZ, iEffectDownloadProgressListener);
                return;
            }
        }
        C700680RTr c700680RTr2 = c701120RVj.LIZJ;
        if (c700680RTr2 != null && c700680RTr2.LJIIL != null) {
            this.LIZLLL.invoke().LJIILLIIL(c701120RVj.LIZ, c701120RVj.LIZJ.LJIIL.LIZ, iEffectDownloadProgressListener);
        } else {
            this.LIZLLL.invoke().LJJJLZIJ(c701120RVj.LIZ, iEffectDownloadProgressListener);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0lKT] */
    @Override // X.InterfaceC1357700lKH
    public final void LIZIZ(C701120RVj c701120RVj, final InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ> rawCallback) {
        List<String> music;
        String str;
        final C701120RVj key = c701120RVj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawCallback, "rawCallback");
        boolean zLIZ = this.LIZ.LIZ(key.LIZ);
        final ?? r3 = new InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ>() { // from class: X.0lKT
            @Override // X.InterfaceC1357730lKK
            public final void LIZ(int i, Object key2) {
                Intrinsics.checkNotNullParameter(key2, "key");
                rawCallback.LIZ(i, key2);
            }

            @Override // X.InterfaceC1357730lKK
            public final void LIZLLL(C701120RVj key2, Effect result) {
                Intrinsics.checkNotNullParameter(key2, "key");
                Intrinsics.checkNotNullParameter(result, "result");
                rawCallback.LIZLLL(key2, result);
            }

            @Override // X.InterfaceC1357730lKK
            public final void LIZJ(C701120RVj key2, Exception exc, C1357880lKZ info, long j) {
                Intrinsics.checkNotNullParameter(key2, "key");
                Intrinsics.checkNotNullParameter(info, "info");
                rawCallback.LIZJ(key2, exc, info, j);
            }

            @Override // X.InterfaceC1357730lKK
            public final void LIZIZ(C701120RVj c701120RVj2, Effect result, C1357880lKZ info, long j) {
                C701120RVj key2 = c701120RVj2;
                Intrinsics.checkNotNullParameter(key2, "key");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ.LJII.put(key2.LIZ.getId(), key2.LIZ);
                EffectDownloadedMemoryCache effectDownloadedMemoryCache = EffectDownloadedMemoryCache.LIZ;
                String id = key2.LIZ.getId();
                effectDownloadedMemoryCache.getClass();
                EffectDownloadedMemoryCache.LIZ(id, true);
                rawCallback.LIZIZ(key2, result, info, j);
            }
        };
        this.LIZIZ.invoke().LIZ(key.LIZ);
        Effect effect = key.LIZ;
        if (C699860RQn.LJIL(effect) && (music = effect.getMusic()) != null && !music.isEmpty()) {
            this.LIZJ.LIZ(effect);
            C1357840lKV c1357840lKV = new C1357840lKV(key, r3);
            if (zLIZ) {
                c1357840lKV.LIZJ(key, key.LIZ);
            } else {
                LIZJ(key, c1357840lKV);
            }
            List<String> music2 = key.LIZ.getMusic();
            if (music2 != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music2)) != null) {
                this.LIZIZ.invoke().LIZIZ(str, new DefaultStickerDownloaderInternal$downloadMusic$3(c1357840lKV), new DefaultStickerDownloaderInternal$downloadMusic$1(c1357840lKV), new DefaultStickerDownloaderInternal$downloadMusic$2(c1357840lKV), !LIZ(key.LIZ, false, false));
                return;
            } else {
                c1357840lKV.onFailed();
                return;
            }
        }
        if (zLIZ) {
            r3.LIZLLL(key, key.LIZ);
            return;
        }
        final boolean z = this.LJFF;
        final boolean z2 = this.LJI;
        LIZJ(key, new IEffectDownloadProgressListener(key, r3, z, z2) { // from class: X.0lKU
            public final C701120RVj LIZ;
            public final InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ> LIZIZ;
            public final boolean LIZJ;
            public final boolean LIZLLL;
            public long LJ;
            public long LJFF;
            public boolean LJI;
            public boolean LJII;
            public boolean LJIIIIZZ;

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                String name;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EffectDownloadTrace IEffectDownloadProgressListener onStart effect:");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                StringBuilderCache.release(sb);
                this.LJ = System.currentTimeMillis();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                String name;
                Effect effect3 = effect2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EffectDownloadTrace IEffectDownloadProgressListener onSuccess  effect:");
                if (effect3 != null) {
                    name = effect3.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                StringBuilderCache.release(sb);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
                InterfaceC1357730lKK<C701120RVj, Effect, C1357880lKZ> interfaceC1357730lKK = this.LIZIZ;
                C701120RVj c701120RVj2 = this.LIZ;
                if (effect3 == null) {
                    effect3 = c701120RVj2.LIZ;
                }
                interfaceC1357730lKK.LIZIZ(c701120RVj2, effect3, new C1357880lKZ(this.LJFF, 3), jCurrentTimeMillis);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                String name;
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EffectDownloadTrace IEffectDownloadProgressListener onFail  effect:");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                StringBuilderCache.release(sb);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
                this.LIZIZ.LIZJ(this.LIZ, e.getException(), new C1357880lKZ(this.LJFF, Integer.valueOf(e.getErrorCode()), e.getMsg()), jCurrentTimeMillis);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                String name;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EffectDownloadDetail IEffectDownloadProgressListener onProgress:");
                sb.append(i);
                sb.append(" effect:");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                StringBuilderCache.release(sb);
                this.LJFF = j;
                if (!this.LIZJ) {
                    if (this.LIZLLL) {
                        if (i >= 80) {
                            if (!this.LJIIIIZZ) {
                                this.LJIIIIZZ = true;
                                this.LIZIZ.LIZ(i, this.LIZ);
                                return;
                            }
                            return;
                        }
                        if (i >= 50) {
                            if (this.LJII) {
                                return;
                            }
                            this.LJII = true;
                            this.LIZIZ.LIZ(i, this.LIZ);
                            return;
                        }
                        if (i < 10 || this.LJI) {
                            return;
                        }
                        this.LJI = true;
                        this.LIZIZ.LIZ(i, this.LIZ);
                        return;
                    }
                    this.LIZIZ.LIZ(i, this.LIZ);
                }
            }

            {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(r3, "delegate");
                this.LIZ = key;
                this.LIZIZ = r3;
                this.LIZJ = z;
                this.LIZLLL = z2;
                this.LJ = System.currentTimeMillis();
            }
        });
    }

    @Override // X.InterfaceC1357800lKR
    public final boolean LIZ(Effect effect, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        boolean zContainsKey = this.LJII.containsKey(effect.getId());
        if (z) {
            if (!zContainsKey && !this.LIZ.LIZJ(effect, z2)) {
                return false;
            }
            return true;
        }
        return zContainsKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1357860lKX(C0RWK fileService, Function0<? extends InterfaceC1357870lKY> musicFetcher, C0G7G musicDownloadInterceptor, Function0<? extends C0GDR> effectPlatform, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(musicDownloadInterceptor, "musicDownloadInterceptor");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = fileService;
        this.LIZIZ = musicFetcher;
        this.LIZJ = musicDownloadInterceptor;
        this.LIZLLL = effectPlatform;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = new HashMap<>();
    }
}
