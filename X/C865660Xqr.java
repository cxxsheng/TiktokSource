package X;

import android.text.method.MovementMethod;
import android.text.style.ImageSpan;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865660Xqr extends AbstractC863090Xmi {
    public static final float v = UIUtils.sp2px(ApplicationHolder.getApplication(), 15);
    public static final int w = (int) UIUtils.sp2px(ApplicationHolder.getApplication(), 21);
    public static final int x = (int) UIUtils.sp2px(ApplicationHolder.getApplication(), 18);
    public final String a;
    public final int b;
    public final CharSequence c;
    public final InterfaceC860390XiM d;
    public final List<TextExtraStruct> e;
    public final InterfaceC861590XkI f;
    public final int g;
    public final float h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageSpan f2465m;
    public final MovementMethod n;
    public final ParagraphTextScene o;
    public final Map<String, String> p;
    public final int q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final int f2466t;
    public final int u;

    public C865660Xqr() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C865660Xqr(String type, int i, CharSequence charSequence, InterfaceC860390XiM interfaceC860390XiM, List list, InterfaceC861590XkI interfaceC861590XkI, int i2, float f, boolean z, String str, C2190508bM c2190508bM, MovementMethod movementMethod, ParagraphTextScene usageScene, Map map, int i3) {
        boolean z2;
        InterfaceC860390XiM interfaceC860390XiM2 = interfaceC860390XiM;
        List list2 = list;
        InterfaceC861590XkI interfaceC861590XkI2 = interfaceC861590XkI;
        int i4 = i2;
        float f2 = f;
        boolean z3 = z;
        String str2 = str;
        C2190508bM c2190508bM2 = c2190508bM;
        Map map2 = map;
        type = (i3 & 1) != 0 ? "" : type;
        i = (i3 & 2) != 0 ? -1 : i;
        CharSequence paragraphText = (i3 & 4) == 0 ? charSequence : "";
        interfaceC860390XiM2 = (i3 & 8) != 0 ? null : interfaceC860390XiM2;
        list2 = (i3 & 16) != 0 ? null : list2;
        interfaceC861590XkI2 = (i3 & 32) != 0 ? null : interfaceC861590XkI2;
        i4 = (i3 & 64) != 0 ? 4 : i4;
        f2 = (i3 & 128) != 0 ? -1.0f : f2;
        if ((i3 & 256) != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        z3 = (i3 & 1024) != 0 ? false : z3;
        str2 = (i3 & 2048) != 0 ? null : str2;
        c2190508bM2 = (i3 & 4096) != 0 ? null : c2190508bM2;
        map2 = (i3 & 32768) != 0 ? null : map2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(paragraphText, "paragraphText");
        Intrinsics.checkNotNullParameter(usageScene, "usageScene");
        this.a = type;
        this.b = i;
        this.c = paragraphText;
        this.d = interfaceC860390XiM2;
        this.e = list2;
        this.f = interfaceC861590XkI2;
        this.g = i4;
        this.h = f2;
        this.i = z2;
        this.j = false;
        this.k = z3;
        this.l = str2;
        this.f2465m = c2190508bM2;
        this.n = movementMethod;
        this.o = usageScene;
        this.p = map2;
        this.q = w;
        this.r = 15.0f;
        this.s = v;
        this.f2466t = R.color.__res_0x7f0601f2;
        this.u = x;
    }
}
