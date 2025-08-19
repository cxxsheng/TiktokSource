package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755480TdX {
    public AwemeDraft LIZ;
    public final Lazy LIZIZ = LazyKt__LazyKt.lazyOf(new Object() { // from class: X.0Tda
    });

    public final long LIZ() {
        AbstractC755490TdY abstractC755490TdY;
        final AwemeDraft awemeDraft = this.LIZ;
        if (awemeDraft == null || !awemeDraft.LLJL()) {
            return 0L;
        }
        this.LIZIZ.getValue().getClass();
        if (awemeDraft.LLJILJIL()) {
            abstractC755490TdY = new AbstractC755490TdY(awemeDraft) { // from class: X.0TdV
                @Override // X.AbstractC755490TdY
                public final long LIZ() {
                    String str;
                    ArrayList<String> arrayList;
                    List listFilterNotNull;
                    long jLIZJ = AbstractC755490TdY.LIZJ(this.LIZ.LLIILII()) + 0;
                    MvCreateVideoData mvCreateVideoDataLJLI = this.LIZ.LJLI();
                    if (mvCreateVideoDataLJLI != null && (arrayList = mvCreateVideoDataLJLI.selectMediaList) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList)) != null) {
                        Iterator it = listFilterNotNull.iterator();
                        while (it.hasNext()) {
                            jLIZJ += AbstractC755490TdY.LIZJ((String) it.next());
                        }
                    }
                    MvCreateVideoData mvCreateVideoDataLJLI2 = this.LIZ.LJLI();
                    String coverPath = null;
                    if (mvCreateVideoDataLJLI2 != null) {
                        str = mvCreateVideoDataLJLI2.videoCoverImgPath;
                    } else {
                        str = null;
                    }
                    long jLIZJ2 = jLIZJ + AbstractC755490TdY.LIZJ(str);
                    VideoImageMixFastImportData videoImageMixFastImportDataLLIILZL = this.LIZ.LLIILZL();
                    if (videoImageMixFastImportDataLLIILZL != null) {
                        coverPath = videoImageMixFastImportDataLLIILZL.getCoverPath();
                    }
                    return jLIZJ2 + AbstractC755490TdY.LIZJ(coverPath);
                }

                @Override // X.AbstractC755490TdY
                public final long LIZIZ() {
                    long j;
                    ArrayList<EffectPointModel> arrayListLIZ;
                    String strLJIIL = null;
                    C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                    if (this.LIZ.LJJJJJL() != 0) {
                        String filterFolder = C2268221DjV.LIZ().LJJZZI().LJFF().getFilter(this.LIZ.LJJJJJL()).getFilterFolder();
                        C761360Tn1 c761360Tn1 = new C761360Tn1();
                        c761360Tn1.LIZ(c426950Ghu);
                        c761360Tn1.LIZJ(filterFolder);
                        j = c426950Ghu.LIZJ + 0;
                    } else {
                        j = 0;
                    }
                    HashSet hashSet = new HashSet();
                    C0TO9 c0to9LJJIJL = this.LIZ.LJJIJL();
                    if (c0to9LJJIJL != null) {
                        strLJIIL = c0to9LJJIJL.LJIIL();
                    }
                    if (strLJIIL != null) {
                        c426950Ghu.LIZJ = 0L;
                        if (!TextUtils.isEmpty(this.LIZ.LJJIJL().LJIIL())) {
                            String strLJIIL2 = this.LIZ.LJJIJL().LJIIL();
                            Intrinsics.checkNotNull(strLJIIL2);
                            hashSet.add(strLJIIL2);
                        }
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        c426950Ghu.LIZJ = 0L;
                        C761360Tn1 c761360Tn12 = new C761360Tn1();
                        c761360Tn12.LIZ(c426950Ghu);
                        c761360Tn12.LIZJ(str);
                        j += c426950Ghu.LIZJ;
                    }
                    long jLIZJ = j + AbstractC755490TdY.LIZJ(this.LIZ.LJJZZI());
                    EffectListModel effectListModelLJJJI = this.LIZ.LJJJI();
                    if (effectListModelLJJJI != null && (arrayListLIZ = effectListModelLJJJI.LIZ()) != null && (!arrayListLIZ.isEmpty())) {
                        ArrayList<EffectPointModel> arrayListLIZ2 = this.LIZ.LJJJI().LIZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLIZ2, "getEffectPointModels(...)");
                        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayListLIZ2);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listFilterNotNull) {
                            if (((EffectPointModel) obj).getResDir() != null) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            EffectPointModel effectPointModel = (EffectPointModel) it2.next();
                            c426950Ghu.LIZJ = 0L;
                            C761360Tn1 c761360Tn13 = new C761360Tn1();
                            c761360Tn13.LIZ(c426950Ghu);
                            c761360Tn13.LIZJ(effectPointModel.getResDir());
                            jLIZJ += c426950Ghu.LIZJ;
                        }
                    }
                    MvCreateVideoData mvCreateVideoDataLJLI = this.LIZ.LJLI();
                    if (mvCreateVideoDataLJLI != null && mvCreateVideoDataLJLI.mvResUnzipPath != null) {
                        String str2 = this.LIZ.LJLI().mvResUnzipPath;
                        c426950Ghu.LIZJ = 0L;
                        C761360Tn1 c761360Tn14 = new C761360Tn1();
                        c761360Tn14.LIZ(c426950Ghu);
                        c761360Tn14.LIZJ(str2);
                        return jLIZJ + c426950Ghu.LIZJ;
                    }
                    return jLIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(awemeDraft);
                    Intrinsics.checkNotNullParameter(awemeDraft, "draft");
                }
            };
        } else {
            abstractC755490TdY = new AbstractC755490TdY(awemeDraft) { // from class: X.0TdW
                @Override // X.AbstractC755490TdY
                public final long LIZ() {
                    String str;
                    ArrayList<String> arrayList;
                    List listFilterNotNull;
                    long jLIZJ = AbstractC755490TdY.LIZJ(this.LIZ.LLIILII()) + 0;
                    MvCreateVideoData mvCreateVideoDataLJLI = this.LIZ.LJLI();
                    if (mvCreateVideoDataLJLI != null && (arrayList = mvCreateVideoDataLJLI.selectMediaList) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList)) != null) {
                        Iterator it = listFilterNotNull.iterator();
                        while (it.hasNext()) {
                            jLIZJ += AbstractC755490TdY.LIZJ((String) it.next());
                        }
                    }
                    MvCreateVideoData mvCreateVideoDataLJLI2 = this.LIZ.LJLI();
                    if (mvCreateVideoDataLJLI2 != null) {
                        str = mvCreateVideoDataLJLI2.videoCoverImgPath;
                    } else {
                        str = null;
                    }
                    return jLIZJ + AbstractC755490TdY.LIZJ(str);
                }

                @Override // X.AbstractC755490TdY
                public final long LIZIZ() {
                    long j;
                    ArrayList<EffectPointModel> arrayListLIZ;
                    List listFilterNotNull;
                    String strLJIIL = null;
                    C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                    if (this.LIZ.LJJJJJL() != 0) {
                        String filterFolder = C2268221DjV.LIZ().LJJZZI().LJFF().getFilter(this.LIZ.LJJJJJL()).getFilterFolder();
                        C761360Tn1 c761360Tn1 = new C761360Tn1();
                        c761360Tn1.LIZ(c426950Ghu);
                        c761360Tn1.LIZJ(filterFolder);
                        j = c426950Ghu.LIZJ + 0;
                    } else {
                        j = 0;
                    }
                    HashSet hashSet = new HashSet();
                    C0TO9 c0to9LJJIJL = this.LIZ.LJJIJL();
                    if (c0to9LJJIJL != null) {
                        strLJIIL = c0to9LJJIJL.LJIIL();
                    }
                    if (strLJIIL != null) {
                        c426950Ghu.LIZJ = 0L;
                        if (!TextUtils.isEmpty(this.LIZ.LJJIJL().LJIIL())) {
                            String strLJIIL2 = this.LIZ.LJJIJL().LJIIL();
                            Intrinsics.checkNotNull(strLJIIL2);
                            hashSet.add(strLJIIL2);
                        }
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        c426950Ghu.LIZJ = 0L;
                        C761360Tn1 c761360Tn12 = new C761360Tn1();
                        c761360Tn12.LIZ(c426950Ghu);
                        c761360Tn12.LIZJ(str);
                        j += c426950Ghu.LIZJ;
                    }
                    long jLIZJ = j + AbstractC755490TdY.LIZJ(this.LIZ.LJJZZI());
                    EffectListModel effectListModelLJJJI = this.LIZ.LJJJI();
                    if (effectListModelLJJJI != null && (arrayListLIZ = effectListModelLJJJI.LIZ()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayListLIZ)) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listFilterNotNull) {
                            if (((EffectPointModel) obj).getResDir() != null) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            EffectPointModel effectPointModel = (EffectPointModel) it2.next();
                            c426950Ghu.LIZJ = 0L;
                            C761360Tn1 c761360Tn13 = new C761360Tn1();
                            c761360Tn13.LIZ(c426950Ghu);
                            c761360Tn13.LIZJ(effectPointModel.getResDir());
                            jLIZJ += c426950Ghu.LIZJ;
                        }
                    }
                    MvCreateVideoData mvCreateVideoDataLJLI = this.LIZ.LJLI();
                    if (mvCreateVideoDataLJLI != null && mvCreateVideoDataLJLI.mvResUnzipPath != null) {
                        String str2 = this.LIZ.LJLI().mvResUnzipPath;
                        c426950Ghu.LIZJ = 0L;
                        C761360Tn1 c761360Tn14 = new C761360Tn1();
                        c761360Tn14.LIZ(c426950Ghu);
                        c761360Tn14.LIZJ(str2);
                        return jLIZJ + c426950Ghu.LIZJ;
                    }
                    return jLIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(awemeDraft);
                    Intrinsics.checkNotNullParameter(awemeDraft, "draft");
                }
            };
        }
        String strLIZ = C751650TTs.LIZ(abstractC755490TdY.LIZ);
        C426950Ghu c426950Ghu = new C426950Ghu(null, C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ(), 1);
        if (strLIZ.length() > 0) {
            C761360Tn1 c761360Tn1 = new C761360Tn1();
            c761360Tn1.LIZ(c426950Ghu);
            c761360Tn1.LIZJ(strLIZ);
        }
        return c426950Ghu.LIZJ + 0 + abstractC755490TdY.LIZIZ() + abstractC755490TdY.LIZ();
    }
}
