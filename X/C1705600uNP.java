package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705600uNP extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public C1705590uNO a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData c;
    public final C1708870uSg d;
    public boolean e;

    public C1705600uNP() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.d = C1708870uSg.LIZ;
    }

    public final void Yk1(ListLogicApi listLogicApi, SessionInfo sessionInfo) {
        Message message;
        String uniqueId;
        Message message2;
        List<Message> adapterList = listLogicApi.getAdapterList();
        if (adapterList != null && (message = adapterList.get(0)) != null) {
            this.d.getClass();
            if (C1708870uSg.LIZLLL(message, sessionInfo)) {
                if (!this.e) {
                    this.b.postValue(Boolean.TRUE);
                    return;
                }
                String uniqueId2 = message.getUniqueId();
                this.d.getClass();
                C1705440uN9 c1705440uN9 = C1708870uSg.LIZIZ;
                if (c1705440uN9 != null && (message2 = c1705440uN9.LIZIZ) != null) {
                    uniqueId = message2.getUniqueId();
                } else {
                    uniqueId = null;
                }
                if (Intrinsics.areEqual(uniqueId2, uniqueId)) {
                    return;
                }
                this.b.postValue(Boolean.TRUE);
                return;
            }
            if (!this.e) {
                return;
            }
            this.b.postValue(Boolean.FALSE);
        }
    }
}
