package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams;
import com.ss.android.ugc.aweme.interaction.browserecord.BrowserRecordServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114G implements IBrowseRecordService {
    public static final C114G LIZIZ = new C114G();
    public final /* synthetic */ IBrowseRecordService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final InterfaceC1402090mTs LIZ(FragmentActivity activity, C114B view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZ.LIZ(activity, view);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final Fragment LIZIZ(String aid, long j, String str, String str2, boolean z, String str3, String str4, String str5, boolean z2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return this.LIZ.LIZIZ(aid, j, str, str2, z, str3, str4, str5, z2);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final Fragment LIZJ(BrowseRecordListDialogParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZJ(params);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final void LIZLLL(Aweme aweme, String str, String str2, String str3, String str4) {
        this.LIZ.LIZLLL(aweme, str, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final InterfaceC1402090mTs LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final boolean LJFF(String str) {
        return this.LIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final boolean LJI(Aweme aweme, Integer num, String str) {
        return this.LIZ.LJI(aweme, num, str);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    public C114G() {
        IBrowseRecordService iBrowseRecordServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBrowseRecordService.class, false);
        if (serviceFromMap != null) {
            iBrowseRecordServiceLJIIIIZZ = (IBrowseRecordService) serviceFromMap;
        } else {
            iBrowseRecordServiceLJIIIIZZ = BrowserRecordServiceImpl.LJIIIIZZ();
        }
        this.LIZ = iBrowseRecordServiceLJIIIIZZ;
    }
}
