package X;

import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547220LRl {
    public final List<ChatTheme> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547220LRl) {
            return CheckNpe.checkEqual(((C547220LRl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatThemeSettingUiState:%s,%s", LIZ());
    }

    public C547220LRl(List<ChatTheme> list, String themeId) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        this.LIZ = list;
        this.LIZIZ = themeId;
    }
}
