package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;

/* renamed from: X.0xsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840170xsS {
    public final /* synthetic */ ContactSelectFragment LIZ;

    public final List<IMContact> LIZIZ() {
        ContactSelectListViewModel contactSelectListViewModel = this.LIZ.Q;
        if (contactSelectListViewModel != null) {
            return contactSelectListViewModel.nl1();
        }
        return null;
    }

    public final List<IMContact> LIZ() {
        MutableLiveData<List<IMContact>> mutableLiveData;
        ContactSelectListViewModel contactSelectListViewModel = this.LIZ.Q;
        if (contactSelectListViewModel != null && (mutableLiveData = contactSelectListViewModel.i) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    public final List<IMContact> LIZJ() {
        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare;
        ContactSelectListViewModel contactSelectListViewModel = this.LIZ.Q;
        if (!(contactSelectListViewModel instanceof ContactSelectListViewModelWithRecentShare) || (contactSelectListViewModelWithRecentShare = (ContactSelectListViewModelWithRecentShare) contactSelectListViewModel) == null) {
            return null;
        }
        return contactSelectListViewModelWithRecentShare.Al1();
    }

    public C1840170xsS(ContactSelectFragment contactSelectFragment) {
        this.LIZ = contactSelectFragment;
    }
}
