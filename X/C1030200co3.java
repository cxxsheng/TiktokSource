package X;

/* renamed from: X.0co3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030200co3 extends C0O4A {
    public Integer LJ;
    public String LJFF;
    public Long LJI;

    public C1030200co3() {
        super("click_comment_like");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        LIZIZ("comment_module", "product_comment");
        LIZIZ("comment_rank", String.valueOf(this.LJ));
        Long l = this.LJI;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZIZ("comment_id", string);
        LIZIZ("type", this.LJFF);
    }
}
