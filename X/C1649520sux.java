package X;

import com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1649520sux {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BigGiftComboDialog.AnimType.values().length];
        try {
            iArr[BigGiftComboDialog.AnimType.ENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.biggift.v.BigGiftComboDialog$CustomAnimatorListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BigGiftComboDialog.AnimType.EXIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.biggift.v.BigGiftComboDialog$CustomAnimatorListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
