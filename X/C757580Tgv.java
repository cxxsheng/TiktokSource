package X;

import android.content.Context;
import com.ss.android.ugc.aweme.applet.publish.AppletPublishToast;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C757580Tgv {
    public final AppletPublishToast LIZ;

    public final void LIZ() {
        this.LIZ.LIZ.setDuration(0);
    }

    public C757580Tgv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new AppletPublishToast(context);
    }

    public final void LIZIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.LIZ.LJ.setText(string);
        this.LIZ.LIZ.setText(string);
    }

    public final void LIZJ(AppletPublishToast.STYLE style) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (style == AppletPublishToast.STYLE.ICON_TITLE_TOAST) {
            this.LIZ.LIZJ.setVisibility(0);
            this.LIZ.LIZLLL.setVisibility(0);
            this.LIZ.LJ.setVisibility(8);
        } else {
            if (style != AppletPublishToast.STYLE.NORMAL_TOAST) {
                return;
            }
            this.LIZ.LIZJ.setVisibility(8);
            this.LIZ.LIZLLL.setVisibility(8);
            this.LIZ.LJ.setVisibility(0);
        }
    }
}
