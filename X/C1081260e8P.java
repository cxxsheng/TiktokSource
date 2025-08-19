package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081260e8P {
    public final LongPressPanelParams LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public SocialIMViewModel LIZLLL;

    public final void LIZ(View v) {
        IExternalContactSelectPanelService contactSelectPanelService;
        List<IMContact> value;
        MutableLiveData<List<IMContact>> mutableLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.LIZ.getAweme();
        LongPressPanelParams longPressPanelParams = this.LIZ;
        String str = longPressPanelParams.b;
        String strLIZJ = longPressPanelParams.LIZJ();
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && (contactSelectPanelService = iIMServiceLJIILLIIL.getContactSelectPanelService()) != null) {
            SharePackage sharePackage = this.LIZ.y;
            String str2 = this.LIZIZ;
            boolean z = this.LIZJ;
            SocialIMViewModel socialIMViewModel = this.LIZLLL;
            if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.e) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            contactSelectPanelService.LIZ(sharePackage, str2, aweme, false, null, z, false, v, str, strLIZJ, "", null, value);
        }
    }

    public C1081260e8P(LongPressPanelParams params, LongPressPanelContext pContext, String chooseContactMethod, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        Intrinsics.checkNotNullParameter(chooseContactMethod, "chooseContactMethod");
        this.LIZ = params;
        this.LIZIZ = chooseContactMethod;
        this.LIZJ = z;
    }
}
