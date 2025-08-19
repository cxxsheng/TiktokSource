package X;

import java.util.Map;

/* renamed from: X.0ckP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027940ckP extends C0O4A {
    public Map<String, String> LJ;
    public Map<String, ? extends Object> LJFF;

    public C1027940ckP() {
        super("mark_anchor_comment_aggregated_term_area_show");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        Map<String, String> map = this.LJ;
        if (map != null) {
            LIZLLL(map);
        }
        Map<String, ? extends Object> map2 = this.LJFF;
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                LIZIZ(key, string);
            }
        }
    }
}
