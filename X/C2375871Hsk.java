package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.1Hsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2375871Hsk implements Iterator {
    public int a;
    public final C2375881Hsl b;
    public final String c;
    public Iterator d;
    public int e;
    public Iterator f;
    public InterfaceC21742719wM g;
    public final /* synthetic */ C2375841Hsh h;

    public C2375871Hsk(C2375841Hsh c2375841Hsh) {
        this.h = c2375841Hsh;
        this.f = Collections.EMPTY_LIST.iterator();
        this.g = null;
    }

    public final boolean LIZIZ(Iterator it) {
        this.h.getClass();
        if (!this.f.hasNext() && it.hasNext()) {
            C2375881Hsl c2375881Hsl = (C2375881Hsl) it.next();
            int i = this.e + 1;
            this.e = i;
            this.f = new C2375871Hsk(this.h, c2375881Hsl, this.c, i);
        }
        if (!this.f.hasNext()) {
            return false;
        }
        this.g = (InterfaceC21742719wM) this.f.next();
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException("There are no more nodes to return");
        }
        InterfaceC21742719wM interfaceC21742719wM = this.g;
        this.g = null;
        return interfaceC21742719wM;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.g != null) {
            return true;
        }
        int i = this.a;
        String str = null;
        if (i == 0) {
            this.a = 1;
            if (this.b.c != null && (!LIZLLL(512) || !this.b.LJIIL())) {
                C2375881Hsl c2375881Hsl = this.b;
                String str2 = this.c;
                if (!c2375881Hsl.LJIIIZ().LJIIJJI()) {
                    str = c2375881Hsl.b;
                }
                this.g = new C2376061Ht3(c2375881Hsl, str2, str);
                return true;
            }
            return hasNext();
        }
        if (i == 1) {
            if (this.d == null) {
                this.d = this.b.LJIILJJIL();
            }
            boolean zLIZIZ = LIZIZ(this.d);
            if (!zLIZIZ && this.b.LJIILIIL() && !LIZLLL(4096)) {
                this.a = 2;
                this.d = null;
                return hasNext();
            }
            return zLIZIZ;
        }
        if (this.d == null) {
            this.d = this.b.LJIILL();
        }
        return LIZIZ(this.d);
    }

    public final String LIZ(C2375881Hsl c2375881Hsl, String str, int i) {
        String strRelease;
        String str2;
        if (c2375881Hsl.c != null && !c2375881Hsl.LJIIIZ().LJIIJJI()) {
            if (c2375881Hsl.c.LJIIIZ().LJIIIIZZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[");
                sb.append(String.valueOf(i));
                sb.append("]");
                strRelease = StringBuilderCache.release(sb);
                str2 = "";
            } else {
                strRelease = c2375881Hsl.a;
                str2 = "/";
            }
            if (str != null && str.length() != 0) {
                if (LIZLLL(1024)) {
                    if (strRelease.startsWith("?")) {
                        return strRelease.substring(1);
                    }
                    return strRelease;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(str2);
                sb2.append(strRelease);
                return StringBuilderCache.release(sb2);
            }
            return strRelease;
        }
        return null;
    }

    public C2375871Hsk(C2375841Hsh c2375841Hsh, C2375881Hsl c2375881Hsl, String str, int i) {
        this.h = c2375841Hsh;
        this.f = Collections.EMPTY_LIST.iterator();
        this.g = null;
        this.b = c2375881Hsl;
        this.a = 0;
        if (c2375881Hsl.LJIIIZ().LJIIJJI()) {
            c2375841Hsh.b = c2375881Hsl.a;
        }
        this.c = LIZ(c2375881Hsl, str, i);
    }
}
