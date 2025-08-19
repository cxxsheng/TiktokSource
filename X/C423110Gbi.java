package X;

import X.C1DWT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* renamed from: X.0Gbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423110Gbi extends AbstractC1023460cdB<MaterialDetail, InspireListResponse> {
    public final C423150Gbm a = new C423150Gbm(this);

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        InspireListResponse inspireListResponse = (InspireListResponse) this.mData;
        if (inspireListResponse != null) {
            return inspireListResponse.getHasMore();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<MaterialDetail> getItems() {
        List<MaterialDetail> listEmptyList;
        InspireListResponse inspireListResponse = (InspireListResponse) this.mData;
        if (inspireListResponse == null || (listEmptyList = inspireListResponse.getMaterial()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 1;
        LJIIJJI(12, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long longCursor;
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 4;
        InspireListResponse inspireListResponse = (InspireListResponse) this.mData;
        if (inspireListResponse != null) {
            longCursor = inspireListResponse.getLongCursor();
        } else {
            longCursor = 0;
        }
        LJIIJJI(10, longCursor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v30, types: [T, com.ss.android.ugc.aweme.inspire.model.InspireListResponse] */
    /* JADX WARN: Type inference failed for: r2v42, types: [T, com.ss.android.ugc.aweme.inspire.model.InspireListResponse] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.inspire.model.InspireListResponse, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        Long lValueOf;
        Boolean boolValueOf;
        List<MaterialDetail> listEmptyList;
        Object objCreateFailure;
        boolean hasMore;
        Object objCreateFailure2;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        String str2;
        List<MaterialDetail> listEmptyList2;
        Object objCreateFailure3;
        List<MaterialDetail> material;
        ?? r5 = (InspireListResponse) obj;
        boolean hasMore2 = true;
        if (r5 != 0 && (material = r5.getMaterial()) != null && !material.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectTemplateCollectionModel.handleData mListQueryType ");
        sb.append(this.mListQueryType);
        sb.append(", mIsNewDataEmpty ");
        sb.append(this.mIsNewDataEmpty);
        sb.append(" \nlongCursor ");
        if (r5 != 0) {
            lValueOf = Long.valueOf(r5.getLongCursor());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", hasMore ");
        if (r5 != 0) {
            boolValueOf = Boolean.valueOf(r5.getHasMore());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ToolsLogUtil.i(c1dwt, StringBuilderCache.release(sb));
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                T t2 = this.mData;
                if (t2 == 0) {
                    this.mData = r5;
                    C423150Gbm c423150Gbm = this.a;
                    if (r5 == 0 || (listEmptyList2 = r5.getMaterial()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listEmptyList2) {
                        if (RecordInspireKt.LIZ((MaterialDetail) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            objCreateFailure3 = C423090Gbg.LIZ((MaterialDetail) it.next());
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.pr.mo.eff8", "hd", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure3) && objCreateFailure3 != null) {
                            arrayList2.add(objCreateFailure3);
                        }
                    }
                    if (r5 != 0) {
                        hasMore2 = r5.getHasMore();
                    }
                    c423150Gbm.LIZJ(arrayList2, hasMore2);
                } else if (!this.mIsNewDataEmpty) {
                    List<MaterialDetail> material2 = ((InspireListResponse) t2).getMaterial();
                    if (material2 == null) {
                        material2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNull(r5);
                    List<MaterialDetail> material3 = r5.getMaterial();
                    if (material3 == null) {
                        material3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (MaterialDetail materialDetail : material3) {
                        if (RecordInspireKt.LIZ(materialDetail)) {
                            if (!(material2 instanceof Collection) || !material2.isEmpty()) {
                                Iterator<T> it2 = material2.iterator();
                                while (it2.hasNext()) {
                                    TemplateResponseItem template = ((MaterialDetail) it2.next()).getTemplate();
                                    if (template != null) {
                                        lValueOf2 = Long.valueOf(template.getId());
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    TemplateResponseItem template2 = materialDetail.getTemplate();
                                    if (template2 != null) {
                                        lValueOf3 = Long.valueOf(template2.getId());
                                    } else {
                                        lValueOf3 = null;
                                    }
                                    if (Intrinsics.areEqual(lValueOf2, lValueOf3)) {
                                        break;
                                    }
                                }
                            }
                            arrayList3.add(materialDetail);
                        } else {
                            if (!(material2 instanceof Collection) || !material2.isEmpty()) {
                                Iterator<T> it3 = material2.iterator();
                                while (it3.hasNext()) {
                                    NewFaceStickerBean effect = ((MaterialDetail) it3.next()).getEffect();
                                    if (effect != null) {
                                        str = effect.id;
                                    } else {
                                        str = null;
                                    }
                                    NewFaceStickerBean effect2 = materialDetail.getEffect();
                                    if (effect2 != null) {
                                        str2 = effect2.id;
                                    } else {
                                        str2 = null;
                                    }
                                    if (Intrinsics.areEqual(str, str2)) {
                                        break;
                                    }
                                }
                            }
                            arrayList3.add(materialDetail);
                        }
                    }
                    C423150Gbm c423150Gbm2 = this.a;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        if (RecordInspireKt.LIZ((MaterialDetail) next)) {
                            arrayList4.add(next);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        try {
                            objCreateFailure2 = C423090Gbg.LIZ((MaterialDetail) it5.next());
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext.pr.mo.eff8", "hd", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure2) && objCreateFailure2 != null) {
                            arrayList5.add(objCreateFailure2);
                        }
                    }
                    c423150Gbm2.LIZJ(arrayList5, r5.getHasMore());
                    InspireListResponse inspireListResponse = (InspireListResponse) this.mData;
                    ArrayList arrayList6 = new ArrayList();
                    List<MaterialDetail> material4 = ((InspireListResponse) this.mData).getMaterial();
                    if (material4 == null) {
                        material4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList6.addAll(material4);
                    arrayList6.addAll(arrayList3);
                    this.mData = inspireListResponse.copy(inspireListResponse.statusCode, inspireListResponse.statusMsg, arrayList6, inspireListResponse.searchList, r5.getCursor(), r5.getLongCursor(), r5.getHasMore(), inspireListResponse.searchId, inspireListResponse.searchAttachedInfo, inspireListResponse.extra, inspireListResponse.logPb);
                } else {
                    C423150Gbm c423150Gbm3 = this.a;
                    if (r5 != 0) {
                        hasMore = r5.getHasMore();
                    } else {
                        hasMore = true;
                    }
                    c423150Gbm3.LIZJ(null, hasMore);
                    InspireListResponse inspireListResponse2 = (InspireListResponse) this.mData;
                    if (r5 != 0) {
                        hasMore2 = r5.getHasMore();
                    }
                    this.mData = inspireListResponse2.copy(inspireListResponse2.statusCode, inspireListResponse2.statusMsg, inspireListResponse2.material, inspireListResponse2.searchList, inspireListResponse2.cursor, inspireListResponse2.longCursor, hasMore2, inspireListResponse2.searchId, inspireListResponse2.searchAttachedInfo, inspireListResponse2.extra, inspireListResponse2.logPb);
                }
            }
        } else {
            this.mData = r5;
            C423150Gbm c423150Gbm4 = this.a;
            if (r5 == 0 || (listEmptyList = r5.getMaterial()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : listEmptyList) {
                if (RecordInspireKt.LIZ((MaterialDetail) obj3)) {
                    arrayList7.add(obj3);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it6 = arrayList7.iterator();
            while (it6.hasNext()) {
                try {
                    objCreateFailure = C423090Gbg.LIZ((MaterialDetail) it6.next());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.t.ext.pr.mo.eff8", "hd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    arrayList8.add(objCreateFailure);
                }
            }
            if (r5 != 0) {
                hasMore2 = r5.getHasMore();
            }
            c423150Gbm4.LIZJ(arrayList8, hasMore2);
        }
        this.a.LIZIZ = false;
    }

    public final void LJIIJJI(final int i, final long j) {
        if (C10W6.LJIIIZ()) {
            return;
        }
        C423150Gbm c423150Gbm = this.a;
        if (c423150Gbm.LIZIZ) {
            return;
        }
        c423150Gbm.LIZIZ = true;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.tools.external.profile.model.EffectTemplateCollectionModel$requestListInfo$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Long lValueOf = null;
                InspireListResponse inspireListResponse = (InspireListResponse) BuildersKt__BuildersKt.runBlocking$default(null, new EffectTemplateCollectionModel$requestListInfo$1$response$1(this, j, i, null), 1, null);
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EffectTemplateCollectionModel.requestListInfo cursor ");
                sb.append(j);
                sb.append(", count ");
                sb.append(i);
                sb.append(", response.cursor ");
                if (inspireListResponse != null) {
                    lValueOf = Long.valueOf(inspireListResponse.getLongCursor());
                }
                sb.append(lValueOf);
                ToolsLogUtil.i(c1dwt, StringBuilderCache.release(sb));
                return inspireListResponse;
            }
        }, 0);
    }
}
