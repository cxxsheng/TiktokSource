package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1CQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234381CQn {
    public static final String LJFF(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, Constants.COLON_SEPARATOR, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf$default + 1);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final boolean LIZ(C2234351CQk c2234351CQk) {
        if (c2234351CQk instanceof C2234371CQm) {
            String str = c2234351CQk.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(str, "type.value");
            return Boolean.parseBoolean(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBoolean:Drawable unsupported ParamsType type: ");
        sb.append(c2234351CQk.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final Drawable LIZLLL(Context context, C2234351CQk c2234351CQk) throws Resources.NotFoundException {
        if (c2234351CQk instanceof C2234361CQl) {
            C2234361CQl c2234361CQl = (C2234361CQl) c2234351CQk;
            if (!Intrinsics.areEqual(c2234361CQl.LIZIZ, "drawable") && !Intrinsics.areEqual(c2234361CQl.LIZIZ, "color")) {
                if (Intrinsics.areEqual(((C2234361CQl) c2234351CQk).LIZIZ, "attr")) {
                    String str = c2234351CQk.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(str, "type.value");
                    TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{Integer.parseInt(str)});
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                    typedArrayObtainStyledAttributes.recycle();
                    Intrinsics.checkExpressionValueIsNotNull(drawable, "ViewHelper.getAttrDrawab…text, type.value.toInt())");
                    return drawable;
                }
            } else {
                Resources resources = context.getResources();
                String str2 = c2234351CQk.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(str2, "type.value");
                Drawable drawable2 = resources.getDrawable(Integer.parseInt(str2));
                Intrinsics.checkExpressionValueIsNotNull(drawable2, "context.resources.getDrawable(type.value.toInt())");
                return drawable2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDrawable:Drawable unsupported ParamsType type: ");
        sb.append(c2234351CQk.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final int LJ(Context context, C2234351CQk c2234351CQk) {
        if (c2234351CQk instanceof C2234361CQl) {
            C2234361CQl c2234361CQl = (C2234361CQl) c2234351CQk;
            if (!Intrinsics.areEqual(c2234361CQl.LIZIZ, "drawable") && !Intrinsics.areEqual(c2234361CQl.LIZIZ, "color")) {
                if (Intrinsics.areEqual(((C2234361CQl) c2234351CQk).LIZIZ, "attr")) {
                    String str = c2234351CQk.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(str, "type.value");
                    TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{Integer.parseInt(str)});
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    return resourceId;
                }
            } else {
                String str2 = c2234351CQk.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(str2, "type.value");
                return Integer.parseInt(str2);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDrawableId:Int unsupported ParamsType type: ");
        sb.append(c2234351CQk.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final int LIZIZ(Context context, C2234351CQk c2234351CQk) {
        boolean z = c2234351CQk instanceof C2234361CQl;
        if (z && Intrinsics.areEqual(((C2234361CQl) c2234351CQk).LIZIZ, "attr")) {
            String str = c2234351CQk.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(str, "type.value");
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{Integer.parseInt(str)});
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            return color;
        }
        if (c2234351CQk instanceof C2234371CQm) {
            String str2 = c2234351CQk.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(str2, "type.value");
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "#", false, 2, null)) {
                if (c2234351CQk.LIZ.length() >= 7) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c2234351CQk.LIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("color format must be like #FF0000 current is ");
                sb.append(c2234351CQk.LIZ);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (z) {
            C2234361CQl c2234361CQl = (C2234361CQl) c2234351CQk;
            if (c2234361CQl.LIZIZ.equals("color")) {
                Resources resources = context.getResources();
                String str3 = c2234351CQk.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(str3, "type.value");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, Integer.parseInt(str3));
            }
            String str4 = c2234361CQl.LIZIZ;
            Intrinsics.checkExpressionValueIsNotNull(str4, "type.idType");
            if (StringsKt__StringsJVMKt.startsWith$default(str4, "attr", false, 2, null)) {
                String str5 = c2234351CQk.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(str5, "type.value");
                TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{Integer.parseInt(str5)});
                int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
                typedArrayObtainStyledAttributes2.recycle();
                return color2;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getColor:Drawable unsupported ParamsType type: ");
        sb2.append(c2234351CQk.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if (r6.equals("dip") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        r0 = r9.LIZ;
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "type.value");
        r2 = java.lang.Float.parseFloat(r0);
        r0 = r8.getResources();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "context.resources");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        return android.util.TypedValue.applyDimension(1, r2, r0.getDisplayMetrics());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        if (r6.equals("dp") != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float LIZJ(android.content.Context r8, X.C2234351CQk r9) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2234381CQn.LIZJ(android.content.Context, X.1CQk):float");
    }

    public static final void LJI(Context context, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" unsupported attr: ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (C2234391CQo.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, strRelease, 1));
        }
        throw new IllegalArgumentException(strRelease);
    }
}
