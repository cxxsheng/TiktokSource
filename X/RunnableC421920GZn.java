package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.social.camera.record.SocialTextShootModeComponent;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextCameraKeva;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC421920GZn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SocialTextShootModeComponent a;

    public RunnableC421920GZn(SocialTextShootModeComponent socialTextShootModeComponent) {
        this.a = socialTextShootModeComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean inMainShoot;
        Creation creation;
        FeatureConfig featureConfig;
        ShortVideoContext shortVideoContext = this.a.getShortVideoContext();
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null) {
            inMainShoot = featureConfig.getInMainShoot();
        } else {
            inMainShoot = null;
        }
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTextShootModeComponent, onResume shortVideoContext = ");
        sb.append(this.a.getShortVideoContext());
        sb.append(", isNowInMainShoot = ");
        sb.append(inMainShoot);
        sb.append(", hasShowHintFromMainShoot = ");
        sb.append(SocialTextCameraKeva.LJ().getBoolean("key_has_show_hint_from_main_shoot", false));
        sb.append(", hasShowHintFromIndependentPath = ");
        sb.append(SocialTextCameraKeva.LJ().getBoolean("key_has_show_hint_from_independent_path", false));
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(inMainShoot, bool) && !SocialTextCameraKeva.LJ().getBoolean("key_has_show_hint_from_main_shoot", false)) {
            SocialTextShootModeComponent socialTextShootModeComponent = this.a;
            InterfaceC421930GZo interfaceC421930GZo = (InterfaceC421930GZo) socialTextShootModeComponent.g.getValue(socialTextShootModeComponent, SocialTextShootModeComponent.k[0]);
            if (interfaceC421930GZo != null && interfaceC421930GZo.RR0()) {
                SocialTextCameraKeva.LJ().storeBoolean("key_has_show_hint_from_main_shoot", true);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(inMainShoot, bool) || SocialTextCameraKeva.LJ().getBoolean("key_has_show_hint_from_independent_path", false)) {
            return;
        }
        SocialTextShootModeComponent socialTextShootModeComponent2 = this.a;
        InterfaceC421930GZo interfaceC421930GZo2 = (InterfaceC421930GZo) socialTextShootModeComponent2.g.getValue(socialTextShootModeComponent2, SocialTextShootModeComponent.k[0]);
        if (interfaceC421930GZo2 == null || !interfaceC421930GZo2.RR0()) {
            return;
        }
        SocialTextCameraKeva.LJ().storeBoolean("key_has_show_hint_from_independent_path", true);
    }
}
