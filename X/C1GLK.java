package X;

import com.bytedance.android.ec.yata.chain.event.EventContext;

/* renamed from: X.1GLK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GLK {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final C1GLH LIZLLL;
    public final EventContext LJ;

    public C1GLK(C1GLH c1glh, EventContext eventContext) {
        String str;
        this.LIZLLL = c1glh;
        this.LJ = eventContext;
        C1GLJ c1glj = c1glh.LIZ;
        this.LIZ = c1glj.LJFF;
        this.LIZIZ = c1glj.LJI;
        if (eventContext != null) {
            str = eventContext.LJ;
        } else {
            str = null;
        }
        this.LIZJ = str;
    }
}
