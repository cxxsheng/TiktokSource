package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.commonui.uikit.panel.XGBottomMenuDialog;

/* renamed from: X.1GxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353231GxK {
    public final CharSequence LIZ;
    public final String LIZIZ;
    public XGBottomMenuDialog.MenuOptionStyle LIZJ;
    public final int LIZLLL;
    public boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (charSequence != null ? charSequence.hashCode() : 0) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        XGBottomMenuDialog.MenuOptionStyle menuOptionStyle = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (menuOptionStyle != null ? menuOptionStyle.hashCode() : 0)) * 31) + this.LIZLLL) * 31;
        boolean z = this.LJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MenuOption(text=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", iconResources=");
        sb.append(this.LIZLLL);
        sb.append(", selected=");
        sb.append(this.LJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2353231GxK) {
            return TextUtils.equals(((C2353231GxK) obj).LIZIZ, this.LIZIZ);
        }
        return false;
    }

    public C2353231GxK(CharSequence charSequence, String str) {
        XGBottomMenuDialog.MenuOptionStyle menuOptionStyle = XGBottomMenuDialog.MenuOptionStyle.DEFAULT;
        this.LIZ = charSequence;
        this.LIZIZ = str;
        this.LIZJ = menuOptionStyle;
        this.LIZLLL = 0;
        this.LJ = false;
    }
}
