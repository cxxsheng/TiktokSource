package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20603415cz extends ViewModel {
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final Set<String> e = new LinkedHashSet();
    public final Set<IMContact> f = new LinkedHashSet();
    public final Set<String> g = new LinkedHashSet();

    public static String Yk1(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            String secUid = iMContact.getSecUid();
            if (secUid != null) {
                return secUid;
            }
        } else if (iMContact instanceof IMConversation) {
            String conversationId = ((IMConversation) iMContact).getConversationId();
            Intrinsics.checkNotNull(conversationId);
            return conversationId;
        }
        return "";
    }

    public final void Zk1(IMContact iMContact) {
        if (iMContact == null) {
            return;
        }
        String strYk1 = Yk1(iMContact);
        if (!this.e.contains(strYk1)) {
            this.e.add(strYk1);
            this.f.add(iMContact);
        }
        this.d.postValue(Boolean.valueOf(!C410370FwG.LIZ(this.f)));
    }
}
