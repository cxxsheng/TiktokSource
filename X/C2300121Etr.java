package X;

import X.C2297581Epl;
import X.C2299011Es4;
import X.C2299111EsE;
import X.C2299641Et5;
import X.C2300121Etr;
import X.C2327301Fwb;
import X.InterfaceC500790Jdi;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkwonPerformance;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.impl.common.MarkdownConfigManager;
import com.larus.business.markdown.impl.markwon.MarkwonContent;
import com.larus.business.markdown.impl.markwon.MarkwonStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.node.Node;

/* renamed from: X.1Etr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300121Etr {
    public static String LJI(String str) {
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "\n", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, "\r", false, 2, null)) {
            if (StringsKt__StringsJVMKt.endsWith$default(str, "\r\n", false, 2, null)) {
                String strSubstring = str.substring(0, str.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
            return str;
        }
        String strSubstring2 = str.substring(0, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring2;
    }

    public static String LJFF(String str) {
        String strSubstring;
        if (StringsKt__StringsKt.endsWith$default((CharSequence) str, '\\', false, 2, (Object) null)) {
            strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        } else {
            strSubstring = str;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "\\(", 0, false, 6, (Object) null);
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ")", 0, false, 6, (Object) null);
        int iLastIndexOf$default3 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "\\[", 0, false, 6, (Object) null);
        int iLastIndexOf$default4 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "]", 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 < iLastIndexOf$default) {
            if (str != null) {
                String strSubstring2 = str.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring2;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        if (iLastIndexOf$default4 >= iLastIndexOf$default3) {
            return strSubstring;
        }
        if (str != null) {
            String strSubstring3 = str.substring(0, iLastIndexOf$default3);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring3;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static boolean LJ(Spanned spanned, Class cls) {
        boolean z = false;
        Object[] spans = spanned.getSpans(0, spanned.length(), cls);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(0, length, clazz)");
        if (spans.length == 0) {
            z = true;
        }
        return !z;
    }

    public static Object LJIIIIZZ(MarkdownConfigManager markdownConfigManager, Function0 function0) {
        Object objInvoke;
        if (markdownConfigManager.LIZIZ().removeSynchronized()) {
            return function0.invoke();
        }
        synchronized (MarkwonContent.LJIIJJI) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    public static MarkwonContent LJII(MarkdownConfigManager markdownConfigManager, String content) {
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(content, "content");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        MarkdownService.Companion.getClass();
        Application application = MarkdownService.Companion.LIZJ;
        MarkwonStruct markwonStructLIZ = null;
        if (application != null) {
            markwonStructLIZ = C2299641Et5.LIZ(application, markdownConfigManager, null, new CustomMarkDownInfo(C0XN2.LIZ(12), null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2, null), null);
        }
        return new MarkwonContent(spannableStringBuilder, false, false, false, null, markwonStructLIZ, null, null);
    }

    @Deprecated(message = "尽量使用不包含TextView的同名类")
    public static MarkwonContent LIZIZ(final IMarkdownTextView iMarkdownTextView, final MarkdownConfigManager markdownConfigManager, final String content, final boolean z, final CustomMarkDownInfo customMarkDownInfo, final Map map) {
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return (MarkwonContent) LJIIIIZZ(markdownConfigManager, new Function0<MarkwonContent>() { // from class: com.larus.business.markdown.impl.markwon.MarkwonContent$Companion$create$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.larus.business.markdown.impl.markwon.MarkwonContent invoke() {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.larus.business.markdown.impl.markwon.MarkwonContent$Companion$create$1.invoke():java.lang.Object");
            }
        });
    }

    public static Node LIZLLL(final IMarkwonStruct iMarkwonStruct, final boolean z, final Context context, final MarkdownConfigManager markdownConfigManager, final CustomMarkDownInfo customMarkDownInfo, final String content, final Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(content, "content");
        return (Node) LJIIIIZZ(markdownConfigManager, new Function0<Node>() { // from class: com.larus.business.markdown.impl.markwon.MarkwonContent$Companion$createNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Node invoke() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                IMarkwonStruct iMarkwonStructLIZIZ = iMarkwonStruct;
                if (iMarkwonStructLIZIZ == null) {
                    if (z) {
                        Context context2 = context;
                        MarkdownConfigManager markdownConfigManager2 = markdownConfigManager;
                        CustomMarkDownInfo customMarkDownInfo2 = customMarkDownInfo;
                        if (customMarkDownInfo2 == null) {
                            customMarkDownInfo2 = new CustomMarkDownInfo(0, null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null);
                        }
                        iMarkwonStructLIZIZ = C2299641Et5.LIZ(context2, markdownConfigManager2, null, customMarkDownInfo2, null);
                    } else {
                        Context context3 = context;
                        MarkdownConfigManager markdownConfigManager3 = markdownConfigManager;
                        CustomMarkDownInfo customMarkDownInfo3 = customMarkDownInfo;
                        if (customMarkDownInfo3 == null) {
                            customMarkDownInfo3 = new CustomMarkDownInfo(0, null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null);
                        }
                        iMarkwonStructLIZIZ = C2299641Et5.LIZIZ(context3, markdownConfigManager3, null, customMarkDownInfo3, null);
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strLJI = C2300121Etr.LJI(content);
                if (markdownConfigManager.LIZ().LIZIZ && !z) {
                    strLJI = C2300121Etr.LJFF(strLJI);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                Node nodeLIZ = iMarkwonStructLIZIZ.getMarkwon().LIZ(strLJI);
                Intrinsics.checkNotNullExpressionValue(nodeLIZ, "lmd.markwon.parse(optLatexInLineContent)");
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                if (!z) {
                    markdownConfigManager.LIZ().LIZIZ(nodeLIZ);
                }
                Function1<MarkwonPerformance, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(new MarkwonPerformance(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), null, 4));
                }
                return nodeLIZ;
            }
        });
    }

    public static MarkwonContent LIZ(final IMarkwonStruct iMarkwonStruct, final boolean z, final Context context, final MarkdownConfigManager markdownConfigManager, final int i, final CustomMarkDownInfo customMarkDownInfo, final Map map, final String content, final CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return (MarkwonContent) LJIIIIZZ(markdownConfigManager, new Function0<MarkwonContent>() { // from class: com.larus.business.markdown.impl.markwon.MarkwonContent$Companion$create$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MarkwonContent invoke() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                IMarkwonStruct iMarkwonStructLIZIZ = iMarkwonStruct;
                if (iMarkwonStructLIZIZ == null) {
                    if (z) {
                        iMarkwonStructLIZIZ = C2299641Et5.LIZ(context, markdownConfigManager, Integer.valueOf(i), customMarkDownInfo, map);
                    } else {
                        iMarkwonStructLIZIZ = C2299641Et5.LIZIZ(context, markdownConfigManager, Integer.valueOf(i), customMarkDownInfo, map);
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C2327301Fwb.LJI = false;
                Context context2 = context;
                int i2 = i;
                Rect rect = (Rect) markdownConfigManager.LJFF.getValue();
                if (i2 <= 0 || i2 == Integer.MAX_VALUE) {
                    i2 = context2.getResources().getDisplayMetrics().widthPixels;
                }
                rect.set(0, 0, i2, (i2 * 2) / 3);
                String strLJI = C2300121Etr.LJI(content);
                if (markdownConfigManager.LIZ().LIZIZ && !z) {
                    strLJI = C2300121Etr.LJFF(strLJI);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                Node nodeLIZ = iMarkwonStructLIZIZ.getMarkwon().LIZ(strLJI);
                Intrinsics.checkNotNullExpressionValue(nodeLIZ, "lmd.markwon.parse(optLatexInLineContent)");
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                if (!z) {
                    markdownConfigManager.LIZ().LIZIZ(nodeLIZ);
                }
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C2299111EsE c2299111EsELIZJ = iMarkwonStructLIZIZ.getMarkwon().LIZJ(nodeLIZ, charSequence, new InterfaceC500790Jdi() { // from class: X.0Jdh
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC500790Jdi
                    public final void LIZ(HashMap<String, Integer> map2) {
                        objectRef.element = map2;
                    }
                });
                Intrinsics.checkNotNull(c2299111EsELIZJ, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
                return new MarkwonContent(c2299111EsELIZJ, C2300121Etr.LJ(c2299111EsELIZJ, C2299011Es4.class), C2327301Fwb.LJI, C2300121Etr.LJ(c2299111EsELIZJ, C2297581Epl.class), nodeLIZ, iMarkwonStructLIZIZ, new MarkwonPerformance(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5)), (HashMap) objectRef.element);
            }
        });
    }

    public static MarkwonContent LIZJ(final MarkdownConfigManager markdownConfigManager, final IMarkwonStruct iMarkwonStruct, final boolean z, final Context context, final int i, final CustomMarkDownInfo customMarkDownInfo, final Map map, final Node node, final CharSequence charSequence, final Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return (MarkwonContent) LJIIIIZZ(markdownConfigManager, new Function0<MarkwonContent>() { // from class: com.larus.business.markdown.impl.markwon.MarkwonContent$Companion$createFromNode$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MarkwonContent invoke() {
                IMarkwonStruct iMarkwonStructLIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!markdownConfigManager.LIZIZ().getMarkdownStructRenderCache() || (iMarkwonStructLIZIZ = iMarkwonStruct) == null) {
                    if (z) {
                        iMarkwonStructLIZIZ = C2299641Et5.LIZ(context, markdownConfigManager, Integer.valueOf(i), customMarkDownInfo, map);
                    } else {
                        iMarkwonStructLIZIZ = C2299641Et5.LIZIZ(context, markdownConfigManager, Integer.valueOf(i), customMarkDownInfo, map);
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C2327301Fwb.LJI = false;
                Context context2 = context;
                int i2 = i;
                Rect rect = (Rect) markdownConfigManager.LJFF.getValue();
                if (i2 <= 0 || i2 == Integer.MAX_VALUE) {
                    i2 = context2.getResources().getDisplayMetrics().widthPixels;
                }
                rect.set(0, 0, i2, (i2 * 2) / 3);
                if (!z) {
                    markdownConfigManager.LIZ().LIZIZ(node);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C2299111EsE c2299111EsELIZJ = iMarkwonStructLIZIZ.getMarkwon().LIZJ(node, charSequence, new InterfaceC500790Jdi() { // from class: X.0Jdj
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC500790Jdi
                    public final void LIZ(HashMap<String, Integer> map2) {
                        objectRef.element = map2;
                    }
                });
                Intrinsics.checkNotNull(c2299111EsELIZJ, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                Function1<MarkwonPerformance, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(new MarkwonPerformance(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), null, Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), 2));
                }
                return new MarkwonContent(c2299111EsELIZJ, C2300121Etr.LJ(c2299111EsELIZJ, C2299011Es4.class), C2327301Fwb.LJI, C2300121Etr.LJ(c2299111EsELIZJ, C2297581Epl.class), node, iMarkwonStructLIZIZ, null, (HashMap) objectRef.element);
            }
        });
    }
}
