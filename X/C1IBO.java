package X;

import com.bytedance.als.AttachOption;
import com.bytedance.als.LiveValue;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBO {
    public final String LIZ;
    public final Class<LogicComponent<?>> LIZIZ;
    public final Class<? extends InterfaceC383470Ety> LIZJ;
    public final C14P0 LIZLLL;
    public final AttachOption LJ;
    public final LiveValue<Boolean> LJFF;
    public final Class<?> LJI;
    public final int LJII;
    public final Visibility LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IBO)) {
            return false;
        }
        C1IBO c1ibo = (C1IBO) obj;
        return Intrinsics.areEqual(this.LIZ, c1ibo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ibo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ibo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ibo.LIZLLL) && this.LJ == c1ibo.LJ && Intrinsics.areEqual(this.LJFF, c1ibo.LJFF) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJI, c1ibo.LJI) && this.LJII == c1ibo.LJII && this.LJIIIIZZ == c1ibo.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C14P0 c14p0 = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (c14p0 == null ? 0 : c14p0.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        LiveValue<Boolean> liveValue = this.LJFF;
        int iHashCode3 = (iHashCode2 + (liveValue == null ? 0 : liveValue.hashCode())) * 31 * 31;
        Class<?> cls = this.LJI;
        int iHashCode4 = (((iHashCode3 + (cls == null ? 0 : cls.hashCode())) * 31) + this.LJII) * 31;
        Visibility visibility = this.LJIIIIZZ;
        return iHashCode4 + (visibility != null ? visibility.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentInfo(featureName=");
        sb.append(this.LIZ);
        sb.append(", clazz=");
        sb.append(this.LIZIZ);
        sb.append(", apiClazz=");
        sb.append(this.LIZJ);
        sb.append(", componentApiInfo=");
        sb.append(this.LIZLLL);
        sb.append(", attachOption=");
        sb.append(this.LJ);
        sb.append(", attachTiming=");
        sb.append(this.LJFF);
        sb.append(", attachAllowTiming=");
        sb.append((Object) null);
        sb.append(", uiClazz=");
        sb.append(this.LJI);
        sb.append(", slotId=");
        sb.append(this.LJII);
        sb.append(", defaultVisibility=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1IBO(int i, AttachOption attachOption, C14P0 c14p0, LiveValue liveValue, Visibility visibility, Class clazz, Class apiClazz, Class cls, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(apiClazz, "apiClazz");
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        this.LIZ = str;
        this.LIZIZ = clazz;
        this.LIZJ = apiClazz;
        this.LIZLLL = c14p0;
        this.LJ = attachOption;
        this.LJFF = liveValue;
        this.LJI = cls;
        this.LJII = i;
        this.LJIIIIZZ = visibility;
    }
}
