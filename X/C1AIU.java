package X;

import com.bytedance.ies.ugc.aweme.learning.feed.card.view.LearningSimpleVideoView;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.SimpleScrollStateObserver;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AIU {
    public final InterfaceC882380Ycj LIZ;
    public C1AIS LIZIZ;

    public C1AIU(InterfaceC882380Ycj scrollPlayPage) {
        Intrinsics.checkNotNullParameter(scrollPlayPage, "scrollPlayPage");
        this.LIZ = scrollPlayPage;
    }

    public final void LIZ(LearningSimpleVideoView playCore, C1AIW c1aiw) {
        AbstractC20184113rY dataProvider;
        SimpleScrollStateObserver simpleScrollStateObserver;
        AbstractC20184113rY dataProvider2;
        Intrinsics.checkNotNullParameter(playCore, "playCore");
        C1AIT c1ait = new C1AIT();
        c1ait.a = playCore;
        C20184613rd c20184613rd = new C20184613rd(playCore, playCore.getDataProvider());
        c1ait.b = c20184613rd;
        playCore.getDataProvider().LJFF = c20184613rd;
        InterfaceC20183013rN interfaceC20183013rN = c1ait.a;
        if (interfaceC20183013rN != null && (dataProvider2 = interfaceC20183013rN.getDataProvider()) != null) {
            dataProvider2.LIZ = this.LIZ;
        }
        InterfaceC20183013rN interfaceC20183013rN2 = c1ait.a;
        if (interfaceC20183013rN2 != null && (dataProvider = interfaceC20183013rN2.getDataProvider()) != null) {
            if (c1aiw != null) {
                c1aiw.j = new ALambdaS877S0100000_46((InterfaceC20183013rN) playCore, 73);
                c1aiw.l = new ALambdaS877S0100000_46(this, 74);
                c1aiw.k = new ALambdaS877S0100000_46(c1ait, 75);
                simpleScrollStateObserver = c1aiw;
            } else {
                SimpleScrollStateObserver simpleScrollStateObserver2 = new SimpleScrollStateObserver();
                simpleScrollStateObserver2.j = new ALambdaS877S0100000_46((InterfaceC20183013rN) playCore, 76);
                simpleScrollStateObserver2.l = new ALambdaS877S0100000_46(this, 77);
                simpleScrollStateObserver2.k = new ALambdaS877S0100000_46(c1ait, 78);
                simpleScrollStateObserver = simpleScrollStateObserver2;
            }
            dataProvider.LJ = simpleScrollStateObserver;
        }
        this.LIZIZ = c1ait;
    }
}
