package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService;
import com.ss.android.ugc.aweme.interaction.service.TagBottomButtonServiceImpl;

/* renamed from: X.0W61, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W61 implements ITagBottomButtonService {
    public static final C0W61 LIZIZ = new C0W61();
    public final /* synthetic */ ITagBottomButtonService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZ(Object obj, String str) {
        return this.LIZ.LIZ(obj, str);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZLLL(Integer num, String str) {
        return this.LIZ.LIZLLL(num, str);
    }

    public C0W61() {
        ITagBottomButtonService iTagBottomButtonServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITagBottomButtonService.class, false);
        if (serviceFromMap != null) {
            iTagBottomButtonServiceLJ = (ITagBottomButtonService) serviceFromMap;
        } else {
            iTagBottomButtonServiceLJ = TagBottomButtonServiceImpl.LJ();
        }
        this.LIZ = iTagBottomButtonServiceLJ;
    }
}
