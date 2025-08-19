package Y;

import X.C0RZ0;
import X.C692320Qyx;
import X.InterfaceC694480R5v;
import X.InterfaceC694500R5x;
import android.app.Activity;
import android.content.Intent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS328S0200000_16 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS328S0200000_16 aObjectS328S0200000_16) {
        C0RZ0.LJIIIIZZ((Activity) aObjectS328S0200000_16.l0, (Intent) aObjectS328S0200000_16.l1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS328S0200000_16 aObjectS328S0200000_16) {
        boolean zEquals;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraMusic music;
        ObjectContainer objectContainer = (ObjectContainer) aObjectS328S0200000_16.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS328S0200000_16.l1;
        InterfaceC694500R5x interfaceC694500R5x = (InterfaceC694500R5x) objectContainer.LJIILIIL(null, InterfaceC694480R5v.class);
        boolean z = false;
        if (interfaceC694500R5x != null) {
            zEquals = Boolean.TRUE.equals(Boolean.valueOf(interfaceC694500R5x.I()));
        } else {
            zEquals = false;
        }
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if ((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (music = feature.getMusic()) == null || !Intrinsics.areEqual(music.getDisableStartPreplay(), Boolean.TRUE)) && !shortVideoContext.LJLLLL() && !zEquals && !"single_song".equals(shortVideoContext.getEditReportModel().getShootWay()) && !C692320Qyx.LIZ()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public AObjectS328S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
