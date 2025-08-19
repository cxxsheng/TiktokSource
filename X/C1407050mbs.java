package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService;
import com.ss.android.ugc.aweme.closefriends.notes.MomentNotesServiceImpl;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1407050mbs implements IMomentNotesService {
    public static final C1407050mbs LIZIZ = new C1407050mbs();
    public final /* synthetic */ IMomentNotesService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Ac(Map<String, NotesInfo> notesInfo) {
        Intrinsics.checkNotNullParameter(notesInfo, "notesInfo");
        this.LIZ.Ac(notesInfo);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Bc(C1406970mbk l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.LIZ.Bc(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Cc() {
        this.LIZ.Cc();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Dc(C1674520tZH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.Dc(params);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Ec(Boolean bool, String str) {
        this.LIZ.Ec(bool, str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final InterfaceC1406930mbg Fc(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.Fc(viewStub, context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean Gc(View view) {
        return this.LIZ.Gc(view);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Hc(IMContact user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.Hc(user);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean Ic(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.Ic(uid, str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Jc(String str) {
        this.LIZ.Jc(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean Kc() {
        return this.LIZ.Kc();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final String LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void LJIIL(List<C958870ax0> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ.LJIIL(list);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Lc(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ.Lc(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Mc(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.Mc(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final C1407000mbn Nc(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.Nc(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Oc(C1406970mbk l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.LIZ.Oc(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final String Pc(long j, Context context) {
        return this.LIZ.Pc(j, context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Qc(Aweme aweme) {
        this.LIZ.Qc(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Rc(Aweme aweme) {
        this.LIZ.Rc(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Sc(Activity activity, IMomentPublishModel iMomentPublishModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.Sc(activity, iMomentPublishModel);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final Map<String, NotesInfo> wc() {
        return this.LIZ.wc();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void xc(String uid, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.xc(uid, aid, z);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void yc(C20693215rT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.yc(params);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final InterfaceC1853080yDH zc(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.zc(viewStub, context);
    }

    public C1407050mbs() {
        IMomentNotesService iMomentNotesServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentNotesService.class, false);
        if (serviceFromMap != null) {
            iMomentNotesServiceLIZIZ = (IMomentNotesService) serviceFromMap;
        } else {
            iMomentNotesServiceLIZIZ = MomentNotesServiceImpl.LIZIZ();
        }
        this.LIZ = iMomentNotesServiceLIZIZ;
    }
}
