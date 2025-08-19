package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.scheme.helper.LiveSchemaUtil;
import com.bytedance.android.annie.util.NumberParserUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.18DA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DA {
    public final List<C18DB> LIZ;

    public static String LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!StringsKt__StringsJVMKt.startsWith$default(value, "#", false, 2, null) && new Regex("^([a-fA-F\\d]{8}|[a-fA-F\\d]{6}|[a-fA-F\\d]{3})$").matches(value)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(value);
            return StringBuilderCache.release(sb);
        }
        return value;
    }

    public final Object LIZIZ(Object obj, String str) {
        List<C18DB> list = this.LIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            if (LiveSchemaUtil.LIZ()) {
                Iterator it = ((ArrayList) this.LIZ).iterator();
                while (it.hasNext()) {
                    C18DB c18db = (C18DB) it.next();
                    if (c18db.LIZLLL(str)) {
                        return c18db.LIZJ(obj, str);
                    }
                }
                return obj;
            }
            Iterator it2 = ((ArrayList) this.LIZ).iterator();
            while (it2.hasNext()) {
                C18DB c18db2 = (C18DB) it2.next();
                if (c18db2.LIZ(str)) {
                    return c18db2.LIZIZ(obj, str);
                }
            }
            return obj;
        }
        return obj;
    }

    public C18DA(final String str, final Uri uri, final Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new C18DB(str) { // from class: X.18D8
            public final Uri LIZ;
            public final Map<String, String> LIZIZ;

            @Override // X.C18DB
            public final boolean LIZ(String str2) {
                Uri uri2 = this.LIZ;
                if (uri2 != null && C18D7.LIZ(uri2, str2)) {
                    return true;
                }
                return false;
            }

            @Override // X.C18DB
            public final boolean LIZLLL(String str2) {
                Map<String, String> map = this.LIZIZ;
                if (map != null && C18D7.LIZIZ(str2, map)) {
                    return true;
                }
                return false;
            }

            {
                Uri uriLJ = C18D7.LJ(str);
                this.LIZ = uriLJ;
                if (LiveSchemaUtil.LIZ()) {
                    this.LIZIZ = C545201xf.LIZ(uriLJ);
                }
            }

            @Override // X.C18DB
            public final Object LIZIZ(Object obj, String str2) {
                if (obj instanceof Integer) {
                    return Integer.valueOf(NumberParserUtils.parseInt(C18D7.LIZJ(this.LIZ, str2), ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return NumberParserUtils.LIZ(C18D7.LIZJ(this.LIZ, str2), ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return C18D7.LIZJ(this.LIZ, str2);
                }
                if (obj instanceof Float) {
                    return Float.valueOf(NumberParserUtils.LIZIZ(((Number) obj).floatValue(), C18D7.LIZJ(this.LIZ, str2)));
                }
                if (obj instanceof Long) {
                    return Long.valueOf(NumberParserUtils.LIZJ(C18D7.LIZJ(this.LIZ, str2)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type is error ");
                sb.append(obj);
                C1484260ocP.LIZIZ("HybridParsing", StringBuilderCache.release(sb), false);
                return obj;
            }

            @Override // X.C18DB
            public final Object LIZJ(Object obj, String str2) {
                if (obj instanceof Integer) {
                    return Integer.valueOf(NumberParserUtils.parseInt(C18D7.LIZLLL(str2, this.LIZIZ), ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return NumberParserUtils.LIZ(C18D7.LIZLLL(str2, this.LIZIZ), ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return C18D7.LIZLLL(str2, this.LIZIZ);
                }
                if (obj instanceof Float) {
                    return Float.valueOf(NumberParserUtils.LIZIZ(((Number) obj).floatValue(), C18D7.LIZLLL(str2, this.LIZIZ)));
                }
                if (obj instanceof Long) {
                    return Long.valueOf(NumberParserUtils.LIZJ(C18D7.LIZLLL(str2, this.LIZIZ)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type is error ");
                sb.append(obj);
                C1484260ocP.LIZIZ("HybridParsing", StringBuilderCache.release(sb), false);
                return obj;
            }
        });
        arrayList.add(new C18DB(uri) { // from class: X.18D9
            public final Uri LIZ;
            public final Map<String, String> LIZIZ;

            @Override // X.C18DB
            public final boolean LIZ(String str2) {
                Uri uri2 = this.LIZ;
                if (uri2 != null && C18D7.LIZ(uri2, str2)) {
                    return true;
                }
                return false;
            }

            @Override // X.C18DB
            public final boolean LIZLLL(String str2) {
                Map<String, String> map = this.LIZIZ;
                if (map != null && C18D7.LIZIZ(str2, map)) {
                    return true;
                }
                return false;
            }

            {
                this.LIZ = uri;
                if (LiveSchemaUtil.LIZ()) {
                    this.LIZIZ = C545201xf.LIZ(uri);
                }
            }

            @Override // X.C18DB
            public final Object LIZIZ(Object obj, String str2) {
                if (obj instanceof Integer) {
                    return Integer.valueOf(NumberParserUtils.parseInt(C18D7.LIZJ(this.LIZ, str2), ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return NumberParserUtils.LIZ(C18D7.LIZJ(this.LIZ, str2), ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return C18D7.LIZJ(this.LIZ, str2);
                }
                if (obj instanceof Float) {
                    return Float.valueOf(NumberParserUtils.LIZIZ(((Number) obj).floatValue(), C18D7.LIZJ(this.LIZ, str2)));
                }
                if (obj instanceof Long) {
                    return Long.valueOf(NumberParserUtils.LIZJ(C18D7.LIZJ(this.LIZ, str2)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type is error ");
                sb.append(obj);
                C1484260ocP.LIZIZ("HybridParsing", StringBuilderCache.release(sb), false);
                return obj;
            }

            @Override // X.C18DB
            public final Object LIZJ(Object obj, String str2) {
                if (obj instanceof Integer) {
                    return Integer.valueOf(NumberParserUtils.parseInt(C18D7.LIZLLL(str2, this.LIZIZ), ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return NumberParserUtils.LIZ(C18D7.LIZLLL(str2, this.LIZIZ), ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return C18D7.LIZLLL(str2, this.LIZIZ);
                }
                if (obj instanceof Float) {
                    return Float.valueOf(NumberParserUtils.LIZIZ(((Number) obj).floatValue(), C18D7.LIZLLL(str2, this.LIZIZ)));
                }
                if (obj instanceof Long) {
                    return Long.valueOf(NumberParserUtils.LIZJ(C18D7.LIZLLL(str2, this.LIZIZ)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type is error ");
                sb.append(obj);
                C1484260ocP.LIZIZ("HybridParsing", StringBuilderCache.release(sb), false);
                return obj;
            }
        });
        arrayList.add(new C18DB(bundle) { // from class: X.18D0
            public final Bundle LIZ;

            {
                this.LIZ = bundle;
            }

            @Override // X.C18DB
            public final boolean LIZLLL(String str2) {
                return LIZ(str2);
            }

            @Override // X.C18DB
            public final boolean LIZ(String str2) {
                Bundle bundle2 = this.LIZ;
                if (bundle2 != null && bundle2.get(str2) != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C18DB
            public final Object LIZJ(Object obj, String str2) {
                return LIZIZ(obj, str2);
            }

            @Override // X.C18DB
            public final Object LIZIZ(Object obj, String str2) {
                Object obj2;
                int i;
                try {
                    if (obj instanceof Integer) {
                        Bundle bundle2 = this.LIZ;
                        if (bundle2 != null) {
                            obj2 = bundle2.get(str2);
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof Boolean) {
                            if (this.LIZ.getBoolean(str2)) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            return Integer.valueOf(i);
                        }
                        Bundle bundle3 = this.LIZ;
                        if (bundle3 == null) {
                            return null;
                        }
                        return Integer.valueOf(bundle3.getInt(str2, ((Number) obj).intValue()));
                    }
                    if (obj instanceof Boolean) {
                        Bundle bundle4 = this.LIZ;
                        if (bundle4 == null) {
                            return null;
                        }
                        return Boolean.valueOf(bundle4.getBoolean(str2, ((Boolean) obj).booleanValue()));
                    }
                    if (obj instanceof String) {
                        Bundle bundle5 = this.LIZ;
                        if (bundle5 == null) {
                            return null;
                        }
                        return bundle5.getString(str2, (String) obj);
                    }
                    if (obj instanceof Float) {
                        Bundle bundle6 = this.LIZ;
                        if (bundle6 == null) {
                            return null;
                        }
                        return Float.valueOf(bundle6.getFloat(str2, ((Number) obj).floatValue()));
                    }
                    Bundle bundle7 = this.LIZ;
                    if (bundle7 == null) {
                        return null;
                    }
                    return bundle7.get(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.sch6.con61.co.hyb20", "par25", "java/lang/Exception", ProfileManager.VERSION);
                    C1484260ocP.LIZJ("HybridParsing", e, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type is error ");
                    sb.append(obj);
                    C1484260ocP.LIZIZ("HybridParsing", StringBuilderCache.release(sb), false);
                    return obj;
                }
            }
        });
    }
}
