package X;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0KYZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYZ extends AbstractC523470KYc {
    public final /* synthetic */ LinkedHashMap<String, String> LIZ;
    public final /* synthetic */ Ref.IntRef LIZIZ;
    public final /* synthetic */ Ref.ObjectRef<String> LIZJ;
    public final /* synthetic */ Ref.ObjectRef<String> LIZLLL;
    public final /* synthetic */ Ref.ObjectRef<Throwable> LJ;
    public final /* synthetic */ Ref.IntRef LJFF;

    public final String LIZIZ() {
        return this.LIZLLL.element;
    }

    public final Throwable LIZJ() {
        return this.LJ.element;
    }

    public final String LJ() {
        return this.LIZJ.element;
    }

    public final Integer LIZ() {
        return Integer.valueOf(this.LJFF.element);
    }

    public final Integer LIZLLL() {
        return Integer.valueOf(this.LIZIZ.element);
    }

    public C0KYZ(LinkedHashMap<String, String> linkedHashMap, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<Throwable> objectRef3, Ref.IntRef intRef2) {
        this.LIZ = linkedHashMap;
        this.LIZIZ = intRef;
        this.LIZJ = objectRef;
        this.LIZLLL = objectRef2;
        this.LJ = objectRef3;
        this.LJFF = intRef2;
    }
}
