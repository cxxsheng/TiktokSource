package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.api.RoomRetrofitApi;

/* renamed from: X.0a4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925290a4q {
    public final RoomRetrofitApi LIZ;

    public C925290a4q() {
        C1290240jZT c1290240jZT;
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast-hl.amemv.com");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLIIII();
            c1290240jZT = new C1290240jZT(C1119570f8C.LIZ);
        } else {
            c1290240jZT = null;
        }
        this.LIZ = (RoomRetrofitApi) iBuilderCreateBuilder.addConverterFactory(c1290240jZT).build().create(RoomRetrofitApi.class);
    }
}
