package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417340GHx implements C0GJ3 {
    public final AICreationTaskInfo LIZ;

    @Override // X.C0GJ3
    public final Effect LIZ() {
        return null;
    }

    @Override // X.C0GJ3
    public final UGCFusionResultAlgorithmLabel LIZJ() {
        return null;
    }

    @Override // X.C0GJ3
    public final List<UGCFusionPostProcessResource> LJ() {
        return null;
    }

    @Override // X.C0GJ3
    public final String LJFF() {
        return null;
    }

    @Override // X.C0GJ3
    public final String LJIIIZ() {
        return "";
    }

    @Override // X.C0GJ3
    public final SaveLocalMedias LJIIJ() {
        return null;
    }

    @Override // X.C0GJ3
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.C0GJ3
    public final AICreationTaskInfo LJI() {
        return this.LIZ;
    }

    @Override // X.C0GJ3
    public final ProcessType processType() {
        return ProcessType.OLD;
    }

    @Override // X.C0GJ3
    public final String LJII() {
        return this.LIZ.LJIILL;
    }

    @Override // X.C0GJ3
    public final Effect LJIIIIZZ() {
        return this.LIZ.LJIIL;
    }

    @Override // X.C0GJ3
    public final AiGenerationTaskMediaEnum getMediaType() {
        return this.LIZ.getMediaType();
    }

    @Override // X.C0GJ3
    public final String LIZIZ() {
        return EditReportModelKt.LJ(this.LIZ.getSavePath());
    }

    @Override // X.C0GJ3
    public final List<String> LJIILIIL() {
        List<String> list = this.LIZ.LJIIJ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.C0GJ3
    public final String LIZLLL() {
        String str;
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 6}).contains(Integer.valueOf(this.LIZ.getAigcType())) || (str = this.LIZ.LJIJ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.C0GJ3
    public final List<AigcMedia> LJIIJJI() {
        String imagePath;
        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo;
        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo2;
        String strRelease;
        List<AigcMedia> listListOf;
        int i = C417330GHw.LIZ[this.LIZ.getMediaType().ordinal()];
        String videoPath = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                List<String> list = this.LIZ.LJIIJJI;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new AigcMedia("image", (String) it.next(), null, null, null, null, null));
                    }
                    return arrayList;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.getSavePath());
                C0GKP c0gkp = UnifyAIGCEditEffectComponent.Q;
                c0gkp.getClass();
                String str = UnifyAIGCEditEffectComponent.U;
                sb.append(str);
                if (FileUtils.LIZ(StringBuilderCache.release(sb))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZ.getSavePath());
                    c0gkp.getClass();
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.LIZ.getSavePath());
                    c0gkp.getClass();
                    String str2 = UnifyAIGCEditEffectComponent.T;
                    sb3.append(str2);
                    if (FileUtils.LIZ(StringBuilderCache.release(sb3))) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this.LIZ.getSavePath());
                        c0gkp.getClass();
                        sb4.append(str2);
                        strRelease = StringBuilderCache.release(sb4);
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(this.LIZ.getSavePath());
                        c0gkp.getClass();
                        String str3 = UnifyAIGCEditEffectComponent.S;
                        sb5.append(str3);
                        if (FileUtils.LIZ(StringBuilderCache.release(sb5))) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(this.LIZ.getSavePath());
                            c0gkp.getClass();
                            sb6.append(str3);
                            strRelease = StringBuilderCache.release(sb6);
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                if (strRelease != null && (listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AigcMedia("image", strRelease, null, null, null, null, null))) != null) {
                    return listListOf;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            String savePath = this.LIZ.getSavePath();
            Intrinsics.checkNotNullParameter(savePath, "savePath");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(savePath);
            sb7.append("video_0.mp4");
            String strRelease2 = StringBuilderCache.release(sb7);
            if (!com.ss.android.ugc.tools.utils.FileUtils.LIZJ(strRelease2)) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(savePath);
                sb8.append("aiDance.mp4");
                strRelease2 = StringBuilderCache.release(sb8);
                if (!com.ss.android.ugc.tools.utils.FileUtils.LIZJ(strRelease2)) {
                    strRelease2 = "";
                }
            }
            return CollectionsKt__CollectionsJVMKt.listOf(new AigcMedia(UGCMonitor.TYPE_VIDEO, strRelease2, null, null, null, null, null));
        }
        List<AIGenerationLivePhotoInfo> list2 = this.LIZ.LJIJJ;
        if (list2 != null && (aIGenerationLivePhotoInfo2 = (AIGenerationLivePhotoInfo) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
            imagePath = aIGenerationLivePhotoInfo2.getImagePath();
        } else {
            imagePath = null;
        }
        List<AIGenerationLivePhotoInfo> list3 = this.LIZ.LJIJJ;
        if (list3 != null && (aIGenerationLivePhotoInfo = (AIGenerationLivePhotoInfo) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
            videoPath = aIGenerationLivePhotoInfo.getVideoPath();
        }
        if (StringExtKt.isNotNullOrEmpty(imagePath) && StringExtKt.isNotNullOrEmpty(videoPath)) {
            Intrinsics.checkNotNull(videoPath);
            Intrinsics.checkNotNull(imagePath);
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AigcMedia[]{new AigcMedia(UGCMonitor.TYPE_VIDEO, videoPath, null, null, null, null, null), new AigcMedia("image", imagePath, null, null, null, null, null)});
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C417340GHx(AICreationTaskInfo taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.LIZ = taskInfo;
    }
}
