package X;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.FastInflaterTask;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* renamed from: X.1HNH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HNH {
    public static volatile boolean LIZIZ;
    public static InterfaceC2360881HNb LIZJ;
    public static C1HNH LIZLLL;
    public static volatile boolean LJ;
    public final C1HNK LIZ;

    public static C1HNK LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C1HNH.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1HNH();
                }
            }
        }
        return LIZLLL.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.1HNL] */
    public C1HNH() throws IllegalAccessException, IllegalArgumentException {
        C1HND c1hnd;
        C1HNK c1hnk = new C1HNK();
        this.LIZ = c1hnk;
        if (Build.VERSION.SDK_INT >= 28) {
            c1hnd = new C1HND() { // from class: X.1HNB
                @Override // X.InterfaceC20309014Rx
                public final Constructor LIZIZ(Class... clsArr) {
                    Class clsLIZJ = C1HND.LIZJ("android.view.LayoutInflater$BlinkLayout");
                    if (clsLIZJ == null) {
                        return null;
                    }
                    return C1HNA.LIZ(clsLIZJ, clsArr);
                }

                @Override // X.InterfaceC20309014Rx
                public final Field LIZ(Class<?> cls, String str) throws SecurityException {
                    Field field;
                    try {
                        field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
                        if (field != null) {
                            try {
                                if (!field.isAccessible()) {
                                    field.setAccessible(true);
                                    return field;
                                }
                            } catch (Exception e) {
                                e = e;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getHiddenField[");
                                sb.append(str);
                                sb.append("]: ");
                                sb.append(e.getLocalizedMessage());
                                if (StringBuilderCache.release(sb) != null) {
                                    C1HNS.LIZ.getClass();
                                }
                                return field;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        field = null;
                    }
                    return field;
                }
            };
        } else {
            c1hnd = new C1HND() { // from class: X.1HNC
                @Override // X.InterfaceC20309014Rx
                public final Constructor LIZIZ(Class... clsArr) throws NoSuchMethodException, SecurityException {
                    Class clsLIZJ = C1HND.LIZJ("android.view.LayoutInflater$BlinkLayout");
                    if (clsLIZJ == null) {
                        return null;
                    }
                    try {
                        Constructor constructor = clsLIZJ.getConstructor(clsArr);
                        if (constructor != null && !constructor.isAccessible()) {
                            constructor.setAccessible(true);
                        }
                        return constructor;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("constructor(");
                        sb.append("android.view.LayoutInflater$BlinkLayout");
                        sb.append("): ");
                        sb.append(e.getLocalizedMessage());
                        if (StringBuilderCache.release(sb) != null) {
                            C1HNS.LIZ.getClass();
                        }
                        return null;
                    }
                }

                @Override // X.InterfaceC20309014Rx
                public final Field LIZ(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
                    Field declaredField;
                    try {
                        declaredField = cls.getDeclaredField(str);
                        if (declaredField != null) {
                            try {
                                if (!declaredField.isAccessible()) {
                                    declaredField.setAccessible(true);
                                    return declaredField;
                                }
                            } catch (Exception e) {
                                e = e;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getHiddenField: ");
                                sb.append(e.getLocalizedMessage());
                                if (StringBuilderCache.release(sb) != null) {
                                    C1HNS.LIZ.getClass();
                                }
                                return declaredField;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        declaredField = null;
                    }
                    return declaredField;
                }
            };
        }
        if (c1hnk.LIZ == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C1HNQ.LJFF && C1HNQ.LJI) {
                C1HNR c1hnr = new C1HNR();
                c1hnk.LIZLLL = c1hnr;
                Field fieldLIZ = c1hnd.LIZ(LayoutInflater.class, "mConstructorArgs");
                c1hnr.LIZJ = fieldLIZ;
                if (fieldLIZ == null) {
                    c1hnr.LIZIZ = true;
                } else {
                    c1hnr.LIZIZ = false;
                }
                c1hnk.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                if (C1HNQ.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse construct span: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(" fail: ");
                    sb.append(c1hnk.LIZLLL.LIZIZ);
                    C1HNS.LIZIZ(StringBuilderCache.release(sb));
                }
                if (c1hnk.LIZLLL.LIZIZ) {
                    c1hnk.LIZ = -6;
                    c1hnk.LIZIZ = "construct error";
                    return;
                } else {
                    c1hnk.LIZ = 1;
                    c1hnk.LIZIZ = "ok";
                    return;
                }
            }
            C1HNT c1hnt = new C1HNT();
            c1hnk.LJ = c1hnt;
            Field fieldLIZ2 = c1hnd.LIZ(LayoutInflater.class, "ATTRS_THEME");
            Object obj = null;
            if (fieldLIZ2 == null) {
                c1hnt.LIZIZ = true;
            } else {
                try {
                    obj = fieldLIZ2.get(null);
                } catch (IllegalAccessException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    c1hnt.LIZIZ = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LayoutInflater.class);
                    sb2.append("#");
                    sb2.append("ATTRS_THEME");
                    sb2.append(" ");
                    sb2.append(e.getLocalizedMessage());
                    C1HNS.LIZ(StringBuilderCache.release(sb2));
                }
            }
            int[] iArr = (int[]) obj;
            c1hnt.LIZJ = iArr;
            if (c1hnt.LIZIZ || iArr == null || iArr.length != 1) {
                int iLIZ = c1hnt.LIZ(c1hnd, "theme");
                if (!c1hnt.LIZIZ && iLIZ != 0) {
                    c1hnt.LIZJ = new int[]{iLIZ};
                }
            }
            if (C1HNQ.LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("parse theme span: ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append(" fail: ");
                sb3.append(c1hnk.LJ.LIZIZ);
                C1HNS.LIZIZ(StringBuilderCache.release(sb3));
            }
            if (c1hnk.LJ.LIZIZ) {
                c1hnk.LIZ = -2;
                c1hnk.LIZIZ = "theme error";
                c1hnk.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                return;
            }
            C1HNP c1hnp = new C1HNP();
            c1hnk.LJI = c1hnp;
            c1hnp.LIZJ = (int[]) c1hnp.LIZIZ(c1hnd, "ViewTag");
            if (!c1hnp.LIZIZ) {
                c1hnp.LIZLLL = c1hnp.LIZ(c1hnd, "ViewTag_id");
                if (!c1hnp.LIZIZ) {
                    c1hnp.LJ = c1hnp.LIZ(c1hnd, "ViewTag_value");
                }
            }
            if (C1HNQ.LIZ) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("parse viewTag span: ");
                sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb4.append(" fail: ");
                sb4.append(c1hnk.LJI.LIZIZ);
                C1HNS.LIZIZ(StringBuilderCache.release(sb4));
            }
            if (c1hnk.LJI.LIZIZ) {
                c1hnk.LIZ = -3;
                c1hnk.LIZIZ = "viewTag error";
                c1hnk.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                return;
            }
            ?? r0 = new C1HNO() { // from class: X.1HNL
                public final void LIZJ(InterfaceC20309014Rx interfaceC20309014Rx) {
                    C1HND c1hnd2 = (C1HND) interfaceC20309014Rx;
                    this.LIZJ = (int[]) LIZIZ(c1hnd2, "Include");
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZLLL = LIZ(c1hnd2, "Include_id");
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LJ = LIZ(c1hnd2, "Include_visibility");
                }
            };
            c1hnk.LJFF = r0;
            r0.LIZJ(c1hnd);
            if (C1HNQ.LIZ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("parse include span: ");
                sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb5.append(" fail: ");
                sb5.append(c1hnk.LJFF.LIZIZ);
                C1HNS.LIZIZ(StringBuilderCache.release(sb5));
            }
            if (c1hnk.LJFF.LIZIZ) {
                c1hnk.LIZ = -4;
                c1hnk.LIZIZ = "include error";
                c1hnk.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                return;
            }
            C1HNN c1hnn = new C1HNN();
            c1hnk.LJII = c1hnn;
            Field fieldLIZ3 = c1hnd.LIZ(LayoutInflater.class, "mPrivateFactory");
            c1hnn.LIZJ = fieldLIZ3;
            if (fieldLIZ3 == null) {
                c1hnn.LIZIZ = true;
            } else {
                Constructor<? extends View> constructorLIZIZ = c1hnd.LIZIZ(Context.class, AttributeSet.class);
                c1hnn.LIZLLL = constructorLIZIZ;
                if (constructorLIZIZ == null) {
                    c1hnn.LIZIZ = true;
                } else {
                    c1hnn.LIZIZ = false;
                }
            }
            if (C1HNQ.LIZ) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("parse layoutInflater span: ");
                sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb6.append(" fail: ");
                sb6.append(c1hnk.LJII.LIZIZ);
                C1HNS.LIZIZ(StringBuilderCache.release(sb6));
            }
            if (c1hnk.LJII.LIZIZ) {
                c1hnk.LIZ = -5;
                c1hnk.LIZIZ = "layoutInflater error";
                c1hnk.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
            } else {
                c1hnk.LIZ = 1;
                c1hnk.LIZIZ = "ok";
                c1hnk.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if ("HwPhoneLayoutInflater".equals(r3) == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.LayoutInflater LIZ(android.content.Context r9, android.view.LayoutInflater r10) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HNH.LIZ(android.content.Context, android.view.LayoutInflater):android.view.LayoutInflater");
    }

    public static void LIZJ(boolean z, long j, int i, String str) {
        if (!LIZIZ && LIZJ != null) {
            LIZIZ = true;
            LIZJ.getClass();
            FastInflaterTask.reportInit(z, j, i, str);
        }
    }
}
