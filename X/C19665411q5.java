package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11q5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19665411q5 implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19626811jr LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19665411q5)) {
            return false;
        }
        C19665411q5 c19665411q5 = (C19665411q5) obj;
        return Intrinsics.areEqual(this.LIZ, c19665411q5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19665411q5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19665411q5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19665411q5.LIZLLL) && Intrinsics.areEqual(this.LJ, c19665411q5.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 55;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19626811jr c19626811jr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatingWindowProps(ID=");
        sb.append(this.LIZ);
        sb.append(", commonParams=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19665411q5(String ID, C19626811jr c19626811jr, JSONObject jSONObject, String str, String str2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19626811jr;
        this.LIZJ = jSONObject;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
