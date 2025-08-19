package X;

import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import java.util.Set;

/* renamed from: X.0Mjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC581000Mjn {
    LiveData<Set<Message>> getSelectedData();

    void handleMsgSelected(boolean z, Message message);
}
