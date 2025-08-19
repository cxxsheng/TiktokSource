package X;

import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840110xsM {
    public final /* synthetic */ ContactSelectFragment LIZ;

    public final void LIZ() {
        this.LIZ.T = true;
    }

    public final void LIZIZ() {
        this.LIZ.PV();
    }

    public C1840110xsM(ContactSelectFragment contactSelectFragment) {
        this.LIZ = contactSelectFragment;
    }

    public final void LIZLLL(C1840810xtU uiData) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        this.LIZ.cW("select_sync", uiData);
    }

    public final void LJ(IMContact iMContact) {
        ContactSelectFragmentAdapter contactSelectFragmentAdapter = this.LIZ.N;
        if (contactSelectFragmentAdapter != null) {
            contactSelectFragmentAdapter.LLLLZLLLI(iMContact);
        }
    }

    public final void LIZJ(List<? extends IMContact> list, List<? extends IMContact> list2) {
        if (list2 != null) {
            ContactSelectFragment contactSelectFragment = this.LIZ;
            ((ArrayList) contactSelectFragment.I).clear();
            ((ArrayList) contactSelectFragment.I).addAll(list2);
        }
        if (list != null) {
            ContactSelectFragment contactSelectFragment2 = this.LIZ;
            ((ArrayList) contactSelectFragment2.H).clear();
            ((ArrayList) contactSelectFragment2.H).addAll(list);
        }
    }
}
