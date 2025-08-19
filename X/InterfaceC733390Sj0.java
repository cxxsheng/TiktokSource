package X;

import android.graphics.RectF;
import android.view.View;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0Sj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC733390Sj0 {
    void LIZ(float f);

    boolean LIZIZ();

    void LIZJ(RectF rectF);

    void LIZLLL(float f);

    void LJ(float f);

    void LJFF();

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "BoundingBoxView", imports = {}))
    void LJI(boolean z);

    void LJII(float f, float f2);

    boolean LJIIIIZZ();

    void LJIIIZ(float f, float f2);

    boolean LJIIJ();

    float getAlpha();

    float getCenterX();

    float getCenterY();

    View getContentView();

    float getHeight();

    RectF getRegion();

    float getRotation();

    float getScale();

    boolean getVisible();

    float getWidth();

    void hideBubble();

    void setAlpha(float f);

    void setGuideHelpBoxVisibility(boolean z);

    void setScale(float f);

    void setVisible(boolean z);
}
