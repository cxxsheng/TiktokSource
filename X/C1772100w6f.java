package X;

import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772100w6f {
    public static final List<NowSourceType> LIZ;
    public static final List<NowSourceType> LIZIZ;
    public static final List<NowSourceType> LIZJ;
    public static final List<NowSourceType> LIZLLL;

    static {
        NowSourceType[] nowSourceTypeArrValues = NowSourceType.values();
        ArrayList arrayList = new ArrayList();
        for (NowSourceType nowSourceType : nowSourceTypeArrValues) {
            if (nowSourceType.isNormalMoment()) {
                arrayList.add(nowSourceType);
            }
        }
        LIZ = arrayList;
        NowSourceType[] nowSourceTypeArrValues2 = NowSourceType.values();
        ArrayList arrayList2 = new ArrayList();
        for (NowSourceType nowSourceType2 : nowSourceTypeArrValues2) {
            if (nowSourceType2.getFromUpload()) {
                arrayList2.add(nowSourceType2);
            }
        }
        LIZIZ = arrayList2;
        NowSourceType[] nowSourceTypeArrValues3 = NowSourceType.values();
        ArrayList arrayList3 = new ArrayList();
        for (NowSourceType nowSourceType3 : nowSourceTypeArrValues3) {
            if (nowSourceType3.getSupportSetting()) {
                arrayList3.add(nowSourceType3);
            }
        }
        LIZJ = arrayList3;
        NowSourceType[] nowSourceTypeArrValues4 = NowSourceType.values();
        ArrayList arrayList4 = new ArrayList();
        for (NowSourceType nowSourceType4 : nowSourceTypeArrValues4) {
            if (nowSourceType4.isNotes()) {
                arrayList4.add(nowSourceType4);
            }
        }
        LIZLLL = arrayList4;
    }

    public static final String LIZ(C1772090w6e c1772090w6e) {
        Intrinsics.checkNotNullParameter(c1772090w6e, "<this>");
        NowSourceType nowSourceType = c1772090w6e.LIZJ;
        if (nowSourceType != null && C1772110w6g.LIZ[nowSourceType.ordinal()] == 1) {
            return "upload";
        }
        return "shoot";
    }

    public static final String LIZIZ(C1772090w6e c1772090w6e) {
        Intrinsics.checkNotNullParameter(c1772090w6e, "<this>");
        Integer num = c1772090w6e.LIZIZ;
        if (num != null && num.intValue() == 0 && !CollectionsKt___CollectionsKt.contains(LIZLLL, c1772090w6e.LIZJ)) {
            return UGCMonitor.TYPE_VIDEO;
        }
        NowSourceType nowSourceType = c1772090w6e.LIZJ;
        if (nowSourceType == NowSourceType.NotesAudio) {
            return nowSourceType.getContent();
        }
        if (CollectionsKt___CollectionsKt.contains(LIZ, nowSourceType)) {
            return "multi_photo";
        }
        return "";
    }

    public static final String LIZJ(C1772090w6e c1772090w6e) {
        String content;
        Intrinsics.checkNotNullParameter(c1772090w6e, "<this>");
        Integer num = c1772090w6e.LIZIZ;
        if (num != null && num.intValue() == 0 && !CollectionsKt___CollectionsKt.contains(LIZLLL, c1772090w6e.LIZJ)) {
            return UGCMonitor.TYPE_VIDEO;
        }
        NowSourceType nowSourceType = c1772090w6e.LIZJ;
        if (!CollectionsKt___CollectionsKt.contains(LIZ, nowSourceType)) {
            if (CollectionsKt___CollectionsKt.contains(LIZLLL, nowSourceType)) {
                NowSourceType nowSourceType2 = c1772090w6e.LIZJ;
                if (nowSourceType2 != null && (content = nowSourceType2.getContent()) != null) {
                    return content;
                }
            } else {
                return "";
            }
        }
        return UGCMonitor.TYPE_PHOTO;
    }
}
