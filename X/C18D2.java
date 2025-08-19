package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.18D2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18D2 {
    public final List<C18D3> LIZ;

    public final Object LIZ(Object obj, String str) {
        List<C18D3> list = this.LIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                C18D3 c18d3 = (C18D3) it.next();
                if (c18d3.LIZ(str)) {
                    return c18d3.LIZIZ(obj, str);
                }
            }
            return obj;
        }
        return obj;
    }

    public C18D2(final String str, final Uri uri, final Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new C18D3(str) { // from class: X.18D5
            public final Map<String, String> LIZ;

            @Override // X.C18D3
            public final boolean LIZ(String str2) {
                Map<String, String> map = this.LIZ;
                if (map != null && C18D6.LIZ(str2, map)) {
                    return true;
                }
                return false;
            }

            {
                Uri uri2;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        uri2 = Uri.parse(str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.sc.h.par6", "safpaur", "java/lang/Throwable", ProfileManager.VERSION);
                        C937270aOA.LIZJ("ParsingUriParamHelper", th);
                    }
                } else {
                    uri2 = null;
                }
                this.LIZ = C5790027l.LIZ(uri2);
            }

            @Override // X.C18D3
            public final Object LIZIZ(Object obj, String str2) {
                if (obj instanceof Integer) {
                    return Integer.valueOf(C918490Zts.LJ(C18D6.LIZIZ(str2, this.LIZ), ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return C918490Zts.LIZ(C18D6.LIZIZ(str2, this.LIZ), ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return C18D6.LIZIZ(str2, this.LIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type is error ");
                sb.append(obj);
                C937270aOA.LIZIZ("HybridParsing", StringBuilderCache.release(sb), null);
                return obj;
            }
        });
        arrayList.add(new C18D3(uri) { // from class: X.18D4
            public final Map<String, String> LIZ;

            {
                this.LIZ = C5790027l.LIZ(uri);
            }

            @Override // X.C18D3
            public final boolean LIZ(String str2) {
                Map<String, String> map = this.LIZ;
                if (map != null && C18D6.LIZ(str2, map)) {
                    return true;
                }
                return false;
            }

            @Override // X.C18D3
            public final Object LIZIZ(Object obj, String str2) {
                if (obj instanceof Integer) {
                    return Integer.valueOf(C918490Zts.LJ(C18D6.LIZIZ(str2, this.LIZ), ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return C918490Zts.LIZ(C18D6.LIZIZ(str2, this.LIZ), ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return C18D6.LIZIZ(str2, this.LIZ);
                }
                if (obj instanceof Float) {
                    return Float.valueOf(C918490Zts.LIZJ(((Number) obj).floatValue(), C18D6.LIZIZ(str2, this.LIZ)));
                }
                if (obj instanceof Long) {
                    return Long.valueOf(C918490Zts.LJFF(C18D6.LIZIZ(str2, this.LIZ)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type is error ");
                sb.append(obj);
                C937270aOA.LIZIZ("HybridParsing", StringBuilderCache.release(sb), null);
                return obj;
            }
        });
        arrayList.add(new C18D3(bundle) { // from class: X.18D1
            public final Bundle LIZ;

            {
                this.LIZ = bundle;
            }

            @Override // X.C18D3
            public final boolean LIZ(String str2) {
                Bundle bundle2 = this.LIZ;
                if (bundle2 != null && bundle2.get(str2) != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C18D3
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.sc.con61.co.hyb20", "par25", "java/lang/Exception", ProfileManager.VERSION);
                    C937270aOA.LIZJ("HybridParsing", e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type is error ");
                    sb.append(obj);
                    C937270aOA.LIZIZ("HybridParsing", StringBuilderCache.release(sb), null);
                    return obj;
                }
            }
        });
    }
}
