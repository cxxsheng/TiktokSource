package X;

import androidx.collection.RenamedArrayMap;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;

/* renamed from: X.0XXZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXZ {
    public static final RenamedArrayMap<String, Class<? extends AbstractC854350XWs>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        RenamedArrayMap<String, Class<? extends AbstractC854350XWs>> renamedArrayMap = new RenamedArrayMap<>();
        LIZ = renamedArrayMap;
        renamedArrayMap.put("default_card", C0XXL.class);
        renamedArrayMap.put("default_button", C0XXK.class);
        renamedArrayMap.put("close_button", C0XXM.class);
        renamedArrayMap.put("refresh_tab_button", C0XXS.class);
        Class<?> clsLJIIL = MuteModeService.LIZIZ.LJIIL();
        if (clsLJIIL != null) {
            renamedArrayMap.put("default_mute_button", clsLJIIL);
        }
        Class<?> clsLJJ = C2399211IpI.LIZIZ.LJJ();
        if (clsLJJ != null) {
            renamedArrayMap.put("timing_close_button", clsLJJ);
        }
        Class<?> clsLJIJJLI = C1683230tnK.LIZIZ.LJIJJLI();
        if (clsLJIJJLI != null) {
            renamedArrayMap.put("pip_mode_button", clsLJIJJLI);
        }
        renamedArrayMap.put("default_radiobox_button", C0XXE.class);
        Class<?> c2HomePageControllerDoubleRadioBoxComponent = FeedC2RecommendServiceImpl.LIZ().getC2HomePageControllerDoubleRadioBoxComponent();
        if (c2HomePageControllerDoubleRadioBoxComponent != null) {
            renamedArrayMap.put("recommend_radiobox_button", c2HomePageControllerDoubleRadioBoxComponent);
        }
    }
}
