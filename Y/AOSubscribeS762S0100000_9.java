package Y;

import X.AbstractC413480G3b;
import X.AbstractC413490G3c;
import X.C0G3A;
import X.C0G4N;
import X.C0GDR;
import X.C0GU1;
import X.C0XF7;
import X.C1039203v9;
import X.C1AOH;
import X.C1DR4;
import X.C2187481AcZ;
import X.C2268221DjV;
import X.C2316561FfH;
import X.C2316661FfR;
import X.C2316971Ffw;
import X.C319270CWs;
import X.C412910G0w;
import X.C413780G4f;
import X.C433420GsL;
import X.C849910XFq;
import X.C916430ZqY;
import android.app.Application;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.dsp.collect.shareguide.ShareCollectDialogManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.browserecord.model.AutoShowRequest;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecodeAutoShowApi;
import com.ss.android.ugc.aweme.interaction.browserecord.model.UpdateInfo;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerListResponse;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.sticker.IMStickerList;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.widgets.DraftReShootBarView;
import com.ss.android.ugc.aweme.tools.live.sticker.LiveStickerModule;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerViewModelV2;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryImFavoriteStickerResponse;
import com.ss.ugc.effectplatform.model.net.QueryImStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryImStickerResponse;
import com.ss.ugc.effectplatform.model.net.QueryImStickerSubListModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AOSubscribeS762S0100000_9 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Object> observableEmitter) {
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
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
            case 10:
                subscribe$10(this, observableEmitter);
                break;
            case 11:
                subscribe$11(this, observableEmitter);
                break;
            case 12:
                subscribe$12(this, observableEmitter);
                break;
            case 13:
                subscribe$13(this, observableEmitter);
                break;
            case 14:
                subscribe$14(this, observableEmitter);
                break;
            case 15:
                subscribe$15(this, observableEmitter);
                break;
            case 16:
                subscribe$16(this, observableEmitter);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                subscribe$17(this, observableEmitter);
                break;
            case 18:
                subscribe$18(this, observableEmitter);
                break;
            case 19:
                subscribe$19(this, observableEmitter);
                break;
            case 20:
                subscribe$20(this, observableEmitter);
                break;
            case 21:
                subscribe$21(this, observableEmitter);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                subscribe$22(this, observableEmitter);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                subscribe$23(this, observableEmitter);
                break;
            case 24:
                subscribe$24(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS762S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INativeStorage iNativeStorage = ((ShareCollectDialogManager) aOSubscribeS762S0100000_9.l0).f;
        if (iNativeStorage != null) {
            iNativeStorage.setStorageItem("dsp_permission_prompt_show", "0");
        }
    }

    public static final void subscribe$12(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0GDR) ((MusicVideoEditGenerator) aOSubscribeS762S0100000_9.l0).LJIIIIZZ.getValue()).LJIILL("lyricstylefont", true, new IFetchEffectChannelListener() { // from class: X.0G2a
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                it.onNext(MapsKt__MapsKt.emptyMap());
                it.onComplete();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null && (!allCategoryEffects.isEmpty())) {
                    for (Effect effect : allCategoryEffects) {
                        String str = MusicVideoEditGenerator.LJIIIZ;
                        linkedHashMap.put(C0G2Z.LIZ(effect.getExtra()), effect);
                    }
                }
                it.onNext(linkedHashMap);
                it.onComplete();
            }
        });
    }

    public static final void subscribe$14(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        DraftReShootBarView draftReShootBarView = (DraftReShootBarView) aOSubscribeS762S0100000_9.l0;
        C0GU1 c0gu1 = draftReShootBarView.b;
        if (c0gu1 != null) {
            c0gu1.LJIIJJI(draftReShootBarView.LIZJ(), null, new IFetchEffectListener() { // from class: X.0G2t
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    if (!emitter.isDisposed()) {
                        if (effect == null) {
                            emitter.onError(new Throwable());
                        } else {
                            emitter.onNext(effect);
                        }
                        emitter.onComplete();
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (emitter.isDisposed()) {
                        return;
                    }
                    emitter.onError(e.getException());
                    emitter.onComplete();
                }
            });
        }
    }

    public static final void subscribe$18(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0GDR) ((EditStickerViewModelV2) aOSubscribeS762S0100000_9.l0).g.getValue()).LJIILL("phototimestickereffect", true, new IFetchEffectChannelListener() { // from class: X.0G2e
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    Emitter emitter = it;
                    Iterator<T> it2 = allCategoryEffects.iterator();
                    while (it2.hasNext()) {
                        emitter.onNext(it2.next());
                    }
                }
                it.onComplete();
            }
        });
    }

    public static final void subscribe$19(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0GDR) ((EditStickerViewModelV2) aOSubscribeS762S0100000_9.l0).g.getValue()).LJIILL("phototimesticker", true, new IFetchEffectChannelListener() { // from class: X.0G2f
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    Emitter emitter = it;
                    Iterator<T> it2 = allCategoryEffects.iterator();
                    while (it2.hasNext()) {
                        emitter.onNext(it2.next());
                    }
                }
                it.onComplete();
            }
        });
    }

    public static final void subscribe$20(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.onNext(Boolean.valueOf(((EffectChannelResponse) aOSubscribeS762S0100000_9.l0).getAllCategoryEffects().isEmpty()));
        emit.onComplete();
    }

    public static final void subscribe$7(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INativeStorage iNativeStorage = ((LunaShareCollectDialogManager) aOSubscribeS762S0100000_9.l0).e;
        if (iNativeStorage != null) {
            iNativeStorage.setStorageItem(C0G4N.LIZ(), "0");
        }
    }

    public static final void subscribe$1(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        INativeStorage iNativeStorage = ((ShareCollectDialogManager) aOSubscribeS762S0100000_9.l0).f;
        Object storageItem = null;
        if (iNativeStorage != null) {
            storageItem = iNativeStorage.getStorageItem("dsp_permission_prompt_show");
        }
        if (!(storageItem instanceof String) || (str = (String) storageItem) == null) {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        it.onNext(Boolean.valueOf(TextUtils.equals("0", str)));
    }

    public static final void subscribe$13(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJ(DraftSaveFrom.REDPACKAGE_RESTORE.getUniqueCode(), null, (AwemeDraft) aOSubscribeS762S0100000_9.l0);
        emitter.onNext((AwemeDraft) aOSubscribeS762S0100000_9.l0);
        emitter.onComplete();
    }

    public static final void subscribe$15(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        LiveData<LiveDataWrapper<PanelInfoModel>> liveDataLJIJ = ((LiveStickerModule) aOSubscribeS762S0100000_9.l0).r.i.LJIIIZ().LJIJ(true, true, null, false, null, false);
        liveDataLJIJ.observe(((LiveStickerModule) aOSubscribeS762S0100000_9.l0).o, new AObjectS69S0200000_9(liveDataLJIJ, emitter, 4));
    }

    public static final void subscribe$2(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Room room = (Room) GsonUtil.fromJson(((User) aOSubscribeS762S0100000_9.l0).roomData, Room.class);
            if (!emitter.isDisposed()) {
                emitter.onNext(room);
                emitter.onComplete();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ut.WatchLiveUtils$watchEnterFromLive$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!emitter.isDisposed()) {
                emitter.onError(th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0G38] */
    public static final void subscribe$22(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r3 = new C0G3A<Object>() { // from class: X.0G38
            @Override // X.C0G3A
            public final void onSuccess(Object obj) {
                emitter.onNext(C0D8L.LIZ(obj));
                emitter.onComplete();
            }

            @Override // X.C0G3A
            public final void onFail(ExceptionResult exceptionResult) {
                Exception runtimeException;
                String msg;
                Exception exception;
                if (exceptionResult != null && (exception = exceptionResult.getException()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                }
                ObservableEmitter<C0D8K<Object>> observableEmitter = emitter;
                if (exceptionResult == null || (runtimeException = exceptionResult.getException()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed on fetch from effect platform, msg : ");
                    Integer numValueOf = null;
                    if (exceptionResult != null) {
                        msg = exceptionResult.getMsg();
                    } else {
                        msg = null;
                    }
                    sb.append(msg);
                    sb.append(", code : ");
                    if (exceptionResult != null) {
                        numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
                    }
                    sb.append(numValueOf);
                    sb.append('.');
                    runtimeException = new RuntimeException(StringBuilderCache.release(sb));
                }
                observableEmitter.tryOnError(runtimeException);
                emitter.onComplete();
            }
        };
        AbstractC413480G3b abstractC413480G3b = (AbstractC413480G3b) aOSubscribeS762S0100000_9.l0;
        Function0<C0GDR> effectPlatform = abstractC413480G3b.LIZ;
        Function0<String> panelSupplier = abstractC413480G3b.LIZIZ;
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelSupplier, "panelSupplier");
        C413780G4f.LJFF(new IFetchEffectChannelListener() { // from class: X.0G39
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                r3.onFail(exceptionResult);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                r3.onSuccess(effectChannelResponse);
            }
        }, effectPlatform.invoke(), panelSupplier.invoke());
    }

    public static final void subscribe$23(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter observableEmitter) {
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aOSubscribeS762S0100000_9.l0;
        IAVDraftService iAVDraftServiceDraftService = IExternalService.Companion.getOrDefault().draftService();
        AwemeDraft awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(3, baseShortVideoContext.getDraftPrimaryKey());
        if (awemeDraftQueryDraft != null) {
            iAVDraftServiceDraftService.deleteDraft(3, awemeDraftQueryDraft, "main_callback_delete_draft");
        }
        observableEmitter.onNext(Unit.INSTANCE);
        observableEmitter.onComplete();
    }

    public static final void subscribe$24(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        PanelInfoModel panelInfoModel = new PanelInfoModel("", new ArrayList(), null, null, null, null, new ArrayList(), null);
        panelInfoModel.setCategory_list((List) aOSubscribeS762S0100000_9.l0);
        emitter.onNext(new PanelInfoModel(panelInfoModel));
        emitter.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Room room = (Room) GsonUtil.fromJson(((User) aOSubscribeS762S0100000_9.l0).roomData, Room.class);
            if (!emitter.isDisposed()) {
                emitter.onNext(room);
                emitter.onComplete();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ut.WatchLiveUtils$internalWatchLive$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!emitter.isDisposed()) {
                emitter.onError(th);
            }
        }
    }

    public static final void subscribe$5(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        Room room;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Aweme aweme = (Aweme) aOSubscribeS762S0100000_9.l0;
            if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                room = AwemeUtilsKt.toRoom(liveRoom);
            } else {
                room = null;
            }
            Intrinsics.checkNotNull(room, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
            it.onNext(C916430ZqY.LIZ(room));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vs.VSLivePreloadProcessor$tryPreloadVSIfNeeded$d$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.tryOnError(e);
        }
    }

    public static final void subscribe$6(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        AVMusic aVMusic = (AVMusic) aOSubscribeS762S0100000_9.l0;
        Intrinsics.checkNotNull(aVMusic);
        final AVMusic aVMusic2 = (AVMusic) aOSubscribeS762S0100000_9.l0;
        c1aohLJLJLLL.LJJJLIIL(applicationLIZIZ, aVMusic, 6, false, new C1DR4() { // from class: X.0Gb9
            @Override // X.C1DR4
            public final void onProgress(int i) {
            }

            @Override // X.C1DR4
            public final void onStart() {
            }

            @Override // X.C1DR4
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                it.onNext(TuplesKt.to(aVMusic2, musicFile));
                it.onComplete();
            }

            @Override // X.C1DR4
            public final void LIZIZ(Integer num, String str) {
                if (!it.isDisposed()) {
                    ObservableEmitter<Pair<AVMusic, String>> observableEmitter = it;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errorCode:");
                    sb.append(num);
                    sb.append(" msg:");
                    sb.append(str);
                    observableEmitter.tryOnError(new RuntimeException(StringBuilderCache.release(sb)));
                }
            }
        });
    }

    public static final void subscribe$8(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        INativeStorage iNativeStorage = ((LunaShareCollectDialogManager) aOSubscribeS762S0100000_9.l0).e;
        Object storageItem = null;
        if (iNativeStorage != null) {
            storageItem = iNativeStorage.getStorageItem(C0G4N.LIZ());
        }
        if (!(storageItem instanceof String) || (str = (String) storageItem) == null) {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        it.onNext(Boolean.valueOf(TextUtils.equals("0", str)));
    }

    public static final void subscribe$10(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        List<C319270CWs> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C1039203v9 c1039203v9 = (C1039203v9) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), ((C849910XFq) aOSubscribeS762S0100000_9.l0).a.LJ), C1039203v9.class);
            C849910XFq c849910XFq = (C849910XFq) aOSubscribeS762S0100000_9.l0;
            if (c1039203v9 != null) {
                listLIZ = c1039203v9.LIZ();
            } else {
                listLIZ = null;
            }
            c849910XFq.q = listLIZ;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.TopTimeTipSideBarCellComponent$parseDayTimeTipTextConfig$disposable$1", "sub1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            ALog.e("TopTimeTipSideBarCellComponent", e.toString());
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$11(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter it) {
        C0XF7 c0xf7;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            c0xf7 = (C0XF7) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C2187481AcZ) aOSubscribeS762S0100000_9.l0).a.LJ), C0XF7.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.DraftSideBarCellComponent$updateCellView$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DraftSideBarCellComponent", "error: " + e);
            c0xf7 = null;
        }
        C433420GsL c433420GsL = ((C2187481AcZ) aOSubscribeS762S0100000_9.l0).q;
        c433420GsL.LIZIZ = c0xf7;
        it.onNext(c433420GsL);
    }

    public static final void subscribe$16(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        EffectPlatform effectPlatform = ((InfoStickerRepositoryImpl) aOSubscribeS762S0100000_9.l0).LIZIZ().getEffectPlatform();
        if (effectPlatform != null) {
            final InfoStickerRepositoryImpl infoStickerRepositoryImpl = (InfoStickerRepositoryImpl) aOSubscribeS762S0100000_9.l0;
            IEffectPlatformBaseListener<QueryImStickerResponse> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<QueryImStickerResponse>() { // from class: X.0ltA
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(QueryImStickerResponse queryImStickerResponse) throws NumberFormatException {
                    ArrayList arrayList;
                    List<InfoStickerEffect> sticker_list;
                    int i;
                    String height;
                    String width;
                    String url;
                    QueryImStickerResponse response = queryImStickerResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    List<QueryImStickerListModel> im_sticker_list = response.getIm_sticker_list();
                    ArrayList arrayList2 = null;
                    if (im_sticker_list != null) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(im_sticker_list, 10));
                        for (QueryImStickerListModel queryImStickerListModel : im_sticker_list) {
                            IMStickerList iMStickerList = new IMStickerList();
                            iMStickerList.setId(queryImStickerListModel.getId());
                            iMStickerList.setName(queryImStickerListModel.getName());
                            iMStickerList.setAuthor_name(queryImStickerListModel.getAuthor_name());
                            CustomStickerList customStickerList = new CustomStickerList();
                            QueryImStickerSubListModel data = queryImStickerListModel.getData();
                            if (data != null && (sticker_list = data.getSticker_list()) != null) {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sticker_list, 10));
                                for (InfoStickerEffect infoStickerEffect : sticker_list) {
                                    CustomStickerWrapper customStickerWrapper = new CustomStickerWrapper();
                                    CustomSticker customSticker = new CustomSticker();
                                    customSticker.setId(infoStickerEffect.getSticker().getId());
                                    String author_name = queryImStickerListModel.getAuthor_name();
                                    String str = "";
                                    if (author_name == null) {
                                        author_name = "";
                                    }
                                    customSticker.setAuthorName(author_name);
                                    String title = infoStickerEffect.getTitle();
                                    if (title == null) {
                                        title = "";
                                    }
                                    customSticker.setTitle(title);
                                    customSticker.getTags().add("IM");
                                    CustomStickerImageModel customStickerImageModel = new CustomStickerImageModel();
                                    ProviderEffect.StickerBean sticker_info = infoStickerEffect.getSticker().getSticker_info();
                                    if (sticker_info != null && (url = sticker_info.getUrl()) != null) {
                                        str = url;
                                    }
                                    customStickerImageModel.setUrl(str);
                                    ProviderEffect.StickerBean sticker_info2 = infoStickerEffect.getSticker().getSticker_info();
                                    int i2 = 0;
                                    if (sticker_info2 != null && (width = sticker_info2.getWidth()) != null) {
                                        i = Integer.parseInt(width);
                                    } else {
                                        i = 0;
                                    }
                                    customStickerImageModel.setWidth(i);
                                    ProviderEffect.StickerBean sticker_info3 = infoStickerEffect.getSticker().getSticker_info();
                                    if (sticker_info3 != null && (height = sticker_info3.getHeight()) != null) {
                                        i2 = Integer.parseInt(height);
                                    }
                                    customStickerImageModel.setHeight(i2);
                                    customSticker.setSticker(customStickerImageModel);
                                    customStickerWrapper.setSticker(customSticker);
                                    arrayList.add(customStickerWrapper);
                                }
                            } else {
                                arrayList = null;
                            }
                            ArrayList<CustomStickerWrapper> arrayListLIZ = C567970M9g.LIZ(arrayList);
                            if (arrayListLIZ == null) {
                                arrayListLIZ = new ArrayList<>();
                            }
                            customStickerList.setStickerList(arrayListLIZ);
                            iMStickerList.setData(customStickerList);
                            arrayList3.add(iMStickerList);
                        }
                        arrayList2 = arrayList3;
                    }
                    InfoStickerRepositoryImpl infoStickerRepositoryImpl2 = infoStickerRepositoryImpl;
                    IMStickerListResponse iMStickerListResponse = new IMStickerListResponse();
                    iMStickerListResponse.setData(arrayList2);
                    infoStickerRepositoryImpl2.LIZLLL = iMStickerListResponse;
                    ObservableEmitter<IMStickerListResponse> observableEmitter = emitter;
                    IMStickerListResponse iMStickerListResponse2 = infoStickerRepositoryImpl.LIZLLL;
                    Intrinsics.checkNotNull(iMStickerListResponse2);
                    observableEmitter.onNext(iMStickerListResponse2);
                    emitter.onComplete();
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(QueryImStickerResponse queryImStickerResponse, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    ObservableEmitter<IMStickerListResponse> observableEmitter = emitter;
                    IMStickerListResponse iMStickerListResponse = infoStickerRepositoryImpl.LIZLLL;
                    if (iMStickerListResponse == null) {
                        iMStickerListResponse = new IMStickerListResponse();
                        iMStickerListResponse.setStatus_code(-10);
                    }
                    observableEmitter.onNext(iMStickerListResponse);
                    emitter.onComplete();
                }
            };
            final int i = 0;
            final int i2 = 0;
            final Map map = null;
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<QueryImStickerResponse, QueryImStickerResponse> baseNetworkTask = new BaseNetworkTask<QueryImStickerResponse, QueryImStickerResponse>(effectConfig, i, i2, strLIZ, map) { // from class: X.1FfA
                public final EffectConfig LJIILLIIL;
                public final Integer LJIIZILJ;
                public final Integer LJIJ;
                public final String LJIJI;
                public final Map<String, String> LJIJJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    String str = this.LJIJI;
                    if (str == null) {
                        str = "all";
                    }
                    mapLIZ.put("id", str);
                    Integer num = this.LJIIZILJ;
                    if (num != null) {
                        mapLIZ.put("count", String.valueOf(num.intValue()));
                    }
                    Integer num2 = this.LJIJ;
                    if (num2 != null) {
                        mapLIZ.put("cursor", String.valueOf(num2.intValue()));
                    }
                    if (this.LJIJJ != null && (!r0.isEmpty())) {
                        mapLIZ.putAll(this.LJIJJ);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/sticker/im/list"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, QueryImStickerResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<InfoStickerEffect> sticker_list;
                    QueryImStickerResponse result = (QueryImStickerResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    List<QueryImStickerListModel> im_sticker_list = result.getIm_sticker_list();
                    if (im_sticker_list != null) {
                        for (QueryImStickerListModel queryImStickerListModel : im_sticker_list) {
                            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                            String str = this.LJIILLIIL.LJIIIZ;
                            QueryImStickerSubListModel data = queryImStickerListModel.getData();
                            if (data == null) {
                                sticker_list = null;
                            } else {
                                sticker_list = data.getSticker_list();
                            }
                            c2314821FcT.getClass();
                            C2314821FcT.LJI(str, sticker_list);
                        }
                    }
                    super.LJIIZILJ(j, j2, j3, result);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = i;
                    this.LJIJ = i2;
                    this.LJIJI = null;
                    this.LJIJJ = map;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public static final void subscribe$17(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        EffectPlatform effectPlatform = ((InfoStickerRepositoryImpl) aOSubscribeS762S0100000_9.l0).LIZIZ().getEffectPlatform();
        if (effectPlatform != null) {
            final int i = 0;
            final int i2 = 0;
            final InfoStickerRepositoryImpl infoStickerRepositoryImpl = (InfoStickerRepositoryImpl) aOSubscribeS762S0100000_9.l0;
            IEffectPlatformBaseListener<QueryImFavoriteStickerResponse> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<QueryImFavoriteStickerResponse>() { // from class: X.0ltB
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(QueryImFavoriteStickerResponse queryImFavoriteStickerResponse) throws NumberFormatException {
                    ArrayList arrayList;
                    List<InfoStickerEffect> sticker_list;
                    int i3;
                    String height;
                    String width;
                    String url;
                    QueryImFavoriteStickerResponse response = queryImFavoriteStickerResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    QueryImStickerSubListModel data = response.getData();
                    if (data != null && (sticker_list = data.getSticker_list()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sticker_list, 10));
                        for (InfoStickerEffect infoStickerEffect : sticker_list) {
                            CustomStickerWrapper customStickerWrapper = new CustomStickerWrapper();
                            CustomSticker customSticker = new CustomSticker();
                            customSticker.setId(infoStickerEffect.getSticker().getId());
                            String name = infoStickerEffect.getName();
                            String str = "";
                            if (name == null) {
                                name = "";
                            }
                            customSticker.setTitle(name);
                            customSticker.getTags().add("IM");
                            CustomStickerImageModel customStickerImageModel = new CustomStickerImageModel();
                            ProviderEffect.StickerBean sticker_info = infoStickerEffect.getSticker().getSticker_info();
                            if (sticker_info != null && (url = sticker_info.getUrl()) != null) {
                                str = url;
                            }
                            customStickerImageModel.setUrl(str);
                            ProviderEffect.StickerBean sticker_info2 = infoStickerEffect.getSticker().getSticker_info();
                            int i4 = 0;
                            if (sticker_info2 != null && (width = sticker_info2.getWidth()) != null) {
                                i3 = Integer.parseInt(width);
                            } else {
                                i3 = 0;
                            }
                            customStickerImageModel.setWidth(i3);
                            ProviderEffect.StickerBean sticker_info3 = infoStickerEffect.getSticker().getSticker_info();
                            if (sticker_info3 != null && (height = sticker_info3.getHeight()) != null) {
                                i4 = Integer.parseInt(height);
                            }
                            customStickerImageModel.setHeight(i4);
                            customSticker.setSticker(customStickerImageModel);
                            customStickerWrapper.setSticker(customSticker);
                            arrayList.add(customStickerWrapper);
                        }
                    } else {
                        arrayList = null;
                    }
                    ArrayList<CustomStickerWrapper> arrayListLIZ = C567970M9g.LIZ(arrayList);
                    if (arrayListLIZ == null) {
                        arrayListLIZ = new ArrayList<>();
                    }
                    InfoStickerRepositoryImpl infoStickerRepositoryImpl2 = infoStickerRepositoryImpl;
                    CustomStickerListResponse customStickerListResponse = new CustomStickerListResponse();
                    CustomStickerList customStickerList = new CustomStickerList();
                    customStickerList.setStickerList(arrayListLIZ);
                    customStickerListResponse.setData(customStickerList);
                    infoStickerRepositoryImpl2.LJ = customStickerListResponse;
                    ObservableEmitter<CustomStickerListResponse> observableEmitter = emitter;
                    CustomStickerListResponse customStickerListResponse2 = infoStickerRepositoryImpl.LJ;
                    Intrinsics.checkNotNull(customStickerListResponse2);
                    observableEmitter.onNext(customStickerListResponse2);
                    emitter.onComplete();
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(QueryImFavoriteStickerResponse queryImFavoriteStickerResponse, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    ObservableEmitter<CustomStickerListResponse> observableEmitter = emitter;
                    CustomStickerListResponse customStickerListResponse = infoStickerRepositoryImpl.LJ;
                    if (customStickerListResponse == null) {
                        customStickerListResponse = new CustomStickerListResponse();
                        customStickerListResponse.setStatus_code(-10);
                    }
                    observableEmitter.onNext(customStickerListResponse);
                    emitter.onComplete();
                }
            };
            final Map map = null;
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<QueryImFavoriteStickerResponse, QueryImFavoriteStickerResponse> baseNetworkTask = new BaseNetworkTask<QueryImFavoriteStickerResponse, QueryImFavoriteStickerResponse>(effectConfig, i, i2, map, strLIZ) { // from class: X.1FfB
                public final EffectConfig LJIILLIIL;
                public final Integer LJIIZILJ;
                public final Integer LJIJ;
                public final Map<String, String> LJIJI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    Integer num = this.LJIIZILJ;
                    if (num != null) {
                        mapLIZ.put("count", String.valueOf(num.intValue()));
                    }
                    Integer num2 = this.LJIJ;
                    if (num2 != null) {
                        mapLIZ.put("cursor", String.valueOf(num2.intValue()));
                    }
                    if (this.LJIJI != null && (!r0.isEmpty())) {
                        mapLIZ.putAll(this.LJIJI);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/sticker/im/favorite"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, QueryImFavoriteStickerResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<InfoStickerEffect> sticker_list;
                    QueryImFavoriteStickerResponse result = (QueryImFavoriteStickerResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str = this.LJIILLIIL.LJIIIZ;
                    QueryImStickerSubListModel data = result.getData();
                    if (data == null) {
                        sticker_list = null;
                    } else {
                        sticker_list = data.getSticker_list();
                    }
                    c2314821FcT.getClass();
                    C2314821FcT.LJI(str, sticker_list);
                    super.LJIIZILJ(j, j2, j3, result);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = i;
                    this.LJIJ = i2;
                    this.LJIJI = map;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0G0x] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0G37] */
    public static final void subscribe$21(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r4 = new IEffectPlatformBaseListener<Object>() { // from class: X.0G37
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(Object obj) {
                emitter.onNext(C0D8L.LIZ(obj));
                emitter.onComplete();
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(Object obj, com.ss.ugc.effectplatform.model.ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Exception exc = e.LIZLLL;
                if (exc != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                }
                ObservableEmitter<C0D8K<Object>> observableEmitter = emitter;
                Throwable runtimeException = e.LIZLLL;
                if (runtimeException == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed on fetch from effect platform, msg : ");
                    sb.append(e.LIZIZ);
                    sb.append(", code : ");
                    sb.append(e.LIZ);
                    sb.append('.');
                    runtimeException = new RuntimeException(StringBuilderCache.release(sb));
                }
                observableEmitter.tryOnError(runtimeException);
                emitter.onComplete();
            }
        };
        AbstractC413490G3c abstractC413490G3c = (AbstractC413490G3c) aOSubscribeS762S0100000_9.l0;
        Function0<C0GDR> effectPlatform = abstractC413490G3c.LIZ;
        Function0<String> panelSupplier = abstractC413490G3c.LIZIZ;
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelSupplier, "panelSupplier");
        final C0GDR c0gdrInvoke = effectPlatform.invoke();
        final String panel = panelSupplier.invoke();
        boolean z = C413780G4f.LIZ;
        Intrinsics.checkNotNullParameter(c0gdrInvoke, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        c0gdrInvoke.LJJIJ(panel, new C412910G0w(c0gdrInvoke, new IEffectPlatformBaseListener<QueryInfoStickerResponse>() { // from class: X.0G0x
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(QueryInfoStickerResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                r4.onSuccess(response);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(QueryInfoStickerResponse queryInfoStickerResponse, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                c0gdrInvoke.LJJJLL(panel, 0, 0, null, r4);
            }
        }, panel));
    }

    public static final void subscribe$4(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        BaseResponse baseResponseCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        UpdateInfo updateInfo = (UpdateInfo) aOSubscribeS762S0100000_9.l0;
        try {
            Lazy lazy = BrowseRecodeAutoShowApi.LIZ;
            List updateList = CollectionsKt__CollectionsJVMKt.listOf(updateInfo);
            Intrinsics.checkNotNullParameter(updateList, "updateList");
            BaseResponse baseResponse = ((BrowseRecodeAutoShowApi.RealApi) BrowseRecodeAutoShowApi.LIZ.getValue()).autoShow(new AutoShowRequest(updateList)).get();
            Intrinsics.checkNotNullExpressionValue(baseResponse, "get(...)");
            baseResponseCreateFailure = baseResponse;
            Result.m1866constructorimpl(baseResponseCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.bro3.mo.BrowseRecordViewModel$onBottomDialogAutoShow$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            baseResponseCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(baseResponseCreateFailure);
        }
        if (Result.m1873isSuccessimpl(baseResponseCreateFailure)) {
            emitter.onNext(baseResponseCreateFailure);
            emitter.onComplete();
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(baseResponseCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
    }

    public static final void subscribe$9(AOSubscribeS762S0100000_9 aOSubscribeS762S0100000_9, ObservableEmitter emitter) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        MDLunaMainPlayerFragment mDLunaMainPlayerFragment = (MDLunaMainPlayerFragment) aOSubscribeS762S0100000_9.l0;
        Object obj = null;
        try {
            Object storageItem = ((INativeStorage) mDLunaMainPlayerFragment.M.getValue()).getStorageItem(C0G4N.LIZ());
            if (!(storageItem instanceof String) || (str = (String) storageItem) == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            objCreateFailure = Boolean.valueOf(TextUtils.equals("0", str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.pla9.MDLunaMainPlayerFragment$maybeShowSwitchSongGuide$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            emitter.onNext(Boolean.valueOf(bool.booleanValue()));
            emitter.onComplete();
        } else {
            emitter.onError(new Throwable("Check share dialog show in switch song guide failed"));
        }
    }
}
