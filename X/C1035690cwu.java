package X;

/* renamed from: X.0cwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035690cwu extends C0O4A {
    public Integer LJ;
    public Long LJFF;

    public C1035690cwu() {
        super("single_comment_show");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        LIZIZ("comment_module", "product_comment");
        Integer num = this.LJ;
        String string2 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        LIZIZ("comment_rank", string);
        Long l = this.LJFF;
        if (l != null) {
            string2 = l.toString();
        }
        LIZIZ("comment_id", string2);
    }
}
