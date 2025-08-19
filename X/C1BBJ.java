package X;

import com.ss.android.ugc.aweme.c2feed.exp.C2EnablePullToRefresh;
import com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.hubble.api.service.IHubbleService;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BBJ implements InterfaceC1231820i3F {
    public static final C1BBJ LIZ = new C1BBJ();

    @Override // X.InterfaceC1231820i3F
    public final InterfaceC1231790i3C LIZ(Class modelClass, String str) {
        Object objLIZLLL;
        InterfaceC1231790i3C interfaceC1231790i3C;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(C1B83.class)) {
            if (!Intrinsics.areEqual("homepage_square", str) && !Intrinsics.areEqual("homepage_video_hotsoon", str)) {
                if (Intrinsics.areEqual(C2Scene.INTEREST_SQUARE.getValue(), str)) {
                    interfaceC1231790i3C = new C1B83() { // from class: X.1BBP
                        @Override // X.C1B83
                        public final boolean LIZIZ() {
                            return false;
                        }

                        @Override // X.C1B83
                        public final boolean LJ() {
                            return false;
                        }

                        @Override // X.C1B83
                        public final boolean LJI() {
                            return false;
                        }

                        @Override // X.C1B83
                        public final boolean LJIILLIIL() {
                            return false;
                        }

                        @Override // X.C1B83
                        public final boolean getEnable() {
                            return true;
                        }
                    };
                } else if (Intrinsics.areEqual("homepage_mediumvideo", str)) {
                    IMLVideoChannelService.LIZ.getClass();
                    C1268960j19.LIZ().LJJIJIL();
                    interfaceC1231790i3C = C1B5K.LIZ;
                } else {
                    interfaceC1231790i3C = C1231780i3B.LIZ;
                }
            } else {
                interfaceC1231790i3C = C2EnablePullToRefresh.LIZ;
            }
            Intrinsics.checkNotNull(interfaceC1231790i3C, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.c2recommend.C2CommonABConfigFactory.create");
            return interfaceC1231790i3C;
        }
        if (modelClass.isAssignableFrom(InterfaceC2204071B7y.class)) {
            if (!Intrinsics.areEqual("homepage_square", str) && !Intrinsics.areEqual("homepage_video_hotsoon", str) && !Intrinsics.areEqual(C2Scene.FEED_RECOMMEND_PAGE.getValue(), str)) {
                if (Intrinsics.areEqual("homepage_mediumvideo", str)) {
                    IMLVideoChannelService.LIZ.getClass();
                    objLIZLLL = C1268960j19.LIZ().getPreloadConfig();
                } else if (Intrinsics.areEqual(C2Scene.HOMEPAGE_HUBBLE.getValue(), str)) {
                    IHubbleService.LIZ.getClass();
                    objLIZLLL = IHubbleService.Companion.LIZIZ.getValue().LIZLLL();
                } else {
                    objLIZLLL = C14OS.LIZJ;
                }
            } else {
                objLIZLLL = C2PreloadConfigExp.LIZJ;
            }
            Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.c2recommend.C2CommonABConfigFactory.create");
            return (InterfaceC1231790i3C) objLIZLLL;
        }
        if (modelClass.isAssignableFrom(C1BBN.class)) {
            Intrinsics.areEqual("homepage_square", str);
            C1BBQ c1bbq = C1BBQ.LIZ;
            Intrinsics.checkNotNull(c1bbq, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.c2recommend.C2CommonABConfigFactory.create");
            return c1bbq;
        }
        return null;
    }
}
