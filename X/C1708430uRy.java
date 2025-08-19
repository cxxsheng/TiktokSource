package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0uRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708430uRy extends ViewModel {
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<List<C1708440uRz>> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final List<C1708440uRz> i = new ArrayList();
    public final List<C1708440uRz> j = new ArrayList();
    public int k;
    public int l;

    public final void Yk1(int i) {
        Integer value = this.c.getValue();
        if (value != null && value.intValue() == 1) {
            int i2 = this.l + i;
            this.l = i2;
            this.f.setValue(Integer.valueOf(i2));
        } else {
            int i3 = this.k + i;
            this.k = i3;
            this.f.setValue(Integer.valueOf(i3));
        }
    }

    public static C1708440uRz Zk1(Long l, String str) {
        long jLongValue;
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        IMMember iMMemberLJI = GroupMemberManager.LJI(jLongValue, str, "FansGroupBadMembersManageFragment");
        if (iMMemberLJI == null) {
            return null;
        }
        C1708440uRz c1708440uRz = new C1708440uRz();
        c1708440uRz.LIZIZ = iMMemberLJI.getMemberDisplayName();
        c1708440uRz.LIZJ = iMMemberLJI.getDisplayAvatar();
        c1708440uRz.LIZ = iMMemberLJI.getUidS();
        iMMemberLJI.getSecUid();
        c1708440uRz.LIZLLL = Integer.valueOf(iMMemberLJI.getFollowStatus());
        return c1708440uRz;
    }
}
