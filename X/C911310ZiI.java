package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911310ZiI implements InterfaceC212557180a {
    public static final C911310ZiI LIZ = new C911310ZiI();
    public static boolean LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;
    public static final SharedPreferences LJ;
    public static final SharedPreferences LJFF;
    public static final C911320ZiJ LJI;

    @Override // X.InterfaceC212557180a
    public final boolean Hb() {
        return C911540Zif.LIZ.getValue().LIZIZ();
    }

    @Override // X.InterfaceC212557180a
    public final boolean isEnable() {
        return C911540Zif.LIZ.getValue().LJ();
    }

    @Override // X.InterfaceC212557180a
    public final int Ib() {
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ == null || c1486130ofQ.action() == null) {
            return 0;
        }
        return C1606010rmm.LIZIZ.action().mostUsedHand(false);
    }

    @Override // X.InterfaceC212557180a
    public final int getLastResult() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJII(Integer.valueOf(LIZJ), "live_ohr_realtime_result");
        }
        return LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZiJ] */
    static {
        SharedPreferences sharedPreferences;
        Application applicationLIZ = C442650HHg.LIZ();
        SharedPreferences sharedPreferences2 = null;
        if (applicationLIZ != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationLIZ, "LiveOhrResults", 0);
        } else {
            sharedPreferences = null;
        }
        LJ = sharedPreferences;
        Application applicationLIZ2 = C442650HHg.LIZ();
        if (applicationLIZ2 != null) {
            sharedPreferences2 = KevaSpAopHook.getSharedPreferences(applicationLIZ2, "LiveOhrTime", 0);
        }
        LJFF = sharedPreferences2;
        LJI = new InterfaceC912630ZkQ() { // from class: X.0ZiJ
            @Override // X.InterfaceC912630ZkQ
            public final void LIZ() {
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOHRPredictStatus: status");
                sb.append(0);
                C911390ZiQ.LIZ("LiveOhrService", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC912630ZkQ
            public final void LIZIZ(Map<String, Object> map) {
                Integer num;
                SharedPreferences.Editor editorEdit;
                SharedPreferences.Editor editorPutInt;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = null;
                if (map != null) {
                    obj = map.get("hand");
                }
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    int iIntValue = num.intValue();
                    SharedPreferences sharedPreferences3 = C911310ZiI.LJ;
                    if (sharedPreferences3 != null && (editorEdit = sharedPreferences3.edit()) != null && (editorPutInt = editorEdit.putInt(String.valueOf(jCurrentTimeMillis), iIntValue)) != null) {
                        editorPutInt.apply();
                    }
                    C911310ZiI.LIZJ = iIntValue;
                }
                C911310ZiI c911310ZiI = C911310ZiI.LIZ;
                SharedPreferences sharedPreferences4 = C911310ZiI.LJFF;
                if (sharedPreferences4 != null) {
                    String string = sharedPreferences4.getString("TIMELIST", "");
                    SharedPreferences.Editor editorEdit2 = sharedPreferences4.edit();
                    if (editorEdit2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append(jCurrentTimeMillis);
                        sb.append('$');
                        SharedPreferences.Editor editorPutString = editorEdit2.putString("TIMELIST", StringBuilderCache.release(sb));
                        if (editorPutString != null) {
                            editorPutString.apply();
                        }
                    }
                }
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onOHRPredictChanged: curTime:");
                sb2.append(jCurrentTimeMillis);
                sb2.append(", ohrResultCache:");
                sb2.append(C911310ZiI.LIZJ);
                C911390ZiQ.LIZ("LiveOhrService", StringBuilderCache.release(sb2));
                c911310ZiI.getLastResult();
                C911310ZiI.LIZ();
            }
        };
    }

    @Override // X.InterfaceC212557180a
    public final int ca() {
        if (!LIZIZ) {
            LIZIZ = true;
            if (!C911540Zif.LIZ.getValue().LIZ()) {
                LIZJ = getLastResult();
            } else {
                LIZJ = LIZ();
            }
        }
        return LIZJ;
    }

    public static int LIZ() {
        String string;
        int i;
        int i2;
        int i3;
        InterfaceC912590ZkM featureManager;
        List<String> listSplit$default;
        SharedPreferences sharedPreferences;
        Integer numValueOf;
        int iLIZLLL = C911540Zif.LIZ.getValue().LIZLLL();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences2 = LJFF;
        if (sharedPreferences2 != null) {
            string = sharedPreferences2.getString("TIMELIST", "");
        } else {
            string = null;
        }
        int i4 = 1;
        if (string != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{'$'}, false, 0, 6, (Object) null)) != null) {
            i = 0;
            i2 = 0;
            i3 = 0;
            for (String str : listSplit$default) {
                if (str != null && str.length() != 0 && jCurrentTimeMillis - Long.parseLong(str) <= iLIZLLL * 86400000 && (sharedPreferences = LJ) != null && (numValueOf = Integer.valueOf(sharedPreferences.getInt(str, 0))) != null) {
                    if (numValueOf.intValue() == 0) {
                        i++;
                    } else if (numValueOf.intValue() == 1) {
                        i2++;
                    } else if (numValueOf.intValue() == 2) {
                        i3++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        if (i > Math.max(i2, i3)) {
            i4 = 0;
        } else if (i2 < Math.max(i, i3)) {
            i4 = 2;
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJII(Integer.valueOf(i4), "live_ohr_common_result");
        }
        return i4;
    }
}
