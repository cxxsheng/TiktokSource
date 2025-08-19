package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hSU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209030hSU {
    public final CharSequence LIZ;
    public final AiCopilotState LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public Function1<? super View, Boolean> LJ;
    public final Boolean LJFF;

    public C1209030hSU() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209030hSU)) {
            return false;
        }
        C1209030hSU c1209030hSU = (C1209030hSU) obj;
        return Intrinsics.areEqual(this.LIZ, c1209030hSU.LIZ) && this.LIZIZ == c1209030hSU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1209030hSU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209030hSU.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209030hSU.LJ) && Intrinsics.areEqual(this.LJFF, c1209030hSU.LJFF);
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (((charSequence == null ? 0 : charSequence.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Function1<? super View, Boolean> function1 = this.LJ;
        int iHashCode4 = (iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotContent(copilotText=");
        sb.append((Object) this.LIZ);
        sb.append(", copilotState=");
        sb.append(this.LIZIZ);
        sb.append(", detailUrl=");
        sb.append(this.LIZJ);
        sb.append(", logData=");
        sb.append(this.LIZLLL);
        sb.append(", copilotClickHandler=");
        sb.append(this.LJ);
        sb.append(", forceDeepMode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1209030hSU(CharSequence charSequence, AiCopilotState copilotState, String str, Boolean bool, int i) {
        str = (i & 4) != 0 ? null : str;
        bool = (i & 32) != 0 ? Boolean.FALSE : bool;
        Intrinsics.checkNotNullParameter(copilotState, "copilotState");
        this.LIZ = charSequence;
        this.LIZIZ = copilotState;
        this.LIZJ = str;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = bool;
    }
}
