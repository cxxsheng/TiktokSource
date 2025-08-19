package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNC extends C0XN9 {
    public final C0XN9 LJIJ;
    public final String LJIJI;

    @Override // X.C0XN9
    public final String LIZ() {
        String strRelease;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        String str = this.LJIJI;
        if (str != null && str.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIJI);
            sb2.append('|');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        C0XN9 c0xn9 = this.LJIJ;
        if (c0xn9 != null) {
            string = c0xn9.toString();
        } else {
            string = null;
        }
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0XNC(Drawable drawable, Drawable drawable2, String str, int i) {
        this(drawable, drawable2, (i & 4) != 0 ? "w" : str, (String) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XNC(Drawable wrapper, Drawable drawable, String tag, String str) {
        C0XN9 c0xn9LIZ;
        super(wrapper, tag, 4);
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LJIJI = str;
        if (drawable != null) {
            c0xn9LIZ = C0XND.LIZ(drawable);
        } else {
            c0xn9LIZ = null;
        }
        this.LJIJ = c0xn9LIZ;
    }
}
