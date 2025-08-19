package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0yz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882720yz5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextSpeakerModel(text=");
        sb.append(this.LIZ);
        sb.append(", speaker=");
        sb.append(this.LIZIZ);
        sb.append(", voiceEffectId=");
        sb.append(this.LIZJ);
        sb.append(", ttsChallenges=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String strReplace$default;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "\n", "", false, 4, (Object) null)) != null) {
            iHashCode = strReplace$default.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return ((i2 + iHashCode3) * 31) + this.LIZLLL.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        String strReplace$default;
        if (this == obj) {
            return true;
        }
        String strReplace$default2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1882720yz5.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene.TextSpeakerModel");
        C1882720yz5 c1882720yz5 = (C1882720yz5) obj;
        String str = this.LIZ;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "\n", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        String str2 = c1882720yz5.LIZ;
        if (str2 != null) {
            strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str2, "\n", "", false, 4, (Object) null);
        }
        if (Intrinsics.areEqual(strReplace$default, strReplace$default2) && Intrinsics.areEqual(this.LIZIZ, c1882720yz5.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1882720yz5(String str, String str2, String str3, List<String> ttsChallenges) {
        boolean z;
        Intrinsics.checkNotNullParameter(ttsChallenges, "ttsChallenges");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = ttsChallenges;
        if (StringExtKt.isNotNullOrEmpty(str2) && StringExtKt.isNotNullOrEmpty(str3)) {
            z = true;
        } else {
            z = false;
        }
        this.LJ = z;
    }
}
