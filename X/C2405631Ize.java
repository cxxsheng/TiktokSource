package X;

import android.view.View;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ize, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405631Ize implements C17RP, InterfaceC1627860sM1 {
    public final ITiltedTempIconTemplate LIZ;

    @Override // X.InterfaceC1627860sM1
    public final InterfaceC1627490sLQ LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C17RP
    public final View LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C17RP
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.C17RP
    public final View getContentView() {
        return this.LIZ.getContentView();
    }

    @Override // X.C17RW
    public final String getLabel() {
        return this.LIZ.getLabel();
    }

    @Override // X.C17RP
    public final View getTempShortTermView() {
        return this.LIZ.getTempShortTermView();
    }

    @Override // X.InterfaceC21071517Re
    public final View getView() {
        return this.LIZ.getView();
    }

    @Override // X.C17RW
    public void setBackgroundEnabled(boolean z) {
        this.LIZ.setBackgroundEnabled(z);
    }

    @Override // X.C17RP
    public final void setContentRightMargin(int i) {
        this.LIZ.setContentRightMargin(i);
    }

    @Override // X.C17RP
    public final void setContentTopMargin(int i) {
        this.LIZ.setContentTopMargin(i);
    }

    @Override // X.C17RP
    public final void setContentView(View view) {
        this.LIZ.setContentView(view);
    }

    @Override // X.C17RW
    public final void setLabel(String str) {
        this.LIZ.setLabel(str);
    }

    @Override // X.C17RP
    public final void setResizeContentView(Boolean bool) {
        this.LIZ.setResizeContentView(bool);
    }

    @Override // X.C17RP
    public final void setRotated(Boolean bool) {
        this.LIZ.setRotated(bool);
    }

    @Override // X.C17RW
    public final void setSuperscript(String str) {
        this.LIZ.setSuperscript(str);
    }

    @Override // X.C17RP
    public final void setTempShortTermView(View view) {
        this.LIZ.setTempShortTermView(view);
    }

    public C2405631Ize(ITiltedTempIconTemplate original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
