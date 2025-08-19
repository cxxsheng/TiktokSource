package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Hashtable;
import java.util.StringTokenizer;

/* renamed from: X.19ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21732519ui {
    public static final Hashtable LIZJ;
    public static final Object[] LIZLLL;
    public static /* synthetic */ Class LJ;
    public final ClassLoader LIZ;
    public int LIZIZ;

    static {
        Hashtable hashtable = new Hashtable();
        LIZJ = hashtable;
        hashtable.put("void", Void.TYPE);
        hashtable.put("boolean", Boolean.TYPE);
        hashtable.put("byte", Byte.TYPE);
        hashtable.put("char", Character.TYPE);
        hashtable.put("short", Short.TYPE);
        hashtable.put("int", Integer.TYPE);
        hashtable.put("long", Long.TYPE);
        hashtable.put("float", Float.TYPE);
        hashtable.put("double", Double.TYPE);
        LIZLLL = new Object[0];
    }

    public C21732519ui(String str, Class cls) {
        this.LIZ = cls.getClassLoader();
    }

    public final C21731719ua LJFF(C21732219uf c21732219uf, int i) {
        this.LIZIZ++;
        return new C21731719ua(c21732219uf);
    }

    public static Class LIZ(ClassLoader classLoader, String str) {
        if (str.equals("*")) {
            return null;
        }
        Class cls = (Class) LIZJ.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            if (classLoader == null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = LJ;
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                try {
                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.ClassNotFoundException");
                    LJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        }
    }

    public static C21731419uX LIZIZ(InterfaceC21731319uW interfaceC21731319uW, Object obj, Object obj2) {
        return new C21731419uX(interfaceC21731319uW, obj, obj2, LIZLLL);
    }

    public static C21731419uX LIZJ(InterfaceC21731319uW interfaceC21731319uW, Object obj, Object obj2, Object obj3) {
        return new C21731419uX(interfaceC21731319uW, obj, obj2, new Object[]{obj3});
    }

    public static C21731419uX LIZLLL(InterfaceC21731319uW interfaceC21731319uW, Object obj, Object obj2, Object obj3, Object obj4) {
        return new C21731419uX(interfaceC21731319uW, obj, obj2, new Object[]{obj3, obj4});
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [X.19uf] */
    public final C21732219uf LJ(String str, String str2, String str3, String str4, String str5, String str6) throws NumberFormatException {
        int i = Integer.parseInt(ProfileManager.VERSION, 16);
        Class clsLIZ = LIZ(this.LIZ, str2);
        StringTokenizer stringTokenizer = new StringTokenizer(str3, Constants.COLON_SEPARATOR);
        int iCountTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[iCountTokens];
        for (int i2 = 0; i2 < iCountTokens; i2++) {
            clsArr[i2] = LIZ(this.LIZ, stringTokenizer.nextToken());
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str4, Constants.COLON_SEPARATOR);
        int iCountTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[iCountTokens2];
        for (int i3 = 0; i3 < iCountTokens2; i3++) {
            strArr[i3] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str5, Constants.COLON_SEPARATOR);
        int iCountTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[iCountTokens3];
        for (int i4 = 0; i4 < iCountTokens3; i4++) {
            clsArr2[i4] = LIZ(this.LIZ, stringTokenizer3.nextToken());
        }
        return new AbstractC21732419uh(i, str, clsLIZ, clsArr, strArr, clsArr2, LIZ(this.LIZ, str6)) { // from class: X.19uf
            public Class LJIIIIZZ;

            /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
            @Override // X.AbstractC21731919uc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LIZ() {
                /*
                    r7 = this;
                    X.19ug r6 = X.C21732319ug.LJFF
                    java.lang.StringBuffer r4 = new java.lang.StringBuffer
                    r4.<init>()
                    int r1 = r7.LIZ
                    r0 = -1
                    if (r1 == r0) goto Lb7
                    boolean r0 = r6.LIZJ
                    java.lang.String r3 = " "
                    if (r0 == 0) goto Lb3
                    java.lang.String r1 = java.lang.reflect.Modifier.toString(r1)
                    int r0 = r1.length()
                    if (r0 == 0) goto Lb3
                    java.lang.String r0 = r1.concat(r3)
                L20:
                    r4.append(r0)
                    boolean r0 = r6.LIZIZ
                    if (r0 == 0) goto L39
                    java.lang.Class r2 = r7.LJIIIIZZ
                    r2.getClass()
                    java.lang.String r1 = r2.getName()
                    boolean r0 = r6.LIZ
                    java.lang.String r0 = X.C21732319ug.LIZ(r2, r1, r0)
                    r4.append(r0)
                L39:
                    boolean r0 = r6.LIZIZ
                    if (r0 == 0) goto L40
                    r4.append(r3)
                L40:
                    java.lang.Class r2 = r7.LIZLLL
                    r2.getClass()
                    java.lang.String r0 = r7.LIZJ
                    if (r0 != 0) goto L52
                    r2.getClass()
                    java.lang.String r0 = r2.getName()
                    r7.LIZJ = r0
                L52:
                    java.lang.String r1 = r7.LIZJ
                    boolean r0 = r6.LIZLLL
                    java.lang.String r0 = X.C21732319ug.LIZ(r2, r1, r0)
                    r4.append(r0)
                    java.lang.String r0 = "."
                    r4.append(r0)
                    java.lang.String r0 = r7.LIZIZ
                    r0.getClass()
                    r4.append(r0)
                    java.lang.Class[] r5 = r7.LJI
                    r5.getClass()
                    boolean r0 = r6.LIZIZ
                    if (r0 != 0) goto L8b
                    int r0 = r5.length
                    if (r0 != 0) goto L85
                    java.lang.String r0 = "()"
                    r4.append(r0)
                L7b:
                    java.lang.Class[] r0 = r7.LJII
                    r0.getClass()
                    java.lang.String r0 = r4.toString()
                    return r0
                L85:
                    java.lang.String r0 = "(..)"
                    r4.append(r0)
                    goto L7b
                L8b:
                    java.lang.String r0 = "("
                    r4.append(r0)
                    r3 = 0
                L91:
                    int r0 = r5.length
                    if (r3 >= r0) goto Lad
                    if (r3 <= 0) goto L9b
                    java.lang.String r0 = ", "
                    r4.append(r0)
                L9b:
                    r2 = r5[r3]
                    java.lang.String r1 = r2.getName()
                    boolean r0 = r6.LIZ
                    java.lang.String r0 = X.C21732319ug.LIZ(r2, r1, r0)
                    r4.append(r0)
                    int r3 = r3 + 1
                    goto L91
                Lad:
                    java.lang.String r0 = ")"
                    r4.append(r0)
                    goto L7b
                Lb3:
                    java.lang.String r0 = ""
                    goto L20
                Lb7:
                    r0 = 0
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21732219uf.LIZ():java.lang.String");
            }

            {
                this.LJIIIIZZ = cls;
            }
        };
    }
}
