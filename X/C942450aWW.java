package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

@ABKey("homepage_hot_dislike_options")
/* renamed from: X.0aWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942450aWW {
    public static final C942440aWV LIZ;

    static {
        C942440aWV c942440aWV = new C942440aWV();
        C942440aWV c942440aWV2 = (C942440aWV) ABManager.getInstance().getValueSafely(true, "homepage_hot_dislike_options", 31744, C942440aWV.class, c942440aWV);
        if (c942440aWV2 != null) {
            c942440aWV = c942440aWV2;
        }
        LIZ = c942440aWV;
    }

    public static String LIZ() {
        String strLIZJ = LIZ.LIZJ();
        if (strLIZJ == null) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116314);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZJ;
    }
}
