package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;

/* renamed from: X.0XAL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAL extends CharacterStyle implements UpdateAppearance {
    public final /* synthetic */ float a;
    public final /* synthetic */ AIGCUgcFusionToolsUIScene b;

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            textPaint.setShader(new LinearGradient(0.0f, 0.0f, this.a, 0.0f, (int[]) this.b.P.getValue(), (float[]) null, Shader.TileMode.REPEAT));
        }
    }

    public C0XAL(float f, AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene) {
        this.a = f;
        this.b = aIGCUgcFusionToolsUIScene;
    }
}
