package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746740TAv {
    public final PublishSettingType LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public final Function1<Boolean, Unit> LJFF;
    public Function0<Unit> LJI;
    public BaseShortVideoContext LJII;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C746740TAv) && this.LIZ == ((C746740TAv) obj).LIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C746740TAv(PublishSettingType type, String name, String description, int i, boolean z, Function1<? super Boolean, Unit> onChange) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.LIZ = type;
        this.LIZIZ = name;
        this.LIZJ = description;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = onChange;
    }
}
