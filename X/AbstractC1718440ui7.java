package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ui7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1718440ui7 extends AbstractC1722200uoB {
    public boolean LIZIZ;
    public boolean LIZJ;
    public volatile Drawable LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;

    @Override // X.AbstractC1722200uoB
    public void LIZIZ() {
    }

    @Override // X.AbstractC1722200uoB
    public int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public int LJFF() {
        return 0;
    }

    public boolean LJIIIIZZ(String str, Activity activity) {
        return this instanceof C1718490uiC;
    }

    public C1718500uiD LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public int LJIIJ() {
        return 0;
    }

    public UrlModel LJIIJJI() {
        return null;
    }

    public boolean LJIIL() {
        return false;
    }

    public void LJIILIIL() {
    }

    public void LJIILJJIL() {
    }

    public boolean isEnable() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1718440ui7(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJ = "out";
        this.LJIIIIZZ = true;
        this.LJIIIZ = 4;
    }
}
