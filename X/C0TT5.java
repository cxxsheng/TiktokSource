package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.social.camera.service.InfiniDraftFlavorService;
import com.ss.android.ugc.aweme.tools.draft.service.DefaultInfiniDraftFlavorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TT5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TT5 {
    public final int LIZ;
    public final AVMusic LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public C0TT5(InterfaceC744940T3x model, int i) {
        AVMusic aVMusicM967clone;
        InfiniDraftFlavorService infiniDraftFlavorServiceLIZJ;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = i;
        AVMusic music = model.getMusic();
        if (music != null) {
            aVMusicM967clone = music.m967clone();
        } else {
            aVMusicM967clone = null;
        }
        this.LIZIZ = aVMusicM967clone;
        this.LIZJ = model.Bi();
        this.LIZLLL = model.LJIIJJI();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InfiniDraftFlavorService.class, false);
        if (serviceFromMap != null) {
            infiniDraftFlavorServiceLIZJ = (InfiniDraftFlavorService) serviceFromMap;
        } else {
            infiniDraftFlavorServiceLIZJ = DefaultInfiniDraftFlavorService.LIZJ();
        }
        this.LJ = infiniDraftFlavorServiceLIZJ != null ? infiniDraftFlavorServiceLIZJ.LIZ(model.getEditReportModel().getCurRecordTab()) : null;
        this.LJFF = model.getEditContextModel().getLastGroupId();
    }
}
