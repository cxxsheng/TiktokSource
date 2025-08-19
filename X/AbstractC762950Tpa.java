package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0Tpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC762950Tpa {
    public final Context LIZ;
    public final CreationData LIZIZ;
    public final Pair<Integer, Integer> LIZJ;

    public abstract boolean LIZIZ(float f, float f2);

    public abstract RectF LIZJ();

    public abstract PointF LJFF();

    public abstract boolean LJI(float f, float f2);

    public abstract void LJII(DynamicLayout dynamicLayout, String str, Function0<Unit> function0);

    public abstract void LJIIIIZZ(JSONObject jSONObject, Function0<Unit> function0);

    public List<InteractStickerStruct> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        InteractStickerStruct interactStickerStructLJ = LJ();
        if (interactStickerStructLJ != null) {
            arrayList.add(interactStickerStructLJ);
        }
        return arrayList;
    }

    public final RectF LIZ() {
        float fFloatValue;
        float fFloatValue2;
        CanvasParam canvasParam;
        Float transformY;
        CanvasParam canvasParam2;
        Float transformX;
        CanvasParam canvasParam3;
        Float scaleFactor;
        RectF rectFLIZJ = LIZJ();
        if (rectFLIZJ == null) {
            return null;
        }
        ShareToStoryModel shareToStoryModel = this.LIZIZ.getShareToStoryModel();
        if (shareToStoryModel != null && (canvasParam3 = shareToStoryModel.getCanvasParam()) != null && (scaleFactor = canvasParam3.getScaleFactor()) != null) {
            fFloatValue = scaleFactor.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ShareToStoryModel shareToStoryModel2 = this.LIZIZ.getShareToStoryModel();
        float fFloatValue3 = 0.0f;
        if (shareToStoryModel2 != null && (canvasParam2 = shareToStoryModel2.getCanvasParam()) != null && (transformX = canvasParam2.getTransformX()) != null) {
            fFloatValue2 = transformX.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        ShareToStoryModel shareToStoryModel3 = this.LIZIZ.getShareToStoryModel();
        if (shareToStoryModel3 != null && (canvasParam = shareToStoryModel3.getCanvasParam()) != null && (transformY = canvasParam.getTransformY()) != null) {
            fFloatValue3 = transformY.floatValue();
        }
        float fFloatValue4 = fFloatValue2 * this.LIZJ.getFirst().floatValue();
        float fFloatValue5 = fFloatValue3 * this.LIZJ.getSecond().floatValue();
        float fFloatValue6 = this.LIZJ.getFirst().floatValue() / 2.0f;
        float fFloatValue7 = this.LIZJ.getSecond().floatValue() / 2.0f;
        float f = fFloatValue6 + fFloatValue4;
        float fWidth = ((rectFLIZJ.width() * this.LIZJ.getFirst().floatValue()) * fFloatValue) / 2.0f;
        float f2 = fFloatValue7 + fFloatValue5;
        float fHeight = ((rectFLIZJ.height() * this.LIZJ.getSecond().floatValue()) * fFloatValue) / 2.0f;
        return new RectF(f - fWidth, f2 - fHeight, f + fWidth, f2 + fHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct] */
    public final InteractStickerStruct LJ() {
        float fFloatValue;
        float fFloatValue2;
        int i;
        VideoShareInfoStruct videoShareInfoStruct;
        VideoShareInfoStruct videoShareInfoStruct2;
        VideoShareInfoStruct videoShareInfoStruct3;
        CanvasParam canvasParam;
        Float transformY;
        CanvasParam canvasParam2;
        Float transformX;
        CanvasParam canvasParam3;
        Float scaleFactor;
        RectF rectFLIZJ = LIZJ();
        InteractStickerStruct interactStickerStruct = null;
        if (rectFLIZJ == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Iterator<T> it = this.LIZIZ.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniPackData) it.next()).getOriginDataList());
            if (infiniClipOriginalData == null) {
                return interactStickerStruct;
            }
            ShareToStoryModel shareToStoryModel = this.LIZIZ.getShareToStoryModel();
            if (shareToStoryModel != null && (canvasParam3 = shareToStoryModel.getCanvasParam()) != null && (scaleFactor = canvasParam3.getScaleFactor()) != null) {
                fFloatValue = scaleFactor.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            float fCenterX = rectFLIZJ.centerX();
            ShareToStoryModel shareToStoryModel2 = this.LIZIZ.getShareToStoryModel();
            float fFloatValue3 = 0.0f;
            if (shareToStoryModel2 != null && (canvasParam2 = shareToStoryModel2.getCanvasParam()) != null && (transformX = canvasParam2.getTransformX()) != null) {
                fFloatValue2 = transformX.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            float f = fCenterX + fFloatValue2;
            float fCenterY = rectFLIZJ.centerY();
            ShareToStoryModel shareToStoryModel3 = this.LIZIZ.getShareToStoryModel();
            if (shareToStoryModel3 != null && (canvasParam = shareToStoryModel3.getCanvasParam()) != null && (transformY = canvasParam.getTransformY()) != null) {
                fFloatValue3 = transformY.floatValue();
            }
            PointF pointF = new PointF(f, fCenterY + fFloatValue3);
            PointF pointF2 = new PointF(rectFLIZJ.width() * fFloatValue, fFloatValue * rectFLIZJ.height());
            ShareToStoryModel shareToStoryModel4 = this.LIZIZ.getShareToStoryModel();
            VideoShareInfoStruct videoShareInfoStruct4 = interactStickerStruct;
            if (shareToStoryModel4 != null) {
                videoShareInfoStruct4 = shareToStoryModel4.getVideoShareInfoStruct();
            }
            if (C762970Tpc.LIZ(videoShareInfoStruct4)) {
                i = 15;
            } else {
                i = 23;
            }
            ?? LIZ = C739590St0.LIZ(i, infiniClipOriginalData.getOriginRotation(), infiniClipOriginalData.getScale(), pointF, pointF2, 0.0f, infiniClipOriginalData.getDuration(), infiniClipOriginalData.getOriginWidth(), infiniClipOriginalData.getOriginHeight(), pointF.x, pointF.y, pointF2.x, pointF2.y);
            ShareToStoryModel shareToStoryModel5 = this.LIZIZ.getShareToStoryModel();
            if (shareToStoryModel5 != null) {
                videoShareInfoStruct = shareToStoryModel5.getVideoShareInfoStruct();
            } else {
                videoShareInfoStruct = null;
            }
            if (C762970Tpc.LIZ(videoShareInfoStruct)) {
                ShareToStoryModel shareToStoryModel6 = this.LIZIZ.getShareToStoryModel();
                if (shareToStoryModel6 != null) {
                    videoShareInfoStruct3 = shareToStoryModel6.getVideoShareInfoStruct();
                } else {
                    videoShareInfoStruct3 = null;
                }
                LIZ.videoShareInfo = videoShareInfoStruct3;
            } else {
                ShareToStoryModel shareToStoryModel7 = this.LIZIZ.getShareToStoryModel();
                if (shareToStoryModel7 != null) {
                    videoShareInfoStruct2 = shareToStoryModel7.getVideoShareInfoStruct();
                } else {
                    videoShareInfoStruct2 = null;
                }
                LIZ.postShareInfo = videoShareInfoStruct2;
            }
            objectRef.element = LIZ;
            interactStickerStruct = null;
        }
        return (InteractStickerStruct) objectRef.element;
    }

    public AbstractC762950Tpa(Context context, CreationData creationData, Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        this.LIZ = context;
        this.LIZIZ = creationData;
        this.LIZJ = previewSize;
    }
}
