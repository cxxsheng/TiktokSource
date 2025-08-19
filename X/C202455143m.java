package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadPageLoadMobDelegateServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.143m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202455143m implements IPadPageLoadMobDelegateService {
    public static final C202455143m LIZIZ = new C202455143m();
    public final /* synthetic */ IPadPageLoadMobDelegateService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService
    public final void LIZ(long j, JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ.LIZ(j, json);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService
    public final void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZIZ(scene);
    }

    public C202455143m() {
        IPadPageLoadMobDelegateService iPadPageLoadMobDelegateServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadPageLoadMobDelegateService.class, false);
        if (serviceFromMap != null) {
            iPadPageLoadMobDelegateServiceLIZJ = (IPadPageLoadMobDelegateService) serviceFromMap;
        } else {
            iPadPageLoadMobDelegateServiceLIZJ = PadPageLoadMobDelegateServiceImpl.LIZJ();
        }
        this.LIZ = iPadPageLoadMobDelegateServiceLIZJ;
    }
}
