package X;

import android.graphics.Typeface;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FC9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FC9 {
    public final C0FC7 LIZ;

    public C0FC9() {
        C0FC7 c0fc7;
        if (Build.VERSION.SDK_INT >= 28) {
            c0fc7 = new C0FC7() { // from class: X.0FCD
                @Override // X.C0FC7
                public final Typeface LIZ(C387540F1h c387540F1h, int i) {
                    return LIZJ(null, c387540F1h, i);
                }

                @Override // X.C0FC7
                public final Typeface LIZIZ(C0FOX c0fox, C387540F1h c387540F1h, int i) {
                    return LIZJ(c0fox.b, c387540F1h, i);
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static android.graphics.Typeface LIZJ(java.lang.String r3, X.C387540F1h r4, int r5) {
                    /*
                        r2 = 1
                        r1 = 0
                        if (r5 != 0) goto L17
                        X.0F1h r0 = X.C387540F1h.h
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                        if (r0 == 0) goto L17
                        if (r3 == 0) goto L14
                        int r0 = r3.length()
                        if (r0 != 0) goto L25
                    L14:
                        android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
                        return r0
                    L17:
                        if (r3 != 0) goto L25
                        android.graphics.Typeface r1 = android.graphics.Typeface.DEFAULT
                    L1b:
                        int r0 = r4.a
                        if (r5 == r2) goto L20
                        r2 = 0
                    L20:
                        android.graphics.Typeface r0 = android.graphics.Typeface.create(r1, r0, r2)
                        return r0
                    L25:
                        android.graphics.Typeface r1 = android.graphics.Typeface.create(r3, r1)
                        goto L1b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0FCD.LIZJ(java.lang.String, X.0F1h, int):android.graphics.Typeface");
                }
            };
        } else {
            c0fc7 = new C0FC7() { // from class: X.0FCE
                @Override // X.C0FC7
                public final Typeface LIZ(C387540F1h c387540F1h, int i) {
                    return LIZJ(null, c387540F1h, i);
                }

                public static Typeface LIZJ(String str, C387540F1h c387540F1h, int i) {
                    if (i == 0 && Intrinsics.areEqual(c387540F1h, C387540F1h.h) && (str == null || str.length() == 0)) {
                        return Typeface.DEFAULT;
                    }
                    int iLIZ = C0FCF.LIZ(c387540F1h, i);
                    if (str != null && str.length() != 0) {
                        return Typeface.create(str, iLIZ);
                    }
                    return Typeface.defaultFromStyle(iLIZ);
                }

                @Override // X.C0FC7
                public final Typeface LIZIZ(C0FOX c0fox, C387540F1h c387540F1h, int i) {
                    String strRelease = c0fox.b;
                    int i2 = c387540F1h.a / 100;
                    if (i2 >= 0) {
                        if (i2 < 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append("-thin");
                            strRelease = StringBuilderCache.release(sb);
                        } else if (2 <= i2) {
                            if (i2 < 4) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease);
                                sb2.append("-light");
                                strRelease = StringBuilderCache.release(sb2);
                            } else if (i2 != 4) {
                                if (i2 == 5) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease);
                                    sb3.append("-medium");
                                    strRelease = StringBuilderCache.release(sb3);
                                } else if (6 <= i2 && i2 >= 8 && i2 < 11) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strRelease);
                                    sb4.append("-black");
                                    strRelease = StringBuilderCache.release(sb4);
                                }
                            }
                        }
                    }
                    if (strRelease.length() != 0 && 0 == 0) {
                        Typeface typefaceLIZJ = LIZJ(strRelease, c387540F1h, i);
                        if (!Intrinsics.areEqual(typefaceLIZJ, Typeface.create(Typeface.DEFAULT, C0FCF.LIZ(c387540F1h, i))) && !Intrinsics.areEqual(typefaceLIZJ, LIZJ(null, c387540F1h, i)) && typefaceLIZJ != null) {
                            return typefaceLIZJ;
                        }
                    }
                    return LIZJ(c0fox.b, c387540F1h, i);
                }
            };
        }
        this.LIZ = c0fc7;
    }
}
