package X;

import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import kotlin.jvm.internal.ALambdaS647S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5F, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5F {
    public static final boolean LIZIZ() {
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().isPad()) {
            if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZIZ() && PageLayoutSetting.LIZLLL().LIZ() != 1) {
                return false;
            }
        } else if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZJ() && !PageLayoutSetting.LIZIZ()) {
            return false;
        }
        if (!companion.getInstance().LJIIJ()) {
            return false;
        }
        return true;
    }

    public static final InterfaceC1231300i2P LIZ(C962050b28 config, MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        return C1231290i2O.LIZIZ(C2Scene.HOMEPAGE_MEDIUM_VIDEO, new ALambdaS647S0200000_46(config, type, 3));
    }
}
