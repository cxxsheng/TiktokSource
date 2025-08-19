package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;

@ABKey("search_should_auto_rotate")
/* renamed from: X.02vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C787802vh {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_should_auto_rotate", 31744, 0) != 1 || !PadCommonServiceImpl.LIZJ().isPad()) {
            z = false;
        }
        LIZ = z;
    }
}
