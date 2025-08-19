package Y;

import X.C08VT;
import X.C0LCI;
import X.C0R50;
import X.C1339120kqJ;
import X.C1367030lZK;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C418520GMl;
import X.C501180JeL;
import X.C528780Khl;
import X.C528800Khn;
import X.C528810Kho;
import X.C539330Kym;
import X.C540900L3d;
import X.C540910L3e;
import X.C970540bFp;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchFeaturesComponent;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingComponent;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingStatus;
import com.ss.android.ugc.aweme.im.FaceFeatureData;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.SelectStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$LoadStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter;
import com.ss.android.ugc.aweme.poi.content.PoiRecordActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostUIState;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.handler.EffectUGCDataHandler;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS110S1000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public class AObjectS283S0100000_12 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
        }
    }

    public static final void onChanged$13(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        ((PoiRecordActivity) aObjectS283S0100000_12.l0).finish();
    }

    public AObjectS283S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        Job job = ((AlbumSearchCategoryTagComponent) aObjectS283S0100000_12.l0).f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static final void onChanged$1(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        ((AlbumSearchFeaturesComponent) aObjectS283S0100000_12.l0).f.clear();
    }

    public static final void onChanged$10(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJZIJLIL().Z80(true);
    }

    public static final void onChanged$14(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        IMRecognizeSenseLogger.LIZIZ("onPhotoTakenEvent");
        IMRecognizeSenseLogger.LJI((IMRecognizeSenseEntryData) aObjectS283S0100000_12.l0, "im_record_video");
    }

    public static final void onChanged$17(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        C0R50 c0r50 = (C0R50) obj;
        EffectUGCDataHandler effectUGCDataHandler = (EffectUGCDataHandler) aObjectS283S0100000_12.l0;
        if (effectUGCDataHandler.g != null) {
            int iLJIIIIZZ = effectUGCDataHandler.LJIIIIZZ();
            Bundle bundle = c0r50.LJFF;
            if (bundle != null) {
                String str = (String) ((LinkedHashMap) EffectUGCDataHandler.j).get(Integer.valueOf(iLJIIIIZZ));
                if (str == null) {
                    str = "";
                }
                bundle.putString("effect_ugc_data_path", str);
            }
        }
    }

    public static final void onChanged$19(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        IMRecognizeSenseEntryData recognizeSenseData;
        String str;
        boolean z;
        InfiniIMShareModel imShareModel = ((C539330Kym) aObjectS283S0100000_12.l0).getCreationData().getImShareModel();
        if (imShareModel != null) {
            recognizeSenseData = imShareModel.getRecognizeSenseData();
        } else {
            recognizeSenseData = null;
        }
        if (CreationReviewerExtKt.y(((C539330Kym) aObjectS283S0100000_12.l0).getCreationData())) {
            str = "upload";
        } else {
            str = "shoot";
        }
        Integer num = ((C539330Kym) aObjectS283S0100000_12.l0).k;
        if (num != null && num.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        IMRecognizeSenseLogger.LIZJ(recognizeSenseData, "back", str, z);
    }

    public static final void onChanged$4(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetUploadComponent albumId: ");
        sb.append(((EcAssetUploadComponent) aObjectS283S0100000_12.l0).t0().LIZIZ);
        sb.append(" addAssets success observed");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        ((EcAssetUploadComponent) aObjectS283S0100000_12.l0).k.LJI(Unit.INSTANCE);
    }

    public static final void onChanged$18(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        FaceFeatureData data;
        String optionCollectionImage;
        FaceFeatureData data2;
        String faceAlignImage;
        FaceFeaturePickMessage faceFeaturePickMessage = ((IMRecognizeSenseEditComponent) aObjectS283S0100000_12.l0).f13385m;
        if (faceFeaturePickMessage != null && (data2 = faceFeaturePickMessage.getData()) != null && (faceAlignImage = data2.getFaceAlignImage()) != null) {
            IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = (IMRecognizeSenseEditComponent) aObjectS283S0100000_12.l0;
            iMRecognizeSenseEditComponent.getClass();
            iMRecognizeSenseEditComponent.A0(new ALambdaS110S1000000_12(faceAlignImage, 9));
        }
        FaceFeaturePickMessage faceFeaturePickMessage2 = ((IMRecognizeSenseEditComponent) aObjectS283S0100000_12.l0).f13385m;
        if (faceFeaturePickMessage2 != null && (data = faceFeaturePickMessage2.getData()) != null && (optionCollectionImage = data.getOptionCollectionImage()) != null) {
            IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2 = (IMRecognizeSenseEditComponent) aObjectS283S0100000_12.l0;
            iMRecognizeSenseEditComponent2.getClass();
            iMRecognizeSenseEditComponent2.A0(new ALambdaS110S1000000_12(optionCollectionImage, 9));
        }
    }

    public static final void onChanged$3(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        Boolean bool = (Boolean) obj;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasStickerAdded:");
        sb.append(bool);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (!bool.booleanValue() && ((RecordFlashMobStickerScene) aObjectS283S0100000_12.l0).getShortVideoContext().LIZLLL().size() > 0) {
            ShortVideoSegments shortVideoSegmentsLIZLLL = ((RecordFlashMobStickerScene) aObjectS283S0100000_12.l0).getShortVideoContext().LIZLLL();
            Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
            Iterator<TimeSpeedModelExtension> it = shortVideoSegmentsLIZLLL.iterator();
            while (it.hasNext()) {
                it.next().recordExtras.putBoolean("has_flash_mob", false);
            }
        }
    }

    public static final void onChanged$6(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        C540900L3d c540900L3d = (C540900L3d) obj;
        ArrayList<C528780Khl> arrayList = c540900L3d.LIZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().f3277m != null) {
                ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().f3277m.clear();
            }
            EcAssetListSceneAdapter ecAssetListSceneAdapterLLJJJ = ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ();
            ArrayList<C528780Khl> arrayList2 = c540900L3d.LIZ;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator<C528780Khl> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(new C528800Khn(it.next(), 0, 2));
            }
            ecAssetListSceneAdapterLLJJJ.setData(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
        }
        ((EcAssetListScene) aObjectS283S0100000_12.l0).R = !r1.LLJZIJLIL().hasMore();
    }

    public static final void onChanged$7(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        C540900L3d c540900L3d = (C540900L3d) obj;
        ArrayList<C528780Khl> arrayList = c540900L3d.LIZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            List arrayList2 = ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().f3277m;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            ArrayList<C528780Khl> arrayList3 = c540900L3d.LIZ;
            EcAssetListScene ecAssetListScene = (EcAssetListScene) aObjectS283S0100000_12.l0;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<C528780Khl> it = arrayList3.iterator();
            while (it.hasNext()) {
                C528800Khn c528800Khn = new C528800Khn(it.next(), 0, 2);
                if (ecAssetListScene.LLJJJ().u) {
                    SelectStatus value = SelectStatus.SELECT;
                    Intrinsics.checkNotNullParameter(value, "value");
                    c528800Khn.LJII = value;
                    if (value == SelectStatus.NORMAL) {
                        c528800Khn.LIZJ = false;
                    }
                }
                arrayList4.add(c528800Khn);
            }
            arrayList2.addAll(arrayList4);
            ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().LLLLLIL(arrayList2);
        }
        ((EcAssetListScene) aObjectS283S0100000_12.l0).R = !r1.LLJZIJLIL().hasMore();
    }

    public static final void onChanged$12(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        EcTaskItem ecTaskItem;
        Triple triple = (Triple) obj;
        int iIntValue = ((Number) triple.getFirst()).intValue();
        C528780Khl c528780Khl = (C528780Khl) triple.getSecond();
        EcTaskItem ecTaskItem2 = (EcTaskItem) triple.getThird();
        if (((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().LLLLLJIL(iIntValue)) {
            C528800Khn c528800Khn = (C528800Khn) ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().f3277m.get(iIntValue);
            if (c528800Khn != null && (ecTaskItem = c528800Khn.LIZLLL) != null && ecTaskItem.getState() == ecTaskItem2.getState()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcAssetListScene  ");
                sb.append(c528780Khl.LIZIZ);
                sb.append(" uploadAssetState status = ");
                sb.append(c528800Khn.LJ);
                sb.append(", old style == new style return");
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                return;
            }
            c528800Khn.LIZLLL = ecTaskItem2;
            C528810Kho c528810Kho = EcItemStatus.Companion;
            int state = ecTaskItem2.getState();
            c528810Kho.getClass();
            EcItemStatus ecItemStatusLIZ = C528810Kho.LIZ(state);
            Intrinsics.checkNotNullParameter(ecItemStatusLIZ, "<set-?>");
            c528800Khn.LJ = ecItemStatusLIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EcAssetListScene ");
            sb2.append(c528780Khl.LIZIZ);
            sb2.append(' ');
            sb2.append(c528800Khn.LJ);
            sb2.append(" status changed notifyItemChanged ");
            C501180JeL.LIZ(StringBuilderCache.release(sb2));
            ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().notifyItemChanged(iIntValue);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$15(Y.AObjectS283S0100000_12 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.effectmanager.effect.model.Effect r8 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r8
            r3 = 0
            if (r8 == 0) goto Lbc
            java.lang.Object r4 = r7.l0
            com.ss.android.ugc.aweme.record.IMSocialSpecificRecordComponent r4 = (com.ss.android.ugc.aweme.record.IMSocialSpecificRecordComponent) r4
            r4.getClass()
            java.lang.String r0 = r8.getSdkExtra()
            boolean r0 = X.C1020003s3.LIZIZ(r0)
            r2 = 1
            if (r0 != 0) goto L67
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = r8.getSdkExtra()     // Catch: java.lang.Throwable -> L64
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "im_social_effect"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L3c
            java.lang.String r0 = "duet_type"
            int r0 = r1.optInt(r0, r3)     // Catch: java.lang.Throwable -> L64
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L3c
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L64
            if (r0 != r2) goto L3c
            r8 = 1
            goto L3d
        L3c:
            r8 = 0
        L3d:
            if (r1 == 0) goto L5b
            java.lang.String r0 = "duet_info"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L5b
            java.lang.String r0 = "is_video_record"
            int r0 = r1.optInt(r0, r3)     // Catch: java.lang.Throwable -> L6a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L5b
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L6a
            if (r0 != r2) goto L5b
            r7 = 1
            goto L5c
        L5b:
            r7 = 0
        L5c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L62
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L62
            goto L7e
        L62:
            r6 = move-exception
            goto L6c
        L64:
            r6 = move-exception
            r8 = 0
            goto L6b
        L67:
            r8 = 0
            r7 = 1
            goto L81
        L6a:
            r6 = move-exception
        L6b:
            r7 = 1
        L6c:
            java.lang.String r5 = "c.s.a.u.aw.rec.IMSocialSpecificRecordComponent"
            java.lang.String r2 = "getDuetEffectInfo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r0)
        L7e:
            kotlin.Result.m1869exceptionOrNullimpl(r0)
        L81:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r2.<init>(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r1 == 0) goto La8
            r4.s0(r0)
            return
        La8:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.IMSupportSocialEffectExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto Lb8
            r3 = 1
        Lb8:
            r4.s0(r3)
            return
        Lbc:
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.record.IMSocialSpecificRecordComponent r0 = (com.ss.android.ugc.aweme.record.IMSocialSpecificRecordComponent) r0
            r0.s0(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS283S0100000_12.onChanged$15(Y.AObjectS283S0100000_12, java.lang.Object):void");
    }

    public static final void onChanged$16(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        String strRelease;
        EffectUGCDataHandler effectUGCDataHandler = (EffectUGCDataHandler) aObjectS283S0100000_12.l0;
        Effect effect = effectUGCDataHandler.g;
        if (effect != null) {
            int iLJIIIIZZ = effectUGCDataHandler.LJIIIIZZ();
            if (iLJIIIIZZ == 0) {
                EffectUGCDataHandler effectUGCDataHandler2 = (EffectUGCDataHandler) aObjectS283S0100000_12.l0;
                effectUGCDataHandler2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(effectUGCDataHandler2.b.F, DraftResourceType.ROOT));
                sb.append("effect_ugc_write_dir");
                String str = File.separator;
                sb.append(str);
                sb.append(effect.getEffectId());
                sb.append(str);
                sb.append(System.currentTimeMillis());
                strRelease = StringBuilderCache.release(sb);
                if (FileUtils.LIZJ(strRelease)) {
                    FileUtils.LJIJ(strRelease);
                }
                File file = new File(strRelease);
                if (!file.exists()) {
                    file.mkdirs();
                }
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createEffectCachePath operateGlobalAllowedPaths add path=");
                sb2.append(strRelease);
                C1G59.LJIILJJIL(c418520GMl, "EffectUGCDataHandler", StringBuilderCache.release(sb2));
                VEUtils.setGlobalAllowedPaths(new String[]{strRelease});
            } else {
                strRelease = "";
            }
            IEffectController effectController = ((EffectUGCDataHandler) aObjectS283S0100000_12.l0).c.l0().getEffectController();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(effect.getUnzipPath());
            sb3.append("_WriteEffectUGC");
            effectController.setRenderCacheString(StringBuilderCache.release(sb3), strRelease);
            EffectUGCDataHandler.j.put(Integer.valueOf(iLJIIIIZZ), strRelease);
            C970540bFp c970540bFp = C970540bFp.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("send write path to effect, path = ");
            sb4.append(strRelease);
            C1G59.LJIILIIL(c970540bFp, StringBuilderCache.release(sb4));
        }
    }

    public static final void onChanged$2(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        long jLongValue;
        GeneralPostUIState generalPostUIState = (GeneralPostUIState) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive: loadUIState=");
        sb.append(generalPostUIState);
        C0LCI.LIZIZ(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(generalPostUIState, GeneralPostUIState.LOADING.INSTANCE)) {
            GeneralPostLoadingComponent generalPostLoadingComponent = (GeneralPostLoadingComponent) aObjectS283S0100000_12.l0;
            GeneralPostLoadingStatus status = GeneralPostLoadingStatus.LOADING;
            generalPostLoadingComponent.getClass();
            Intrinsics.checkNotNullParameter(status, "status");
            generalPostLoadingComponent.setState(new ALambdaS896S0100000_12(status, 352));
            ((GeneralPostLoadingComponent) aObjectS283S0100000_12.l0).e = System.currentTimeMillis();
            GeneralPostLoadingComponent generalPostLoadingComponent2 = (GeneralPostLoadingComponent) aObjectS283S0100000_12.l0;
            Long readyResourceSize = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().getReadyResourceSize(((GeneralPostLoadingComponent) aObjectS283S0100000_12.l0).t0().LIZJ);
            if (readyResourceSize != null) {
                jLongValue = readyResourceSize.longValue();
            } else {
                jLongValue = 0;
            }
            generalPostLoadingComponent2.f = jLongValue;
            return;
        }
        if (Intrinsics.areEqual(generalPostUIState, GeneralPostUIState.SUCCESS.INSTANCE)) {
            ((GeneralPostLoadingComponent) aObjectS283S0100000_12.l0).u0("success", "");
            C2274291DtI.LJ((GeneralPostLoadingComponent) aObjectS283S0100000_12.l0).finish();
        } else {
            if (generalPostUIState instanceof GeneralPostUIState.FAIL_AND_RETRY) {
                ((GeneralPostLoadingComponent) aObjectS283S0100000_12.l0).u0("fail", generalPostUIState.getReason());
                GeneralPostLoadingComponent generalPostLoadingComponent3 = (GeneralPostLoadingComponent) aObjectS283S0100000_12.l0;
                GeneralPostLoadingStatus status2 = GeneralPostLoadingStatus.FAIL_AND_RETRY;
                generalPostLoadingComponent3.getClass();
                Intrinsics.checkNotNullParameter(status2, "status");
                generalPostLoadingComponent3.setState(new ALambdaS896S0100000_12(status2, 352));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$9(Y.AObjectS283S0100000_12 r5, java.lang.Object r6) {
        /*
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r3 = r5.l0
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene r3 = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter r4 = r3.LLJJJ()
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r6.iterator()
        L1c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r1.next()
            X.0Khl r0 = (X.C528780Khl) r0
            java.lang.String r0 = r0.LIZIZ
            r2.add(r0)
            goto L1c
        L2e:
            r4.LLLLLJLJLL(r2)
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter r0 = r3.LLJJJ()
            java.util.List<T> r1 = r0.f3277m
            if (r1 == 0) goto L59
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L97
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L97
        L46:
            X.0KgB r0 = r3.LLJLLIL()
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus r0 = r0.currentStatus()
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus r1 = com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus.IDLE
            if (r0 == r1) goto L59
            X.0KgB r0 = r3.LLJLLIL()
            r0.QD(r1)
        L59:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene r0 = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene) r0
            X.0Khm r0 = r0.LLJJJIL()
            java.util.concurrent.CopyOnWriteArrayList<X.0Khl> r0 = r0.LJFF
            if (r0 == 0) goto L6b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L96
        L6b:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene r0 = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene) r0
            kotlin.Lazy r0 = r0.G
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            r2 = 8
            r0.setVisibility(r2)
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene r1 = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene) r1
            kotlin.Lazy r0 = r1.M
            java.lang.Object r0 = r0.getValue()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setVisibility(r2)
            kotlin.Lazy r0 = r1.L
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            r0.setVisibility(r2)
        L96:
            return
        L97:
            java.util.Iterator r2 = r1.iterator()
        L9b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r2.next()
            X.0Khn r0 = (X.C528800Khn) r0
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus r1 = r0.LJ
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus r0 = com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus.IDLE
            if (r1 != r0) goto L59
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS283S0100000_12.onChanged$9(Y.AObjectS283S0100000_12, java.lang.Object):void");
    }

    public static final void onChanged$5(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        boolean z;
        boolean z2;
        EcTaskStatus ecTaskStatus = (EcTaskStatus) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadStatusEvent status = ");
        sb.append(ecTaskStatus);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aObjectS283S0100000_12.l0;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatusLE = ecAssetListScene.LLJZIJLIL().LE();
        Intrinsics.checkNotNull(ecTaskStatus);
        ecAssetListScene.LLLJIL(ecAssetListApi$LoadStatusLE);
        CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList = ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJIL().LJFF;
        boolean z3 = true;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            EcAssetListScene ecAssetListScene2 = (EcAssetListScene) aObjectS283S0100000_12.l0;
            ((ImageView) ecAssetListScene2.M.getValue()).setVisibility(8);
            ((View) ecAssetListScene2.L.getValue()).setVisibility(8);
        } else {
            ((ImageView) ((EcAssetListScene) aObjectS283S0100000_12.l0).M.getValue()).setVisibility(0);
            ((View) ((EcAssetListScene) aObjectS283S0100000_12.l0).L.getValue()).setVisibility(ecTaskStatus.getHeaderViewStatus().LIZ);
            ((ImageView) ((EcAssetListScene) aObjectS283S0100000_12.l0).M.getValue()).setImageResource(ecTaskStatus.getHeaderViewStatus().LIZIZ);
        }
        if (ecTaskStatus == EcTaskStatus.IDLE) {
            EcAssetListScene ecAssetListScene3 = (EcAssetListScene) aObjectS283S0100000_12.l0;
            if (!ecAssetListScene3.b1) {
                ecAssetListScene3.LLLILZ().setVisibility(8);
            }
            EcAssetListScene ecAssetListScene4 = (EcAssetListScene) aObjectS283S0100000_12.l0;
            if (ecAssetListScene4.P0 > 0) {
                ecAssetListScene4.LLJJIJIIJIL();
                ((EcAssetListScene) aObjectS283S0100000_12.l0).LLLIIL().setAlpha(1.0f);
            }
            ((TextView) ((EcAssetListScene) aObjectS283S0100000_12.l0).E.getValue()).setMaxEms(10);
        } else {
            ((EcAssetListScene) aObjectS283S0100000_12.l0).LLLILZ().setVisibility(0);
            EcAssetListScene ecAssetListScene5 = (EcAssetListScene) aObjectS283S0100000_12.l0;
            Object value = ecAssetListScene5.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ecAssetListScene5.getActivity(), R.color.__res_0x7f060187));
            ((EcAssetListScene) aObjectS283S0100000_12.l0).LLLIIL().setAlpha(0.5f);
            ((TextView) ((EcAssetListScene) aObjectS283S0100000_12.l0).E.getValue()).setMaxEms(6);
        }
        EcAssetListScene ecAssetListScene6 = (EcAssetListScene) aObjectS283S0100000_12.l0;
        if (ecTaskStatus == EcTaskStatus.RUNNING) {
            z2 = true;
        } else {
            z2 = false;
        }
        ecAssetListScene6.T = z2;
        if (ecTaskStatus != EcTaskStatus.PAUSED && ecTaskStatus != EcTaskStatus.FAILED) {
            z3 = false;
        }
        ecAssetListScene6.U = z3;
    }

    public static final void onChanged$8(AObjectS283S0100000_12 aObjectS283S0100000_12, Object obj) {
        int i;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus = (EcAssetListApi$LoadStatus) obj;
        if (ecAssetListApi$LoadStatus == null) {
            i = -1;
        } else {
            i = C540910L3e.LIZ[ecAssetListApi$LoadStatus.ordinal()];
        }
        switch (i) {
            case 1:
                EcAssetListScene ecAssetListScene = (EcAssetListScene) aObjectS283S0100000_12.l0;
                ecAssetListScene.LLLFF().setVisibility(0);
                ecAssetListScene.LLL().setVisibility(8);
                ecAssetListScene.LLLIIIIL().setVisibility(8);
                Object value = ecAssetListScene.f11206t.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((DoubleColorBallAnimationView) value).LIZIZ();
                break;
            case 2:
                EcAssetListScene ecAssetListScene2 = (EcAssetListScene) aObjectS283S0100000_12.l0;
                ecAssetListScene2.LLLFF().setVisibility(8);
                ecAssetListScene2.LLL().setVisibility(8);
                ecAssetListScene2.LLLIIIIL().setVisibility(0);
                Object value2 = ecAssetListScene2.f11206t.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ((DoubleColorBallAnimationView) value2).e = false;
                Collection collection = ecAssetListScene2.LLJJJ().f3277m;
                if (collection != null && !collection.isEmpty()) {
                    ecAssetListScene2.LLJJJ().f3277m.clear();
                    break;
                }
                break;
            case 3:
                EcAssetListScene ecAssetListScene3 = (EcAssetListScene) aObjectS283S0100000_12.l0;
                ecAssetListScene3.LLLFF().setVisibility(8);
                ecAssetListScene3.LLL().setVisibility(0);
                ecAssetListScene3.LLLIIIIL().setVisibility(8);
                Object value3 = ecAssetListScene3.f11206t.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((DoubleColorBallAnimationView) value3).e = false;
                break;
            case 4:
                EcAssetListScene ecAssetListScene4 = (EcAssetListScene) aObjectS283S0100000_12.l0;
                ecAssetListScene4.LLLFF().setVisibility(8);
                ecAssetListScene4.LLL().setVisibility(8);
                ecAssetListScene4.LLLIIIIL().setVisibility(0);
                break;
            case 5:
                ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ().showLoadMoreLoading();
                break;
            case 6:
                EcAssetListScene ecAssetListScene5 = (EcAssetListScene) aObjectS283S0100000_12.l0;
                if (!ecAssetListScene5.LLJZIJLIL().hasMore()) {
                    ecAssetListScene5.R = true;
                    ecAssetListScene5.LLLJL();
                    break;
                }
                break;
            case 7:
                EcAssetListSceneAdapter ecAssetListSceneAdapterLLJJJ = ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJJJ();
                C1367030lZK c1367030lZK = ecAssetListSceneAdapterLLJJJ.j;
                if (c1367030lZK != null) {
                    AVStatusView aVStatusView = (AVStatusView) c1367030lZK.itemView;
                    aVStatusView.setVisibility(0);
                    aVStatusView.setStatus(2);
                }
                ecAssetListSceneAdapterLLJJJ.b = 2;
                break;
            case 8:
                EcAssetListScene ecAssetListScene6 = (EcAssetListScene) aObjectS283S0100000_12.l0;
                EcAssetListSceneAdapter ecAssetListSceneAdapterLLJJJ2 = ecAssetListScene6.LLJJJ();
                C1367030lZK c1367030lZK2 = ecAssetListSceneAdapterLLJJJ2.j;
                if (c1367030lZK2 != null) {
                    AVStatusView aVStatusView2 = (AVStatusView) c1367030lZK2.itemView;
                    aVStatusView2.LIZIZ();
                    aVStatusView2.setVisibility(8);
                }
                ecAssetListSceneAdapterLLJJJ2.b = -1;
                ecAssetListSceneAdapterLLJJJ2.h = -1L;
                ecAssetListSceneAdapterLLJJJ2.notifyItemRangeRemoved(ecAssetListSceneAdapterLLJJJ2.getItemCount() - 1, 1);
                if (!ecAssetListScene6.LLJZIJLIL().hasMore()) {
                    ecAssetListScene6.R = true;
                    ecAssetListScene6.LLLJL();
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (ecAssetListApi$LoadStatus == EcAssetListApi$LoadStatus.LOADING || ecAssetListApi$LoadStatus == EcAssetListApi$LoadStatus.EMPTY || ecAssetListApi$LoadStatus == EcAssetListApi$LoadStatus.FAILED) {
            ((ImageView) ((EcAssetListScene) aObjectS283S0100000_12.l0).M.getValue()).setVisibility(8);
            ((View) ((EcAssetListScene) aObjectS283S0100000_12.l0).L.getValue()).setVisibility(8);
        }
        EcAssetListScene ecAssetListScene7 = (EcAssetListScene) aObjectS283S0100000_12.l0;
        Intrinsics.checkNotNull(ecAssetListApi$LoadStatus);
        ((EcAssetListScene) aObjectS283S0100000_12.l0).LLJLLIL().currentStatus();
        ecAssetListScene7.LLLJIL(ecAssetListApi$LoadStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02bd A[Catch: Exception -> 0x046c, TryCatch #0 {Exception -> 0x046c, blocks: (B:22:0x0236, B:24:0x0240, B:31:0x024d, B:32:0x0280, B:34:0x0286, B:36:0x0291, B:37:0x0293, B:39:0x0299, B:45:0x02af, B:46:0x02b1, B:71:0x0322, B:74:0x032f, B:76:0x033e, B:78:0x0342, B:80:0x0356, B:81:0x035d, B:48:0x02bd, B:50:0x02c3, B:52:0x02c9, B:54:0x02d1, B:55:0x02d5, B:57:0x02db, B:59:0x02e6, B:60:0x02e8, B:62:0x02ff, B:63:0x0301, B:68:0x0314, B:69:0x0316), top: B:105:0x0236 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x045e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$11(Y.AObjectS283S0100000_12 r9, java.lang.Object r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS283S0100000_12.onChanged$11(Y.AObjectS283S0100000_12, java.lang.Object):void");
    }
}
