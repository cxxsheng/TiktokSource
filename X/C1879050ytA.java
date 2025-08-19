package X;

import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879050ytA {
    public final GenericTemplate LIZ;
    public final NPApplyTarget LIZIZ;
    public final String LIZJ;
    public final ArrayList<NPFollowShootParam> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1879050ytA)) {
            return false;
        }
        C1879050ytA c1879050ytA = (C1879050ytA) obj;
        return Intrinsics.areEqual(this.LIZ, c1879050ytA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1879050ytA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1879050ytA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1879050ytA.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        ArrayList<NPFollowShootParam> arrayList = this.LIZLLL;
        return iHashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKApplyGenericTemplateParams(genericTemplate=");
        sb.append(this.LIZ);
        sb.append(", toTarget=");
        sb.append(this.LIZIZ);
        sb.append(", preprocessPath=");
        sb.append(this.LIZJ);
        sb.append(", followShootParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1879050ytA(GenericTemplate genericTemplate, NPApplyTarget toTarget, String preprocessPath, ArrayList<NPFollowShootParam> arrayList) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        Intrinsics.checkNotNullParameter(preprocessPath, "preprocessPath");
        this.LIZ = genericTemplate;
        this.LIZIZ = toTarget;
        this.LIZJ = preprocessPath;
        this.LIZLLL = arrayList;
    }
}
