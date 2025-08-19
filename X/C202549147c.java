package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;

/* renamed from: X.147c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202549147c implements InterfaceC202597148y {
    public String a;
    public Msg b;
    public Msg c;
    public Integer d;
    public InterfaceC202573148a e;
    public String f;

    @Override // X.InterfaceC202597148y
    public final void recycle() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        C147S c147s = AnonymousClass1477.e;
        if (c147s != null) {
            c147s.LIZJ(this.b);
        }
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = null;
        this.d = null;
        this.f = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{rawData=");
        sb.append(this.a);
        sb.append("，msgToSend=");
        sb.append(this.b);
        sb.append(",msgReceived=");
        sb.append(this.c);
        sb.append(", iHostInfo=");
        sb.append(this.e);
        sb.append(", sessionid = ");
        sb.append(this.f);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
