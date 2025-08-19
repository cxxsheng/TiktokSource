package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter;
import com.bytedance.android.live.effect.utils.EffectHelperKt;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480430oWE implements IMiddlewareLiveStickerPresenter.SyncStickerListener {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ EffectManager LIZJ;
    public final /* synthetic */ C0Q1L LIZLLL;

    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter.SyncStickerListener
    public final void onSyncStickersFailed() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("贴纸sync失败。[panel=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(']');
        LIZ(new Exception(StringBuilderCache.release(sb)));
    }

    public final void LIZ(Exception e) throws JSONException {
        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
        String panel = this.LIZ;
        String name = this.LIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loki effect download failed panel: ");
        sb.append(panel);
        sb.append(" , name: ");
        sb.append(name);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("panel", panel);
        jSONObject.put("name", name);
        C309420Bxp.LJIJ(e, jSONObject);
        c309420Bxp.LJIJJ("battle_loki_effect_download_failed", jSONObject);
        C0CB7.LJLJJL("battle_loki_effect_download_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        C0Q1L c0q1l = this.LIZLLL;
        if (c0q1l != null) {
            c0q1l.onError(e);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#RevenueStickerDebug# [notifyOnError] name: ");
        sb2.append(this.LIZIZ);
        sb2.append(", error: ");
        sb2.append(e);
        ALogger.w("CommonStickerManager", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter.SyncStickerListener
    public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) throws JSONException {
        List<Effect> allCategoryEffects;
        Object obj = null;
        if (effectChannelResponse != null && (allCategoryEffects = effectChannelResponse.getAllCategoryEffects()) != null) {
            String str = this.LIZIZ;
            Iterator<T> it = allCategoryEffects.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getName(), str)) {
                    obj = next;
                    break;
                }
            }
            Effect effect = (Effect) obj;
            if (effect != null) {
                if (DownloadableModelSupport.isInitialized() && DownloadableModelSupport.getInstance().isEffectReady(this.LIZJ, effect)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#RevenueStickerDebug# DownloadableModelSupport isEffectReady=true. name: ");
                    sb.append(this.LIZIZ);
                    ALogger.i("CommonStickerManager", StringBuilderCache.release(sb));
                    Sticker stickerConvertStickerBean = EffectHelperKt.liveStickerUtils().convertStickerBean(effect);
                    C0Q1L c0q1l = this.LIZLLL;
                    if (c0q1l != null) {
                        c0q1l.LIZIZ(stickerConvertStickerBean);
                        return;
                    }
                    return;
                }
                if (!DownloadableModelSupport.isInitialized() && this.LIZJ.isEffectDownloaded(effect)) {
                    Sticker stickerConvertStickerBean2 = EffectHelperKt.liveStickerUtils().convertStickerBean(effect);
                    C0Q1L c0q1l2 = this.LIZLLL;
                    if (c0q1l2 == null) {
                        return;
                    }
                    c0q1l2.LIZIZ(stickerConvertStickerBean2);
                    return;
                }
                EffectManager effectManager = this.LIZJ;
                final C0Q1L c0q1l3 = this.LIZLLL;
                final String str2 = this.LIZ;
                final String str3 = this.LIZIZ;
                effectManager.fetchEffect(effect, new IFetchEffectListener() { // from class: X.0oWF
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect2) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect2) throws JSONException {
                        String name;
                        String effect_id;
                        String id;
                        String id2;
                        String effect_id2;
                        Effect effect3 = effect2;
                        if (effect3 != null) {
                            Sticker stickerConvertStickerBean3 = EffectHelperKt.liveStickerUtils().convertStickerBean(effect3);
                            C0Q1L c0q1l4 = c0q1l3;
                            if (c0q1l4 != null) {
                                c0q1l4.LIZIZ(stickerConvertStickerBean3);
                            }
                        } else {
                            C1480430oWE c1480430oWE = this;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("贴纸下载失败。[panel=");
                            sb2.append(str2);
                            sb2.append(", name=");
                            sb2.append(str3);
                            sb2.append(']');
                            c1480430oWE.LIZ(new Exception(StringBuilderCache.release(sb2)));
                        }
                        String panel = str2;
                        String name2 = str3;
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(name2, "name");
                        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
                        String sdkExtra = null;
                        if (effect3 != null) {
                            name = effect3.getName();
                            effect_id = effect3.getEffect_id();
                            id = effect3.getId();
                        } else {
                            name = null;
                            effect_id = null;
                            id = null;
                        }
                        c309420Bxp.LJIJI(name, effect_id, id, null);
                        if (effect3 != null) {
                            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
                            C308930Bx2.LIZIZ(0, effect3.getEffectId(), effect3.getName(), "");
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#RevenueStickerDebug# [fetchEffect] panel: ");
                        sb3.append(panel);
                        sb3.append(", id: ");
                        if (effect3 != null) {
                            id2 = effect3.getId();
                        } else {
                            id2 = null;
                        }
                        sb3.append(id2);
                        sb3.append(", name: ");
                        sb3.append(name2);
                        sb3.append("effect_id: ");
                        if (effect3 != null) {
                            effect_id2 = effect3.getEffect_id();
                        } else {
                            effect_id2 = null;
                        }
                        sb3.append(effect_id2);
                        sb3.append(",sdk_extra: ");
                        if (effect3 != null) {
                            sdkExtra = effect3.getSdkExtra();
                        }
                        sb3.append(sdkExtra);
                        ALogger.i("InteractRevenueStickerManager", StringBuilderCache.release(sb3));
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect2, ExceptionResult e) throws JSONException {
                        String name;
                        String effect_id;
                        String id;
                        int errorCode;
                        String id2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        C1480430oWE c1480430oWE = this;
                        Exception exception = e.getException();
                        if (exception == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("贴纸下载失败。[panel=");
                            sb2.append(str2);
                            sb2.append(", name=");
                            sb2.append(str3);
                            sb2.append(']');
                            exception = new Exception(StringBuilderCache.release(sb2));
                        }
                        c1480430oWE.LIZ(exception);
                        String panel = str2;
                        String name2 = str3;
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(name2, "name");
                        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
                        String effect_id2 = null;
                        if (effect2 != null) {
                            name = effect2.getName();
                            effect_id = effect2.getEffect_id();
                            id = effect2.getId();
                        } else {
                            name = null;
                            effect_id = null;
                            id = null;
                        }
                        c309420Bxp.LJIJI(name, effect_id, id, e);
                        if (e.getErrorCode() == 0) {
                            errorCode = 1;
                        } else {
                            errorCode = e.getErrorCode();
                        }
                        if (effect2 != null) {
                            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
                            String effectId = effect2.getEffectId();
                            String name3 = effect2.getName();
                            String msg = e.getMsg();
                            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                            C308930Bx2.LIZIZ(errorCode, effectId, name3, msg);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#RevenueStickerDebug# [fetchEffect] panel: ");
                        sb3.append(panel);
                        sb3.append(", id: ");
                        if (effect2 != null) {
                            id2 = effect2.getId();
                        } else {
                            id2 = null;
                        }
                        sb3.append(id2);
                        sb3.append(", name: ");
                        sb3.append(name2);
                        sb3.append("effect_id: ");
                        if (effect2 != null) {
                            effect_id2 = effect2.getEffect_id();
                        }
                        sb3.append(effect_id2);
                        sb3.append(", extra: ");
                        sb3.append(e);
                        ALogger.e("InteractRevenueStickerManager", StringBuilderCache.release(sb3));
                    }
                });
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("在{");
        sb2.append(this.LIZ);
        sb2.append("}中没有找到相应贴纸");
        sb2.append(this.LIZIZ);
        LIZ(new Exception(StringBuilderCache.release(sb2)));
    }

    public C1480430oWE(String str, String str2, EffectManager effectManager, C0Q1K c0q1k) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = effectManager;
        this.LIZLLL = c0q1k;
    }
}
