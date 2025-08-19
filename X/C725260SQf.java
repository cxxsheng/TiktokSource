package X;

import android.graphics.Rect;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniASVEEditorDelegate;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725260SQf implements InterfaceC736820SoX, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;

    @Override // X.InterfaceC736820SoX
    public final long LJII() {
        return 0L;
    }

    @Override // X.InterfaceC736820SoX
    public final CanvasVideoData LJIILIIL() {
        return null;
    }

    @Override // X.InterfaceC736820SoX
    public final MvCreateVideoData LJIILJJIL() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC736820SoX
    public final int LIZ() {
        return LJIILLIIL().getPassThroughData().getSocialMediaWidth();
    }

    @Override // X.InterfaceC736820SoX
    public final int LIZJ() {
        return LJIILLIIL().getPassThroughData().getSocialMediaHeight();
    }

    @Override // X.InterfaceC736820SoX
    public final String LJIIIIZZ() {
        return C0TMK.LIZLLL(LJIILLIIL());
    }

    public final CreationData LJIILLIIL() {
        return (CreationData) this.b.getValue(this, d[0]);
    }

    public final InfiniWindowsPreviewApi LJIIZILJ() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, d[1]);
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJLJJLL() {
        return CreationReviewerExtKt.LLLZ(LJIILLIIL());
    }

    @Override // X.InterfaceC736820SoX
    public final float LIZIZ() {
        AVMusic music = LJIILLIIL().getEditorData().getAudioData().getMusic();
        if (music != null) {
            return music.getPreviewStartTime();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC736820SoX
    public final int[] LJ() {
        Rect rectK20 = LJIIZILJ().k20();
        return new int[]{rectK20.width(), rectK20.height()};
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJFF() {
        if (!ToolsVideoTemplateMainRatio.LIZ()) {
            return false;
        }
        return InfiniPackDataReviewerExtKt.LJJIJLIJ(LJIIZILJ().r5().getData());
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJIIJ() {
        if (!CreationReviewerExtKt.LLLZ(LJIILLIIL()) && !CreationReviewerExtKt.LLLLZLLIL(LJIILLIIL())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJIIJJI() {
        return InfiniPackDataReviewerExtKt.LJJIJIL(LJIIZILJ().r5().getData());
    }

    @Override // X.InterfaceC736820SoX
    public final Float getScale() {
        CanvasParam canvasParam;
        ShareToStoryModel shareToStoryModel = LJIILLIIL().getShareToStoryModel();
        if (shareToStoryModel != null && (canvasParam = shareToStoryModel.getCanvasParam()) != null) {
            return canvasParam.getScaleFactor();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C725260SQf.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C725260SQf.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC736820SoX
    public final int LIZLLL() {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJIILLIIL().getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            return syntheticData.getCanvasWidthOnSurface();
        }
        return C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
    }

    @Override // X.InterfaceC736820SoX
    public final int LJIIIZ() {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJIILLIIL().getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            return syntheticData.getCanvasHeightOnSurface();
        }
        return AVScreenAdaptPresenter.LIZ.LIZ();
    }

    @Override // X.InterfaceC736820SoX
    public final List<String> LJIIL() {
        List<InfiniPackData> packData = LJIILLIIL().getEditorData().getPackData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniPackData) it.next()).getUuid());
        }
        return arrayList;
    }

    @Override // X.InterfaceC736820SoX
    public final List<MediaModel> LJI() {
        CreationData creationDataLJIILLIIL = LJIILLIIL();
        Intrinsics.checkNotNullParameter(creationDataLJIILLIIL, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = creationDataLJIILLIIL.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                MediaModel mediaModel = new MediaModel(-1L);
                mediaModel.setFileLocalUriPath(infiniClipOriginalData.getOriginResourcePath());
                mediaModel.setWidth(infiniClipOriginalData.getRotatedWidth());
                mediaModel.setHeight(infiniClipOriginalData.getRotatedHeight());
                mediaModel.setDuration(infiniClipOriginalData.getPlayDuration());
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }

    public C725260SQf(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJIILL(String str) {
        InfiniPackData data;
        if (str != null) {
            C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
            InfiniWindowsPreviewApi infiniWindowsPreviewApiLJIIZILJ = LJIIZILJ();
            c718260Rzh.getClass();
            InterfaceC741680SwN interfaceC741680SwNLIZ = C718260Rzh.LIZ(infiniWindowsPreviewApiLJIIZILJ, str);
            if (interfaceC741680SwNLIZ != null && (data = interfaceC741680SwNLIZ.getData()) != null) {
                return InfiniPackDataReviewerExtKt.LJJIJIL(data);
            }
            return false;
        }
        return false;
    }
}
