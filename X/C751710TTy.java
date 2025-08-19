package X;

import android.app.Application;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ViewContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShareToStoryType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0TTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C751710TTy extends InfiniBaseExtractor {
    public static final /* synthetic */ int LJIIIIZZ = 0;

    @Override // X.C0TU9
    public String LIZ() {
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final void LJIIJ() throws JSONException {
        ((ArrayList) this.LJII).clear();
        int i = 0;
        for (Object obj : this.LJFF.getEditorData().getPackData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            int i3 = 0;
            for (Object obj2 : LJIILL().get(i).LJIIJ().LLJ()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj2;
                if (infiniPackData.getOriginDataList().get(i3).getType() == InfiniResourceMode.VIDEO) {
                    LJIJJLI(interfaceC732090Sgu, infiniPackData, i, i3);
                } else {
                    LJIIZILJ(interfaceC732090Sgu, infiniPackData, i, i3);
                }
                i3 = i4;
            }
            i = i2;
        }
    }

    public final List<String> LJJ() {
        ViewContainer container;
        List listFindAllView;
        DynamicLayout dynamicLayoutLJJJJIZL = CreationReviewerExtKt.LJJJJIZL(this.LJFF);
        if (dynamicLayoutLJJJJIZL != null && (container = dynamicLayoutLJJJJIZL.getContainer()) != null && (listFindAllView = DynamicLayoutExtKt.findAllView(container, ImageView.class)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFindAllView) {
                if (!StringsKt__StringsKt.isBlank(((ImageView) obj).getUrl())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ImageView) it.next()).getUrl());
            }
            return arrayList2;
        }
        return null;
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        ShareToStoryType shareType;
        List<String> imagesExtraUploadFrames;
        ArrayList arrayList = new ArrayList();
        InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.firstOrNull((List) ((PackEditor) CollectionsKt___CollectionsKt.first((List) LJIILL())).LJIIJ().LLJ());
        if (interfaceC732090Sgu == null) {
            return arrayList;
        }
        InfiniSecurityData safeData = this.LJFF.getSafeData();
        if (safeData != null && (imagesExtraUploadFrames = safeData.getImagesExtraUploadFrames()) != null) {
            for (String str : imagesExtraUploadFrames) {
                C0TRS c0trs = new C0TRS();
                c0trs.LIZ = str;
                interfaceC732090Sgu.LJJIJ().getStartTimeInTrack();
                c0trs.LIZIZ = interfaceC732090Sgu.LJJIJ().getTrimDuration();
                arrayList.add(c0trs);
            }
        }
        ShareToStoryModel shareToStoryModel = this.LJFF.getShareToStoryModel();
        if (shareToStoryModel != null) {
            shareType = shareToStoryModel.getShareType();
        } else {
            shareType = null;
        }
        if (shareType == ShareToStoryType.MUSIC_SHARE || !LJIJ()) {
            return arrayList;
        }
        if (CreationReviewerExtKt.LLL(this.LJFF)) {
            if (C0L85.LIZLLL(CreationReviewerExtKt.LJJIZ(this.LJFF))) {
                arrayList.addAll(LJIL(interfaceC732090Sgu));
            }
            if (C0L85.LJ(CreationReviewerExtKt.LJJIZ(this.LJFF))) {
                arrayList.addAll(LJIL(interfaceC732090Sgu));
            }
            ArrayList<C0TRS> arrayListLIZ = C751570TTk.LIZ(C0L85.LIZIZ(CreationReviewerExtKt.LJJIZ(this.LJFF)));
            if (!C410370FwG.LIZ(arrayListLIZ)) {
                Intrinsics.checkNotNull(arrayListLIZ);
                arrayList.addAll(arrayListLIZ);
            }
        } else {
            arrayList.addAll(LJIL(interfaceC732090Sgu));
        }
        List<String> listLJJ = LJJ();
        if (listLJJ != null) {
            ArrayList<C0TRS> arrayListLIZ2 = C751570TTk.LIZ(listLJJ);
            if (!C410370FwG.LIZ(arrayListLIZ2)) {
                Intrinsics.checkNotNull(arrayListLIZ2);
                arrayList.addAll(arrayListLIZ2);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final boolean LJIJ() {
        Object objCreateFailure;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        boolean z;
        try {
            List<String> listLJJJI = CreationReviewerExtKt.LJJJI(this.LJFF);
            String strW = CreationReviewerExtKt.W(this.LJFF);
            if ((listLJJJI != null && !listLJJJI.isEmpty()) || (strW != null && !StringsKt__StringsKt.isBlank(strW))) {
                z = false;
            } else {
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.inf.inf142", "neeediext7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (!Intrinsics.areEqual(objCreateFailure, Boolean.FALSE)) {
            if ((CreationReviewerExtKt.LLL(this.LJFF) && !C0L85.LIZLLL(CreationReviewerExtKt.LJJIZ(this.LJFF)) && !C0L85.LJ(CreationReviewerExtKt.LJJIZ(this.LJFF))) || ((packData = this.LJFF.getEditorData().getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && !InfiniPackDataReviewerExtKt.LJJII(infiniPackData) && !InfiniPackDataReviewerExtKt.LJIIJJI(infiniPackData) && !InfiniPackDataReviewerExtKt.LJIILIIL(infiniPackData))) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final void LJIJJ() {
        List<String> imagesExtraUploadFrames;
        List<String> listLIZIZ;
        boolean zLLL = CreationReviewerExtKt.LLL(this.LJFF);
        int[] iArr = ExtractFrameConfig.LIZ;
        if (zLLL && (listLIZIZ = C0L85.LIZIZ(CreationReviewerExtKt.LJJIZ(this.LJFF))) != null) {
            Iterator<String> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Bitmap bitmapLIZ = C540660L2f.LIZ(it.next(), iArr);
                if (bitmapLIZ != null) {
                    String strLIZIZ = this.LIZIZ.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                    bitmapLIZ.recycle();
                    this.LIZ.addFrameAtLastSegment(new FrameItem(strLIZIZ, 1, 0, false, null, null));
                }
            }
        }
        InfiniSecurityData safeData = this.LJFF.getSafeData();
        if (safeData != null && (imagesExtraUploadFrames = safeData.getImagesExtraUploadFrames()) != null) {
            Iterator<T> it2 = imagesExtraUploadFrames.iterator();
            while (it2.hasNext()) {
                Bitmap bitmapLIZ2 = C540660L2f.LIZ((String) it2.next(), iArr);
                if (bitmapLIZ2 != null) {
                    String strLIZIZ2 = this.LIZIZ.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "generatePhotoPath(...)");
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ2, new File(strLIZIZ2));
                    bitmapLIZ2.recycle();
                    this.LIZ.addFrameAtLastSegment(new FrameItem(strLIZIZ2, 1, 0, false, null, null));
                }
            }
        }
        List<String> listLJJ = LJJ();
        if (listLJJ != null) {
            Iterator<String> it3 = listLJJ.iterator();
            while (it3.hasNext()) {
                Bitmap bitmapLIZ3 = C540660L2f.LIZ(it3.next(), iArr);
                if (bitmapLIZ3 != null) {
                    String strLIZIZ3 = this.LIZIZ.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ3, "generatePhotoPath(...)");
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ3, new File(strLIZIZ3));
                    bitmapLIZ3.recycle();
                    this.LIZ.addFrameAtLastSegment(new FrameItem(strLIZIZ3, 1, 0, false, null, null));
                }
            }
        }
    }

    public final ArrayList<C0TRS> LJIL(InterfaceC732090Sgu interfaceC732090Sgu) {
        ArrayList<C0TRS> arrayList = new ArrayList<>();
        if (C0TRP.LIZ(this.LJFF)) {
            C0TRS c0trs = new C0TRS();
            c0trs.LIZ = interfaceC732090Sgu.getResourceInfo().getFirst();
            interfaceC732090Sgu.LJJIJ().getStartTimeInTrack();
            c0trs.LIZIZ = interfaceC732090Sgu.LJJIJ().getTrimDuration();
            arrayList.add(c0trs);
        } else {
            int length = InfiniBaseExtractor.LJIILIIL(interfaceC732090Sgu).length;
            for (int i = 0; i < length; i++) {
                C0TRS c0trs2 = new C0TRS();
                c0trs2.LIZ = interfaceC732090Sgu.getResourceInfo().getFirst();
                interfaceC732090Sgu.LJJIJ().getStartTimeInTrack();
                c0trs2.LIZIZ = interfaceC732090Sgu.LJJIJ().getTrimDuration();
                arrayList.add(c0trs2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C751710TTy(Application application, CreationData creationData) {
        super(application, creationData);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
    }
}
