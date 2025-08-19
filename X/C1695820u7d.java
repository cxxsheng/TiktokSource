package X;

import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0u7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1695820u7d {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PaidPreloadDataType.values().length];
        try {
            iArr[PaidPreloadDataType.BUY_PANEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.pre1.EntBillPreloadAbility$doPreload$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
