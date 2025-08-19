package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter;
import com.bytedance.android.live.effect.utils.EffectHelperKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480420oWD implements IMiddlewareLiveStickerPresenter.SyncStickerListener {
    public final /* synthetic */ String LIZ = "livedigitavatar";
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ EffectManager LIZJ;
    public final /* synthetic */ InterfaceC315010CGi LIZLLL;

    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter.SyncStickerListener
    public final void onSyncStickersFailed() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("贴纸sync失败。[panel=");
        sb.append(this.LIZ);
        sb.append(", stickId=");
        sb.append(this.LIZIZ);
        sb.append(']');
        LIZ(new Exception(StringBuilderCache.release(sb)));
    }

    public final void LIZ(Exception e) throws JSONException {
        String stickerId = this.LIZIZ;
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(e, "e");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sticker_id", stickerId);
        linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
        C0CB7.LJLJJL("digit_avatar_sticker_download_fail", linkedHashMap);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String stickerId2 = this.LIZIZ;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(stickerId2, "stickerId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sticker_id", stickerId2);
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
        C0CKT.LJIJJ(LinkMonitorData.AvatarStickerDownloaderFailMonitorData, jSONObject, 0, null, false, 28);
        InterfaceC315010CGi interfaceC315010CGi = this.LIZLLL;
        if (interfaceC315010CGi != null) {
            interfaceC315010CGi.onError(e);
        }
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
                if (Intrinsics.areEqual(((Effect) next).getEffectId(), str)) {
                    obj = next;
                    break;
                }
            }
            Effect effect = (Effect) obj;
            if (effect != null) {
                if (DownloadableModelSupport.isInitialized() && DownloadableModelSupport.getInstance().isEffectReady(this.LIZJ, effect)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DownloadableModelSupport isEffectReady=true. stickerId=");
                    sb.append(this.LIZIZ);
                    ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
                    Sticker stickerConvertStickerBean = EffectHelperKt.liveStickerUtils().convertStickerBean(effect);
                    InterfaceC315010CGi interfaceC315010CGi = this.LIZLLL;
                    if (interfaceC315010CGi != null) {
                        interfaceC315010CGi.LIZIZ(stickerConvertStickerBean);
                        return;
                    }
                    return;
                }
                if (!DownloadableModelSupport.isInitialized() && this.LIZJ.isEffectDownloaded(effect)) {
                    Sticker stickerConvertStickerBean2 = EffectHelperKt.liveStickerUtils().convertStickerBean(effect);
                    InterfaceC315010CGi interfaceC315010CGi2 = this.LIZLLL;
                    if (interfaceC315010CGi2 == null) {
                        return;
                    }
                    interfaceC315010CGi2.LIZIZ(stickerConvertStickerBean2);
                    return;
                }
                EffectManager effectManager = this.LIZJ;
                final InterfaceC315010CGi interfaceC315010CGi3 = this.LIZLLL;
                final String str2 = this.LIZ;
                final String str3 = this.LIZIZ;
                effectManager.fetchEffect(effect, new IFetchEffectListener() { // from class: X.0oWG
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect2) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect2) throws JSONException {
                        Effect effect3 = effect2;
                        if (effect3 != null) {
                            Sticker stickerConvertStickerBean3 = EffectHelperKt.liveStickerUtils().convertStickerBean(effect3);
                            InterfaceC315010CGi interfaceC315010CGi4 = interfaceC315010CGi3;
                            if (interfaceC315010CGi4 != null) {
                                interfaceC315010CGi4.LIZIZ(stickerConvertStickerBean3);
                                return;
                            }
                            return;
                        }
                        C1480420oWD c1480420oWD = this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("贴纸下载失败。[panel=");
                        sb2.append(str2);
                        sb2.append(", stickId=");
                        sb2.append(str3);
                        sb2.append(']');
                        c1480420oWD.LIZ(new Exception(StringBuilderCache.release(sb2)));
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect2, ExceptionResult e) throws JSONException {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C1480420oWD c1480420oWD = this;
                        Exception exception = e.getException();
                        if (exception == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("贴纸下载失败。[panel=");
                            sb2.append(str2);
                            sb2.append(", stickId=");
                            sb2.append(str3);
                            sb2.append(']');
                            exception = new Exception(StringBuilderCache.release(sb2));
                        }
                        c1480420oWD.LIZ(exception);
                    }
                });
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("在{");
        sb2.append(this.LIZ);
        sb2.append("}中没有找到相应贴纸stickId=");
        sb2.append(this.LIZIZ);
        LIZ(new Exception(StringBuilderCache.release(sb2)));
    }

    public C1480420oWD(String str, EffectManager effectManager, InterfaceC315010CGi interfaceC315010CGi) {
        this.LIZIZ = str;
        this.LIZJ = effectManager;
        this.LIZLLL = interfaceC315010CGi;
    }
}
