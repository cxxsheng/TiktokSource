package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.notice.NoticeDYOnlyServiceImpl;
import com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;

/* renamed from: X.03mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C984903mO implements INoticeDYOnlyService {
    public static final C984903mO LIZIZ = new C984903mO();
    public final /* synthetic */ INoticeDYOnlyService LIZ;

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final BaseComponent<? extends ViewModel> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final BaseComponent<? extends ViewModel> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final Class<?> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    public C984903mO() {
        INoticeDYOnlyService iNoticeDYOnlyServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeDYOnlyService.class, false);
        if (serviceFromMap != null) {
            iNoticeDYOnlyServiceLJ = (INoticeDYOnlyService) serviceFromMap;
        } else {
            iNoticeDYOnlyServiceLJ = NoticeDYOnlyServiceImpl.LJ();
        }
        this.LIZ = iNoticeDYOnlyServiceLJ;
    }
}
