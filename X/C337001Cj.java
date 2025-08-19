package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

@ABKey("bandwidth_cold_start_v2")
/* renamed from: X.01Cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C337001Cj {

    @Group(isDefault = true, value = "disable")
    public static final C344001Fb LIZ = new C344001Fb(ImSdkSlowDbOpCostLimitSettings.DEFAULT, LivePhotoEditExperiments.DEFAULT, false);
}
