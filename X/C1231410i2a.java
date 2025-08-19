package X;

/* renamed from: X.0i2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231410i2a {
    public static final String LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1726001732) {
                if (iHashCode != -889170180) {
                    if (iHashCode == 552573414 && str.equals("caption")) {
                        return "click_caption";
                    }
                    return null;
                }
                if (str.equals("more_caption")) {
                    return "click_btn";
                }
                return null;
            }
            if (str.equals("photo_label_blank")) {
                return "click_blank";
            }
            return null;
        }
        return null;
    }
}
