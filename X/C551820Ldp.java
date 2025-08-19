package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551820Ldp {

    @SerializedName("conversation_id")
    public final String LIZ;

    @SerializedName("theme_key")
    public final String LIZIZ;

    @SerializedName("background")
    public final ChatThemeBg LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C551820Ldp)) {
            return false;
        }
        C551820Ldp c551820Ldp = (C551820Ldp) obj;
        return Intrinsics.areEqual(this.LIZ, c551820Ldp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c551820Ldp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c551820Ldp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c551820Ldp.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ChatThemeBg chatThemeBg = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (chatThemeBg == null ? 0 : chatThemeBg.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatThemeReportParams(convId=");
        sb.append(this.LIZ);
        sb.append(", themeKey=");
        sb.append(this.LIZIZ);
        sb.append(", customBg=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C551820Ldp() {
        this("", "", null, 0);
    }

    public C551820Ldp(String str, String str2, ChatThemeBg chatThemeBg, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = chatThemeBg;
        this.LIZLLL = num;
    }
}
