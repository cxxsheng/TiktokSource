package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.bytedance.dux.text.DuxTextView;
import java.util.List;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909450zgC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.GradientDrawable LIZIZ(java.lang.String r11) {
        /*
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "linear-gradient\\((to\\s+(left|right|top|bottom|top left|top right|bottom left|bottom right),?\\s*|)(.*)\\)"
            r1.<init>(r0)
            r8 = 0
            r2 = 2
            r0 = 0
            kotlin.text.MatchResult r1 = kotlin.text.Regex.find$default(r1, r11, r8, r2, r0)
            if (r1 == 0) goto Ld0
            java.util.List r0 = r1.getGroupValues()
            java.lang.Object r3 = r0.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            java.util.List r1 = r1.getGroupValues()
            r0 = 3
            java.lang.Object r2 = r1.get(r0)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = ",\\s*"
            r1.<init>(r0)
            java.util.List r5 = r1.split(r2, r8)
            int r4 = r5.size()
            int[] r1 = new int[r4]
            r2 = 0
        L37:
            if (r2 >= r4) goto L63
            java.lang.Object r0 = r5.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = " "
            java.lang.String[] r7 = new java.lang.String[]{r0}
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r0.get(r8)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = X.C0W7D.LIZ(r0)
            r1[r2] = r0
            int r2 = r2 + 1
            goto L37
        L63:
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            int r0 = r3.hashCode()
            switch(r0) {
                case -1687059567: goto Lc5;
                case -1383228885: goto Lba;
                case -1024435214: goto Laf;
                case -667379492: goto La4;
                case 115029: goto L99;
                case 3317767: goto L8e;
                case 108511772: goto L83;
                case 791733223: goto L78;
                default: goto L6f;
            }
        L6f:
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
        L71:
            r2.setOrientation(r0)
            r2.setColors(r1)
            return r2
        L78:
            java.lang.String r0 = "bottom right"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.BR_TL
            goto L71
        L83:
            java.lang.String r0 = "right"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.RIGHT_LEFT
            goto L71
        L8e:
            java.lang.String r0 = "left"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
            goto L71
        L99:
            java.lang.String r0 = "top"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            goto L71
        La4:
            java.lang.String r0 = "bottom left"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.BL_TR
            goto L71
        Laf:
            java.lang.String r0 = "top left"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TL_BR
            goto L71
        Lba:
            java.lang.String r0 = "bottom"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP
            goto L71
        Lc5:
            java.lang.String r0 = "top right"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L6f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TR_BL
            goto L71
        Ld0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1909450zgC.LIZIZ(java.lang.String):android.graphics.drawable.GradientDrawable");
    }

    public static void LIZ(DuxTextView duxTextView, String str) {
        String str2;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("linear-gradient\\((to\\s+(left|right|top|bottom|top left|top right|bottom left|bottom right),?\\s*|)(.*)\\)"), str, 0, 2, null);
        if (matchResultFind$default != null) {
            String str3 = matchResultFind$default.getGroupValues().get(2);
            List<String> listSplit = new Regex(",\\s*").split(matchResultFind$default.getGroupValues().get(3), 0);
            int size = listSplit.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = C0W7D.LIZ((String) StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) listSplit.get(i)).toString(), new String[]{" "}, false, 0, 6, (Object) null).get(0));
            }
            switch (str3.hashCode()) {
                case -1383228885:
                    str2 = "bottom";
                    break;
                case 115029:
                    str2 = "top";
                    break;
                case 3317767:
                    str2 = "left";
                    break;
                case 108511772:
                    str2 = "right";
                    break;
                default:
                    duxTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, duxTextView.getTextSize(), iArr, (float[]) null, Shader.TileMode.CLAMP));
            }
            str3.equals(str2);
            duxTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, duxTextView.getTextSize(), iArr, (float[]) null, Shader.TileMode.CLAMP));
        }
    }
}
