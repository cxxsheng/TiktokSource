package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.KeyWordReplyListResponse;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.094t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23556094t extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<KeyWordReplyListResponse> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final HashSet<String> Yk1(int i) {
        List<KeyWordReplyInfo> listLJJLIIJ;
        List<String> keyWordList;
        KeyWordReplyListResponse value = this.a.getValue();
        if (value != null) {
            listLJJLIIJ = value.LJJLIIJ();
        } else {
            listLJJLIIJ = null;
        }
        HashSet<String> hashSet = new HashSet<>();
        if (listLJJLIIJ != null) {
            int i2 = -1;
            for (KeyWordReplyInfo keyWordReplyInfo : listLJJLIIJ) {
                i2++;
                if (i != i2 && (keyWordList = keyWordReplyInfo.getKeyWordList()) != null) {
                    Iterator<T> it = keyWordList.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
            }
        }
        return hashSet;
    }
}
