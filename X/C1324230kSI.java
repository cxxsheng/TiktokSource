package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.api.VoteDetailApi;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324230kSI {
    public final C0XH9<User> LIZ;
    public final InterfaceC1324310kSQ LIZIZ;
    public final int LIZJ;
    public final VoteDetailApi LIZLLL;
    public final CompositeDisposable LJ;
    public C1324290kSO LJFF;

    public C1324230kSI(C0XH9<User> view, InterfaceC1324310kSQ interfaceC1324310kSQ, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = interfaceC1324310kSQ;
        this.LIZJ = i;
        VoteDetailApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(VoteDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZLLL = (VoteDetailApi) objCreate;
        this.LJ = new CompositeDisposable();
        this.LJFF = new C1324290kSO(0, false);
    }

    public final void LIZ(List<User> list, C1324290kSO c1324290kSO, boolean z) {
        C1324270kSM c1324270kSM;
        C1324270kSM c1324270kSM2;
        if (z) {
            if (CollectionUtils.isEmpty(list)) {
                return;
            }
            InterfaceC1324310kSQ interfaceC1324310kSQ = this.LIZIZ;
            if (interfaceC1324310kSQ == null || (c1324270kSM2 = ((InteractStickerWidget) interfaceC1324310kSQ).z) == null) {
                c1324270kSM2 = new C1324270kSM(null);
            }
            List<User> list2 = c1324270kSM2.LIZIZ.get(this.LIZJ);
            if (list2 != null) {
                list2.addAll(list);
            }
            c1324270kSM2.LIZ.put(this.LIZJ, c1324290kSO);
            InterfaceC1324310kSQ interfaceC1324310kSQ2 = this.LIZIZ;
            if (interfaceC1324310kSQ2 != null) {
                ((InteractStickerWidget) interfaceC1324310kSQ2).z = c1324270kSM2;
                return;
            }
            return;
        }
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        InterfaceC1324310kSQ interfaceC1324310kSQ3 = this.LIZIZ;
        if (interfaceC1324310kSQ3 == null || (c1324270kSM = ((InteractStickerWidget) interfaceC1324310kSQ3).z) == null) {
            c1324270kSM = new C1324270kSM(null);
        }
        c1324270kSM.LIZIZ.put(this.LIZJ, list);
        c1324270kSM.LIZ.put(this.LIZJ, c1324290kSO);
        InterfaceC1324310kSQ interfaceC1324310kSQ4 = this.LIZIZ;
        if (interfaceC1324310kSQ4 != null) {
            ((InteractStickerWidget) interfaceC1324310kSQ4).z = c1324270kSM;
        }
    }
}
