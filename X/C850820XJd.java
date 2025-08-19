package X;

import android.content.Context;
import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.MMod;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850820XJd {
    public final Context LIZ;
    public final C850830XJe LIZIZ;
    public C850810XJc LIZJ;

    public final void LIZ(InterfaceC850850XJg onSelectListener) {
        List<RectF> detectionList;
        RectF rectF;
        Intrinsics.checkNotNullParameter(onSelectListener, "onSelectListener");
        C850810XJc c850810XJc = this.LIZJ;
        if (c850810XJc != null && c850810XJc.x.contains(onSelectListener)) {
            return;
        }
        C850810XJc c850810XJc2 = this.LIZJ;
        if (c850810XJc2 != null) {
            c850810XJc2.x.add(onSelectListener);
        }
        C850810XJc c850810XJc3 = this.LIZJ;
        if (c850810XJc3 != null) {
            int selectedIndex = c850810XJc3.getSelectedIndex();
            C850810XJc c850810XJc4 = this.LIZJ;
            if (c850810XJc4 != null && (detectionList = c850810XJc4.getDetectionList()) != null && (rectF = (RectF) CollectionsKt___CollectionsKt.getOrNull(detectionList, selectedIndex)) != null) {
                onSelectListener.LIZ(selectedIndex, rectF);
            }
        }
    }

    public C850820XJd(Context context, C850830XJe c850830XJe) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = c850830XJe;
    }

    public final void LIZIZ(Size imageSize, ConstraintLayout containerView, View imageView, AiQueryBoundingBox boundingBox, int i, int i2, Integer num, boolean z) {
        int selectedIndex;
        C850810XJc c850810XJc;
        int i3;
        Intrinsics.checkNotNullParameter(imageSize, "imageSize");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        List<MMod> mmodList = boundingBox.getMmodList();
        if (mmodList != null && !mmodList.isEmpty()) {
            if (num != null) {
                selectedIndex = num.intValue();
            } else {
                selectedIndex = boundingBox.getSelectedIndex();
            }
            C850810XJc c850810XJc2 = this.LIZJ;
            if (c850810XJc2 == null) {
                C850810XJc c850810XJc3 = new C850810XJc(this.LIZ);
                this.LIZJ = c850810XJc3;
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
                layoutParams.topToTop = i;
                layoutParams.rightToRight = i;
                layoutParams.bottomToBottom = i;
                layoutParams.leftToLeft = i;
                C850810XJc c850810XJc4 = this.LIZJ;
                if (c850810XJc4 != null) {
                    c850810XJc4.setId(i2);
                    SceneContextHookUtil.setViewInvokePoint(c850810XJc4, "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.question.AiQuestionComponent.tryShowRectView()");
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(containerView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                int iIndexOfChild = containerView.indexOfChild(imageView);
                if (iIndexOfChild >= 0 && (i3 = iIndexOfChild + 1) >= 0) {
                    containerView.addView(this.LIZJ, i3, layoutParams);
                } else {
                    containerView.addView(this.LIZJ, layoutParams);
                }
                C850810XJc c850810XJc5 = this.LIZJ;
                if (c850810XJc5 != null) {
                    c850810XJc5.setStrategy(new InterfaceC837520WmZ() { // from class: X.0XJi
                        @Override // X.InterfaceC837520WmZ
                        public final boolean LIZ() {
                            return false;
                        }
                    });
                }
                C850830XJe c850830XJe = this.LIZIZ;
                if (c850830XJe != null) {
                    c850810XJc3.setAllowClickDetection(c850830XJe.LIZ);
                    Float f = c850830XJe.LIZIZ;
                    if (f != null) {
                        c850810XJc3.setSelectRadius(f.floatValue());
                    }
                    Float f2 = c850830XJe.LIZJ;
                    if (f2 != null) {
                        c850810XJc3.setUnselectedRadius(f2.floatValue());
                    }
                    Float f3 = c850830XJe.LIZLLL;
                    if (f3 != null) {
                        c850810XJc3.setBorderLineLength(f3.floatValue());
                    }
                    Float f4 = c850830XJe.LJ;
                    if (f4 != null) {
                        c850810XJc3.setBorderStrokeWidth(f4.floatValue());
                    }
                    Float f5 = c850830XJe.LJFF;
                    if (f5 != null) {
                        c850810XJc3.setUnSelectStrokeWidth(f5.floatValue());
                    }
                    Float f6 = c850830XJe.LJI;
                    if (f6 != null) {
                        c850810XJc3.setMinSelectRectDistance(f6.floatValue());
                    }
                    Float f7 = c850830XJe.LJII;
                    if (f7 != null) {
                        c850810XJc3.setMinUnSelectedRectDistance(f7.floatValue());
                    }
                    Float f8 = c850830XJe.LJIIIIZZ;
                    if (f8 != null) {
                        c850810XJc3.setNumberCenterDistance(f8.floatValue());
                    }
                    Float f9 = c850830XJe.LJIIIZ;
                    if (f9 != null) {
                        c850810XJc3.setDetectionNumberMargin(f9.floatValue());
                    }
                    Float f10 = c850830XJe.LJIIJ;
                    if (f10 != null) {
                        c850810XJc3.setDetectionNumberRadius(f10.floatValue());
                    }
                    Integer num2 = c850830XJe.LJIIJJI;
                    if (num2 != null) {
                        c850810XJc3.setNoNumberLimit(num2.intValue());
                    }
                }
            } else if (!ViewExtensionsKt.isVisibile(c850810XJc2) && (c850810XJc = this.LIZJ) != null) {
                ViewExtensionsKt.LJIIIIZZ(c850810XJc);
            }
            C850810XJc c850810XJc6 = this.LIZJ;
            if (c850810XJc6 != null) {
                c850810XJc6.setTargetSize(imageSize);
            }
            C850810XJc c850810XJc7 = this.LIZJ;
            ArrayList arrayList = null;
            if (c850810XJc7 != null) {
                if (mmodList != null) {
                    arrayList = new ArrayList();
                    for (MMod mMod : mmodList) {
                        arrayList.add(new RectF(mMod.getXmin(), mMod.getYmin(), mMod.getXmax(), mMod.getYmax()));
                    }
                }
                c850810XJc7.setDetectionList(arrayList);
            }
            C850810XJc c850810XJc8 = this.LIZJ;
            if (c850810XJc8 != null) {
                c850810XJc8.setSelectedIndex(selectedIndex);
            }
            C850810XJc c850810XJc9 = this.LIZJ;
            if (c850810XJc9 != null && z) {
                c850810XJc9.setAlpha(0.0f);
                c850810XJc9.setAlpha(0.0f);
                c850810XJc9.animate().alpha(1.0f).setDuration(200L).setInterpolator(new InterpolatorC699100RNp(0.65f, 0.0f, 0.35f, 1.0f)).start();
            }
        }
    }
}
