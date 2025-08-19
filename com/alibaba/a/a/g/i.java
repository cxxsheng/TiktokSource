package com.alibaba.a.a.g;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.UUID;

/* loaded from: classes41.dex */
public class i implements com.alibaba.a.a.c.b {
    public String a;
    public String b;
    public String c;
    public boolean d;
    public String e;
    public c f;
    public f g;
    public String h;

    public i() {
    }

    public i(String str, String str2, f fVar, c cVar, boolean z) {
        this.a = str;
        this.b = str2;
        this.f = cVar;
        this.g = fVar;
        this.d = z;
    }

    private e a(String str, List<e> list) {
        if (list == null) {
            return null;
        }
        for (e eVar : list) {
            if (TextUtils.equals(str, eVar.c)) {
                return eVar;
            }
        }
        return null;
    }

    public synchronized String a() {
        if (this.h == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID().toString());
            sb.append("$");
            sb.append(this.a);
            sb.append("$");
            sb.append(this.b);
            this.h = StringBuilderCache.release(sb);
        }
        return this.h;
    }

    public synchronized void a(String str) {
        this.e = str;
    }

    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        this.a = (String) objArr[0];
        this.b = (String) objArr[1];
        if (objArr.length > 2) {
            this.c = (String) objArr[2];
        }
    }

    public boolean a(d dVar, h hVar) {
        c cVar = this.f;
        boolean zA = cVar != null ? cVar.a(dVar) : true;
        j jVarA = j.a();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config_prefix");
        sb.append(this.a);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("config_prefix");
        sb2.append(this.b);
        i iVarA = jVarA.a(strRelease, StringBuilderCache.release(sb2));
        if (iVarA == null || iVarA.g() == null || hVar == null || hVar.b() == null || this.g == null) {
            f fVar = this.g;
            return fVar != null ? zA && fVar.a(hVar) : zA;
        }
        List<e> listB = iVarA.g().b();
        for (String str : hVar.b().keySet()) {
            e eVarA = a(str, listB);
            if ((eVarA == null && (eVarA = a(str, this.g.b())) == null) || !eVarA.a(hVar.a(str))) {
                return false;
            }
        }
        return zA;
    }

    public void b() {
        this.h = null;
    }

    public String c() {
        return this.a;
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = false;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        String str = this.c;
        if (str == null) {
            if (iVar.c != null) {
                return false;
            }
        } else if (!str.equals(iVar.c)) {
            return false;
        }
        String str2 = this.a;
        if (str2 == null) {
            if (iVar.a != null) {
                return false;
            }
        } else if (!str2.equals(iVar.a)) {
            return false;
        }
        String str3 = this.b;
        String str4 = iVar.b;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return true;
    }

    public c f() {
        return this.f;
    }

    public f g() {
        return this.g;
    }

    public synchronized boolean h() {
        if (ProfileManager.VERSION.equalsIgnoreCase(this.e)) {
            return true;
        }
        if ("0".equalsIgnoreCase(this.e)) {
            return false;
        }
        return this.d;
    }

    public int hashCode() {
        String str = this.c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.a;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.b;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
