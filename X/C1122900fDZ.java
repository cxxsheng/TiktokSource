package X;

import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122900fDZ extends AbstractC1564410qhg {
    public static final C1122900fDZ LJFF = new C1122900fDZ();

    public C1122900fDZ() {
        super("aweme_ug_share_panel");
    }

    public static void LJFF(RemoteImageView remoteImageView, String geckoKey, String downgradeImageUri) {
        Intrinsics.checkNotNullParameter(remoteImageView, "<this>");
        Intrinsics.checkNotNullParameter(geckoKey, "geckoKey");
        Intrinsics.checkNotNullParameter(downgradeImageUri, "downgradeImageUri");
        C1122910fDa c1122910fDa = C1122910fDa.LJFF;
        if (!c1122910fDa.LIZ(geckoKey)) {
            remoteImageView.setImageURI(downgradeImageUri);
            return;
        }
        try {
            Drawable drawableLIZJ = c1122910fDa.LIZJ(geckoKey);
            if (drawableLIZJ != null) {
                remoteImageView.setImageDrawable(drawableLIZJ);
            } else {
                remoteImageView.setImageURI(downgradeImageUri);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ge.sha87", "inui", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
