package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.sticker.StickerMusicFetcherImpl;
import com.ss.android.ugc.aweme.sticker.fetcher.IStickerFetchWithMusic;
import com.ss.android.ugc.aweme.sticker.repository.internals.fetcher.EffectWithMusicDownloadListener;
import com.ss.android.ugc.aweme.sticker.repository.internals.fetcher.StickerAndMusicFetcher$downloadMusic$1;
import com.ss.android.ugc.aweme.sticker.repository.internals.fetcher.StickerAndMusicFetcher$downloadMusic$2;
import com.ss.android.ugc.aweme.sticker.repository.internals.fetcher.StickerAndMusicFetcher$downloadMusic$3;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359500lNB implements IStickerFetchWithMusic {
    public final InterfaceC431740Gpd LIZ;
    public final InterfaceC1357870lKY LIZIZ;
    public final C0G8F LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0G8F] */
    public C1359500lNB(C431700GpZ innerFetcher) {
        StickerMusicFetcherImpl musicFetcher = StickerMusicFetcherImpl.LIZ;
        Intrinsics.checkNotNullParameter(innerFetcher, "innerFetcher");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        this.LIZ = innerFetcher;
        this.LIZIZ = musicFetcher;
        this.LIZJ = new C0G7G() { // from class: X.0G8F
            @Override // X.C0G7G
            public final void LIZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0G3N] */
    @Override // X.InterfaceC1829320xax
    public final void LJIIL(Effect targetEffect, final IFetchEffectListener listener) {
        List<String> music;
        String str;
        Intrinsics.checkNotNullParameter(targetEffect, "targetEffect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C699860RQn.LJIL(targetEffect) && (music = targetEffect.getMusic()) != null && !music.isEmpty()) {
            getClass();
            EffectWithMusicDownloadListener effectWithMusicDownloadListener = new EffectWithMusicDownloadListener(targetEffect, new IEffectDownloadProgressListener() { // from class: X.0G3N
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    listener.onStart(effect);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    listener.onSuccess(effect);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    listener.onFail(effect, e);
                }
            });
            List<String> music2 = targetEffect.getMusic();
            if (music2 != null && (str = music2.get(0)) != null) {
                this.LIZIZ.LIZIZ(str, new StickerAndMusicFetcher$downloadMusic$3(effectWithMusicDownloadListener), new StickerAndMusicFetcher$downloadMusic$1(effectWithMusicDownloadListener), new StickerAndMusicFetcher$downloadMusic$2(effectWithMusicDownloadListener), true);
            } else {
                effectWithMusicDownloadListener.onFailed();
            }
            this.LIZ.fetchEffect(targetEffect, effectWithMusicDownloadListener);
            return;
        }
        this.LIZ.fetchEffect(targetEffect, listener);
    }

    @Override // com.ss.android.ugc.aweme.sticker.fetcher.IStickerFetchWithMusic, X.InterfaceC1829320xax
    public final void fetchEffect(String effectId, String str, IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, str);
        LJIIJJI(effectId, map, listener);
    }

    @Override // X.InterfaceC1829320xax
    public final void LJIIJJI(String effectId, Map<String, String> map, final IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        EffectListResponse effectListResponse = (EffectListResponse) ((LinkedHashMap) C403170Fke.LIZ).get(effectId);
        if (effectListResponse != null) {
            List<Effect> data = effectListResponse.getData();
            if (!data.isEmpty()) {
                LJIIL(data.get(0), listener);
                return;
            } else {
                listener.onFail(null, new ExceptionResult(-1, new IllegalStateException("get effect info error")));
                return;
            }
        }
        this.LIZ.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(effectId), false, map, new IFetchEffectListListener() { // from class: X.0lNC
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                IFetchEffectListener iFetchEffectListener = listener;
                if (exceptionResult == null) {
                    exceptionResult = new ExceptionResult(-1, new IllegalStateException("get effect info error"));
                }
                iFetchEffectListener.onFail(null, exceptionResult);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null && (!list2.isEmpty())) {
                    this.LIZ.LJIIL(list2.get(0), listener);
                    return;
                }
                onFail(new ExceptionResult(-1, new IllegalStateException("get effect info error")));
            }
        });
    }
}
