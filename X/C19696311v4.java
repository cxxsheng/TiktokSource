package X;

import android.view.View;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.11v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19696311v4 {
    public static boolean LIZIZ(View view) {
        Boolean bool;
        HashMap map;
        if (view != null) {
            Object tag = view.getTag(R.id.jwk);
            Object obj = null;
            if ((tag instanceof HashMap) && (map = (HashMap) tag) != null) {
                obj = map.get("detach");
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    public static void LIZ(final View view, final boolean z) {
        final String str = "detach";
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.common.track.monitor.GPViewAppearObserver$Companion$setViewDataTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                HashMap map;
                View view2 = view;
                if (view2 != null) {
                    String str2 = str;
                    boolean z2 = z;
                    Object tag = view2.getTag(R.id.jwk);
                    if (!(tag instanceof HashMap) || (map = (HashMap) tag) == null) {
                        map = new HashMap();
                    }
                    map.put(str2, Boolean.valueOf(z2));
                    view2.setTag(R.id.jwk, map);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
