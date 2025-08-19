package X;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692310Qyw {
    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        Boolean recordNeedMic;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            return false;
        }
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null) {
            recordNeedMic = basic.getRecordNeedMic();
        } else {
            recordNeedMic = null;
        }
        if (!(!Intrinsics.areEqual(recordNeedMic, Boolean.TRUE)) || shortVideoContext == null || shortVideoContext.b.s.s) {
            return false;
        }
        return true;
    }
}
