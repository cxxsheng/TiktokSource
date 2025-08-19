package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;

/* renamed from: X.01bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C406701bK implements EventMapBuilder.ParamRule {
    @Override // com.ss.android.ugc.aweme.app.event.EventMapBuilder.ParamRule
    public final String LIZ(String str) {
        if (!TextUtils.isEmpty(str) && !"null".equals(str) && !"0".equals(str)) {
            return str;
        }
        return "";
    }
}
