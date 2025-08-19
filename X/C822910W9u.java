package X;

import com.bytedance.news.common.settings.api.annotation.ITypeConverter;

/* renamed from: X.0W9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822910W9u implements ITypeConverter<C822910W9u> {
    public String LIZ;

    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public final C822910W9u to(String str) {
        C822910W9u c822910W9u = new C822910W9u();
        c822910W9u.LIZ = str;
        return c822910W9u;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public final String from(C822910W9u c822910W9u) {
        C822910W9u c822910W9u2 = c822910W9u;
        if (c822910W9u2 != null) {
            return c822910W9u2.LIZ;
        }
        return null;
    }
}
