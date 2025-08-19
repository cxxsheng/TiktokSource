package X;

import com.bytedance.android.livesdk.config.SoloKtvPublishContentConfig;
import com.bytedance.android.livesdk.config.SoloKtvPublishContentsInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660190PoE {
    public static AbstractC660460Pof LIZLLL;
    public static C660250PoK LJ;
    public static final List<SoloKtvPublishContentConfig> LIZ = (List) C668970Q5s.LJJIJIL.getValue(null, C668970Q5s.LIZ[34]);
    public static String LIZIZ = "";
    public static final List<String> LIZJ = new ArrayList();
    public static String LJFF = "";

    public static boolean LIZ(SoloKtvPublishContentConfig soloKtvPublishContentConfig) throws NumberFormatException {
        long j;
        long jCurrentTimeMillis;
        if (soloKtvPublishContentConfig.getStartTime().length() == 0 && soloKtvPublishContentConfig.getEndTime().length() == 0) {
            return true;
        }
        long j2 = 0;
        try {
            j = Long.parseLong(soloKtvPublishContentConfig.getStartTime());
        } catch (Exception e) {
            e = e;
            j = 0;
        }
        try {
            j2 = Long.parseLong(soloKtvPublishContentConfig.getEndTime());
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.uti.vid179", "ishitrulti", "java/lang/Exception", ProfileManager.VERSION);
            jCurrentTimeMillis = System.currentTimeMillis();
            return j + 1 > jCurrentTimeMillis ? false : false;
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        if (j + 1 > jCurrentTimeMillis && jCurrentTimeMillis < j2) {
            return true;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZJ(C660250PoK c660250PoK) {
        String str;
        String str2;
        List<SoloKtvPublishContentConfig> list = LIZ;
        if (list == null) {
            return;
        }
        ((ArrayList) LIZJ).clear();
        for (SoloKtvPublishContentConfig soloKtvPublishContentConfig : list) {
            String type = soloKtvPublishContentConfig.getType();
            String str3 = null;
            switch (type.hashCode()) {
                case 48:
                    if (type.equals("0")) {
                        List<SoloKtvPublishContentsInfo> contents = soloKtvPublishContentConfig.getContents();
                        StringBuilder sb = new StringBuilder();
                        for (SoloKtvPublishContentsInfo soloKtvPublishContentsInfo : contents) {
                            String key = soloKtvPublishContentsInfo.getKey();
                            switch (key.hashCode()) {
                                case 48:
                                    if (key.equals("0")) {
                                        sb.append(soloKtvPublishContentsInfo.getValue());
                                        break;
                                    } else {
                                        break;
                                    }
                                case 49:
                                    if (key.equals(ProfileManager.VERSION)) {
                                        if (c660250PoK != null) {
                                            str2 = c660250PoK.LIZJ;
                                        } else {
                                            str2 = null;
                                        }
                                        sb.append(str2);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 50:
                                    if (key.equals("2")) {
                                        if (c660250PoK != null) {
                                            str = c660250PoK.LIZ;
                                        } else {
                                            str = null;
                                        }
                                        sb.append(str);
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        LIZIZ = string;
                        LIZIZ(soloKtvPublishContentConfig.getChallenges(), c660250PoK);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 49:
                    if (type.equals(ProfileManager.VERSION)) {
                        List<String> condition = soloKtvPublishContentConfig.getCondition();
                        if (c660250PoK != null) {
                            str3 = c660250PoK.LIZIZ;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(condition, str3) || !LIZ(soloKtvPublishContentConfig)) {
                            break;
                        } else {
                            LIZIZ(soloKtvPublishContentConfig.getChallenges(), c660250PoK);
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                case 50:
                    if (type.equals("2")) {
                        List<String> condition2 = soloKtvPublishContentConfig.getCondition();
                        if (c660250PoK != null) {
                            str3 = c660250PoK.LIZ;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(condition2, str3) || !LIZ(soloKtvPublishContentConfig)) {
                            break;
                        } else {
                            LIZIZ(soloKtvPublishContentConfig.getChallenges(), c660250PoK);
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                case 51:
                    if (type.equals("3")) {
                        List<String> condition3 = soloKtvPublishContentConfig.getCondition();
                        if (c660250PoK != null) {
                            str3 = c660250PoK.LIZLLL;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(condition3, str3) || !LIZ(soloKtvPublishContentConfig)) {
                            break;
                        } else {
                            LIZIZ(soloKtvPublishContentConfig.getChallenges(), c660250PoK);
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZIZ(List list, C660250PoK c660250PoK) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SoloKtvPublishContentsInfo soloKtvPublishContentsInfo = (SoloKtvPublishContentsInfo) it.next();
            String key = soloKtvPublishContentsInfo.getKey();
            String str3 = "";
            switch (key.hashCode()) {
                case 48:
                    if (!key.equals("0")) {
                        break;
                    } else {
                        arrayList.add(soloKtvPublishContentsInfo.getValue());
                        break;
                    }
                case 49:
                    if (!key.equals(ProfileManager.VERSION)) {
                        break;
                    } else {
                        if (c660250PoK != null && (str2 = c660250PoK.LIZJ) != null) {
                            str3 = str2;
                        }
                        arrayList.add(str3);
                        break;
                    }
                case 50:
                    if (!key.equals("2")) {
                        break;
                    } else {
                        if (c660250PoK != null && (str = c660250PoK.LIZ) != null) {
                            str3 = str;
                        }
                        arrayList.add(str3);
                        break;
                    }
                    break;
            }
        }
        ((ArrayList) LIZJ).addAll(arrayList);
    }
}
