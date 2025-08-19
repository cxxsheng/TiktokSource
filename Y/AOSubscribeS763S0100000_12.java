package Y;

import X.C02HA;
import X.C0KYS;
import X.C0LEF;
import X.C1816960xH1;
import X.C1DRP;
import X.C20726415wp;
import X.C2284211EMe;
import X.C2386609Gr;
import X.C504520Jjj;
import X.C519730KJs;
import X.C521170KPg;
import X.C530950KlG;
import X.C530990KlK;
import X.C531000KlL;
import X.C803000VVf;
import X.InterfaceC20148213ll;
import X.InterfaceC395501Yw;
import X.InterfaceC521150KPe;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.gamecp.hybrid_impl.lynx.AnnieXManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.redirect.data.GeckoCDNSource;
import com.bytedance.ies.bullet.redirect.data.RedirectSettingsData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParams;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParamsSetting;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentUploadPreheatSetting;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.guider.background.CompareGuideRepository;
import com.ss.android.ugc.aweme.dsp.guider.background.LunaGuideRepository;
import com.ss.android.ugc.aweme.dsp.musicforwarding.PathPart;
import com.ss.android.ugc.aweme.dsp.musicforwarding.StylePart;
import com.ss.android.ugc.aweme.dsp.musicforwarding.TitleAndArtistPart;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.utils.SystemContentExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pinch.pip.component.FeedPIPComponentV2;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.social.AbsolutePosition;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDUploadUtil;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AOSubscribeS763S0100000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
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
        }
    }

    public AOSubscribeS763S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$13(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C504520Jjj.LIZIZ(emitter, (List) aOSubscribeS763S0100000_12.l0);
        C504520Jjj.LIZ(emitter);
    }

    public static final void subscribe$14(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C504520Jjj.LIZIZ(emitter, (List) aOSubscribeS763S0100000_12.l0);
        C504520Jjj.LIZ(emitter);
    }

    public static final void subscribe$15(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(((C2386609Gr) aOSubscribeS763S0100000_12.l0).LIZ);
    }

    public static final void subscribe$16(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C504520Jjj.LIZIZ(emitter, (List) aOSubscribeS763S0100000_12.l0);
        C504520Jjj.LIZ(emitter);
    }

    public static final void subscribe$0(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AnnieXManager.LIZJ((Context) aOSubscribeS763S0100000_12.l0);
        it.onNext(Boolean.TRUE);
        it.onComplete();
    }

    public static final void subscribe$17(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedPIPComponentV2) aOSubscribeS763S0100000_12.l0).LJLLI();
        it.onNext(Unit.INSTANCE);
    }

    public static final void subscribe$19(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Music musicConvertToMusic = ((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.convertToMusic();
        musicConvertToMusic.setPath(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZIZ);
        emitter.onNext(musicConvertToMusic);
        emitter.onComplete();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0KPW] */
    public static final void subscribe$2(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C521170KPg c521170KPg = new C521170KPg((List) aOSubscribeS763S0100000_12.l0, new InterfaceC521150KPe() { // from class: X.0KPW
            @Override // X.InterfaceC521150KPe
            public final void onProgress(int i) {
                emitter.onNext(Integer.valueOf((i * 90) / 100));
            }

            @Override // X.InterfaceC521150KPe
            public final void onSuccess(List<Pair<String, String>> downloadPairList) {
                Intrinsics.checkNotNullParameter(downloadPairList, "downloadPairList");
                emitter.onComplete();
            }

            @Override // X.InterfaceC521150KPe
            public final void LIZ(List<Pair<String, String>> downloadPairList, BaseException baseException) {
                Intrinsics.checkNotNullParameter(downloadPairList, "downloadPairList");
                ObservableEmitter<Integer> observableEmitter = emitter;
                Throwable runtimeException = baseException;
                if (baseException == null) {
                    runtimeException = new RuntimeException("download failed.");
                }
                observableEmitter.onError(runtimeException);
            }
        });
        if (!c521170KPg.LIZIZ) {
            c521170KPg.LIZIZ = true;
            c521170KPg.LIZ();
        }
    }

    public static final void subscribe$20(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(((NativeTextTemplateModel) aOSubscribeS763S0100000_12.l0).getLocalPath()));
    }

    public static final void subscribe$7(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CompareGuideRepository) aOSubscribeS763S0100000_12.l0).getClass();
        it.onNext(Boolean.valueOf(!CompareGuideRepository.LIZLLL()));
        it.onComplete();
    }

    public static final void subscribe$8(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((LunaGuideRepository) aOSubscribeS763S0100000_12.l0).getClass();
        it.onNext(Boolean.valueOf(!LunaGuideRepository.LIZLLL()));
        it.onComplete();
    }

    public static final void subscribe$9(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PadPIPComponent) aOSubscribeS763S0100000_12.l0).LJZ();
        it.onNext(Unit.INSTANCE);
    }

    public static final void subscribe$1(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter observableEmitter) {
        C803000VVf c803000VVf = (C803000VVf) aOSubscribeS763S0100000_12.l0;
        c803000VVf.LJI();
        List<C2284211EMe> list = c803000VVf.LIZJ;
        if (list != null && !list.isEmpty()) {
            observableEmitter.onNext(new ArrayList(c803000VVf.LIZJ));
            observableEmitter.onComplete();
        } else {
            observableEmitter.onError(new IllegalStateException("tab list wrong"));
        }
    }

    public static final void subscribe$10(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((DownloadImageAndMusicHelper) aOSubscribeS763S0100000_12.l0).LIZIZ.getMusic() == null) {
            return;
        }
        ToolsLogUtil.i(C20726415wp.LIZIZ, "[downloadMusic]");
        DownloadImageAndMusicHelper downloadImageAndMusicHelper = (DownloadImageAndMusicHelper) aOSubscribeS763S0100000_12.l0;
        C1DRP c1drp = downloadImageAndMusicHelper.LJFF;
        if (c1drp != null) {
            Music music = downloadImageAndMusicHelper.LIZIZ.getMusic();
            Intrinsics.checkNotNull(music);
            MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
            Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
            c1drp.LIZ(musicModelConvertToMusicModel, new InterfaceC20148213ll() { // from class: X.0KtP
                @Override // X.InterfaceC20148213ll
                public final void onProgress(int i) {
                }

                @Override // X.InterfaceC20148213ll
                public final void onStart() {
                }

                @Override // X.InterfaceC20148213ll
                public final void onCancel() {
                    ToolsLogUtil.i(C20726415wp.LIZIZ, "[onCancel]");
                    it.onNext("");
                    it.onComplete();
                }

                @Override // X.InterfaceC20148213ll
                public final void LIZIZ(DownloadException error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    C20726415wp c20726415wp = C20726415wp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onFailed] ");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(error);
                    sb.append(Unit.INSTANCE);
                    ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb));
                    it.onNext("");
                    it.onComplete();
                }

                @Override // X.InterfaceC20148213ll
                public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                    Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                    ToolsLogUtil.i(C20726415wp.LIZIZ, "[onSuccess]");
                    it.onNext(musicFile);
                    it.onComplete();
                }
            }, false);
        }
    }

    public static final void subscribe$11(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Message t2 = SystemContentExtKt.LIZIZ((Conversation) aOSubscribeS763S0100000_12.l0);
            Intrinsics.checkNotNull(t2);
            Intrinsics.checkNotNullParameter(t2, "t");
            C504520Jjj.LIZIZ(emitter, t2);
            C504520Jjj.LIZ(emitter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ut.SystemContentExtKt$addHuFenNotice$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            if (!emitter.isDisposed()) {
                emitter.onError(e);
            }
        }
    }

    public static final void subscribe$12(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        Object objEmptyList;
        Map<String, String> ext;
        String str;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ConversationCoreInfo coreInfo = ((Conversation) aOSubscribeS763S0100000_12.l0).getCoreInfo();
        if (coreInfo == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:floating_bar_data")) == null || ((objEmptyList = GsonUtil.LJIIIIZZ(str, new TypeToken<List<? extends GeneralFloatingBarExtModel>>() { // from class: X.0KlN
        }.getType())) == null && (objEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null)) {
            objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        emitter.onNext(objEmptyList);
    }

    public static final void subscribe$4(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter it) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(new Object());
        if (((C1816960xH1) aOSubscribeS763S0100000_12.l0).LIZJ != null && (disposable = ((C1816960xH1) aOSubscribeS763S0100000_12.l0).LIZJ) != null && !disposable.isDisposed()) {
            it.onError(new Throwable("error for retry"));
        }
    }

    public static final void subscribe$5(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, final ObservableEmitter emitter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        GeckoCDNSource geckoCDNSource = (GeckoCDNSource) aOSubscribeS763S0100000_12.l0;
        try {
            InterfaceC395501Yw interfaceC395501Yw = new InterfaceC395501Yw() { // from class: X.0KYn
                @Override // X.InterfaceC395501Yw
                public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap, Throwable throwable, int i) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    emitter.onError(throwable);
                    emitter.onComplete();
                }

                @Override // X.InterfaceC395501Yw
                public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                    Intrinsics.checkNotNullParameter(body, "body");
                    Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                    String str = responseHeader.get("x-gecko-proxy-pkgid");
                    ObservableEmitter<RedirectSettingsData> observableEmitter = emitter;
                    C523590KYo c523590KYo = RedirectSettingsData.Companion;
                    JSONObject jSONObjectOptJSONObject = body.optJSONObject("redirect_rules");
                    JSONObject jSONObjectOptJSONObject2 = body.optJSONObject("common_config");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c523590KYo.getClass();
                    observableEmitter.onNext(new RedirectSettingsData(jSONObjectOptJSONObject, jSONObjectOptJSONObject2, str, jCurrentTimeMillis));
                    emitter.onComplete();
                }

                @Override // X.InterfaceC395501Yw
                public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str, Throwable th, Integer num, int i) {
                    C521700KRh.LIZ(jSONObject, linkedHashMap, str, th);
                    return null;
                }
            };
            C0KYS c0kys = C0KYS.LIZ;
            String strLIZ = geckoCDNSource.LIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            XBaseRuntime.INSTANCE.getClass();
            IHostNetworkDepend iHostNetworkDepend = XBaseRuntime.LJIIIZ;
            Intrinsics.checkNotNull(iHostNetworkDepend);
            c0kys.getClass();
            C0KYS.LJII(strLIZ, linkedHashMap, interfaceC395501Yw, iHostNetworkDepend, true, false, -1);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.red8.dat.GeckoCDNSource$provide$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
            emitter.onComplete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7 A[PHI: r2
      0x00d7: PHI (r2v3 android.database.Cursor) = (r2v2 android.database.Cursor), (r2v7 android.database.Cursor) binds: [B:47:0x00cc, B:50:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$3(Y.AOSubscribeS763S0100000_12 r15, io.reactivex.ObservableEmitter r16) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS763S0100000_12.subscribe$3(Y.AOSubscribeS763S0100000_12, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$6(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter observableEmitter) {
        IExternalService orNull;
        IAbilityService iAbilityServiceAbilityService;
        IAVProcessService iAVProcessServiceProcessService;
        IExternalService orNull2;
        IAbilityService iAbilityServiceAbilityService2;
        IAVProcessService iAVProcessServiceProcessService2;
        String bDUploadSDKConfigDir;
        File[] fileArrListFiles;
        final C530950KlG c530950KlG = ((HostUploadMultiFileWithProgressAbility) aOSubscribeS763S0100000_12.l0).LJJIIZI;
        if (c530950KlG != null) {
            BDUploadUtil.setEnableNativeLog(Boolean.TRUE);
            final ECCommentNewUploadParams eCCommentNewUploadParams = (ECCommentNewUploadParams) ECCommentNewUploadParamsSetting.LIZIZ.getValue();
            if (eCCommentNewUploadParams.getPreHeatNum() > 0) {
                if (((Boolean) ECCommentUploadPreheatSetting.LIZ.getValue()).booleanValue() && (orNull2 = IExternalService.Companion.getOrNull()) != null && (iAbilityServiceAbilityService2 = orNull2.abilityService()) != null && (iAVProcessServiceProcessService2 = iAbilityServiceAbilityService2.processService()) != null && (bDUploadSDKConfigDir = iAVProcessServiceProcessService2.getBDUploadSDKConfigDir()) != null && bDUploadSDKConfigDir.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(bDUploadSDKConfigDir);
                    sb.append("SpeedTestcontextDir");
                    try {
                        File file = new File(StringBuilderCache.release(sb));
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null && file2.isFile()) {
                                    String name = file2.getName();
                                    Intrinsics.checkNotNull(name);
                                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "8y5sebgt5i", false, 2, (Object) null)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.ima11", "consdcondir", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("ImageXUploadTask", e);
                    }
                }
                if (BDUploadUtil.sdkConfigDir == null && (orNull = IExternalService.Companion.getOrNull()) != null && (iAbilityServiceAbilityService = orNull.abilityService()) != null && (iAVProcessServiceProcessService = iAbilityServiceAbilityService.processService()) != null) {
                    iAVProcessServiceProcessService.initBDUploadSDKConfigDir();
                }
                try {
                    BDImageXUploader bDImageXUploaderLIZ = c530950KlG.LIZ(true, new Function4<Integer, Long, BDImageXInfo, BDImageXUploader, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ImageXUploadTask$preHeadUpload$handleNotify$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l, BDImageXInfo bDImageXInfo, BDImageXUploader bDImageXUploader) {
                            String strLIZ;
                            boolean z;
                            int iIntValue = num.intValue();
                            long jLongValue = l.longValue();
                            BDImageXInfo bDImageXInfo2 = bDImageXInfo;
                            BDImageXUploader uploader = bDImageXUploader;
                            Intrinsics.checkNotNullParameter(uploader, "uploader");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preHeadUpload, what: ");
                            sb2.append(iIntValue);
                            sb2.append(", params: ");
                            sb2.append(jLongValue);
                            sb2.append(", info: ");
                            if (bDImageXInfo2 != null) {
                                strLIZ = C531000KlL.LIZ(bDImageXInfo2);
                            } else {
                                strLIZ = null;
                            }
                            sb2.append(strLIZ);
                            String strRelease = StringBuilderCache.release(sb2);
                            ALog.i("ImageXUploadTask", strRelease);
                            if (iIntValue == 123) {
                                C530950KlG c530950KlG2 = c530950KlG;
                                if (jLongValue == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c530950KlG2.LJIIIZ = z;
                                if (z) {
                                    C530990KlK.LIZIZ(eCCommentNewUploadParams.getPreHeatNum(), "", true);
                                } else {
                                    C530990KlK.LIZIZ(eCCommentNewUploadParams.getPreHeatNum(), strRelease, false);
                                }
                                uploader.close();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    if (bDImageXUploaderLIZ != null) {
                        bDImageXUploaderLIZ.setFileNum(eCCommentNewUploadParams.getPreHeatNum());
                        bDImageXUploaderLIZ.startPreHeat();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.ima11", "pre1hea1up", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e2);
                    ALog.e("ImageXUploadTask", e2);
                }
            }
        }
        HostUploadMultiFileWithProgressAbility.LJII(HostUploadMultiFileWithProgressAbility.LJJIJIIJIL);
        observableEmitter.onComplete();
    }

    public static final void subscribe$18(AOSubscribeS763S0100000_12 aOSubscribeS763S0100000_12, ObservableEmitter emitter) {
        int iIntValue;
        String strLIZLLL;
        String[] strArrLIZJ;
        Integer numValueOf;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0LEF musicForwardingProtocolHelper = DspBaseHelper.LJIIJ().getMusicForwardingProtocolHelper();
        PathPart pathPart = new PathPart(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZLLL);
        String name = ((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String singer = ((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getSinger();
        Intrinsics.checkNotNullExpressionValue(singer, "getSinger(...)");
        TitleAndArtistPart titleAndArtistPart = new TitleAndArtistPart(name, singer);
        int i = !((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.isPgc() ? 1 : 0;
        if (((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.isPgc() && !TextUtils.isEmpty(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getLrcUrl()) && ((iIntValue2 = (numValueOf = Integer.valueOf(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getLrcType())).intValue()) == 2 || iIntValue2 == 3)) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1;
        }
        String strLIZ = musicForwardingProtocolHelper.LIZ(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getLunaColor());
        String strLJ = musicForwardingProtocolHelper.LJ(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getLunaColor());
        if (((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.isPgc()) {
            strLIZLLL = musicForwardingProtocolHelper.LIZLLL(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.getLunaColor());
        } else {
            MusicVideoEditGenerator musicVideoEditGenerator = (MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0;
            strLIZLLL = musicVideoEditGenerator.LJII;
            if (strLIZLLL == null) {
                strLIZLLL = musicForwardingProtocolHelper.LIZLLL(musicVideoEditGenerator.LIZJ.getLunaColor());
            }
        }
        if (!((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ.isPgc()) {
            strArrLIZJ = C519730KJs.LIZJ(((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LIZJ);
        } else {
            strArrLIZJ = new String[0];
        }
        emitter.onNext(CollectionsKt__CollectionsJVMKt.listOf(new GenerateStickerConfig(new AbsolutePosition(0.5f, 0.5f), 0.0f, 1.0f, 0, 0.0f, 0.0f, ((MusicVideoEditGenerator) aOSubscribeS763S0100000_12.l0).LJFF, true, null, musicForwardingProtocolHelper.LIZIZ(new C02HA[]{pathPart, titleAndArtistPart, new StylePart(i, iIntValue, 0, strLIZ, strLJ, strLIZLLL, strArrLIZJ, "MusicForwardingProtocol")}), null, null, true, null, 0, null)));
        emitter.onComplete();
    }
}
