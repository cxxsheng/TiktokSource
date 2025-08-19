package X;

import android.content.Context;
import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContextV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ShareContent;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C542700LAb extends C0L86 {
    public final BaseShortVideoContext LIZ;

    @Override // X.C0L87
    public BaseShortVideoContext getData() {
        return this.LIZ;
    }

    @Override // X.C0L86
    public List<InteractStickerStruct> LIZ(DynamicLayout dynamicLayout) {
        VideoPublishEditModel videoPublishEditModel;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        CanvasExtra extra;
        CanvasInteractContextV2 interactContextV2;
        VideoShareInfoStruct videoShareInfo;
        Object objCreateFailure;
        float fFloatValue;
        boolean z;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        Constraints constraints;
        Float height;
        Constraints constraints2;
        Align top;
        Float offset;
        Constraints constraints3;
        Float height2;
        float fFloatValue6;
        float fFloatValue7;
        float fFloatValue8;
        float fFloatValue9;
        Constraints constraints4;
        Float height3;
        Constraints constraints5;
        Float height4;
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        CanvasExtra extra2;
        List<CanvasFilterParam> transformInfo2;
        CanvasFilterParam canvasFilterParam2;
        Object obj = null;
        if (dynamicLayout == null) {
            return null;
        }
        BaseShortVideoContext data = getData();
        if (data instanceof VideoPublishEditModel) {
            videoPublishEditModel = (VideoPublishEditModel) data;
        } else {
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel == null) {
            return null;
        }
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (transformInfo2 = canvasVideoData.getTransformInfo()) != null && (canvasFilterParam2 = (CanvasFilterParam) CollectionsKt___CollectionsKt.firstOrNull((List) transformInfo2)) != null) {
            fValueOf = Float.valueOf(canvasFilterParam2.getScaleFactor());
        } else {
            fValueOf = null;
        }
        CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData2 != null && (extra2 = canvasVideoData2.getExtra()) != null) {
            fValueOf2 = Float.valueOf(extra2.getDuration());
        } else {
            fValueOf2 = null;
        }
        CanvasVideoData canvasVideoData3 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData3 != null && (transformInfo = canvasVideoData3.getTransformInfo()) != null && (canvasFilterParam = (CanvasFilterParam) CollectionsKt___CollectionsKt.firstOrNull((List) transformInfo)) != null) {
            fValueOf3 = Float.valueOf(canvasFilterParam.getDegree());
        } else {
            fValueOf3 = null;
        }
        CanvasVideoData canvasVideoData4 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData4 == null || (extra = canvasVideoData4.getExtra()) == null || (interactContextV2 = extra.getInteractContextV2()) == null || (videoShareInfo = interactContextV2.getVideoShareInfo()) == null) {
            return null;
        }
        try {
            ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText");
            ShareContent shareContent = (ShareContent) DynamicLayoutExtKt.findViewById(dynamicLayout, "mainShareContent");
            float fFloatValue10 = 0.0f;
            if (imageView != null && (constraints5 = imageView.getConstraints()) != null && (height4 = constraints5.getHeight()) != null) {
                fFloatValue = height4.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (shareContent != null && (constraints4 = shareContent.getConstraints()) != null && (height3 = constraints4.getHeight()) != null) {
                    fFloatValue5 = height3.floatValue();
                } else {
                    fFloatValue5 = 0.0f;
                }
            } else {
                if (shareContent != null && (constraints3 = shareContent.getConstraints()) != null && (height2 = constraints3.getHeight()) != null) {
                    fFloatValue2 = height2.floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                if (shareContent != null && (constraints2 = shareContent.getConstraints()) != null && (top = constraints2.getTop()) != null && (offset = top.getOffset()) != null) {
                    fFloatValue3 = offset.floatValue();
                } else {
                    fFloatValue3 = 0.0f;
                }
                float f = fFloatValue2 + fFloatValue3;
                if (imageView != null && (constraints = imageView.getConstraints()) != null && (height = constraints.getHeight()) != null) {
                    fFloatValue4 = height.floatValue();
                } else {
                    fFloatValue4 = 0.0f;
                }
                fFloatValue5 = fFloatValue4 + f;
            }
            int iLIZIZ = C763080Tpn.LIZIZ(videoShareInfo);
            if (fValueOf3 != null) {
                fFloatValue6 = fValueOf3.floatValue();
            } else {
                fFloatValue6 = 0.0f;
            }
            if (fValueOf == null) {
                fFloatValue7 = 0.0f;
            } else {
                fFloatValue7 = fValueOf.floatValue();
            }
            PointF pointF = new PointF(0.5f, 0.5f);
            if (fValueOf != null) {
                fFloatValue8 = fValueOf.floatValue();
            } else {
                fFloatValue8 = 0.0f;
            }
            if (fValueOf == null) {
                fFloatValue9 = 0.0f;
            } else {
                fFloatValue9 = fValueOf.floatValue();
            }
            PointF pointF2 = new PointF(fFloatValue8, fFloatValue5 * fFloatValue9);
            if (fValueOf2 != null) {
                fFloatValue10 = fValueOf2.floatValue();
            }
            InteractStickerStruct interactStickerStructLIZ = C739590St0.LIZ(iLIZIZ, fFloatValue6, fFloatValue7, pointF, pointF2, 0.0f, fFloatValue10 * 1000, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            if (C763080Tpn.LIZJ(videoShareInfo)) {
                interactStickerStructLIZ.videoShareInfo = videoShareInfo;
            } else {
                interactStickerStructLIZ.postShareInfo = videoShareInfo;
            }
            objCreateFailure = CollectionsKt__CollectionsKt.arrayListOf(interactStickerStructLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.for1.pu.sil.fee249", "gint8sti1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (List) obj;
    }

    public C542700LAb(Context context, VideoPublishEditModel data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }
}
