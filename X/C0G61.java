package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G61, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G61 {
    @JvmStatic
    public static final String LIZ(CharSequence charSequence) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1116b6, charSequence);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
