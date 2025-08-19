package androidx.navigation;

import X.C01M7;
import X.C1781720wMB;
import X.C192224101z;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class NavDeepLink {
    public static final Pattern LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Pattern LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\{(.+?)\\}");
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public String LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public String LJIILIIL;
    public final Lazy LJIILJJIL;
    public boolean LJIILL;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NavDeepLink)) {
            return false;
        }
        NavDeepLink navDeepLink = (NavDeepLink) obj;
        if (!Intrinsics.areEqual(this.LIZ, navDeepLink.LIZ) || !Intrinsics.areEqual(this.LIZIZ, navDeepLink.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, navDeepLink.LIZJ)) {
            return false;
        }
        return true;
    }

    public static void LIZ(String str, StringBuilder sb, List list) {
        Matcher matcher = LJIIZILJ.matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            Intrinsics.checkNotNull(strGroup, "null cannot be cast to non-null type kotlin.String");
            list.add(strGroup);
            if (matcher.start() > iEnd) {
                String strSubstring = str.substring(iEnd, matcher.start());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(Pattern.quote(strSubstring));
            }
            sb.append("([^/]+?)");
            iEnd = matcher.end();
        }
        if (iEnd < str.length()) {
            String strSubstring2 = str.substring(iEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb.append(Pattern.quote(strSubstring2));
        }
    }

    public final boolean LIZIZ(Matcher matcher, Bundle bundle, Map<String, C01M7> map) {
        List<String> list = this.LIZLLL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            String value = Uri.decode(matcher.group(i2));
            C01M7 c01m7 = (C01M7) ((LinkedHashMap) map).get(str);
            try {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                LIZLLL(bundle, str, value, c01m7);
                arrayList.add(Unit.INSTANCE);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean LIZJ(Uri uri, Bundle bundle, Map<String, C01M7> map) {
        Matcher matcher;
        String query;
        for (Map.Entry entry : ((Map) this.LJII.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            C192224101z c192224101z = (C192224101z) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.LJIIIIZZ && (query = uri.getQuery()) != null && !Intrinsics.areEqual(query, uri.toString())) {
                queryParameters = CollectionsKt__CollectionsJVMKt.listOf(query);
            }
            if (queryParameters != null) {
                for (String str2 : queryParameters) {
                    String str3 = c192224101z.LIZ;
                    if (str3 != null && (matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str3, 32).matcher(str2)) != null && matcher.matches()) {
                        Bundle bundle2 = new Bundle();
                        try {
                            List<String> list = c192224101z.LIZIZ;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it = ((ArrayList) list).iterator();
                            int i = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                String str4 = (String) next;
                                String strGroup = matcher.group(i2);
                                if (strGroup == null) {
                                    strGroup = "";
                                }
                                C01M7 c01m7 = (C01M7) ((LinkedHashMap) map).get(str4);
                                if (!bundle.containsKey(str4)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append('{');
                                    sb.append(str4);
                                    sb.append('}');
                                    if (!Intrinsics.areEqual(strGroup, StringBuilderCache.release(sb))) {
                                        LIZLLL(bundle2, str4, strGroup, c01m7);
                                    }
                                } else if (c01m7 != null) {
                                    c01m7.getClass();
                                    throw null;
                                }
                                arrayList.add(Unit.INSTANCE);
                                i = i2;
                            }
                            bundle.putAll(bundle2);
                        } catch (IllegalArgumentException unused) {
                        }
                    } else {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public NavDeepLink(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        ArrayList arrayList = new ArrayList();
        this.LIZLLL = arrayList;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 2));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 3));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 3));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 1));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 0));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 2));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 0));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 1));
        if (str != null) {
            StringBuilder sb = new StringBuilder("^");
            if (!LJIILLIIL.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\?|\\#|$)").matcher(str);
            matcher.find();
            boolean z = false;
            String strSubstring = str.substring(0, matcher.start());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            LIZ(strSubstring, sb, arrayList);
            if (!StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) ".*", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) "([^/]+?)", false, 2, (Object) null)) {
                z = true;
            }
            this.LJIILL = z;
            sb.append("($|(\\?(.)*)|(\\#(.)*))");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uriRegex.toString()");
            this.LJ = StringsKt__StringsJVMKt.replace$default(string, ".*", "\\E.*\\Q", false, 4, (Object) null);
        }
        if (str3 != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[\\s\\S]+/[\\s\\S]+$").matcher(str3).matches()) {
                C1781720wMB c1781720wMB = new C1781720wMB(str3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("^(");
                sb2.append(c1781720wMB.a);
                sb2.append("|[*]+)/(");
                sb2.append(c1781720wMB.b);
                sb2.append("|[*]+)$");
                this.LJIILIIL = StringsKt__StringsJVMKt.replace$default(StringBuilderCache.release(sb2), "*|[*]", "[\\s\\S]", false, 4, (Object) null);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("The given mimeType ");
            sb3.append(str3);
            sb3.append(" does not match to required \"type/subtype\" format");
            String strRelease = StringBuilderCache.release(sb3);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }

    public static void LIZLLL(Bundle bundle, String str, String str2, C01M7 c01m7) {
        if (c01m7 == null) {
            bundle.putString(str, str2);
        } else {
            c01m7.getClass();
            throw null;
        }
    }
}
