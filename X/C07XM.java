package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BarStyle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07XM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07XM implements C06B8 {
    public final ImageModel LIZ;
    public final Map<String, String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final BarStyle LJII;

    public static String LIZIZ(String str) {
        if (str.length() == 9) {
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = new StringBuilder();
            sb.append(strSubstring.charAt(6));
            sb.append(strSubstring.charAt(7));
            String strSubstring2 = strSubstring.substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb.append(strSubstring2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append((Object) sb);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    public final C07XL LIZJ(InterfaceC1920907Xo interfaceC1920907Xo) {
        ImageModel imageModel;
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        ImageModel imageModel2 = this.LIZ;
        Map<String, String> map = this.LIZIZ;
        String str5 = this.LIZJ;
        String str6 = this.LIZLLL;
        String str7 = this.LJ;
        String str8 = this.LJFF;
        int i2 = this.LJI;
        BarStyle barStyle = this.LJII;
        if (barStyle != null) {
            imageModel = barStyle.c;
        } else {
            imageModel = null;
        }
        String str9 = "";
        if (barStyle == null || (str = barStyle.d) == null) {
            str = "";
        }
        String strLIZIZ = LIZIZ(str);
        BarStyle barStyle2 = this.LJII;
        if (barStyle2 == null || (str2 = barStyle2.e) == null) {
            str2 = "";
        }
        String strLIZIZ2 = LIZIZ(str2);
        BarStyle barStyle3 = this.LJII;
        if (barStyle3 == null || (str3 = barStyle3.g) == null) {
            str3 = "";
        }
        String strLIZIZ3 = LIZIZ(str3);
        BarStyle barStyle4 = this.LJII;
        if (barStyle4 != null && (str4 = barStyle4.h) != null) {
            str9 = str4;
        }
        String strLIZIZ4 = LIZIZ(str9);
        BarStyle barStyle5 = this.LJII;
        if (barStyle5 != null && Intrinsics.areEqual(barStyle5.f, Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        return new C07XL(imageModel2, map, str5, str6, str7, interfaceC1920907Xo, str8, i2, imageModel, strLIZIZ, strLIZIZ2, strLIZIZ3, strLIZIZ4, i);
    }

    public C07XM(ImageModel imageModel, Map<String, String> map, String suggestId, String text, String entranceType, String schemaUrl, int i, BarStyle barStyle) {
        Intrinsics.checkNotNullParameter(suggestId, "suggestId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        this.LIZ = imageModel;
        this.LIZIZ = map;
        this.LIZJ = suggestId;
        this.LIZLLL = text;
        this.LJ = entranceType;
        this.LJFF = schemaUrl;
        this.LJI = i;
        this.LJII = barStyle;
    }
}
