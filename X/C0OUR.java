package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OUR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUR implements InterfaceC624420OUj {
    public final /* synthetic */ C0OUS LIZ = new C0OUS("Freq");
    public final int LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public C0OUR(int i) {
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC624420OUj
    public final boolean LIZ(String str) {
        if (this.LIZIZ <= 0 || str == null || str.length() <= 0 || !Intrinsics.areEqual(str, this.LIZJ) || this.LIZLLL < this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC624420OUj
    public final void LIZIZ(String str) {
        if (this.LIZIZ > 0 && str != null && str.length() > 0) {
            if (!Intrinsics.areEqual(str, this.LIZJ)) {
                this.LIZJ = str;
                this.LIZLLL = 1;
            } else {
                this.LIZLLL++;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("card ");
            sb.append(str);
            sb.append(" show ");
            sb.append(this.LIZLLL);
            sb.append(" times.");
            String strRelease = StringBuilderCache.release(sb);
            C0OUS c0ous = this.LIZ;
            c0ous.getClass();
            ECLogService.INSTANCE.tag(c0ous.LIZ).i(strRelease);
        }
    }
}
