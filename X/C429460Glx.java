package X;

import X.C2268221DjV;
import X.C429090GlM;
import X.C429440Glv;
import Y.AConsumerS97S0100000_9;
import Y.AOSubscribeS32S1000000_9;
import android.app.Application;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Glx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429460Glx extends BaseEffectDownloadHandler<LivePhotoDraftModel> {
    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJIIIIZZ() {
        return "edit_page_live_photo_restore";
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJ(LivePhotoDraftModel livePhotoDraftModel) {
        LivePhotoDraftModel obj = livePhotoDraftModel;
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.getEffectId();
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJI(LivePhotoDraftModel livePhotoDraftModel) {
        LivePhotoDraftModel obj = livePhotoDraftModel;
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.getEffectPath();
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final List<LivePhotoDraftModel> LJFF(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        AwemeDraftModel awemeDraftModelLJJIJ = draft.LJJIJ();
        Intrinsics.checkNotNull(awemeDraftModelLJJIJ);
        LivePhotoDraftModel livePhotoDraftModel = awemeDraftModelLJJIJ.getLivePhotoDraftModel();
        Intrinsics.checkNotNull(livePhotoDraftModel);
        return CollectionsKt__CollectionsJVMKt.listOf(livePhotoDraftModel);
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler, X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "LivePhotoEffectRestore-check", null);
        LivePhotoDraftModel livePhotoDraftModel = params.LIZ.LJJIJ().getLivePhotoDraftModel();
        if (livePhotoDraftModel == null) {
            return C429090GlM.LJI;
        }
        String effectId = livePhotoDraftModel.getEffectId();
        C691240QxD.LIZ();
        if (!Intrinsics.areEqual("67711367", effectId)) {
            livePhotoDraftModel.setEffectId("67711367");
            C429440Glv.LIZLLL("id changed need download");
            DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
            return C429090GlM.LJII;
        }
        String effectPath = livePhotoDraftModel.getEffectPath();
        if (effectPath != null && effectPath.length() != 0) {
            if (!FileUtils.LIZJ(effectPath)) {
                C429440Glv.LIZLLL("path not exist need download");
                DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                return C429090GlM.LJII;
            }
            if (!C429440Glv.LIZJ(effectPath)) {
                C429440Glv.LIZLLL("file not valid need download");
                DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
                return C429090GlM.LJII;
            }
            C429090GlM c429090GlMLIZ = super.LIZ(params);
            DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
            return c429090GlMLIZ;
        }
        C429440Glv.LIZLLL("effect path null need downlaod");
        DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-check", null);
        return C429090GlM.LJII;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final void LJIILIIL(LivePhotoDraftModel livePhotoDraftModel, String path) {
        LivePhotoDraftModel obj = livePhotoDraftModel;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(path, "path");
        obj.setEffectPath(path);
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler, X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        C429090GlM c429090GlMLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "LivePhotoEffectRestore-downlaod", null);
        C691240QxD.LIZ();
        if (!Intrinsics.areEqual("67711367", "67711367") && !Intrinsics.areEqual("67711365", "67711367")) {
            C429440Glv.LIZLLL("id changed real downloading");
            c429090GlMLIZIZ = super.LIZIZ(params, progressCallback);
        } else {
            final LivePhotoDraftModel livePhotoDraftModel = params.LIZ.LJJIJ().getLivePhotoDraftModel();
            Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.livephoto.EditPageLivePhotoEffectRestoreHandler$unzip$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C429090GlM> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    Disposable disposableLJ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS840S0100000_9(emitter, (SingleEmitter<C429090GlM>) 286));
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    String strLIZIZ = C429440Glv.LIZIZ(EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null));
                    Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    effect.setEffect_id("67711367");
                    effect.setUnzipPath(strLIZIZ);
                    Observable.create(new AOSubscribeS32S1000000_9(strLIZIZ, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS89S0400000_9(livePhotoDraftModel, (LivePhotoDraftModel) effect, (Effect) disposableLJ, (Disposable) emitter, (SingleEmitter<C429090GlM>) 16), 83), new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(disposableLJ, (Disposable) emitter, (SingleEmitter<C429090GlM>) 157), 83));
                }
            }).blockingGet();
            Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
            c429090GlMLIZIZ = (C429090GlM) objBlockingGet;
            if (c429090GlMLIZIZ.LIZ != 0) {
                LivePhotoDraftModel livePhotoDraftModel2 = params.LIZ.LJJIJ().getLivePhotoDraftModel();
                if (livePhotoDraftModel2 != null) {
                    C691240QxD.LIZ();
                    livePhotoDraftModel2.setEffectId("67711367");
                }
                c429090GlMLIZIZ = super.LIZIZ(params, progressCallback);
            }
        }
        DraftMobUtils.LJIILIIL(params.LIZ, true, "LivePhotoEffectRestore-downlaod", null);
        return c429090GlMLIZIZ;
    }
}
