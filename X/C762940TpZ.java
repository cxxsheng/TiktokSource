package X;

import android.app.Activity;
import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import com.ss.android.ugc.aweme.familiar.feed.api.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.story.ShareStoryServiceImp;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762940TpZ implements InterfaceC741250Svg {
    public final Activity LIZ;
    public final C763040Tpj LIZIZ;
    public final CreationData LIZJ;
    public final StyleItem[] LIZLLL;
    public Pair<Integer, Integer> LJ;
    public InterfaceC767530Twy LJFF;
    public boolean LJI;
    public Float LJII;
    public AbstractC762950Tpa LJIIIIZZ;

    @Override // X.InterfaceC741250Svg
    public final void LIZJ() {
        C0U93 c0u93LIZLLL;
        InterfaceC767530Twy interfaceC767530Twy = this.LJFF;
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.ShareToStory);
        }
        this.LJI = false;
    }

    @Override // X.InterfaceC741250Svg
    public final void LIZIZ() {
        C0U93 c0u93LIZLLL;
        C0SXG c0sxg = this.LIZIZ.LIZJ;
        if (c0sxg != null) {
            c0sxg.LIZIZ();
        }
        InterfaceC767530Twy interfaceC767530Twy = this.LJFF;
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.ShareToStory);
        }
        if (this.LJI) {
            CreativeMonitorExperiment.LJII("zoom_photo", new ALambdaS900S0100000_16(this, 1036));
            this.LJI = false;
        }
    }

    public final void LJII() {
        String title1;
        String title2;
        String customLayout;
        Integer numValueOf;
        ShareToStoryModel shareToStoryModel = this.LIZJ.getShareToStoryModel();
        String customLayout2 = null;
        if (shareToStoryModel != null) {
            title1 = shareToStoryModel.getTitle1();
        } else {
            title1 = null;
        }
        ShareToStoryModel shareToStoryModel2 = this.LIZJ.getShareToStoryModel();
        if (shareToStoryModel2 != null) {
            title2 = shareToStoryModel2.getTitle2();
        } else {
            title2 = null;
        }
        ShareToStoryModel shareToStoryModel3 = this.LIZJ.getShareToStoryModel();
        if (shareToStoryModel3 != null) {
            customLayout = shareToStoryModel3.getCustomLayout();
        } else {
            customLayout = null;
        }
        ShareToStoryModel shareToStoryModel4 = this.LIZJ.getShareToStoryModel();
        if (shareToStoryModel4 != null) {
            numValueOf = Integer.valueOf(shareToStoryModel4.getCurrentIndex());
        } else {
            numValueOf = null;
        }
        int iLIZIZ = C0L9N.LIZIZ(title1, title2, customLayout, numValueOf, this.LIZLLL);
        if (iLIZIZ > -1) {
            C763040Tpj c763040Tpj = this.LIZIZ;
            ShareToStoryModel shareToStoryModel5 = this.LIZJ.getShareToStoryModel();
            if (shareToStoryModel5 != null) {
                customLayout2 = shareToStoryModel5.getCustomLayout();
            }
            c763040Tpj.LJFF(customLayout2, iLIZIZ, this.LIZLLL);
            ShareToStoryModel shareToStoryModel6 = this.LIZJ.getShareToStoryModel();
            if (shareToStoryModel6 != null) {
                shareToStoryModel6.setCurrentIndex(iLIZIZ);
            }
        }
    }

    public final void LJIIIIZZ(String layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        ShareToStoryModel shareToStoryModel = this.LIZJ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            shareToStoryModel.setAnimationJson(layout);
            shareToStoryModel.setDynamicLayout(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(C2325508x8.LIZ(layout, Object.class))));
            this.LIZIZ.LIZJ(layout);
        }
    }

    @Override // X.InterfaceC741250Svg
    public final boolean LIZ(float f, float f2) {
        Pair<Integer, Integer> pair;
        Integer numValueOf;
        Integer numValueOf2;
        String customLayout;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        CanvasParam canvasParam;
        Float transformY;
        CanvasParam canvasParam2;
        Float transformX;
        CanvasParam canvasParam3;
        Float scaleFactor;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        List<InfiniPackData> packData2;
        InfiniPackData infiniPackData2;
        List<InfiniClipOriginalData> originDataList2;
        InfiniClipOriginalData infiniClipOriginalData2;
        AbstractC762950Tpa abstractC762950Tpa = this.LJIIIIZZ;
        float fFloatValue4 = 0.0f;
        if (abstractC762950Tpa != null) {
            Float f3 = this.LJII;
            if (f3 != null) {
                fFloatValue4 = f3.floatValue();
            }
            if (abstractC762950Tpa.LJI(f, f2 - fFloatValue4)) {
                return true;
            }
            return false;
        }
        Pair<Integer, Integer> pair2 = this.LJ;
        Integer numValueOf3 = null;
        if (pair2 != null && pair2.getFirst().intValue() != 0 && ((pair = this.LJ) == null || pair.getSecond().intValue() != 0)) {
            InfiniProjectData editorData = this.LIZJ.getEditorData();
            if (editorData != null && (packData2 = editorData.getPackData()) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData2)) != null && (originDataList2 = infiniPackData2.getOriginDataList()) != null && (infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList2)) != null) {
                numValueOf = Integer.valueOf(infiniClipOriginalData2.getOriginWidth());
            } else {
                numValueOf = null;
            }
            InfiniProjectData editorData2 = this.LIZJ.getEditorData();
            if (editorData2 != null && (packData = editorData2.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
                numValueOf2 = Integer.valueOf(infiniClipOriginalData.getOriginHeight());
            } else {
                numValueOf2 = null;
            }
            if (numValueOf != null && numValueOf2 != null) {
                Pair<Integer, Integer> pair3 = this.LJ;
                Intrinsics.checkNotNull(pair3);
                Integer first = pair3.getFirst();
                Intrinsics.checkNotNull(first);
                int iIntValue = first.intValue();
                Pair<Integer, Integer> pair4 = this.LJ;
                Intrinsics.checkNotNull(pair4);
                Integer second = pair4.getSecond();
                Intrinsics.checkNotNull(second);
                int iIntValue2 = second.intValue();
                ShareToStoryModel shareToStoryModel = this.LIZJ.getShareToStoryModel();
                if (shareToStoryModel != null) {
                    customLayout = shareToStoryModel.getCustomLayout();
                } else {
                    customLayout = null;
                }
                ShareToStoryModel shareToStoryModel2 = this.LIZJ.getShareToStoryModel();
                if (shareToStoryModel2 != null) {
                    numValueOf3 = Integer.valueOf(shareToStoryModel2.getCurrentIndex());
                }
                Pair pairLIZ = C0L85.LIZ(numValueOf3, customLayout);
                if (pairLIZ != null) {
                    float fFloatValue5 = ((Number) pairLIZ.getFirst()).floatValue();
                    float fFloatValue6 = ((Number) pairLIZ.getSecond()).floatValue();
                    if (fFloatValue5 > 0.0f && fFloatValue6 > 0.0f) {
                        numValueOf = Integer.valueOf((int) (fFloatValue5 * iIntValue));
                        numValueOf2 = Integer.valueOf((int) (fFloatValue6 * iIntValue2));
                    }
                }
                float f4 = iIntValue;
                float f5 = iIntValue2;
                Pair pair5 = TuplesKt.to(Float.valueOf(f4 / 2.0f), Float.valueOf(f5 / 2.0f));
                ShareToStoryModel shareToStoryModel3 = this.LIZJ.getShareToStoryModel();
                if (shareToStoryModel3 != null && (canvasParam3 = shareToStoryModel3.getCanvasParam()) != null && (scaleFactor = canvasParam3.getScaleFactor()) != null) {
                    fFloatValue = scaleFactor.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                ShareToStoryModel shareToStoryModel4 = this.LIZJ.getShareToStoryModel();
                if (shareToStoryModel4 != null && (canvasParam2 = shareToStoryModel4.getCanvasParam()) != null && (transformX = canvasParam2.getTransformX()) != null) {
                    fFloatValue2 = transformX.floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                ShareToStoryModel shareToStoryModel5 = this.LIZJ.getShareToStoryModel();
                if (shareToStoryModel5 != null && (canvasParam = shareToStoryModel5.getCanvasParam()) != null && (transformY = canvasParam.getTransformY()) != null) {
                    fFloatValue3 = transformY.floatValue();
                } else {
                    fFloatValue3 = 0.0f;
                }
                float f6 = fFloatValue2 * f4;
                float f7 = fFloatValue3 * f5;
                Pair pair6 = new Pair(new PointF((((Number) pair5.getFirst()).floatValue() + f6) - ((numValueOf.intValue() * fFloatValue) / 2.0f), (((Number) pair5.getSecond()).floatValue() + f7) - ((numValueOf2.intValue() * fFloatValue) / 2.0f)), new PointF(((Number) pair5.getFirst()).floatValue() + f6 + ((numValueOf.intValue() * fFloatValue) / 2.0f), ((Number) pair5.getSecond()).floatValue() + f7 + ((numValueOf2.intValue() * fFloatValue) / 2.0f)));
                float f8 = ((PointF) pair6.getFirst()).x;
                if (f <= ((PointF) pair6.getSecond()).x && f8 <= f) {
                    float f9 = ((PointF) pair6.getFirst()).y;
                    float f10 = ((PointF) pair6.getSecond()).y;
                    Float f11 = this.LJII;
                    if (f11 != null) {
                        fFloatValue4 = f11.floatValue();
                    }
                    float f12 = f2 - fFloatValue4;
                    if (f9 <= f12 && f12 <= f10) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }
        return false;
    }

    public C762940TpZ(Activity activity, C763040Tpj transformAssist, CreationData creationData) {
        String canvasNewStyleArray;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(transformAssist, "transformAssist");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = activity;
        this.LIZIZ = transformAssist;
        this.LIZJ = creationData;
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null) {
            canvasNewStyleArray = shareToStoryModel.getCanvasNewStyleArray();
        } else {
            canvasNewStyleArray = null;
        }
        StyleItem[] styleItemArr = (StyleItem[]) ((Object[]) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), canvasNewStyleArray, StyleItem[].class));
        this.LIZLLL = styleItemArr == null ? new StyleItem[0] : styleItemArr;
    }

    @Override // X.InterfaceC741250Svg
    public final void LJ(InterfaceC741680SwN pack, float f, float f2) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Pair<Integer, Integer> pair = this.LJ;
        if (pair != null) {
            this.LIZIZ.LIZLLL(f * pair.getFirst().floatValue(), f2 * pair.getSecond().floatValue());
        }
    }

    @Override // X.InterfaceC741250Svg
    public final void LJFF(InterfaceC741680SwN pack, float f, float f2) {
        float fFloatValue;
        ShareToStoryModel shareToStoryModel;
        String animationJson;
        DynamicLayout dynamicLayout;
        Object objCreateFailure;
        Object objCreateFailure2;
        IShareStoryService iShareStoryServiceLIZJ;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (!LIZ(f, f2)) {
            return;
        }
        AbstractC762950Tpa abstractC762950Tpa = this.LJIIIIZZ;
        if (abstractC762950Tpa != null) {
            Float f3 = this.LJII;
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (abstractC762950Tpa.LIZIZ(f, f2 - fFloatValue)) {
                if (this.LJIIIIZZ != null && (shareToStoryModel = this.LIZJ.getShareToStoryModel()) != null && (animationJson = shareToStoryModel.getAnimationJson()) != null && (dynamicLayout = SerializerUtilKt.toDynamicLayout(animationJson)) != null) {
                    Object obj = null;
                    try {
                        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText");
                        if (imageView != null) {
                            objCreateFailure = ImageViewExtraExtKt.getPostscript(imageView);
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.for1.sha54", "ochacap1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    String str = (String) objCreateFailure;
                    if (str == null) {
                        try {
                            TextView textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText");
                            if (textView != null) {
                                objCreateFailure2 = textView.getContent();
                            } else {
                                objCreateFailure2 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.for1.sha54", "ochacap1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                            obj = objCreateFailure2;
                        }
                        str = (String) obj;
                        if (str == null) {
                            return;
                        }
                    }
                    ShareToStoryModel shareToStoryModel2 = this.LIZJ.getShareToStoryModel();
                    if (shareToStoryModel2 != null) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareStoryService.class, false);
                        if (serviceFromMap != null) {
                            iShareStoryServiceLIZJ = (IShareStoryService) serviceFromMap;
                        } else {
                            iShareStoryServiceLIZJ = ShareStoryServiceImp.LIZJ();
                        }
                        iShareStoryServiceLIZJ.LIZ(this.LIZ, str, new ALambdaS241S0300000_18(this, dynamicLayout, shareToStoryModel2, 105));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        LJII();
    }

    @Override // X.InterfaceC741250Svg
    public final Boolean LIZLLL(InterfaceC741680SwN pack, int i, float f, float f2, int i2) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (this.LJII == null) {
            this.LJII = Float.valueOf(f2 - i);
        }
        if (CreationReviewerExtKt.LLLLLLLLL(this.LIZJ)) {
            return Boolean.FALSE;
        }
        if (i2 > 1) {
            return Boolean.TRUE;
        }
        return Boolean.valueOf(LIZ(f, f2));
    }

    @Override // X.InterfaceC741250Svg
    public final void LJI(InterfaceC741680SwN pack, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Pair<Integer, Integer> pair = this.LJ;
        if (pair != null) {
            float f5 = f4 / f3;
            if (f5 != 1.0f) {
                this.LIZIZ.LJ(f5);
                this.LJI = true;
            }
            this.LIZIZ.LIZLLL(f * pair.getFirst().floatValue(), f2 * pair.getSecond().floatValue());
        }
    }
}
