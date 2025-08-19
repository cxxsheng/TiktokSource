package X;

import com.bytedance.bdp.appbase.address.conetextservice.entity.ChooseAddressError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1AAH, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChooseAddressError.values().length];
        try {
            iArr[ChooseAddressError.NOT_LOGIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.com.ha.add.ChooseAddressHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseAddressError.EMPTY_ADDRESS_INFO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.cp.im.com.ha.add.ChooseAddressHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
