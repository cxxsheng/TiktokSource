package X;

import com.ss.android.ugc.aweme.comment.model.CommentImageLiveVideoStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036630cyQ {
    public static final Map<String, C1036640cyR> LIZ = new LinkedHashMap();

    public static C1036740cyb LIZ(String str) {
        String str2;
        Integer num;
        String str3;
        String str4;
        long j;
        String str5 = null;
        if (str == null) {
            return null;
        }
        Map<String, C1036640cyR> map = LIZ;
        C1036640cyR c1036640cyR = (C1036640cyR) ((LinkedHashMap) map).get(str);
        map.remove(str);
        if (c1036640cyR != null) {
            str2 = c1036640cyR.LIZ;
            num = c1036640cyR.LIZLLL;
            str3 = c1036640cyR.LJ;
            str4 = c1036640cyR.LJFF;
            long j2 = c1036640cyR.LIZIZ;
            long j3 = c1036640cyR.LIZJ;
            if (Intrinsics.areEqual(c1036640cyR.LIZ, "success") && j2 < j3) {
                j = j3 - j2;
            }
            str5 = c1036640cyR.LJI;
            return new C1036740cyb(str2, num, str3, str4, j, str5);
        }
        str2 = null;
        num = null;
        str3 = null;
        str4 = null;
        j = -1;
        if (c1036640cyR != null) {
            str5 = c1036640cyR.LJI;
        }
        return new C1036740cyb(str2, num, str3, str4, j, str5);
    }

    public static void LIZIZ(String str, CommentImageLiveVideoStruct commentImageLiveVideoStruct) {
        String size;
        if (str == null) {
            return;
        }
        Map<String, C1036640cyR> map = LIZ;
        map.remove(str);
        C1036640cyR c1036640cyR = new C1036640cyR();
        c1036640cyR.LIZIZ = System.currentTimeMillis();
        String duration = null;
        if (commentImageLiveVideoStruct != null) {
            size = commentImageLiveVideoStruct.getSize();
        } else {
            size = null;
        }
        c1036640cyR.LJFF = size;
        if (commentImageLiveVideoStruct != null) {
            duration = commentImageLiveVideoStruct.getDuration();
        }
        c1036640cyR.LJ = duration;
        map.put(str, c1036640cyR);
    }
}
