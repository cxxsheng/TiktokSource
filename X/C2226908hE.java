package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.08hE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2226908hE {
    public final String LIZ;
    public List<String> LIZIZ = new ArrayList();

    public final boolean LIZ() {
        List<String> list = this.LIZIZ;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public C2226908hE(String str, List<String> list) {
        this.LIZ = str;
        if (list != null && !list.isEmpty()) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    this.LIZIZ.add(str2);
                }
            }
        }
    }

    public C2226908hE(String str, List<String> list, boolean z) {
        this.LIZ = str;
        if (list != null && !list.isEmpty()) {
            if (z) {
                int size = list.size() - 1;
                this.LIZIZ.add(list.get(size));
                for (int i = 0; i < size; i++) {
                    this.LIZIZ.add(list.get(i));
                }
                return;
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    this.LIZIZ.add(str2);
                }
            }
        }
    }
}
