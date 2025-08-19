package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743540vMb implements InterfaceC558330LoK {
    public final PhotoParam a;
    public int b;
    public UrlModel c;
    public String d;
    public long e;
    public String f;
    public String g;
    public Integer h;
    public Emoji i;
    public final /* synthetic */ C1743530vMa j;

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(final C558620Lon c558620Lon) {
        if (!C470940ISb.LIZ()) {
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0vMd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(c558620Lon);
                }
            });
            return;
        }
        this.b = 3;
        if (c558620Lon != null) {
            Long l = c558620Lon.LIZIZ;
            if (l != null) {
                this.e = l.longValue();
            }
            String str = c558620Lon.LIZJ;
            if (str != null) {
                this.f = str;
            }
            String str2 = c558620Lon.LIZLLL;
            if (str2 != null) {
                this.g = str2;
            }
            Integer num = c558620Lon.LIZ;
            if (num != null) {
                this.h = Integer.valueOf(num.intValue());
            }
        }
        this.j.LJ();
    }

    public C1743540vMb(C1743530vMa c1743530vMa, PhotoParam photoParam) {
        Intrinsics.checkNotNullParameter(photoParam, "photoParam");
        this.j = c1743530vMa;
        this.a = photoParam;
        this.e = -2L;
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(final UrlModel urlModel, final String str, final boolean z) {
        if (!C470940ISb.LIZ()) {
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0vMe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILL(urlModel, str, z);
                }
            });
            return;
        }
        if (urlModel == null) {
            this.b = 2;
        } else {
            this.b = 1;
            this.c = urlModel;
        }
        this.d = str;
        this.j.LJ();
    }
}
