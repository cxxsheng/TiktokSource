package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370230EWs {
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0EWr] */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0EWr] */
    public static C370220EWr LIZ(final C0ESX easing, List args) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        Intrinsics.checkNotNullParameter(args, "args");
        int size = args.size();
        if (size != 3) {
            if (size == 5) {
                final C0EWV c0ewvLIZIZ = C0EXC.LIZIZ(args, 0, "t");
                Intrinsics.checkNotNull(c0ewvLIZIZ);
                final C0EWV c0ewvLIZIZ2 = C0EXC.LIZIZ(args, 1, "tMin");
                Intrinsics.checkNotNull(c0ewvLIZIZ2);
                final C0EWV c0ewvLIZIZ3 = C0EXC.LIZIZ(args, 2, "tMax");
                Intrinsics.checkNotNull(c0ewvLIZIZ3);
                final C0EWV c0ewvLIZIZ4 = C0EXC.LIZIZ(args, 3, "value1");
                Intrinsics.checkNotNull(c0ewvLIZIZ4);
                final C0EWV c0ewvLIZIZ5 = C0EXC.LIZIZ(args, 4, "value2");
                Intrinsics.checkNotNull(c0ewvLIZIZ5);
                return new C0EWV(c0ewvLIZIZ, c0ewvLIZIZ2, c0ewvLIZIZ3, c0ewvLIZIZ4, c0ewvLIZIZ5, easing) { // from class: X.0EWr
                    public static final /* synthetic */ int LJI = 0;
                    public final C0EWV LIZ;
                    public final C0EWV LIZIZ;
                    public final C0EWV LIZJ;
                    public final C0EWV LIZLLL;
                    public final C0EWV LJ;
                    public final C0ESX LJFF;

                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = this.LIZ.LIZ(property, context, state);
                        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
                        float fFloatValue = ((Number) objLIZ).floatValue();
                        Object objLIZ2 = this.LIZIZ.LIZ(property, context, state);
                        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
                        float fFloatValue2 = ((Number) objLIZ2).floatValue();
                        Object objLIZ3 = this.LIZJ.LIZ(property, context, state);
                        Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.Number");
                        float fFloatValue3 = ((Number) objLIZ3).floatValue();
                        Object objLIZ4 = this.LIZLLL.LIZ(property, context, state);
                        Object objLIZ5 = this.LJ.LIZ(property, context, state);
                        if (fFloatValue > fFloatValue2) {
                            if (fFloatValue < fFloatValue3) {
                                float fLIZ = this.LJFF.LIZ((fFloatValue - fFloatValue2) / (fFloatValue3 - fFloatValue2));
                                if ((objLIZ4 instanceof Number) && (objLIZ5 instanceof Number)) {
                                    return Float.valueOf(C0ESY.LIZ(((Number) objLIZ4).floatValue(), ((Number) objLIZ5).floatValue(), fLIZ));
                                }
                                if ((objLIZ4 instanceof C0EYM) && (objLIZ5 instanceof C0EYM)) {
                                    long j = ((C0EYM) objLIZ4).LIZ;
                                    int i = C370240EWt.LIZ;
                                    return new C0EYM(C0EX3.LIZJ(fLIZ, j, ((C0EYM) objLIZ5).LIZ));
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Cant interpolate between ");
                                sb.append(objLIZ4);
                                sb.append(" and ");
                                sb.append(objLIZ5);
                                String strRelease = StringBuilderCache.release(sb);
                                strRelease.toString();
                                throw new IllegalStateException(strRelease);
                            }
                            return objLIZ5;
                        }
                        return objLIZ4;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c0ewvLIZIZ, "t");
                        Intrinsics.checkNotNullParameter(c0ewvLIZIZ2, "tMin");
                        Intrinsics.checkNotNullParameter(c0ewvLIZIZ3, "tMax");
                        Intrinsics.checkNotNullParameter(c0ewvLIZIZ4, "value1");
                        Intrinsics.checkNotNullParameter(c0ewvLIZIZ5, "value2");
                        Intrinsics.checkNotNullParameter(easing, "easing");
                        this.LIZ = c0ewvLIZIZ;
                        this.LIZIZ = c0ewvLIZIZ2;
                        this.LIZJ = c0ewvLIZIZ3;
                        this.LIZLLL = c0ewvLIZIZ4;
                        this.LJ = c0ewvLIZIZ5;
                        this.LJFF = easing;
                    }
                };
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interpolation function can take 3 or 5 arguments but got ");
            sb.append(args.size());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        final C0EWV c0ewvLIZIZ6 = C0EXC.LIZIZ(args, 0, "t");
        Intrinsics.checkNotNull(c0ewvLIZIZ6);
        final C0EWT c0ewtLIZ = C0EWS.LIZ(Float.valueOf(0.0f));
        final C0EWT c0ewtLIZ2 = C0EWS.LIZ(Float.valueOf(1.0f));
        final C0EWV c0ewvLIZIZ7 = C0EXC.LIZIZ(args, 1, "value1");
        Intrinsics.checkNotNull(c0ewvLIZIZ7);
        final C0EWV c0ewvLIZIZ8 = C0EXC.LIZIZ(args, 2, "value2");
        Intrinsics.checkNotNull(c0ewvLIZIZ8);
        return new C0EWV(c0ewvLIZIZ6, c0ewtLIZ, c0ewtLIZ2, c0ewvLIZIZ7, c0ewvLIZIZ8, easing) { // from class: X.0EWr
            public static final /* synthetic */ int LJI = 0;
            public final C0EWV LIZ;
            public final C0EWV LIZIZ;
            public final C0EWV LIZJ;
            public final C0EWV LIZLLL;
            public final C0EWV LJ;
            public final C0ESX LJFF;

            @Override // X.C0EWV
            public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(state, "state");
                Object objLIZ = this.LIZ.LIZ(property, context, state);
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue = ((Number) objLIZ).floatValue();
                Object objLIZ2 = this.LIZIZ.LIZ(property, context, state);
                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue2 = ((Number) objLIZ2).floatValue();
                Object objLIZ3 = this.LIZJ.LIZ(property, context, state);
                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue3 = ((Number) objLIZ3).floatValue();
                Object objLIZ4 = this.LIZLLL.LIZ(property, context, state);
                Object objLIZ5 = this.LJ.LIZ(property, context, state);
                if (fFloatValue > fFloatValue2) {
                    if (fFloatValue < fFloatValue3) {
                        float fLIZ = this.LJFF.LIZ((fFloatValue - fFloatValue2) / (fFloatValue3 - fFloatValue2));
                        if ((objLIZ4 instanceof Number) && (objLIZ5 instanceof Number)) {
                            return Float.valueOf(C0ESY.LIZ(((Number) objLIZ4).floatValue(), ((Number) objLIZ5).floatValue(), fLIZ));
                        }
                        if ((objLIZ4 instanceof C0EYM) && (objLIZ5 instanceof C0EYM)) {
                            long j = ((C0EYM) objLIZ4).LIZ;
                            int i = C370240EWt.LIZ;
                            return new C0EYM(C0EX3.LIZJ(fLIZ, j, ((C0EYM) objLIZ5).LIZ));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Cant interpolate between ");
                        sb2.append(objLIZ4);
                        sb2.append(" and ");
                        sb2.append(objLIZ5);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        strRelease2.toString();
                        throw new IllegalStateException(strRelease2);
                    }
                    return objLIZ5;
                }
                return objLIZ4;
            }

            {
                Intrinsics.checkNotNullParameter(c0ewvLIZIZ6, "t");
                Intrinsics.checkNotNullParameter(c0ewtLIZ, "tMin");
                Intrinsics.checkNotNullParameter(c0ewtLIZ2, "tMax");
                Intrinsics.checkNotNullParameter(c0ewvLIZIZ7, "value1");
                Intrinsics.checkNotNullParameter(c0ewvLIZIZ8, "value2");
                Intrinsics.checkNotNullParameter(easing, "easing");
                this.LIZ = c0ewvLIZIZ6;
                this.LIZIZ = c0ewtLIZ;
                this.LIZJ = c0ewtLIZ2;
                this.LIZLLL = c0ewvLIZIZ7;
                this.LJ = c0ewvLIZIZ8;
                this.LJFF = easing;
            }
        };
    }
}
