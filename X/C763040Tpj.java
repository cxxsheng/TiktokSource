package X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763040Tpj {
    public float LIZ;
    public float LIZIZ = 1.0f;
    public C0SXG LIZJ;
    public final PointF[] LIZLLL;
    public final RectF LJ;
    public final C763070Tpm LJFF;
    public float LJI;
    public float LJII;

    public C763040Tpj() {
        PointF[] pointFArr = new PointF[4];
        int i = 0;
        do {
            pointFArr[i] = new PointF();
            i++;
        } while (i < 4);
        this.LIZLLL = pointFArr;
        this.LJ = new RectF();
        this.LJFF = new C763070Tpm();
        this.LJI = 0.15f;
        this.LJII = 20.0f;
    }

    public final PointF[] LIZ() {
        PointF pointF = this.LIZLLL[0];
        RectF rectF = this.LJ;
        pointF.set(rectF.left, rectF.top);
        PointF pointF2 = this.LIZLLL[1];
        RectF rectF2 = this.LJ;
        pointF2.set(rectF2.right, rectF2.top);
        PointF pointF3 = this.LIZLLL[2];
        RectF rectF3 = this.LJ;
        pointF3.set(rectF3.right, rectF3.bottom);
        PointF pointF4 = this.LIZLLL[3];
        RectF rectF4 = this.LJ;
        pointF4.set(rectF4.left, rectF4.bottom);
        for (PointF pointF5 : this.LIZLLL) {
            C726710SVu.LIZ(this.LJ.centerX(), this.LJ.centerY(), (float) Math.toRadians(this.LIZ), pointF5);
        }
        return this.LIZLLL;
    }

    public final void LJI(Pair<Float, Float> videoRectSize) {
        Intrinsics.checkNotNullParameter(videoRectSize, "videoRectSize");
        C763070Tpm c763070Tpm = this.LJFF;
        c763070Tpm.getClass();
        c763070Tpm.LIZIZ = videoRectSize;
    }

    public final void LIZJ(String customLayout) {
        String str;
        Intrinsics.checkNotNullParameter(customLayout, "customLayout");
        C763070Tpm c763070Tpm = this.LJFF;
        c763070Tpm.getClass();
        if (!TextUtils.isEmpty(customLayout) && (str = c763070Tpm.LIZJ.animJsonParam) != null && str.length() != 0) {
            c763070Tpm.LIZJ.animJsonParam = customLayout;
            CanvasFilterParam canvasFilterParam = c763070Tpm.LJ;
            if (canvasFilterParam != null) {
                canvasFilterParam.setAnimJsonParam(customLayout);
            }
            CanvasFilterParam canvasFilterParam2 = c763070Tpm.LJ;
            if (canvasFilterParam2 != null) {
                canvasFilterParam2.setStyleHasTitle(false);
            }
            C731600Sg7 c731600Sg7 = c763070Tpm.LIZLLL;
            c731600Sg7.LIZ = true;
            c763070Tpm.LJFF.postValue(c731600Sg7);
        }
    }

    public final void LJ(float f) {
        if (this.LIZJ != null) {
            float fMin = Math.min(Math.max(this.LIZIZ * f, this.LJI), this.LJII);
            this.LIZIZ = fMin;
            C763070Tpm c763070Tpm = this.LJFF;
            if (c763070Tpm.LIZ != null) {
                c763070Tpm.LIZJ.scaleFactor = fMin;
                CanvasFilterParam canvasFilterParam = c763070Tpm.LJ;
                if (canvasFilterParam != null) {
                    canvasFilterParam.setScaleFactor(fMin);
                }
                C731600Sg7 c731600Sg7 = c763070Tpm.LIZLLL;
                c731600Sg7.LIZ = false;
                c763070Tpm.LJFF.setValue(c731600Sg7);
                c763070Tpm.LJI.setValue(Float.valueOf(fMin));
                c763070Tpm.LJIIIIZZ.setValue(c763070Tpm.LIZLLL());
            }
        }
    }

    public final VEVideoTransformFilterParam LIZIZ(VESize size, CanvasFilterParam canvasFilterParam) {
        Intrinsics.checkNotNullParameter(size, "size");
        C763070Tpm c763070Tpm = this.LJFF;
        c763070Tpm.getClass();
        c763070Tpm.LIZ = size;
        if (canvasFilterParam == null) {
            return null;
        }
        VEVideoTransformFilterParam vEVideoTransformFilterParam = c763070Tpm.LIZJ;
        vEVideoTransformFilterParam.scaleFactor = canvasFilterParam.getScaleFactor();
        vEVideoTransformFilterParam.transX = canvasFilterParam.getTransX();
        vEVideoTransformFilterParam.transY = canvasFilterParam.getTransY();
        vEVideoTransformFilterParam.degree = canvasFilterParam.getDegree();
        vEVideoTransformFilterParam.borderWidth = canvasFilterParam.getBorderWidthPx();
        vEVideoTransformFilterParam.borderColor = canvasFilterParam.getBorderColor();
        c763070Tpm.LJI.setValue(Float.valueOf(canvasFilterParam.getScaleFactor()));
        c763070Tpm.LJIIIIZZ.setValue(c763070Tpm.LIZLLL());
        vEVideoTransformFilterParam.animPath = canvasFilterParam.getAnimPath();
        vEVideoTransformFilterParam.animStartTime = canvasFilterParam.getAnimStartTime();
        vEVideoTransformFilterParam.animEndTime = canvasFilterParam.getAnimEndTime();
        vEVideoTransformFilterParam.animJsonParam = canvasFilterParam.getAnimJsonParam();
        vEVideoTransformFilterParam.transformType = canvasFilterParam.getTransformType();
        c763070Tpm.LJ = canvasFilterParam;
        VEVideoTransformFilterParam vEVideoTransformFilterParam2 = c763070Tpm.LIZJ;
        this.LIZIZ = canvasFilterParam.getScaleFactor();
        this.LIZ = canvasFilterParam.getDegree();
        return vEVideoTransformFilterParam2;
    }

    public final void LIZLLL(float f, float f2) {
        PointF pointF;
        C0SXG c0sxg = this.LIZJ;
        if (c0sxg != null) {
            if (3 == c0sxg.LJII(LIZ(), false, false, true)) {
                PointF[] pointFArrLIZ = LIZ();
                for (PointF pointF2 : pointFArrLIZ) {
                    pointF2.x += f;
                    pointF2.y += f2;
                }
                pointF = c0sxg.LJIIJ(pointFArrLIZ, f, f2, false);
            } else {
                pointF = new PointF(f, f2);
            }
            this.LJ.offset(pointF.x, pointF.y);
            C763070Tpm c763070Tpm = this.LJFF;
            float f3 = pointF.x;
            float f4 = pointF.y;
            VESize vESize = c763070Tpm.LIZ;
            if (vESize != null) {
                VEVideoTransformFilterParam vEVideoTransformFilterParam = c763070Tpm.LIZJ;
                float f5 = vEVideoTransformFilterParam.transX;
                VESize vESize2 = null;
                if (vESize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veSize");
                    vESize = null;
                }
                vEVideoTransformFilterParam.transX = f5 + (f3 / vESize.width);
                VEVideoTransformFilterParam vEVideoTransformFilterParam2 = c763070Tpm.LIZJ;
                float f6 = vEVideoTransformFilterParam2.transY;
                VESize vESize3 = c763070Tpm.LIZ;
                if (vESize3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veSize");
                } else {
                    vESize2 = vESize3;
                }
                vEVideoTransformFilterParam2.transY = f6 + (f4 / vESize2.height);
                CanvasFilterParam canvasFilterParam = c763070Tpm.LJ;
                if (canvasFilterParam != null) {
                    canvasFilterParam.setTransX(c763070Tpm.LIZJ.transX);
                }
                CanvasFilterParam canvasFilterParam2 = c763070Tpm.LJ;
                if (canvasFilterParam2 != null) {
                    canvasFilterParam2.setTransY(c763070Tpm.LIZJ.transY);
                }
                C731600Sg7 c731600Sg7 = c763070Tpm.LIZLLL;
                c731600Sg7.LIZ = false;
                c763070Tpm.LJFF.setValue(c731600Sg7);
                c763070Tpm.LJII.setValue(new Pair<>(Float.valueOf(f3), Float.valueOf(f4)));
            }
        }
    }

    public final void LJFF(String str, int i, StyleItem[] canvasNewStyleArray) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(canvasNewStyleArray, "canvasNewStyleArray");
        C763070Tpm c763070Tpm = this.LJFF;
        c763070Tpm.getClass();
        boolean zContains = false;
        if (c763070Tpm.LIZ != null) {
            if (!TextUtils.isEmpty(str) && (str3 = c763070Tpm.LIZJ.animJsonParam) != null && str3.length() != 0) {
                VEVideoTransformFilterParam vEVideoTransformFilterParam = c763070Tpm.LIZJ;
                String animJsonParam = vEVideoTransformFilterParam.animJsonParam;
                Intrinsics.checkNotNullExpressionValue(animJsonParam, "animJsonParam");
                vEVideoTransformFilterParam.animJsonParam = C406630FqE.LIZ(i, animJsonParam, str);
                CanvasFilterParam canvasFilterParam = c763070Tpm.LJ;
                if (canvasFilterParam != null) {
                    canvasFilterParam.setAnimJsonParam(c763070Tpm.LIZJ.animJsonParam);
                }
                CanvasFilterParam canvasFilterParam2 = c763070Tpm.LJ;
                if (canvasFilterParam2 != null) {
                    canvasFilterParam2.setStyleHasTitle(false);
                }
                C731600Sg7 c731600Sg7 = c763070Tpm.LIZLLL;
                c731600Sg7.LIZ = true;
                c763070Tpm.LJFF.setValue(c731600Sg7);
                return;
            }
            if (i <= -1) {
                return;
            }
            try {
                if (i >= canvasNewStyleArray.length || (str2 = c763070Tpm.LIZJ.animJsonParam) == null || str2.length() == 0) {
                    return;
                }
                JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), c763070Tpm.LIZJ.animJsonParam).getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                StyleItem styleItem = canvasNewStyleArray[i];
                asJsonObject.addProperty("iType", styleItem.getIType());
                String msg = "update iType to " + styleItem.getIType();
                Intrinsics.checkNotNullParameter(msg, "msg");
                c763070Tpm.LIZJ.animJsonParam = asJsonObject.toString();
                ToolsLogUtil.d(C1776250wDM.LIZIZ, "onSwitchStyle to " + c763070Tpm.LIZJ.animJsonParam);
                CanvasFilterParam canvasFilterParam3 = c763070Tpm.LJ;
                if (canvasFilterParam3 != null) {
                    canvasFilterParam3.setAnimJsonParam(c763070Tpm.LIZJ.animJsonParam);
                }
                CanvasFilterParam canvasFilterParam4 = c763070Tpm.LJ;
                if (canvasFilterParam4 != null) {
                    Integer[] needParams = styleItem.getNeedParams();
                    if (needParams != null) {
                        zContains = ArraysKt___ArraysKt.contains((int[]) needParams, 2);
                    }
                    canvasFilterParam4.setStyleHasTitle(zContains);
                }
                C731600Sg7 c731600Sg72 = c763070Tpm.LIZLLL;
                c731600Sg72.LIZ = true;
                c763070Tpm.LJFF.setValue(c731600Sg72);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.can1.can3", "oswsty", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                ToolsLogUtil.d(C1776250wDM.LIZIZ, "onSwitchStyle JsonSyntaxException " + e.getMessage() + ' ' + c763070Tpm.LIZJ.animJsonParam);
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.can1.can3", "oswsty", "java/lang/NumberFormatException", ProfileManager.VERSION);
                ToolsLogUtil.d(C1776250wDM.LIZIZ, "onSwitchStyle NumberFormatException " + e2.getMessage() + ' ' + c763070Tpm.LIZJ.animJsonParam);
            }
        }
    }
}
