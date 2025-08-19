package X;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: X.0kYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1327930kYG {
    public final C1327920kYF LIZ = new C1327920kYF();
    public final Context LIZIZ;

    public C1327930kYG(Context context) {
        this.LIZIZ = context.getApplicationContext();
    }

    public final void LIZ(int i) {
        this.LIZ.LIZ = this.LIZIZ.getString(i);
        if (!TextUtils.isEmpty(this.LIZ.LIZ)) {
            this.LIZ.LJFF = true;
            return;
        }
        throw new IllegalArgumentException("title should not be empty string!");
    }
}
