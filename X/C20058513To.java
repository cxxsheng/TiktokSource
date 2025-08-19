package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20058513To extends C20065113Wc {
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20058513To) {
            return CheckNpe.checkEqual(((C20058513To) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("PrepareEvent:%s,%s,%s", LIZJ());
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20058513To(String str, String str2, boolean z) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
    }

    @JvmStatic
    public static final C20058513To LIZIZ(String str, PrepareData prepareData, String callFrom) {
        boolean z;
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        if (str == null) {
            str = "";
        }
        if (prepareData != null) {
            z = prepareData.LJIJ;
        } else {
            z = false;
        }
        return new C20058513To(str, callFrom, z);
    }
}
