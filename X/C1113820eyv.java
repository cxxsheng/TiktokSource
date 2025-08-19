package X;

import android.text.TextUtils;
import com.ss.android.ugc.cut_ui.TextItem;

/* renamed from: X.0eyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113820eyv {
    public final TextItem LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final float LJ;
    public final long LJFF;

    public final boolean LIZ() {
        if (!TextUtils.isEmpty(this.LIZJ) && !TextUtils.isEmpty(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1113820eyv(TextItem textItem) {
        this.LIZ = textItem;
        if (textItem != null) {
            this.LIZIZ = textItem.getMaterialId();
            this.LIZJ = textItem.getText();
            textItem.getDuration();
            this.LJFF = textItem.getTargetStartTime() + 100;
            this.LJ = (float) textItem.getRotation();
            if (this.LIZLLL == null) {
                this.LIZLLL = this.LIZJ;
            }
        }
    }
}
