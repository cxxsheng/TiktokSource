package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0nqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454730nqm {
    @JvmStatic
    public static C1454740nqn LIZ() {
        C1454740nqn c1454740nqn = new C1454740nqn();
        try {
            Boolean bool = Boolean.TRUE;
            c1454740nqn.LIZLLL(bool);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C1454720nql c1454720nql = new C1454720nql();
            c1454720nql.LJIILIIL(bool);
            c1454720nql.LJIIIZ(Boolean.FALSE);
            c1454720nql.LJIIJJI(bool);
            for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"audioChatRoom", "audioKtv", "videoKtv"})) {
                C1454780nqr c1454780nqr = new C1454780nqr();
                c1454780nqr.LIZJ(c1454720nql);
                c1454780nqr.LIZLLL(c1454720nql);
                linkedHashMap2.put(str, c1454780nqr);
            }
            C1454780nqr c1454780nqr2 = new C1454780nqr();
            c1454780nqr2.LIZLLL(c1454720nql);
            linkedHashMap2.put("videoChatRoom", c1454780nqr2);
            C1454780nqr c1454780nqr3 = new C1454780nqr();
            C1454720nql c1454720nql2 = new C1454720nql();
            Boolean bool2 = Boolean.TRUE;
            c1454720nql2.LJIILIIL(bool2);
            c1454720nql2.LJIIIZ(bool2);
            c1454720nql2.LJIIL(bool2);
            c1454720nql2.LJIIIIZZ(bool2);
            c1454780nqr3.LIZLLL(c1454720nql2);
            c1454780nqr3.LIZJ(c1454720nql2);
            linkedHashMap2.put("game", c1454780nqr3);
            linkedHashMap.put("enterBackground", linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            C1454780nqr c1454780nqr4 = new C1454780nqr();
            C1454720nql c1454720nql3 = new C1454720nql();
            c1454720nql3.LJIILIIL(bool2);
            Boolean bool3 = Boolean.FALSE;
            c1454720nql3.LJIIIZ(bool3);
            C1454760nqp c1454760nqp = new C1454760nqp();
            c1454760nqp.LJFF(CollectionsKt__CollectionsJVMKt.listOf("RelationSelectActivity"));
            c1454720nql3.LJIIJ(c1454760nqp);
            c1454780nqr4.LIZLLL(c1454720nql3);
            C1454720nql c1454720nql4 = new C1454720nql();
            c1454720nql4.LJIILIIL(bool2);
            c1454720nql4.LJIIIZ(bool3);
            C1454760nqp c1454760nqp2 = new C1454760nqp();
            c1454760nqp2.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"CameraActivity", "AlbumActivity"}));
            c1454720nql4.LJIIJ(c1454760nqp2);
            c1454780nqr4.LIZJ(c1454720nql4);
            linkedHashMap3.put("audioKtv", c1454780nqr4);
            C1454780nqr c1454780nqr5 = new C1454780nqr();
            C1454720nql c1454720nql5 = new C1454720nql();
            c1454720nql5.LJIILIIL(bool2);
            c1454720nql5.LJIIIZ(bool3);
            C1454760nqp c1454760nqp3 = new C1454760nqp();
            c1454760nqp3.LJFF(CollectionsKt__CollectionsJVMKt.listOf("RelationSelectActivity"));
            c1454720nql5.LJIIJ(c1454760nqp3);
            c1454780nqr5.LIZLLL(c1454720nql5);
            linkedHashMap3.put("videoKtv", c1454780nqr5);
            C1454780nqr c1454780nqr6 = new C1454780nqr();
            C1454720nql c1454720nql6 = new C1454720nql();
            c1454720nql6.LJIILIIL(bool2);
            c1454720nql6.LJIIIZ(bool2);
            c1454720nql6.LJIIL(bool2);
            c1454720nql6.LJIIIIZZ(bool2);
            c1454780nqr6.LIZLLL(c1454720nql6);
            c1454780nqr6.LIZJ(c1454720nql6);
            linkedHashMap3.put("game", c1454780nqr6);
            C1454780nqr c1454780nqr7 = new C1454780nqr();
            C1454720nql c1454720nql7 = new C1454720nql();
            c1454720nql7.LJIILIIL(bool2);
            c1454720nql7.LJIIIZ(bool3);
            c1454720nql7.LJIIL(bool2);
            c1454720nql7.LJIIIIZZ(bool3);
            C1454760nqp c1454760nqp4 = new C1454760nqp();
            c1454760nqp4.LJFF(CollectionsKt__CollectionsJVMKt.listOf("RelationSelectActivity"));
            c1454760nqp4.LJI(CollectionsKt__CollectionsJVMKt.listOf("AnchorV3FullScreenFragment"));
            c1454720nql7.LJIIJ(c1454760nqp4);
            c1454780nqr7.LIZLLL(c1454720nql7);
            c1454780nqr7.LIZJ(c1454720nql7);
            linkedHashMap3.put("global", c1454780nqr7);
            linkedHashMap.put("coverByPage", linkedHashMap3);
            c1454740nqn.LIZJ(linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return c1454740nqn;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.con1.liv640", "gdef", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return c1454740nqn;
        }
    }
}
