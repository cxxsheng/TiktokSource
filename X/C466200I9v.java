package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0I9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466200I9v {
    public InterfaceC466680IBr LIZ;
    public volatile boolean LIZIZ;
    public final InterfaceC466660IBp LIZLLL;
    public C437960Gzf LJI;
    public int LIZJ = 36;
    public final Map<String, String> LJ = new ConcurrentHashMap();
    public final Map<String, String> LJFF = new ConcurrentHashMap();

    public C466200I9v(InterfaceC466660IBp interfaceC466660IBp) {
        this.LIZLLL = interfaceC466660IBp;
    }

    public static void LIZJ(Map map, boolean z, Map map2) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (entry != null) {
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (!z || !map2.containsKey(str))) {
                                map2.put(str, str2);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.ApiParamsUtil", "copyMap", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final String LIZ(Context context, StringBuilder sb, boolean z, Level level) {
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return string;
        }
        Uri uri = Uri.parse(string);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.LIZJ);
        LIZIZ(context, z, linkedHashMap, level);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!queryParameterNames.contains(str) && !TextUtils.isEmpty(str2)) {
                builderBuildUpon.appendQueryParameter(str, (String) entry.getValue());
            }
        }
        sb.delete(0, sb.length());
        sb.append(builderBuildUpon.build().toString());
        this.LIZJ = linkedHashMap.size();
        return sb.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(63:5|(1:7)|8|(3:268|9|(1:11))|(1:15)|16|(1:19)|20|(1:22)|(1:24)(44:(1:141)|(33:(0)|(1:79)|80|(5:83|(1:85)(1:108)|86|(1:88)(1:107)|(1:91))|92|(1:94)|95|(1:98)|99|(1:101)|102|(1:104)(1:106)|105|266|142|(1:146)|147|150|(2:152|(1:154))(2:159|(1:161))|155|(1:157)|158|270|162|(1:164)(4:165|(1:167)|168|(1:172))|173|176|(3:178|(5:180|(1:182)|(2:254|(2:256|(1:259)))|260|261)|(12:184|(1:186)|187|(1:189)|190|(1:192)|193|(1:195)|196|(1:198)|199|(2:201|(1:203))))(4:(2:231|(1:233))|(0)|260|261)|204|(6:(4:209|(1:211)|212|(2:218|(2:219|(1:272)(2:221|(2:273|223)(1:229))))(0))(0)|224|(3:226|455|240)|244|(1:246)|(3:262|248|(1:250)))|(0)|260|261)(1:60)|61|(1:63)|64|(1:66)|67|(1:69)|70|(1:72)|73|(1:75)|(2:77|79)|80|(5:83|(0)(0)|86|(0)(0)|(1:91))|92|(0)|95|(1:98)|99|(0)|102|(0)(0)|105|266|142|(2:144|146)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261)|25|(2:27|(1:29))(2:134|(2:136|(1:138))(1:139))|30|(1:32)|33|(1:35)(2:130|(1:132)(47:133|37|(1:39)(46:126|(1:128)|129|42|(1:44)(2:122|(1:124)(1:125))|45|(1:47)(40:119|(1:121)|50|(1:52)(2:115|(1:117)(1:118))|53|(1:55)(2:111|(1:113)(1:114))|56|(2:58|(10:61|(0)|64|(0)|67|(0)|70|(0)|73|(0)))(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261)|(1:49)|50|(0)(0)|53|(0)(0)|56|(0)(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261)|(1:41)(1:129)|42|(0)(0)|45|(0)(0)|(0)|50|(0)(0)|53|(0)(0)|56|(0)(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261))|36|37|(0)(0)|(0)(0)|42|(0)(0)|45|(0)(0)|(0)|50|(0)(0)|53|(0)(0)|56|(0)(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261) */
    /* JADX WARN: Can't wrap try/catch for region: R(65:5|(1:7)|8|268|9|(1:11)|(1:15)|16|(1:19)|20|(1:22)|(1:24)(44:(1:141)|(33:(0)|(1:79)|80|(5:83|(1:85)(1:108)|86|(1:88)(1:107)|(1:91))|92|(1:94)|95|(1:98)|99|(1:101)|102|(1:104)(1:106)|105|266|142|(1:146)|147|150|(2:152|(1:154))(2:159|(1:161))|155|(1:157)|158|270|162|(1:164)(4:165|(1:167)|168|(1:172))|173|176|(3:178|(5:180|(1:182)|(2:254|(2:256|(1:259)))|260|261)|(12:184|(1:186)|187|(1:189)|190|(1:192)|193|(1:195)|196|(1:198)|199|(2:201|(1:203))))(4:(2:231|(1:233))|(0)|260|261)|204|(6:(4:209|(1:211)|212|(2:218|(2:219|(1:272)(2:221|(2:273|223)(1:229))))(0))(0)|224|(3:226|455|240)|244|(1:246)|(3:262|248|(1:250)))|(0)|260|261)(1:60)|61|(1:63)|64|(1:66)|67|(1:69)|70|(1:72)|73|(1:75)|(2:77|79)|80|(5:83|(0)(0)|86|(0)(0)|(1:91))|92|(0)|95|(1:98)|99|(0)|102|(0)(0)|105|266|142|(2:144|146)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261)|25|(2:27|(1:29))(2:134|(2:136|(1:138))(1:139))|30|(1:32)|33|(1:35)(2:130|(1:132)(47:133|37|(1:39)(46:126|(1:128)|129|42|(1:44)(2:122|(1:124)(1:125))|45|(1:47)(40:119|(1:121)|50|(1:52)(2:115|(1:117)(1:118))|53|(1:55)(2:111|(1:113)(1:114))|56|(2:58|(10:61|(0)|64|(0)|67|(0)|70|(0)|73|(0)))(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261)|(1:49)|50|(0)(0)|53|(0)(0)|56|(0)(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261)|(1:41)(1:129)|42|(0)(0)|45|(0)(0)|(0)|50|(0)(0)|53|(0)(0)|56|(0)(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261))|36|37|(0)(0)|(0)(0)|42|(0)(0)|45|(0)(0)|(0)|50|(0)(0)|53|(0)(0)|56|(0)(0)|(0)|80|(0)|92|(0)|95|(0)|99|(0)|102|(0)(0)|105|266|142|(0)|147|150|(0)(0)|155|(0)|158|270|162|(0)(0)|173|176|(0)(0)|204|(0)|(0)|260|261) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02e4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02e5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.bdinstall.ApiParamsUtil", "appendParamsToMap", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0371, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0372, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.bdinstall.ApiParamsUtil", "appendParamsToMap", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C0I9Q.LJ(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x046a, code lost:
    
        if (android.text.TextUtils.isEmpty(r7.b) == false) goto L184;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d0 A[Catch: Exception -> 0x02e4, TryCatch #2 {Exception -> 0x02e4, blocks: (B:142:0x02cc, B:144:0x02d0, B:146:0x02d8, B:147:0x02dd), top: B:266:0x02cc }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x034a A[Catch: Exception -> 0x0371, TryCatch #4 {Exception -> 0x0371, blocks: (B:162:0x0344, B:173:0x036d, B:165:0x034a, B:167:0x035b, B:168:0x0360, B:170:0x0364, B:172:0x036a), top: B:270:0x0344 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ce A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r0v134, types: [X.0IBS] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r13, boolean r14, java.util.Map r15, com.bytedance.bdinstall.Level r16) {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C466200I9v.LIZIZ(android.content.Context, boolean, java.util.Map, com.bytedance.bdinstall.Level):void");
    }
}
