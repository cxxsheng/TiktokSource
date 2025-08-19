package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.Music;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IID, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IID {
    public final Music LIZ;
    public final Pattern LIZIZ;
    public final Pattern LIZJ;
    public ArrayList<C1362550lS6> LIZLLL;

    public C0IID() {
        this(0);
    }

    public C0IID(int i) {
        this.LIZ = null;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[\\d{1,2}:\\d{1,2}([\\.:]\\d{1,3})?\\]");
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\<\\d*,\\d*,\\d*\\>");
        this.LIZLLL = new ArrayList<>();
    }

    public final C0IID LIZ(String str) throws IOException, NumberFormatException {
        if (str == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[(offset):[^\\]]+\\]");
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                Matcher matcherLIZJ = C0IIE.LIZJ(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, line);
                while (matcherLIZJ != null && matcherLIZJ.find()) {
                    String strGroup = matcherLIZJ.group();
                    Intrinsics.checkNotNull(strGroup);
                    String strSubstring = strGroup.substring(1, 7);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Intrinsics.areEqual(strSubstring, "offset");
                }
                String string = StringsKt__StringsKt.trim((CharSequence) LJI(line)).toString();
                if (string.length() > 0) {
                    LIZIZ(string);
                }
            }
            bufferedReader.close();
            return this;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla12.lyr.lyr2", "girfii", "java/io/IOException", ProfileManager.VERSION);
            Music music = this.LIZ;
            if (music == null) {
                return null;
            }
            C2194691AoC.LIZLLL(C2195091Aoq.LIZ(3, music, "Irc lyric error"));
            return null;
        }
    }

    public final C0IID LIZJ(String str) throws JSONException, IOException {
        if (str == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                String string = StringsKt__StringsKt.trim((CharSequence) line).toString();
                if (string.length() > 0) {
                    LIZLLL(string);
                }
            }
            bufferedReader.close();
            return this;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla12.lyr.lyr2", "gjfii", "java/io/IOException", ProfileManager.VERSION);
            Music music = this.LIZ;
            if (music == null) {
                return null;
            }
            C2194691AoC.LIZLLL(C2195091Aoq.LIZ(1, music, "json lyric error (file reader IO exception)"));
            return null;
        }
    }

    public final C0IID LJ(String str) throws IOException {
        if (str == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                String string = StringsKt__StringsKt.trim((CharSequence) line).toString();
                if (string.length() > 0) {
                    LJFF(string);
                }
            }
            bufferedReader.close();
            return this;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla12.lyr.lyr2", "gkrfii", "java/io/IOException", ProfileManager.VERSION);
            Music music = this.LIZ;
            if (music == null) {
                return null;
            }
            C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2, music, "krc lyric error"));
            return null;
        }
    }

    public final void LIZLLL(String str) throws JSONException {
        Music music;
        long j;
        Music music2;
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.has("text") && jSONObject.has("timeId")) {
                    ArrayList<C1362550lS6> arrayList = this.LIZLLL;
                    String strOptString = jSONObject.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    C1362550lS6 c1362550lS6 = new C1362550lS6(strOptString);
                    String strOptString2 = jSONObject.optString("timeId");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    try {
                        j = (long) (Float.parseFloat(StringsKt__StringsKt.trim((CharSequence) strOptString2).toString()) * 1000);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.lyr.lyr2", "gjtioflin1", "java/lang/Throwable", ProfileManager.VERSION);
                        j = -1;
                    }
                    c1362550lS6.LIZIZ = j;
                    arrayList.add(c1362550lS6);
                    if (((C1362550lS6) CollectionsKt___CollectionsKt.last((List) this.LIZLLL)).LIZIZ < 0 && (music2 = this.LIZ) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Json lyric line (");
                        sb.append(str);
                        sb.append(") has an illegal timestamp");
                        C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2101103, music2, StringBuilderCache.release(sb)));
                    }
                } else if (!jSONObject.has("timeId") && (music = this.LIZ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Json lyric line (");
                    sb2.append(str);
                    sb2.append(") has no timestamp");
                    C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2101101, music, StringBuilderCache.release(sb2)));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla12.lyr.lyr2", "gjlyrtitag1", "org/json/JSONException", ProfileManager.VERSION);
            Music music3 = this.LIZ;
            if (music3 != null) {
                C2194691AoC.LIZLLL(C2195091Aoq.LIZ(1, music3, "json lyric error (json parsing failure)"));
            }
        }
    }

    public final String LJI(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"]"}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            String strRelease = (String) listSplit$default.get(i);
            if (i == listSplit$default.size() - 1) {
                if (StringsKt__StringsJVMKt.endsWith$default(strRelease, "]", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(']');
                    strRelease = StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(']');
                strRelease = StringBuilderCache.release(sb2);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strRelease, "]", false, 2, null)) {
                Pattern mIrcTimePattern = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(mIrcTimePattern, "mIrcTimePattern");
                Matcher matcherLIZJ = C0IIE.LIZJ(mIrcTimePattern, strRelease);
                if (matcherLIZJ != null && matcherLIZJ.find()) {
                    stringBuffer.append(strRelease);
                } else {
                    return "";
                }
            } else {
                stringBuffer.append(strRelease);
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IID.LIZIZ(java.lang.String):void");
    }

    public final void LJFF(String str) {
        boolean z;
        String string;
        long jLongValue;
        Music music;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "[", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "]", false, 2, (Object) null)) {
            z = true;
            String str2 = (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"]"}, false, 0, 6, (Object) null).get(0);
            if (!TextUtils.isEmpty(str2) && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
                String str3 = (String) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).get(0);
                if (!TextUtils.isEmpty(str3) && str3.length() > 1) {
                    int length = str3.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (str3.charAt(i) == '[') {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    String strSubstring = str3.substring(i + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strSubstring);
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    string = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, "]", 0, false, 6, (Object) null) + 1, str.length());
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                } else {
                    Music music2 = this.LIZ;
                    if (music2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Krc lyric line (");
                        sb.append(str);
                        sb.append(") has an illegal timestamp");
                        C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2101103, music2, StringBuilderCache.release(sb)));
                    }
                }
            } else {
                Music music3 = this.LIZ;
                if (music3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Krc lyric line (");
                    sb2.append(str);
                    sb2.append(") has no timestamp");
                    C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2101101, music3, StringBuilderCache.release(sb2)));
                }
            }
            jLongValue = 0;
            string = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, "]", 0, false, 6, (Object) null) + 1, str.length());
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        } else {
            z = true;
            Music music4 = this.LIZ;
            if (music4 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Krc lyric line (");
                sb3.append(str);
                sb3.append(") has no timestamp");
                C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2101101, music4, StringBuilderCache.release(sb3)));
            }
            string = str;
            jLongValue = 0;
        }
        while (true) {
            Pattern mKrcTimePattern = this.LIZJ;
            Intrinsics.checkNotNullExpressionValue(mKrcTimePattern, "mKrcTimePattern");
            Matcher matcherLIZJ = C0IIE.LIZJ(mKrcTimePattern, string);
            if (matcherLIZJ == null || matcherLIZJ.find() != z) {
                break;
            } else {
                string = StringsKt__StringsKt.removeRange((CharSequence) string, matcherLIZJ.start(), matcherLIZJ.end()).toString();
            }
        }
        ArrayList<C1362550lS6> arrayList = this.LIZLLL;
        C1362550lS6 c1362550lS6 = new C1362550lS6(string);
        c1362550lS6.LIZIZ = jLongValue;
        arrayList.add(c1362550lS6);
        if (jLongValue < 0 && (music = this.LIZ) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Krc lyric line (");
            sb4.append(str);
            sb4.append(") has an illegal timestamp");
            C2194691AoC.LIZLLL(C2195091Aoq.LIZ(2101103, music, StringBuilderCache.release(sb4)));
        }
    }
}
