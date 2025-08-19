package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.1HNJ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HNJ extends LayoutInflater implements C1HNM, InterfaceC2360871HNa {
    public C1HNF LIZ;
    public boolean LIZIZ;
    public LayoutInflater.Factory2 LIZJ;

    @Override // X.C1HNM
    public final LayoutInflater LJ() {
        return this;
    }

    @Override // X.C1HNM
    public final C1HNK LIZLLL() {
        return C1HNH.LIZIZ();
    }

    @Override // X.C1HNM
    public final LayoutInflater.Factory2 LIZIZ() {
        Field field;
        if (this.LIZIZ) {
            return this.LIZJ;
        }
        if (this.LIZJ == null) {
            C1HNK c1hnkLIZIZ = C1HNH.LIZIZ();
            if (!c1hnkLIZIZ.LIZ()) {
                field = null;
            } else {
                field = c1hnkLIZIZ.LJII.LIZJ;
            }
            this.LIZJ = C1HNA.LIZIZ(field, this);
            this.LIZIZ = true;
        }
        return this.LIZJ;
    }

    @Override // android.view.LayoutInflater, X.C1HNM
    public final LayoutInflater cloneInContext(Context context) {
        return new C1HNJ(this, context, true);
    }

    @Override // android.view.LayoutInflater
    public final void setFilter(LayoutInflater.Filter filter) {
        super.setFilter(filter);
        C1HNF c1hnf = this.LIZ;
        if (c1hnf != null) {
            c1hnf.LJFF = filter;
            if (filter != null) {
                c1hnf.LJI = new ConcurrentHashMap();
            }
        }
    }

    @Override // android.view.LayoutInflater
    public final void setFactory2(LayoutInflater.Factory2 factory2) {
        if (C1HNQ.LIZ) {
            LayoutInflater.Factory2 factory22 = getFactory2();
            super.setFactory2(factory2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFactory2: ");
            sb.append(factory22);
            sb.append(" -> ");
            sb.append(factory2);
            C1HNS.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        super.setFactory2(factory2);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z) {
        C1HNF c1hnf = this.LIZ;
        if (c1hnf != null) {
            return c1hnf.LJIIL(xmlPullParser, viewGroup, z);
        }
        return super.inflate(xmlPullParser, viewGroup, z);
    }

    public C1HNJ(LayoutInflater layoutInflater, Context context, boolean z) {
        String str;
        super(layoutInflater, context);
        C1HNF c1hnf = new C1HNF(this, false);
        this.LIZ = c1hnf;
        c1hnf.LIZ = C1HNQ.LIZIZ;
        LayoutInflater.Filter filter = getFilter();
        c1hnf.LJFF = filter;
        if (filter != null) {
            c1hnf.LJI = new ConcurrentHashMap();
        }
        if (C1HNQ.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            if (z) {
                str = "clone ";
            } else {
                str = "create ";
            }
            sb.append(str);
            sb.append(layoutInflater);
            sb.append(" ==> ");
            sb.append(this);
            C1HNS.LIZ(StringBuilderCache.release(sb));
        }
    }
}
