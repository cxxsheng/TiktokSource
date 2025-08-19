package com.bytedance.android.ec.core.imagex.common;

import X.C1886310z4s;
import X.C1886380z4z;
import X.C1886580z5J;
import X.InterfaceC1886400z51;
import X.InterfaceC1886630z5O;
import X.InterfaceC1886670z5S;
import android.net.Uri;
import com.bytedance.android.ec.core.imagex.common.ImageUrlParser;
import com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class ImageUrlParser implements InterfaceC1886630z5O {
    public static final String[] LJJ = {"https://", "http://"};
    public static final String[] LJJI = {"/img/", "/obj/"};
    public final String LIZ;
    public final C1886380z4z LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public Integer LJIIJ;
    public Integer LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public List<String> LJIILJJIL;
    public String LJIILL;
    public C1886580z5J LJIILLIIL;
    public final Map<String, String> LJIIZILJ;
    public final int LJIJ;
    public final C1886310z4s LJIJI;
    public final Uri LJIJJ;
    public final Lazy LJIJJLI;
    public final boolean LJIL;

    @Override // X.InterfaceC1886400z51
    public final String LJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1886400z51
    public final boolean LJIIIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1886630z5O
    public final InterfaceC1886400z51 LJIIJJI() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1886400z51
    public final String getFlag() {
        return this.LJII;
    }

    @Override // X.InterfaceC1886400z51
    public final String getFormat() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC1886400z51
    public final String getImageUri() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1886630z5O
    public final InterfaceC1886670z5S getQuery() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC1886400z51
    public final String getServiceId() {
        return this.LJIIL;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type DOMAIN;
        public static final Type END;
        public static final Type FLAG;
        public static final Type FORMAT;
        public static final Type PROTOCOL;
        public static final Type ParamValues;
        public static final Type SERVICE_ID;
        public static final Type TMPL_NAME;
        public static final Type URI;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("PROTOCOL", 0);
            PROTOCOL = type;
            Type type2 = new Type("DOMAIN", 1);
            DOMAIN = type2;
            Type type3 = new Type("FLAG", 2);
            FLAG = type3;
            Type type4 = new Type("URI", 3);
            URI = type4;
            Type type5 = new Type("SERVICE_ID", 4);
            SERVICE_ID = type5;
            Type type6 = new Type("TMPL_NAME", 5);
            TMPL_NAME = type6;
            Type type7 = new Type("ParamValues", 6);
            ParamValues = type7;
            Type type8 = new Type("FORMAT", 7);
            FORMAT = type8;
            Type type9 = new Type("END", 8);
            END = type9;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    @Override // X.InterfaceC1886400z51
    public final int LIZIZ() {
        Integer num = this.LJIIJ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1886400z51
    public final int LIZJ() {
        Integer num = this.LJIIJJI;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final String LIZLLL() {
        if (this.LIZJ && this.LJIL) {
            this.LIZJ = false;
            StringBuilder sb = new StringBuilder(this.LJIJ * 2);
            String str = this.LJFF;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            sb.append(str);
            String str3 = this.LJI;
            if (str3 == null) {
                str3 = "";
            }
            sb.append(str3);
            if (this.LJ && Intrinsics.areEqual(this.LJII, "/obj/")) {
                sb.append("/img/");
            } else {
                String str4 = this.LJII;
                if (str4 == null) {
                    str4 = "";
                }
                sb.append(str4);
            }
            String str5 = this.LJIIIIZZ;
            if (str5 == null) {
                str5 = "";
            }
            sb.append(str5);
            if (this.LJ) {
                sb.append("~tplv-");
                String str6 = this.LJIIL;
                if (str6 != null && str6.length() != 0) {
                    sb.append(this.LJIIL);
                    sb.append('-');
                }
                String str7 = this.LJIILIIL;
                if (str7 != null) {
                    str2 = str7;
                }
                sb.append(str2);
                List<String> list = this.LJIILJJIL;
                if (list != null) {
                    for (String str8 : list) {
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(str8);
                    }
                    sb.append(".");
                    String str9 = this.LJIILL;
                    if (str9 == null) {
                        str9 = "image";
                    }
                    sb.append(str9);
                } else {
                    return this.LIZLLL;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.LIZLLL = string;
            return string;
        }
        return this.LIZLLL;
    }

    public final boolean LIZ(Object obj, Object obj2) {
        if (((obj instanceof Iterable) || (obj2 instanceof Iterable)) && obj != obj2) {
            this.LIZJ = true;
            return true;
        }
        if (!Intrinsics.areEqual(obj, obj2)) {
            this.LIZJ = true;
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1886400z51
    public final boolean LJII(String str, String str2) {
        if (str != null) {
            return Intrinsics.areEqual(this.LJIIIZ, str);
        }
        if (str2 == null) {
            return true;
        }
        String str3 = this.LJIIIZ;
        if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str3, false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    public ImageUrlParser(String originUrl, C1886380z4z c1886380z4z) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        this.LIZ = originUrl;
        this.LIZIZ = c1886380z4z;
        this.LIZLLL = originUrl;
        this.LJIIZILJ = new LinkedHashMap();
        this.LJIJ = originUrl.length();
        this.LJIJI = new C1886310z4s(this);
        this.LJIJJ = Uri.parse(originUrl);
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 3));
        ImageUrlTransformer.INSTANCE.getClass();
        this.LJIL = ImageUrlTransformer.LIZLLL(originUrl);
        new Object() { // from class: X.0z5D
            public boolean LIZ;
            public int LIZIZ;
            public ImageUrlParser.Type LIZJ;
            public final int LIZLLL;
            public final C1886600z5L LJFF;
            public final List<String> LJ = new ArrayList();
            public final C1886550z5G LJI = new C1886550z5G();
            public final C1886590z5K LJII = new C1886590z5K();

            /* JADX WARN: Removed duplicated region for block: B:68:0x0190  */
            /* JADX WARN: Type inference failed for: r0v9, types: [X.0z5J] */
            {
                /*
                    Method dump skipped, instructions count: 1178
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1886520z5D.<init>(com.bytedance.android.ec.core.imagex.common.ImageUrlParser):void");
            }
        };
    }
}
