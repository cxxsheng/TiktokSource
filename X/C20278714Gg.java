package X;

import X.InterfaceC20279714Gq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidAB;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.VideoAreaAdjustActionInfo;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20278714Gg {
    public static C20278914Gi LIZ(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        C20278914Gi c20278914Gi = new C20278914Gi();
        if (jSONObject == null) {
            C2304261F1h.LIZJ(5, c20278914Gi, key);
            return c20278914Gi;
        }
        C1295110jhK.LIZ(new ALambdaS832S0100000_1(jSONObject, 324));
        String strOptString = jSONObject.optString("galileo_vob_strategy");
        Intrinsics.checkNotNull(strOptString);
        c20278914Gi.LIZ = LIZJ(strOptString, c20278914Gi);
        String strOptString2 = jSONObject.optString("galileo_texture_strategy");
        Intrinsics.checkNotNull(strOptString2);
        c20278914Gi.LIZIZ = LIZJ(strOptString2, c20278914Gi);
        C2304261F1h.LIZJ(5, c20278914Gi, key);
        return c20278914Gi;
    }

    public static VideoAreaAdjustActionInfo LIZIZ(int i, int i2) {
        if (!OcrPileAvoidAB.LIZ().getVideoAreaEnable()) {
            return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.NO_ACTION);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.NO_ACTION);
                }
                return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.UP);
            }
            return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.DOWN);
        }
        return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.MID);
    }

    public static int LIZJ(String str, final C20278914Gi c20278914Gi) throws NumberFormatException {
        try {
            if (str.length() == 0 || str.length() < 6) {
                return 0;
            }
            String strSubstring = str.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i = Integer.parseInt(strSubstring);
            String strSubstring2 = str.substring(2, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i2 = Integer.parseInt(strSubstring2);
            String strSubstring3 = str.substring(3, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            LIZLLL(c20278914Gi, i, i2, Integer.parseInt(strSubstring3));
            C1295110jhK.LIZ(new Function0<String>() { // from class: com.ss.android.ugc.aweme.juggle.ability.cloudpile.CloudPileDecider$parseStrategy$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    for (Map.Entry<Integer, InterfaceC20279714Gq> entry : c20278914Gi.LIZIZ().entrySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append('/');
                        sb.append(entry.getKey().intValue());
                        sb.append('/');
                        sb.append(entry.getValue());
                        StringBuilderCache.release(sb);
                    }
                    return "";
                }
            });
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.jug.abi.clo59.clo60", "pastr3", "java/lang/Exception", ProfileManager.VERSION);
            C1295110jhK.LIZ(new ALambdaS843S0100000_12(e, 173));
            return 0;
        }
    }

    public static void LIZLLL(C20278914Gi c20278914Gi, int i, int i2, int i3) {
        switch (i) {
            case 1:
                c20278914Gi.LIZ(LIZIZ(i2, i3));
                break;
            case 2:
                c20278914Gi.LIZ(C20174313py.LIZ);
                break;
            case 3:
                c20278914Gi.LIZ(LIZIZ(i2, i3));
                c20278914Gi.LIZ(C20174313py.LIZ);
                break;
            case 4:
                c20278914Gi.LIZ(C20174213px.LIZ);
                break;
            case 5:
                c20278914Gi.LIZ(LIZIZ(i2, i3));
                c20278914Gi.LIZ(C20174213px.LIZ);
                break;
            case 6:
                c20278914Gi.LIZ(C20174313py.LIZ);
                c20278914Gi.LIZ(C20174213px.LIZ);
                break;
            case 7:
                c20278914Gi.LIZ(LIZIZ(i2, i3));
                c20278914Gi.LIZ(C20174313py.LIZ);
                c20278914Gi.LIZ(C20174213px.LIZ);
                break;
        }
    }
}
