package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0iQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246450iQq implements C0ITF {
    public final Throwable a;
    public final String b;
    public final String c;
    public final Map<String, String> d;
    public final Map<String, String> e;
    public String f;
    public final String g;
    public String h;
    public Set<String> i;
    public List<String> j;

    public C1246450iQq() {
        throw null;
    }

    public C1246450iQq(Throwable th, String str, String str2, Map map, Map map2, String str3, String str4, Set set, List list, int i) {
        map = (i & 8) != 0 ? new LinkedHashMap() : map;
        map2 = (i & 16) != 0 ? new LinkedHashMap() : map2;
        str3 = (i & 64) != 0 ? "" : str3;
        str4 = (i & 128) != 0 ? "Unknown" : str4;
        set = (i & 256) != 0 ? new LinkedHashSet() : set;
        list = (i & 512) != 0 ? new ArrayList() : list;
        this.a = th;
        this.b = str;
        this.c = str2;
        this.d = map;
        this.e = map2;
        this.f = null;
        this.g = str3;
        this.h = str4;
        this.i = set;
        this.j = list;
    }
}
