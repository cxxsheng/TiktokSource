package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ins_fullpage_count_limit")
/* renamed from: X.00kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C208400kR {
    @JvmStatic
    public static final long LIZ() {
        return ABManager.getInstance().getLongValue(true, "ins_fullpage_count_limit", 31744, 30L);
    }
}
