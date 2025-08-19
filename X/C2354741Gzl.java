package X;

import android.content.Context;
import android.opengl.GLES20;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskCustomDrawCallback;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Paddings;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Radio;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Rect;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354741Gzl {
    public final Context LIZ;
    public FloatBuffer LJ;
    public FloatBuffer LJFF;
    public FloatBuffer LJI;
    public final List<MaskSrc> LJIILLIIL;
    public C2354751Gzm LJIJ;
    public final float[] LIZIZ = new float[8];
    public final float[] LIZJ = new float[8];
    public final float[] LIZLLL = new float[8];
    public final DataSource.Area LJII = new DataSource.Area();
    public int LJIIIIZZ = 0;
    public int LJIIIZ = 0;
    public int LJIIJ = 0;
    public int LJIIJJI = 0;
    public int LJIIL = 0;
    public int LJIILIIL = 0;
    public final Map<String, MaskSrc> LJIILJJIL = new HashMap();
    public final Map<String, Integer> LJIILL = new HashMap();
    public final Map<String, DataSource.Area> LJIIZILJ = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:46:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2354741Gzl.LIZIZ():void");
    }

    public C2354741Gzl(Context context, List<MaskSrc> list) {
        this.LIZ = context;
        this.LJIILLIIL = new ArrayList(list);
    }

    public final DataSource.Area LIZJ(String str, DataSource.Element element, DataSource.MaskContainer maskContainer, C033B c033b, float f, float f2, float f3, float f4, Radio radio) {
        float f5;
        float f6;
        if (maskContainer != null) {
            DataSource.Area area = this.LJII;
            int[] iArr = element.renderFrame;
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            if (maskContainer.containerType != 2) {
                float f7 = i;
                int i5 = maskContainer.alignType;
                if (i5 != 1) {
                    if (i5 == 2) {
                        f6 = i3 - f3;
                    }
                    float f8 = i2 + ((i4 - f4) / 2.0f);
                    area.normalize(f7, f8, f7 + f3, f8 + f4, f, f2);
                } else {
                    f6 = (i3 - f3) / 2.0f;
                }
                f7 += f6;
                float f82 = i2 + ((i4 - f4) / 2.0f);
                area.normalize(f7, f82, f7 + f3, f82 + f4, f, f2);
            } else if (c033b != null) {
                float f9 = i;
                float fFloatValue = c033b.LIZIZ.getFirst().floatValue() + f9;
                float f10 = i2;
                float fFloatValue2 = c033b.LIZIZ.getSecond().floatValue() + f10;
                if (maskContainer.disableFlexX) {
                    fFloatValue = ((i3 - f3) / 2.0f) + f9;
                }
                if (maskContainer.disableFlexY) {
                    f5 = f10 + ((i4 - f4) / 2.0f);
                } else {
                    f5 = fFloatValue2;
                }
                area.normalize(fFloatValue, f5, fFloatValue + f3, f5 + f4, f, f2);
            }
        } else if (element.type == 0) {
            DataSource.Area area2 = this.LJII;
            int[] iArr2 = element.renderFrame;
            if (iArr2.length >= 4) {
                int i6 = iArr2[0];
                float f11 = i6 + ((iArr2[2] - f3) / 2.0f);
                float f12 = iArr2[1] + ((iArr2[3] - f4) / 2.0f);
                area2.normalize(f11, f12, f11 + f3, f12 + f4, f, f2);
            }
        } else {
            this.LJII.normalize(element.renderFrame, f, f2);
        }
        C2354771Gzo.LIZ(this.LJII, radio);
        C2354771Gzo.LIZIZ(this.LJII);
        ((HashMap) this.LJIIZILJ).put(str, DataSource.Area.copy(this.LJII));
        return this.LJII;
    }

    public final void LIZ(int i, int i2, int i3, int i4, int i5, int i6, int i7, Radio radio, String str, DataSource.Element element, DataSource.Layer layer) {
        DataSource.MaskContainer maskContainer;
        C033B c033b;
        float width;
        float height;
        float fMin;
        float fMin2;
        if (!element.isValid()) {
            return;
        }
        MaskSrc maskSrc = (MaskSrc) ((HashMap) this.LJIILJJIL).get(str);
        if (maskSrc == null) {
            int[] iArr = element.renderFrame;
            LIZJ(str, element, null, null, i6, i7, iArr[2], iArr[3], radio);
            return;
        }
        Integer numValueOf = (Integer) ((HashMap) this.LJIILL).get(str);
        if (numValueOf != null && numValueOf.intValue() != 0) {
            MaskCustomDrawCallback maskDrawCallback = maskSrc.getMaskDrawCallback();
            if (maskDrawCallback != null) {
                numValueOf = Integer.valueOf(maskDrawCallback.draw(maskSrc.getName(), numValueOf.intValue(), i2, i3));
                C1784480wQd.LIZ();
            }
            if (layer == null) {
                maskContainer = null;
            } else {
                maskContainer = layer.maskContainer;
            }
            if (maskContainer != null) {
                int[] iArr2 = {i6, i7};
                int[] iArr3 = {i4, i5};
                Paddings paddings = maskContainer.contentPadding;
                DataSource.Area area = maskContainer.rgbArea;
                DataSource.Area area2 = maskContainer.alphaArea;
                Paddings paddings2 = maskContainer.flexPadding;
                int[] iArr4 = maskContainer.anchorPoint;
                int left = element.renderFrame[0] - paddings.getLeft();
                int top = element.renderFrame[1] - paddings.getTop();
                int right = element.renderFrame[2] + paddings.getRight() + paddings.getLeft();
                int top2 = element.renderFrame[3] + paddings.getTop() + paddings.getBottom();
                if (maskContainer.containerType != 2) {
                    this.LJII.normalize(new int[]{left, top, right, top2}, iArr2[0], iArr2[1]);
                    C2354771Gzo.LIZ(this.LJII, radio);
                    C2354771Gzo.LIZIZ(this.LJII);
                    this.LJIJ.LIZ(Rect.from(this.LJII, true), Rect.from(area).normalized(iArr3[0], iArr3[1]), Rect.from(area2).normalized(iArr3[0], iArr3[1]));
                    c033b = null;
                } else if (paddings2 != null && iArr4 != null && iArr4.length == 2) {
                    Rect rect = new Rect(left, top, right, top2);
                    Rect rect2 = new Rect(left + paddings2.getLeft(), top + paddings2.getTop(), (right - paddings2.getLeft()) - paddings2.getRight(), (top2 - paddings2.getTop()) - paddings2.getBottom());
                    if (maskContainer.disableFlexX) {
                        width = 1.0f;
                    } else {
                        width = ((maskSrc.getWidth() - element.renderFrame[2]) / rect2.getWidth()) + 1.0f;
                    }
                    if (maskContainer.disableFlexY) {
                        height = 1.0f;
                    } else {
                        height = ((maskSrc.getHeight() - element.renderFrame[3]) / rect2.getHeight()) + 1.0f;
                    }
                    int i8 = iArr4[0];
                    int[] iArr5 = element.renderFrame;
                    float[] fArr = {i8 + iArr5[0], iArr4[1] + iArr5[1]};
                    Rect rectFrom = Rect.from(area);
                    Rect rectFrom2 = Rect.from(area2);
                    if (rect.getX() <= rect2.getX() && rect.getY() <= rect2.getY() && rect.getX() + rect.getWidth() >= rect2.getX() + rect2.getWidth()) {
                        rect.getY();
                        rect.getHeight();
                        rect2.getY();
                        rect2.getHeight();
                    }
                    Float[][] fArr2 = {new Float[]{Float.valueOf((rect2.getX() - rect.getX()) / rect.getWidth()), Float.valueOf(rect2.getWidth() / rect.getWidth()), Float.valueOf(((rect.getX() + rect.getWidth()) - (rect2.getX() + rect2.getWidth())) / rect.getWidth())}, new Float[]{Float.valueOf((rect2.getY() - rect.getY()) / rect.getHeight()), Float.valueOf(rect2.getHeight() / rect.getHeight()), Float.valueOf(((rect.getY() + rect.getHeight()) - (rect2.getY() + rect2.getHeight())) / rect.getHeight())}};
                    float f = 1;
                    float f2 = f - width;
                    float width2 = rect2.getWidth() * f2;
                    float f3 = f - height;
                    float height2 = rect2.getHeight() * f3;
                    if (fArr[0] <= rect2.getX()) {
                        fMin = 0.0f;
                    } else {
                        fMin = Math.min(rect2.getWidth(), fArr[0] - rect2.getX()) * f2;
                    }
                    if (fArr[1] <= rect2.getY()) {
                        fMin2 = 0.0f;
                    } else {
                        fMin2 = Math.min(rect2.getHeight(), fArr[1] - rect2.getY()) * f3;
                    }
                    float f4 = -height2;
                    float f5 = -width2;
                    C2354761Gzn[] c2354761GznArr = {new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(0.0f, fArr2[0][1].floatValue() + fArr2[0][2].floatValue(), 0.0f, fArr2[1][1].floatValue() + fArr2[1][2].floatValue()), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(0.0f, fArr2[0][1].floatValue() + fArr2[0][2].floatValue(), fArr2[1][0].floatValue(), fArr2[1][2].floatValue()).LIZLLL(1.0f, height), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(0.0f, fArr2[0][1].floatValue() + fArr2[0][2].floatValue(), fArr2[1][0].floatValue() + fArr2[1][1].floatValue(), 0.0f).LIZJ(0.0f, f4), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(fArr2[0][0].floatValue(), fArr2[0][2].floatValue(), 0.0f, fArr2[1][1].floatValue() + fArr2[1][2].floatValue()).LIZLLL(width, 1.0f), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(fArr2[0][0].floatValue(), fArr2[0][2].floatValue(), fArr2[1][0].floatValue(), fArr2[1][2].floatValue()).LIZLLL(width, height), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(fArr2[0][0].floatValue(), fArr2[0][2].floatValue(), fArr2[1][0].floatValue() + fArr2[1][1].floatValue(), 0.0f).LIZLLL(width, 1.0f).LIZJ(0.0f, f4), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(fArr2[0][0].floatValue() + fArr2[0][1].floatValue(), 0.0f, 0.0f, fArr2[1][1].floatValue() + fArr2[1][2].floatValue()).LIZJ(f5, 0.0f), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(fArr2[0][0].floatValue() + fArr2[0][1].floatValue(), 0.0f, fArr2[1][0].floatValue(), fArr2[1][2].floatValue()).LIZLLL(1.0f, height).LIZJ(f5, 0.0f), new C2354761Gzn(rect, rectFrom, rectFrom2).LIZ(fArr2[0][0].floatValue() + fArr2[0][1].floatValue(), 0.0f, fArr2[1][0].floatValue() + fArr2[1][1].floatValue(), 0.0f).LIZJ(f5, f4)};
                    ArrayList arrayList = new ArrayList(9);
                    int i9 = 0;
                    do {
                        arrayList.add(c2354761GznArr[i9].LIZJ(fMin, fMin2));
                        i9++;
                    } while (i9 < 9);
                    c033b = new C033B(arrayList, TuplesKt.to(Float.valueOf(fMin), Float.valueOf(fMin2)));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C2354761Gzn c2354761Gzn = (C2354761Gzn) it.next();
                        DataSource.Area area3 = c2354761Gzn.LIZ.normalized(iArr2[0], iArr2[1]).toArea();
                        C2354771Gzo.LIZ(area3, radio);
                        C2354771Gzo.LIZIZ(area3);
                        arrayList2.add(new C2354761Gzn(Rect.from(area3, true), c2354761Gzn.LIZIZ.normalized(iArr3[0], iArr3[1]), c2354761Gzn.LIZJ.normalized(iArr3[0], iArr3[1])));
                    }
                    C2354751Gzm c2354751Gzm = this.LJIJ;
                    c2354751Gzm.getClass();
                    ByteBuffer vertexBuffer = ByteBuffer.allocateDirect(arrayList2.size() * 12 * 4).order(ByteOrder.nativeOrder());
                    ByteBuffer rgbBuffer = ByteBuffer.allocateDirect(arrayList2.size() * 12 * 4).order(ByteOrder.nativeOrder());
                    ByteBuffer alphaBuffer = ByteBuffer.allocateDirect(arrayList2.size() * 12 * 4).order(ByteOrder.nativeOrder());
                    GLES20.glEnable(3042);
                    GLES20.glBlendFunc(770, 771);
                    GLES20.glUseProgram(c2354751Gzm.LIZLLL);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        C2354761Gzn c2354761Gzn2 = (C2354761Gzn) it2.next();
                        Rect rect3 = c2354761Gzn2.LIZ;
                        Intrinsics.checkExpressionValueIsNotNull(vertexBuffer, "vertexBuffer");
                        C2354751Gzm.LIZJ(rect3, vertexBuffer, true);
                        Rect rect4 = c2354761Gzn2.LIZIZ;
                        Intrinsics.checkExpressionValueIsNotNull(rgbBuffer, "rgbBuffer");
                        C2354751Gzm.LIZJ(rect4, rgbBuffer, false);
                        Rect rect5 = c2354761Gzn2.LIZJ;
                        Intrinsics.checkExpressionValueIsNotNull(alphaBuffer, "alphaBuffer");
                        C2354751Gzm.LIZJ(rect5, alphaBuffer, false);
                    }
                    vertexBuffer.flip();
                    rgbBuffer.flip();
                    alphaBuffer.flip();
                    GLES20.glVertexAttribPointer(c2354751Gzm.LJ, 2, 5126, false, 0, (Buffer) vertexBuffer);
                    GLES20.glVertexAttribPointer(c2354751Gzm.LJFF, 2, 5126, false, 0, (Buffer) rgbBuffer);
                    GLES20.glVertexAttribPointer(c2354751Gzm.LJI, 2, 5126, false, 0, (Buffer) alphaBuffer);
                    GLES20.glEnableVertexAttribArray(c2354751Gzm.LJ);
                    GLES20.glEnableVertexAttribArray(c2354751Gzm.LJFF);
                    GLES20.glEnableVertexAttribArray(c2354751Gzm.LJI);
                    GLES20.glDrawArrays(4, 0, arrayList2.size() * 6);
                    GLES20.glDisable(3042);
                } else {
                    c033b = null;
                }
            } else {
                c033b = null;
            }
            float f6 = i4;
            float f7 = i5;
            float width3 = maskSrc.getWidth();
            float height3 = maskSrc.getHeight();
            DataSource.Area areaLIZJ = LIZJ(str, element, maskContainer, c033b, i6, i7, width3, height3, radio);
            C2354771Gzo.LIZJ(this.LIZIZ, areaLIZJ.left, areaLIZJ.top, areaLIZJ.right, areaLIZJ.bottom);
            this.LJ.position(0);
            this.LJ.put(this.LIZIZ);
            DataSource.Area area4 = this.LJII;
            if (maskContainer != null || element.fitType != 1) {
                area4.reset(element.renderFrame);
                area4.normalize(0.0f, 0.0f, area4.width(), area4.height(), area4.width(), area4.height());
            } else {
                area4.reset(element.renderFrame);
                float fWidth = area4.width();
                float fHeight = area4.height();
                if (element.type == 0) {
                    area4.normalize(0.0f, 0.0f, width3, height3, width3, height3);
                } else if (fWidth <= width3 && fHeight <= height3) {
                    float f8 = (width3 - fWidth) / 2.0f;
                    float f9 = (height3 - fHeight) / 2.0f;
                    area4.normalize(f8, f9, f8 + fWidth, f9 + fHeight, width3, height3);
                } else {
                    float f10 = fWidth / fHeight;
                    if (f10 > width3 / height3) {
                        float f11 = width3 / f10;
                        float f12 = (height3 - f11) / 2.0f;
                        area4.normalize(0.0f, f12, width3, f12 + f11, width3, height3);
                    } else {
                        float f13 = f10 * height3;
                        float f14 = (width3 - f13) / 2.0f;
                        area4.normalize(f14, 0.0f, f14 + f13, height3, width3, height3);
                    }
                }
            }
            float[] fArr3 = this.LIZJ;
            DataSource.Area area5 = this.LJII;
            C2354771Gzo.LIZJ(fArr3, area5.left, area5.top, area5.right, area5.bottom);
            this.LJFF.position(0);
            this.LJFF.put(this.LIZJ);
            this.LJII.normalize(element.sourceFrame, f6, f7);
            float[] fArr4 = this.LIZLLL;
            DataSource.Area area6 = this.LJII;
            C2354771Gzo.LIZJ(fArr4, area6.left, area6.top, area6.right, area6.bottom);
            this.LJI.position(0);
            this.LJI.put(this.LIZLLL);
            GLES20.glUseProgram(this.LJIIIIZZ);
            C1784480wQd.LIZ();
            this.LJ.position(0);
            GLES20.glVertexAttribPointer(this.LJIIIZ, 2, 5126, false, 0, (Buffer) this.LJ);
            C1784480wQd.LIZ();
            GLES20.glEnableVertexAttribArray(this.LJIIIZ);
            C1784480wQd.LIZ();
            this.LJFF.position(0);
            GLES20.glVertexAttribPointer(this.LJIIJ, 2, 5126, false, 0, (Buffer) this.LJFF);
            C1784480wQd.LIZ();
            GLES20.glEnableVertexAttribArray(this.LJIIJ);
            C1784480wQd.LIZ();
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, numValueOf.intValue());
            GLES20.glUniform1i(this.LJIIL, 0);
            this.LJI.position(0);
            GLES20.glVertexAttribPointer(this.LJIIJJI, 2, 5126, false, 0, (Buffer) this.LJI);
            C1784480wQd.LIZ();
            GLES20.glEnableVertexAttribArray(this.LJIIJJI);
            C1784480wQd.LIZ();
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(36197, i);
            GLES20.glUniform1i(this.LJIILIIL, 1);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            GLES20.glDrawArrays(5, 0, 4);
            C1784480wQd.LIZ();
            GLES20.glDisable(3042);
        }
    }
}
