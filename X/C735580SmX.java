package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735580SmX {
    public static final C735590SmY LIZ(C735590SmY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LJFF() != null && param.LIZLLL() != null && param.LJ() != null) {
            return param;
        }
        String strLJFF = param.LJFF();
        if (strLJFF == null) {
            strLJFF = ProfileManager.VERSION;
        }
        String strLIZLLL = param.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        List<Float> listLJ = param.LJ();
        if (listLJ == null) {
            listLJ = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        }
        return C735590SmY.LIZ(param, strLJFF, strLIZLLL, null, listLJ, null, null, null, 3834);
    }

    public static final String LIZIZ(C735590SmY c735590SmY) {
        String json = null;
        if (c735590SmY == null) {
            return null;
        }
        try {
            json = CreativeNetworkFactory.LIZLLL().toJson(LIZ(c735590SmY));
            C737430SpW.LIZ("[PoiStyleEffectParam:toJsonString] result: " + json + ", param: " + c735590SmY);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.sty.com28.poi87", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            C737430SpW.LIZIZ("[PoiStyleEffectParam:toJsonString] error: " + e.getMessage());
            return json;
        }
    }

    public static final C735590SmY LIZJ(String str) {
        C735590SmY c735590SmYLIZ = null;
        if (str == null) {
            return null;
        }
        try {
            C735590SmY c735590SmY = (C735590SmY) CreativeNetworkFactory.LIZLLL().fromJson(str, C735590SmY.class);
            Intrinsics.checkNotNull(c735590SmY);
            c735590SmYLIZ = LIZ(c735590SmY);
            C737430SpW.LIZ("[PoiStyleEffectParam:toPoiStyleEffectParam] result: " + c735590SmYLIZ + ", oldJsonParam: " + str);
            return c735590SmYLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.sty.com28.poi87", "tpoistyefpar", "java/lang/Exception", ProfileManager.VERSION);
            C737430SpW.LIZIZ("[PoiStyleEffectParam:toPoiStyleEffectParam] error: " + e.getMessage());
            return c735590SmYLIZ;
        }
    }
}
