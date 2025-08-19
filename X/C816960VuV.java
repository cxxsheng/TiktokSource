package X;

import android.view.View;
import android.widget.CheckBox;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discovery.service.DuoshanViewBgSize;
import com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService;
import com.ss.android.ugc.aweme.discovery.service.defaultImpl.DuoshanCommonServiceDefaultImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816960VuV implements IDuoshanCommonService {
    public static final C816960VuV LIZIZ = new C816960VuV();
    public final /* synthetic */ IDuoshanCommonService LIZ;

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService
    public final void LIZ(DuxButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.LIZ.LIZ(button);
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService
    public final void LIZIZ(View view, DuoshanViewBgSize size) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ.LIZIZ(view, size);
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanCommonService
    public final void LIZJ(CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "checkBox");
        this.LIZ.LIZJ(checkBox);
    }

    public C816960VuV() {
        IDuoshanCommonService iDuoshanCommonServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuoshanCommonService.class, false);
        if (serviceFromMap != null) {
            iDuoshanCommonServiceLIZLLL = (IDuoshanCommonService) serviceFromMap;
        } else {
            iDuoshanCommonServiceLIZLLL = DuoshanCommonServiceDefaultImpl.LIZLLL();
        }
        this.LIZ = iDuoshanCommonServiceLIZLLL;
    }
}
