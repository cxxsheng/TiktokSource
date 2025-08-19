package X;

import android.util.Xml;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: X.1Fw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326981Fw5 {
    public final C2327031FwA LIZ = new C2327031FwA();
    public final List<InterfaceC2327041FwB> LIZIZ = new ArrayList();
    public final List<InterfaceC2327061FwD> LIZJ = new ArrayList();

    public C2326981Fw5() {
        LIZ();
    }

    public final void LIZ() {
        if (this.LIZIZ.isEmpty()) {
            this.LIZIZ.add(new C2327011Fw8());
            this.LIZIZ.add(new C2327021Fw9());
            this.LIZIZ.add(new C2326991Fw6());
            this.LIZIZ.add(new C2327001Fw7());
        }
        if (this.LIZJ.isEmpty()) {
            this.LIZJ.add(new InterfaceC2327061FwD() { // from class: X.1Fw4
                @Override // X.InterfaceC2327061FwD
                public final List<C2237811CbY> parse(String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    for (String str : StringsKt__StringsKt.split$default((CharSequence) source, new String[]{"**"}, false, 0, 6, (Object) null)) {
                        int i2 = i + 1;
                        if (i > 0) {
                            arrayList.add(new C2237811CbY(1, ""));
                        }
                        if (str.length() != 0) {
                            int i3 = 0;
                            for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"**"}, false, 0, 6, (Object) null)) {
                                int i4 = i3 + 1;
                                if (i3 > 0) {
                                    arrayList.add(new C2237811CbY(1, ""));
                                }
                                if (str2.length() != 0) {
                                    arrayList.add(new C2237811CbY(0, str2));
                                }
                                i3 = i4;
                            }
                        }
                        i = i2;
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC2327061FwD
                public final List LIZ(String lineText, List list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(lineText, "lineText");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    int length = 0;
                    while (true) {
                        int i = -1;
                        while (it.hasNext()) {
                            C2237811CbY c2237811CbY = (C2237811CbY) it.next();
                            int i2 = c2237811CbY.LIZ;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    continue;
                                } else if (i == -1) {
                                    i = length;
                                }
                            } else {
                                length += c2237811CbY.LIZIZ.length();
                            }
                        }
                        return arrayList;
                        C2326621FvV c2326621FvV = new C2326621FvV() { // from class: X.1Fvw
                        };
                        c2326621FvV.LIZ = i;
                        c2326621FvV.LIZIZ = length;
                        arrayList.add(c2326621FvV);
                    }
                }
            });
            this.LIZJ.add(new InterfaceC2327061FwD() { // from class: X.1Fw3
                @Override // X.InterfaceC2327061FwD
                public final List<C2237811CbY> parse(String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    for (String str : StringsKt__StringsKt.split$default((CharSequence) source, new String[]{"<search>"}, false, 0, 6, (Object) null)) {
                        int i2 = i + 1;
                        if (i > 0) {
                            arrayList.add(new C2237811CbY(2, ""));
                        }
                        if (str.length() != 0) {
                            int i3 = 0;
                            for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"</search>"}, false, 0, 6, (Object) null)) {
                                int i4 = i3 + 1;
                                if (i3 > 0) {
                                    arrayList.add(new C2237811CbY(2, ""));
                                }
                                if (str2.length() != 0) {
                                    arrayList.add(new C2237811CbY(0, str2));
                                }
                                i3 = i4;
                            }
                        }
                        i = i2;
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC2327061FwD
                public final List LIZ(String lineText, List list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(lineText, "lineText");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    int length = 0;
                    while (true) {
                        int i = -1;
                        while (it.hasNext()) {
                            C2237811CbY c2237811CbY = (C2237811CbY) it.next();
                            int i2 = c2237811CbY.LIZ;
                            if (i2 != 0) {
                                if (i2 != 2) {
                                    continue;
                                } else if (i == -1) {
                                    i = length;
                                }
                            } else {
                                length += c2237811CbY.LIZIZ.length();
                            }
                        }
                        return arrayList;
                        String strSubstring = lineText.substring(i, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        C2326661FvZ c2326661FvZ = new C2326661FvZ(strSubstring);
                        c2326661FvZ.LIZ = i;
                        c2326661FvZ.LIZIZ = length;
                        arrayList.add(c2326661FvZ);
                    }
                }
            });
            this.LIZJ.add(new InterfaceC2327061FwD() { // from class: X.1Fw1
                public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("<text((\\s+(.+?)=\"(.+?)\")*)>(.*?)</text>");

                @Override // X.InterfaceC2327061FwD
                public final List<C2237811CbY> parse(String source) throws SAXException {
                    Matcher matcher;
                    boolean z;
                    Intrinsics.checkNotNullParameter(source, "source");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse ");
                    sb.append(source);
                    C2324781FsX.LIZ("TextStyleInLineParser", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    try {
                        matcher = LIZ.matcher(source);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lab.par.tex31", "pa", "java/lang/Exception", ProfileManager.VERSION);
                        matcher = null;
                    }
                    int i = 0;
                    while (true) {
                        if (matcher != null && matcher.find()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            break;
                        }
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        if (iStart > i) {
                            String strSubstring = source.substring(i, iStart);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("append pretext: ");
                            sb2.append(strSubstring);
                            C2324781FsX.LIZ("TextStyleInLineParser", StringBuilderCache.release(sb2));
                            arrayList.add(new C2237811CbY(0, strSubstring));
                        }
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(matcher.groupCount());
                        if (strGroup2 == null) {
                            strGroup2 = "";
                        }
                        final JSONObject jSONObject = new JSONObject();
                        try {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("<text");
                            sb3.append(strGroup);
                            sb3.append("/>");
                            Xml.parse(StringBuilderCache.release(sb3), new DefaultHandler() { // from class: X.1Fxn
                                @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
                                public final void startElement(String str, String str2, String str3, Attributes attributes) throws JSONException {
                                    if (attributes != null) {
                                        JSONObject jSONObject2 = jSONObject;
                                        int length = attributes.getLength();
                                        for (int i2 = 0; i2 < length; i2++) {
                                            String qName = attributes.getQName(i2);
                                            String value = attributes.getValue(i2);
                                            if (qName != null && value != null) {
                                                jSONObject2.put(qName, value);
                                            }
                                        }
                                    }
                                }
                            });
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ass1.lab.par.tex31", "pa", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2);
                        }
                        C2324781FsX.LIZ("TextStyleInLineParser", "parse text-tag param: " + strGroup + " content: " + strGroup2);
                        arrayList.add(new C2237811CbY(3, ""));
                        arrayList.add(new C2237811CbY(0, strGroup2));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        arrayList.add(new C2237811CbY(3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        i = iEnd;
                    }
                    if (i < source.length()) {
                        String strSubstring2 = source.substring(i, source.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        arrayList.add(new C2237811CbY(0, strSubstring2));
                        C2324781FsX.LIZ("TextStyleInLineParser", "parse last text-tag lastIndex: " + i + " sourceLength: " + source.length());
                    }
                    return arrayList;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[PHI: r7
                  0x0046: PHI (r7v5 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String) binds: [B:16:0x0044, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0094 A[PHI: r7
                  0x0094: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String), (r7v5 java.lang.String) binds: [B:16:0x0044, B:18:0x004c, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0099 A[PHI: r1 r7
                  0x0099: PHI (r1v2 int) = (r1v1 int), (r1v6 int) binds: [B:27:0x0096, B:23:0x005e] A[DONT_GENERATE, DONT_INLINE]
                  0x0099: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:27:0x0096, B:23:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC2327061FwD
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.List LIZ(java.lang.String r11, java.util.List r12) {
                    /*
                        r10 = this;
                        java.lang.String r0 = "list"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r0 = "lineText"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r5.<init>()
                        java.util.Iterator r9 = r12.iterator()
                        r6 = -1
                        r4 = -1
                        r3 = 0
                    L16:
                        boolean r0 = r9.hasNext()
                        if (r0 == 0) goto La4
                        java.lang.Object r2 = r9.next()
                        X.1CbY r2 = (X.C2237811CbY) r2
                        int r1 = r2.LIZ
                        if (r1 == 0) goto L9b
                        r0 = 3
                        if (r1 != r0) goto L16
                        if (r4 != r6) goto L2d
                        r4 = r3
                        goto L16
                    L2d:
                        java.lang.String r8 = r2.LIZIZ
                        java.lang.String r0 = "data"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        org.json.JSONObject r2 = X.C20665315my.LIZIZ(r8)
                        if (r2 == 0) goto L42
                        java.lang.String r0 = "font-color"
                        java.lang.String r7 = r2.optString(r0)
                        if (r7 != 0) goto L46
                    L42:
                        java.lang.String r7 = "#161823"
                        if (r2 == 0) goto L94
                    L46:
                        java.lang.String r0 = "font-size"
                        java.lang.String r0 = r2.optString(r0)
                        if (r0 == 0) goto L94
                        java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                        if (r0 == 0) goto L94
                        int r1 = r0.intValue()
                    L58:
                        java.lang.String r0 = "bold"
                        java.lang.String r0 = r2.optString(r0)
                        if (r0 == 0) goto L99
                        boolean r0 = java.lang.Boolean.parseBoolean(r0)
                    L64:
                        X.1Fvm r2 = new X.1Fvm
                        r2.<init>(r7, r1, r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "parse content: "
                        r1.append(r0)
                        r1.append(r8)
                        java.lang.String r0 = " data: "
                        r1.append(r0)
                        r1.append(r2)
                        r0 = 32
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "TextStyleInLine"
                        X.C2324781FsX.LIZ(r0, r1)
                        r2.LIZ = r4
                        r2.LIZIZ = r3
                        r5.add(r2)
                        r4 = -1
                        goto L16
                    L94:
                        r1 = 14
                        if (r2 == 0) goto L99
                        goto L58
                    L99:
                        r0 = 0
                        goto L64
                    L9b:
                        java.lang.String r0 = r2.LIZIZ
                        int r0 = r0.length()
                        int r3 = r3 + r0
                        goto L16
                    La4:
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2326941Fw1.LIZ(java.lang.String, java.util.List):java.util.List");
                }
            });
            this.LIZJ.add(new InterfaceC2327061FwD() { // from class: X.1Fw2
                public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\!\\[(.*?)\\]\\((.*?)\\)");

                @Override // X.InterfaceC2327061FwD
                public final List<C2237811CbY> parse(String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse ");
                    sb.append(source);
                    C2324781FsX.LIZ("ImageInLineParser", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    Matcher matcher = LIZ.matcher(source);
                    int i = 0;
                    while (matcher.find()) {
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        if (iStart > i) {
                            String strSubstring = source.substring(i, iStart);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("append preimage: ");
                            sb2.append(strSubstring);
                            C2324781FsX.LIZ("ImageInLineParser", StringBuilderCache.release(sb2));
                            arrayList.add(new C2237811CbY(0, strSubstring));
                        }
                        String strGroup = matcher.group(2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parse image-tag url: ");
                        sb3.append(strGroup);
                        C2324781FsX.LIZ("ImageInLineParser", StringBuilderCache.release(sb3));
                        arrayList.add(new C2237811CbY(4, ""));
                        arrayList.add(new C2237811CbY(0, "\u200b"));
                        if (strGroup == null) {
                            strGroup = "";
                        }
                        arrayList.add(new C2237811CbY(4, strGroup));
                        i = iEnd;
                    }
                    if (i < source.length()) {
                        String strSubstring2 = source.substring(i, source.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        arrayList.add(new C2237811CbY(0, strSubstring2));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("parse last image-tag lastIndex: ");
                        sb4.append(i);
                        sb4.append(" sourceLength: ");
                        sb4.append(source.length());
                        C2324781FsX.LIZ("ImageInLineParser", StringBuilderCache.release(sb4));
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC2327061FwD
                public final List LIZ(String lineText, List list) {
                    C2237811CbY c2237811CbY;
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(lineText, "lineText");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    int length = 0;
                    while (true) {
                        int i = -1;
                        while (it.hasNext()) {
                            c2237811CbY = (C2237811CbY) it.next();
                            int i2 = c2237811CbY.LIZ;
                            if (i2 != 0) {
                                if (i2 != 4) {
                                    continue;
                                } else if (i == -1) {
                                    i = length;
                                }
                            } else {
                                length += c2237811CbY.LIZIZ.length();
                            }
                        }
                        return arrayList;
                        String data = c2237811CbY.LIZIZ;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C2326801Fvn c2326801Fvn = new C2326801Fvn(data);
                        c2326801Fvn.LIZ = i;
                        c2326801Fvn.LIZIZ = length;
                        arrayList.add(c2326801Fvn);
                    }
                }
            });
        }
    }

    public final List<InterfaceC2326071Fuc> LIZIZ(String source) {
        Pair<C19521211Ix, InterfaceC2327051FwC> pairLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        LIZ();
        ArrayList arrayList = new ArrayList();
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.lines(source));
        int size = mutableList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (StringsKt__StringsKt.trim((CharSequence) mutableList.get(size)).toString().length() != 0) {
                    break;
                }
                mutableList.remove(size);
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        for (String str : mutableList) {
            C2324781FsX.LIZ("LabelParser", str);
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    InterfaceC2327041FwB interfaceC2327041FwB = (InterfaceC2327041FwB) it.next();
                    if (interfaceC2327041FwB.match(str)) {
                        pairLIZ = interfaceC2327041FwB.LIZ(str);
                        break;
                    }
                } else {
                    pairLIZ = this.LIZ.LIZ(str);
                    break;
                }
            }
            InterfaceC2327051FwC second = pairLIZ.getSecond();
            String str2 = pairLIZ.getFirst().LIZ;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new C2237811CbY(0, str2));
            Iterator it2 = ((ArrayList) this.LIZJ).iterator();
            while (it2.hasNext()) {
                InterfaceC2327061FwD interfaceC2327061FwD = (InterfaceC2327061FwD) it2.next();
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    C2237811CbY c2237811CbY = (C2237811CbY) it3.next();
                    if (c2237811CbY.LIZ == 0) {
                        arrayList4.addAll(interfaceC2327061FwD.parse(c2237811CbY.LIZIZ));
                    } else {
                        arrayList4.add(c2237811CbY);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList4);
            }
            StringBuilder sb = new StringBuilder();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                C2237811CbY c2237811CbY2 = (C2237811CbY) it4.next();
                if (c2237811CbY2.LIZ == 0) {
                    sb.append(c2237811CbY2.LIZIZ);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Iterator it5 = ((ArrayList) this.LIZJ).iterator();
            while (it5.hasNext()) {
                arrayList2.addAll(((InterfaceC2327061FwD) it5.next()).LIZ(string, arrayList3));
            }
            Pair pair = new Pair(string, arrayList2);
            arrayList.add(second.LIZIZ((String) pair.getFirst(), pairLIZ.getFirst().LIZIZ, (List) pair.getSecond()));
        }
        return arrayList;
    }
}
