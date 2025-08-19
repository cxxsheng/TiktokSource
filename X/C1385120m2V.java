package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendLogPbManager;
import java.util.LinkedList;
import kotlin.Lazy;

/* renamed from: X.0m2V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385120m2V extends C1385130m2W<C1385150m2Y, InterfaceC1385170m2a> {
    public String LIZJ = "";

    public C1385120m2V() {
        C1385150m2Y c1385150m2Y = new C1385150m2Y();
        this.LIZ = c1385150m2Y;
        ((LinkedList) c1385150m2Y.d).add(this);
    }

    @Override // X.C1385130m2W
    public final void LIZIZ() {
        T t2;
        K k = this.LIZIZ;
        if (k != 0 && (t2 = this.LIZ) != 0 && ((C1385150m2Y) t2).e) {
            ((InterfaceC1385170m2a) k).LLIIIILZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1385130m2W, X.InterfaceC1385180m2b
    public final void onSuccess() {
        T t2;
        String uid;
        super.onSuccess();
        T t3 = this.LIZ;
        if (t3 != 0 && (t2 = t3.c) != 0) {
            SummonFriendList summonFriendList = (SummonFriendList) t2;
            if (summonFriendList.getRequestId() == null) {
                this.LIZJ = "";
            } else {
                this.LIZJ = summonFriendList.getRequestId();
            }
            C1972707hK.LIZ.LJII(summonFriendList.getLogPbBean(), this.LIZJ);
            String str = ((C1385150m2Y) this.LIZ).f;
            if (str == null) {
                str = "";
            }
            if (summonFriendList.getItems() != null && summonFriendList.getLogPbBean() != null) {
                for (SummonFriendItem summonFriendItem : summonFriendList.getItems()) {
                    if (!TextUtils.isEmpty(summonFriendItem.getUser().getUid()) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LIZJ)) {
                        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                        AtFriendLogPbManager atFriendLogPbManagerLIZ = C1383860m0T.LIZ();
                        if (summonFriendItem.getUser().getUid() == null) {
                            uid = "";
                        } else {
                            uid = summonFriendItem.getUser().getUid();
                        }
                        atFriendLogPbManagerLIZ.LIZJ(uid, str, this.LIZJ);
                    }
                }
            }
            K k = this.LIZIZ;
            if (k != 0) {
                ((InterfaceC1385170m2a) k).LLI(summonFriendList.getKeyword(), summonFriendList.getItems());
            }
        }
    }

    @Override // X.C1385130m2W, X.InterfaceC1385180m2b
    public final void onFailed(Exception exc) {
        T t2;
        super.onFailed(exc);
        K k = this.LIZIZ;
        if (k != 0 && (t2 = this.LIZ) != 0) {
            ((InterfaceC1385170m2a) k).A4(((C1385150m2Y) t2).f);
        }
    }
}
