package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.permission.RecordPermissionConfig;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ql8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683750Ql8 {
    public static RecordPermissionConfig LIZ;
    public static final Keva LIZIZ = Keva.getRepo("record_permission_config");
    public static final Integer[] LIZJ = {2, 4};

    @JvmStatic
    public static final boolean LJFF() {
        RecordPermissionConfig recordPermissionConfig;
        RecordPermissionConfig recordPermissionConfig2 = LIZ;
        if ((recordPermissionConfig2 == null || recordPermissionConfig2.e != 6 || !C682710QjS.LIZ) && ((recordPermissionConfig = LIZ) == null || recordPermissionConfig.e != 5)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        RecordPermissionConfig recordPermissionConfig = LIZ;
        if (recordPermissionConfig != null && recordPermissionConfig.e == 2 && LIZLLL(shortVideoContext)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        RecordPermissionConfig recordPermissionConfig = LIZ;
        if (recordPermissionConfig != null && recordPermissionConfig.e == 4 && LIZLLL(shortVideoContext)) {
            return true;
        }
        return false;
    }

    public static RecordPermissionConfig LIZJ(Context context) {
        if (LIZ == null) {
            LIZ = new RecordPermissionConfig(0);
        }
        RecordPermissionConfig recordPermissionConfig = LIZ;
        if (recordPermissionConfig != null) {
            C683760Ql9.LIZ(recordPermissionConfig, context);
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPermissionConfig permissionConfig=");
        sb.append(LIZ);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        RecordPermissionConfig recordPermissionConfig2 = LIZ;
        Intrinsics.checkNotNull(recordPermissionConfig2);
        return recordPermissionConfig2;
    }

    @JvmStatic
    public static final boolean LJ(Context context) {
        RecordPermissionConfig recordPermissionConfig;
        if (LIZ == null) {
            LIZJ(context);
        }
        if (C682710QjS.LIZ && (recordPermissionConfig = LIZ) != null) {
            Boolean bool = recordPermissionConfig.a;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2) || !Intrinsics.areEqual(recordPermissionConfig.b, bool2)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(ShortVideoContext shortVideoContext) {
        Integer numValueOf;
        if (LIZIZ.getInt("enter_record_count", 0) < 6) {
            return false;
        }
        Integer[] numArr = LIZJ;
        RecordPermissionConfig recordPermissionConfig = LIZ;
        String shootWay = null;
        if (recordPermissionConfig != null) {
            numValueOf = Integer.valueOf(recordPermissionConfig.e);
        } else {
            numValueOf = null;
        }
        if (!ArraysKt___ArraysKt.contains(numArr, numValueOf)) {
            return false;
        }
        if (shortVideoContext != null) {
            if (shortVideoContext.L1 != null) {
                RecordPresetResource recordPresetResource = shortVideoContext.L1;
                if (recordPresetResource == null || !recordPresetResource.isEmpty()) {
                    return false;
                }
            } else if (shortVideoContext != null) {
            }
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            }
        }
        if (!Intrinsics.areEqual("direct_shoot", shootWay)) {
            return false;
        }
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        if (cameraComponentModel.k || shortVideoContext.u1 || cameraComponentModel.a == 2 || C692320Qyx.LIZ() || shortVideoContext.m4) {
            return false;
        }
        return true;
    }
}
