package X;

import java.lang.ref.Reference;
import java.util.LinkedHashMap;

/* renamed from: X.0tVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672260tVd {
    public static AbstractC1672280tVf LIZ(String str) {
        Reference reference;
        if (str == null || (reference = (Reference) ((LinkedHashMap) AbstractC1672280tVf.LIZIZ).get(str)) == null) {
            return null;
        }
        return (AbstractC1672280tVf) reference.get();
    }
}
