package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OQ1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OQ1 extends C0OP6 {
    public String a;
    public String b;

    @Override // X.C0OP6
    /* renamed from: getTitle */
    public final String mo264getTitle() {
        return this.b;
    }

    @Override // X.C0OP6
    public final String getCover() {
        String str = this.a;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C0OP6
    public final void setTitle(String str) {
        this.b = str;
    }

    @Override // X.C0OP6
    public final void setCover(String cover) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        this.a = cover;
    }

    public C0OQ1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
