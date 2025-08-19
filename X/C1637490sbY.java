package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.Response;

/* renamed from: X.0sbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637490sbY extends AbstractC1637480sbX {
    public final Scheduler LIZ = null;
    public final boolean LIZIZ = false;

    @Override // X.AbstractC1637480sbX
    public final InterfaceC1637510sba LIZ(Type type, Annotation[] annotationArr) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        String str;
        Class<?> clsLJFF = C19882112jw.LJFF(type);
        if (clsLJFF == Completable.class) {
            final Class<Void> cls = Void.class;
            final Scheduler scheduler = this.LIZ;
            final boolean z6 = this.LIZIZ;
            final boolean z7 = false;
            final boolean z8 = true;
            return new InterfaceC1637510sba<R, Object>(cls, scheduler, z6, z7, z8, z7, z7, z7, z8) { // from class: X.0sbA
                public final Type LIZ;
                public final Scheduler LIZIZ;
                public final boolean LIZJ;
                public final boolean LIZLLL;
                public final boolean LJ;
                public final boolean LJFF;
                public final boolean LJI;
                public final boolean LJII;
                public final boolean LJIIIIZZ;

                @Override // X.InterfaceC1637510sba
                public final Type responseType() {
                    return this.LIZ;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
                @Override // X.InterfaceC1637510sba
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZ(final X.C19881312jo r3) {
                    /*
                        r2 = this;
                        boolean r0 = r2.LIZJ
                        if (r0 == 0) goto L30
                        X.0sbE r1 = new X.0sbE
                        r1.<init>(r3)
                    L9:
                        boolean r0 = r2.LIZLLL
                        if (r0 == 0) goto L26
                        X.0say r0 = new X.0say
                        r0.<init>(r1)
                    L12:
                        r1 = r0
                    L13:
                        io.reactivex.Scheduler r0 = r2.LIZIZ
                        if (r0 == 0) goto L1b
                        io.reactivex.Observable r1 = r1.subscribeOn(r0)
                    L1b:
                        boolean r0 = r2.LJFF
                        if (r0 == 0) goto L36
                        io.reactivex.BackpressureStrategy r0 = io.reactivex.BackpressureStrategy.LATEST
                        io.reactivex.Flowable r0 = r1.toFlowable(r0)
                        return r0
                    L26:
                        boolean r0 = r2.LJ
                        if (r0 == 0) goto L13
                        X.0sb9 r0 = new X.0sb9
                        r0.<init>(r1)
                        goto L12
                    L30:
                        X.0sbC r1 = new X.0sbC
                        r1.<init>(r3)
                        goto L9
                    L36:
                        boolean r0 = r2.LJI
                        if (r0 == 0) goto L3f
                        io.reactivex.Single r0 = r1.singleOrError()
                        return r0
                    L3f:
                        boolean r0 = r2.LJII
                        if (r0 == 0) goto L48
                        io.reactivex.Maybe r0 = r1.singleElement()
                        return r0
                    L48:
                        boolean r0 = r2.LJIIIIZZ
                        if (r0 == 0) goto L51
                        io.reactivex.Completable r0 = r1.ignoreElements()
                        return r0
                    L51:
                        io.reactivex.plugins.RxJavaPlugins.onAssembly(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1637250sbA.LIZ(X.12jo):java.lang.Object");
                }

                {
                    this.LIZ = cls;
                    this.LIZIZ = scheduler;
                    this.LIZJ = z6;
                    this.LIZLLL = z7;
                    this.LJ = z8;
                    this.LJFF = z7;
                    this.LJI = z7;
                    this.LJII = z7;
                    this.LJIIIIZZ = z8;
                }
            };
        }
        final boolean z9 = false;
        if (clsLJFF == Flowable.class) {
            z = true;
        } else {
            z = false;
        }
        if (clsLJFF == Single.class) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (clsLJFF == Maybe.class) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (clsLJFF != Observable.class && !z && !z2 && !z3) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (!z) {
                if (!z2) {
                    if (z3) {
                        str = "Maybe";
                    } else {
                        str = "Observable";
                    }
                } else {
                    str = "Single";
                }
            } else {
                str = "Flowable";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" return type must be parameterized as ");
            sb.append(str);
            sb.append("<Foo> or ");
            sb.append(str);
            sb.append("<? extends Foo>");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        final Type typeLJ = C19882112jw.LJ(0, (ParameterizedType) type);
        Class<?> clsLJFF2 = C19882112jw.LJFF(typeLJ);
        if (clsLJFF2 == Response.class) {
            if (typeLJ instanceof ParameterizedType) {
                typeLJ = C19882112jw.LJ(0, (ParameterizedType) typeLJ);
                z5 = false;
                z4 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (clsLJFF2 == C1637140saz.class) {
            if (typeLJ instanceof ParameterizedType) {
                typeLJ = C19882112jw.LJ(0, (ParameterizedType) typeLJ);
                z5 = true;
                z4 = false;
            } else {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
        } else {
            z4 = true;
            z5 = false;
        }
        final Scheduler scheduler2 = this.LIZ;
        final boolean z10 = this.LIZIZ;
        return new InterfaceC1637510sba<R, Object>(typeLJ, scheduler2, z10, z5, z4, z, z2, z3, z9) { // from class: X.0sbA
            public final Type LIZ;
            public final Scheduler LIZIZ;
            public final boolean LIZJ;
            public final boolean LIZLLL;
            public final boolean LJ;
            public final boolean LJFF;
            public final boolean LJI;
            public final boolean LJII;
            public final boolean LJIIIIZZ;

            @Override // X.InterfaceC1637510sba
            public final Type responseType() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1637510sba
            public final Object LIZ(C19881312jo v) {
                /*
                    this = this;
                    boolean r0 = r2.LIZJ
                    if (r0 == 0) goto L30
                    X.0sbE r1 = new X.0sbE
                    r1.<init>(r3)
                L9:
                    boolean r0 = r2.LIZLLL
                    if (r0 == 0) goto L26
                    X.0say r0 = new X.0say
                    r0.<init>(r1)
                L12:
                    r1 = r0
                L13:
                    io.reactivex.Scheduler r0 = r2.LIZIZ
                    if (r0 == 0) goto L1b
                    io.reactivex.Observable r1 = r1.subscribeOn(r0)
                L1b:
                    boolean r0 = r2.LJFF
                    if (r0 == 0) goto L36
                    io.reactivex.BackpressureStrategy r0 = io.reactivex.BackpressureStrategy.LATEST
                    io.reactivex.Flowable r0 = r1.toFlowable(r0)
                    return r0
                L26:
                    boolean r0 = r2.LJ
                    if (r0 == 0) goto L13
                    X.0sb9 r0 = new X.0sb9
                    r0.<init>(r1)
                    goto L12
                L30:
                    X.0sbC r1 = new X.0sbC
                    r1.<init>(r3)
                    goto L9
                L36:
                    boolean r0 = r2.LJI
                    if (r0 == 0) goto L3f
                    io.reactivex.Single r0 = r1.singleOrError()
                    return r0
                L3f:
                    boolean r0 = r2.LJII
                    if (r0 == 0) goto L48
                    io.reactivex.Maybe r0 = r1.singleElement()
                    return r0
                L48:
                    boolean r0 = r2.LJIIIIZZ
                    if (r0 == 0) goto L51
                    io.reactivex.Completable r0 = r1.ignoreElements()
                    return r0
                L51:
                    io.reactivex.plugins.RxJavaPlugins.onAssembly(r1)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1637250sbA.LIZ(X.12jo):java.lang.Object");
            }

            {
                this.LIZ = typeLJ;
                this.LIZIZ = scheduler2;
                this.LIZJ = z10;
                this.LIZLLL = z5;
                this.LJ = z4;
                this.LJFF = z;
                this.LJI = z2;
                this.LJII = z3;
                this.LJIIIIZZ = z9;
            }
        };
    }
}
