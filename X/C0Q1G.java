package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.utils.EffectHelperKt;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1G, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1G {
    public final boolean LIZ;
    public final C0Q1M LIZIZ;
    public final String LIZJ;
    public final Map<String, Boolean> LIZLLL;
    public String LJ;
    public final C0Q1F LJFF;
    public final C0Q1H LJI;

    public final void LIZ() {
        String str = this.LJ;
        if (str != null) {
            LIZLLL(str);
        }
    }

    public final void LIZJ() {
        IMiddlewareLiveComposerManager iMiddlewareLiveComposerManagerLIZ = C314870CFu.LIZ(this.LIZ);
        if (iMiddlewareLiveComposerManagerLIZ != null) {
            iMiddlewareLiveComposerManagerLIZ.removeCurrentStickerChangeListener(this.LJFF);
        }
        IMiddlewareLiveComposerManager iMiddlewareLiveComposerManagerLIZ2 = C314870CFu.LIZ(this.LIZ);
        if (iMiddlewareLiveComposerManagerLIZ2 != null) {
            iMiddlewareLiveComposerManagerLIZ2.addCurrentStickerChangeListener(this.LJFF);
        }
        ALogger.i("CommonLokiEffectManager", "[registEffectListener]");
    }

    public final void LIZIZ(String effectName) {
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        if (!C309430Bxq.LJJIJL()) {
            return;
        }
        this.LJ = effectName;
        LIZLLL(effectName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[handleRankLokiEffect] select effectName: ");
        sb.append(effectName);
        ALogger.i("CommonLokiEffectManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0Q1K] */
    public final void LIZLLL(final String effectName) {
        final WeakReference weakReference;
        IMiddlewareLiveComposerManager iMiddlewareLiveComposerManagerLIZ = C314870CFu.LIZ(this.LIZ);
        if (iMiddlewareLiveComposerManagerLIZ != null && !Intrinsics.areEqual(((LinkedHashMap) this.LIZLLL).get(effectName), Boolean.TRUE)) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            boolean z = true;
            if (num != null && num.intValue() == 2) {
                iMiddlewareLiveComposerManagerLIZ.removeCurrentPanelSticker(this.LIZJ, "CommonLokiEffectManager_setLokiEffect");
                if (TextUtils.isEmpty(effectName)) {
                    return;
                }
                C0Q1M c0q1m = this.LIZIZ;
                if (c0q1m == null || c0q1m.LIZ()) {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[setLokiEffect] battle is finish, but set ");
                    sb.append(effectName);
                    ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb));
                    return;
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) C0Q1J.LIZ;
                Sticker sticker = (Sticker) linkedHashMap.get(effectName);
                if (sticker != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("use sticker catch:");
                    sb2.append(sticker.getEffectId());
                    ALogger.i("CommonLokiEffectManager", StringBuilderCache.release(sb2));
                    iMiddlewareLiveComposerManagerLIZ.addCurrentStickerChangeListener(this.LJFF);
                    iMiddlewareLiveComposerManagerLIZ.addCurrentSticker(this.LIZJ, sticker, "CommonLokiEffectManager_setLokiEffect");
                } else {
                    String panelId = this.LIZJ;
                    C0Q1H c0q1h = this.LJI;
                    Intrinsics.checkNotNullParameter(panelId, "panelId");
                    Intrinsics.checkNotNullParameter(effectName, "effectName");
                    if (!TextUtils.isEmpty(effectName)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#RevenueStickerDebug# [downGuestBattleSticker] download effectName: ");
                        sb3.append(effectName);
                        ALogger.d("CommonStickerManager", StringBuilderCache.release(sb3));
                        Sticker sticker2 = (Sticker) linkedHashMap.get(effectName);
                        if (sticker2 != null) {
                            if (c0q1h != null) {
                                c0q1h.LIZIZ(sticker2);
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("#RevenueStickerDebug# [downGuestBattleSticker] cached effectName: ");
                            sb4.append(effectName);
                            ALogger.d("CommonStickerManager", StringBuilderCache.release(sb4));
                        } else {
                            if (c0q1h != null) {
                                weakReference = new WeakReference(c0q1h);
                            } else {
                                weakReference = null;
                            }
                            ?? r3 = new C0Q1L() { // from class: X.0Q1K
                                @Override // X.C0Q1L
                                public final void LIZIZ(Sticker sticker3) {
                                    C0Q1L c0q1l;
                                    Intrinsics.checkNotNullParameter(sticker3, "sticker");
                                    C0Q1J.LIZ.put(effectName, sticker3);
                                    sticker3.setDownloading(false);
                                    sticker3.setDownloaded(true);
                                    WeakReference<C0Q1L> weakReference2 = weakReference;
                                    if (weakReference2 != null && (c0q1l = weakReference2.get()) != null) {
                                        c0q1l.LIZIZ(sticker3);
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("#RevenueStickerDebug# download success for effectName: ");
                                    sb5.append(effectName);
                                    ALogger.i("CommonStickerManager", StringBuilderCache.release(sb5));
                                }

                                @Override // X.C0Q1L
                                public final void onError(Exception e) {
                                    C0Q1L c0q1l;
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    WeakReference<C0Q1L> weakReference2 = weakReference;
                                    if (weakReference2 != null && (c0q1l = weakReference2.get()) != null) {
                                        c0q1l.onError(e);
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("#RevenueStickerDebug# download error for effectName: ");
                                    sb5.append(effectName);
                                    ALogger.w("CommonStickerManager", StringBuilderCache.release(sb5));
                                }
                            };
                            LiveEffectContextFactoryType liveEffectContextFactoryType = LiveEffectContextFactoryType.DEFAULT;
                            EffectHelperKt.effectService(liveEffectContextFactoryType).getLiveComposerPresenter().syncLiveStickers(panelId, new C1480430oWE(panelId, effectName, EffectHelperKt.effectManager(liveEffectContextFactoryType), r3));
                        }
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[setLokiEffect] effect: ");
                sb5.append(effectName);
                sb5.append(" done");
                ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb5));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Q1F] */
    public C0Q1G(boolean z, C0Q1N c0q1n, String panelId) {
        Intrinsics.checkNotNullParameter(panelId, "panelId");
        this.LIZ = z;
        this.LIZIZ = c0q1n;
        this.LIZJ = panelId;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = "";
        this.LJFF = new IMiddlewareLiveComposerManager.CurrentStickerChangeListener() { // from class: X.0Q1F
            @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager.CurrentStickerChangeListener
            public final void beforeAdd(String str, Sticker sticker) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("beforeAdd : panel ");
                sb.append(str);
                sb.append(" sticker ");
                sb.append(sticker);
                ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager.CurrentStickerChangeListener
            public final void onChange(boolean z2, String str, Sticker sticker) {
                String effectId;
                Object next;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChange : isAdd ");
                sb.append(z2);
                sb.append(" panel ");
                sb.append(str);
                sb.append(" sticker ");
                sb.append(sticker);
                sb.append(' ');
                ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(str, this.LIZ.LIZJ)) {
                    return;
                }
                if (sticker != null && (effectId = sticker.getEffectId()) != null) {
                    C0Q1G c0q1g = this.LIZ;
                    Iterator it = MapsKt___MapsKt.asSequence(C0Q1J.LIZ).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Sticker) ((Map.Entry) next).getValue()).getEffectId(), effectId)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Map.Entry entry = (Map.Entry) next;
                    if (entry != null) {
                        c0q1g.LIZLLL.put(entry.getKey(), Boolean.valueOf(z2));
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update lokiLoadMap : ");
                sb2.append(this.LIZ.LIZLLL);
                ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb2));
            }
        };
        this.LJI = new C0Q1H(this);
    }
}
