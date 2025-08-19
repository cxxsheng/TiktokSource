package Y;

import X.C0HQ2;
import X.C1776250wDM;
import X.C1AOH;
import X.C1DR4;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C429440Glv;
import X.C432120GqF;
import X.InterfaceC1432340nGf;
import X.InterfaceC427000Ghz;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.external.ability.MvThemeServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AOSubscribeS49S1200000_9 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Effect> observableEmitter) throws Throwable {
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
        }
    }

    public static final void subscribe$0(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC1432340nGf interfaceC1432340nGf = (InterfaceC1432340nGf) aOSubscribeS49S1200000_9.l1;
        String str = aOSubscribeS49S1200000_9.s0;
        final IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) aOSubscribeS49S1200000_9.l2;
        interfaceC1432340nGf.B4(str, new IFetchEffectListener() { // from class: X.0G3a
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onStart(effect);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (effect2 == null) {
                    Exception exc = new Exception("effect is null");
                    emitter.onError(exc);
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onFail(effect2, new ExceptionResult(exc));
                        return;
                    }
                    return;
                }
                emitter.onNext(effect2);
                emitter.onComplete();
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                emitter.onError(e.getException());
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onFail(effect, e);
                }
            }
        });
    }

    public static final void subscribe$5(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1AOH c1aoh = C2317371Fga.LJII;
        Context context = ((EditComposerMusicParser) aOSubscribeS49S1200000_9.l1).LIZ;
        final AVMusic aVMusic = (AVMusic) aOSubscribeS49S1200000_9.l2;
        final String str = aOSubscribeS49S1200000_9.s0;
        c1aoh.LJJJLIIL(context, aVMusic, 6, false, new C1DR4() { // from class: X.0Gq5
            @Override // X.C1DR4
            public final void onProgress(int i) {
            }

            @Override // X.C1DR4
            public final void onStart() {
            }

            @Override // X.C1DR4
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                AVMusic aVMusic2 = aVMusic;
                aVMusic2.path = str;
                it.onNext(new C432040Gq7(aVMusic2));
                it.onComplete();
            }

            @Override // X.C1DR4
            public final void LIZIZ(Integer num, String str2) {
                ObservableEmitter<C432040Gq7> observableEmitter = it;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorMsg = ");
                sb.append(str2);
                sb.append(", errorCode = ");
                sb.append(num);
                observableEmitter.onError(new IllegalStateException(StringBuilderCache.release(sb)));
            }
        });
    }

    public static final void subscribe$6(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1AOH c1aoh = C2317371Fga.LJII;
        Context context = ((C432120GqF) aOSubscribeS49S1200000_9.l1).LIZ;
        final AVMusic aVMusic = (AVMusic) aOSubscribeS49S1200000_9.l2;
        final String str = aOSubscribeS49S1200000_9.s0;
        c1aoh.LJJJLIIL(context, aVMusic, 6, false, new C1DR4() { // from class: X.0GqE
            @Override // X.C1DR4
            public final void onProgress(int i) {
            }

            @Override // X.C1DR4
            public final void onStart() {
            }

            @Override // X.C1DR4
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                AVMusic aVMusic2 = aVMusic;
                aVMusic2.path = str;
                it.onNext(new C432100GqD(aVMusic2));
                it.onComplete();
            }

            @Override // X.C1DR4
            public final void LIZIZ(Integer num, String str2) {
                ObservableEmitter<C432100GqD> observableEmitter = it;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorMsg = ");
                sb.append(str2);
                sb.append(", errorCode = ");
                sb.append(num);
                observableEmitter.onError(new IllegalStateException(StringBuilderCache.release(sb)));
            }
        });
    }

    public static final void subscribe$3(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((MvThemeServiceImpl) aOSubscribeS49S1200000_9.l1).LIZ((Context) aOSubscribeS49S1200000_9.l2).LIZJ(CollectionsKt__CollectionsJVMKt.listOf(aOSubscribeS49S1200000_9.s0), false, null, new IFetchEffectListListener() { // from class: X.0G2c
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                if (it.isDisposed()) {
                    return;
                }
                ObservableEmitter<Effect> observableEmitter = it;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadEffectDetail fail");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                observableEmitter.onError(new RuntimeException(StringBuilderCache.release(sb)));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Object objFirstOrNull;
                List<Effect> list2 = list;
                if (!it.isDisposed()) {
                    if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                        it.onNext(objFirstOrNull);
                        it.onComplete();
                    } else {
                        it.onError(new RuntimeException("loadEffectDetail fail, empty"));
                    }
                }
            }
        });
    }

    public static final void subscribe$8(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = ((StaticImageVideoAutoMusicLoader) aOSubscribeS49S1200000_9.l1).LIZJ;
        if (context == null) {
            it.onError(new IllegalStateException("context == null"));
            return;
        }
        C1AOH c1aoh = C2317371Fga.LJII;
        final AVMusic aVMusic = (AVMusic) aOSubscribeS49S1200000_9.l2;
        final String str = aOSubscribeS49S1200000_9.s0;
        c1aoh.LJJJLIIL(context, aVMusic, 6, false, new C1DR4() { // from class: X.0Gq3
            @Override // X.C1DR4
            public final void onProgress(int i) {
            }

            @Override // X.C1DR4
            public final void onStart() {
            }

            @Override // X.C1DR4
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                AVMusic aVMusic2 = aVMusic;
                aVMusic2.path = str;
                it.onNext(aVMusic2);
                it.onComplete();
            }

            @Override // X.C1DR4
            public final void LIZIZ(Integer num, String str2) {
                ObservableEmitter<AVMusic> observableEmitter = it;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorMsg = ");
                sb.append(str2);
                sb.append(", errorCode = ");
                sb.append(num);
                observableEmitter.onError(new IllegalStateException(StringBuilderCache.release(sb)));
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, ObservableEmitter observableEmitter) {
        ArrayList arrayList = (ArrayList) aOSubscribeS49S1200000_9.l1;
        String str = aOSubscribeS49S1200000_9.s0;
        ArrayList arrayList2 = (ArrayList) aOSubscribeS49S1200000_9.l2;
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String strMediaUriToPath = UGFileUtilsKt.mediaUriToPath(Uri.parse((String) arrayList.get(i)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(arrayList2.size() + i);
            String strRelease = StringBuilderCache.release(sb);
            if (FileHelper.LIZIZ(strMediaUriToPath, strRelease)) {
                arrayList3.add(strRelease);
            }
        }
        observableEmitter.onNext(arrayList3);
        observableEmitter.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, ObservableEmitter it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C429440Glv.LIZJ(aOSubscribeS49S1200000_9.s0)) {
            ((LivePhotoModel) aOSubscribeS49S1200000_9.l1).setEffect((Effect) aOSubscribeS49S1200000_9.l2);
            C429440Glv.LIZLLL("success from local cache");
            it.onNext(Boolean.TRUE);
            it.onComplete();
            return;
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C0HQ2.LIZJ(R.raw.live_photo_change_effect, applicationLIZIZ, aOSubscribeS49S1200000_9.s0);
        if (C429440Glv.LIZJ(aOSubscribeS49S1200000_9.s0)) {
            it.onNext(Boolean.TRUE);
            it.onComplete();
        } else {
            "unzip is error".toString();
            throw new IllegalStateException("unzip is error");
        }
    }

    public static final void subscribe$7(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        AwemeDraft awemeDraftQueryDraft = ((InterfaceC427000Ghz) aOSubscribeS49S1200000_9.l1).queryDraft(aOSubscribeS49S1200000_9.s0);
        if (awemeDraftQueryDraft != null) {
            RedPacketInfo redPacketInfo = (RedPacketInfo) aOSubscribeS49S1200000_9.l2;
            InterfaceC427000Ghz interfaceC427000Ghz = (InterfaceC427000Ghz) aOSubscribeS49S1200000_9.l1;
            awemeDraftQueryDraft.LLLLLZIL(redPacketInfo);
            interfaceC427000Ghz.LJ(DraftSaveFrom.REDPAKAGE.getUniqueCode(), null, awemeDraftQueryDraft);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component updateDraft redPacketInfo=");
            sb.append(awemeDraftQueryDraft.LJLLILLLL());
            C1G59.LJIILJJIL(c1776250wDM, "EditRedPacketComponent", StringBuilderCache.release(sb));
            emitter.onNext(awemeDraftQueryDraft);
        }
        emitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS49S1200000_9 aOSubscribeS49S1200000_9, ObservableEmitter it) {
        Boolean boolValueOf;
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniChosenResultImpl infiniChosenResultImpl = (InfiniChosenResultImpl) aOSubscribeS49S1200000_9.l1;
        List<MediaModel> list = (List) aOSubscribeS49S1200000_9.l2;
        String str2 = aOSubscribeS49S1200000_9.s0;
        infiniChosenResultImpl.getClass();
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str2);
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MediaModel mediaModel = (MediaModel) obj;
            if (!mediaModel.isVideoType() && !mediaModel.isLivePhotoType() && (mediaModel instanceof MyMediaModel) && ((str = ((MyMediaModel) mediaModel).h) == null || str.length() == 0)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            MediaModel mediaModel2 = (MediaModel) it2.next();
            Intrinsics.checkNotNull(mediaModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.model.MyMediaModel");
            arrayList2.add(mediaModel2);
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            MyMediaModel myMediaModel = (MyMediaModel) it3.next();
            String strLJIILIIL = FileAdapterUtils.LJIILIIL(myMediaModel.getFileLocalUriPath(), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append('.');
            sb.append(strLJIILIIL);
            File fileLIZJ = draftPathServiceLJ.LIZJ(myMediaModel.getFileLocalUriPath(), StringBuilderCache.release(sb), DraftResourceType.INFINI_PREVIEW);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("copyLeftImagesFilesToDraft: success?:");
            String absolutePath = null;
            if (fileLIZJ != null) {
                boolValueOf = Boolean.valueOf(fileLIZJ.exists());
            } else {
                boolValueOf = null;
            }
            sb2.append(boolValueOf);
            sb2.append(", newFilePath:");
            if (fileLIZJ != null) {
                absolutePath = fileLIZJ.getAbsolutePath();
            }
            sb2.append(absolutePath);
            StringBuilderCache.release(sb2);
            if (fileLIZJ != null) {
                String absolutePath2 = fileLIZJ.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                myMediaModel.h = absolutePath2;
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MediaModel mediaModel3 : list) {
            Intrinsics.checkNotNull(mediaModel3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.model.MyMediaModel");
            arrayList3.add(mediaModel3);
        }
        it.onNext(arrayList3);
        it.onComplete();
    }

    public AOSubscribeS49S1200000_9(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
