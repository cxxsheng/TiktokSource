package X;

import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import kotlin.Deprecated;

@Deprecated(message = "该接口已伴随inputUI重构废弃,panel相关请参考各自panel提供的Api协议")
/* renamed from: X.0ufg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1716930ufg {
    void bindView(Object obj);

    View getContainerView();

    View getDividerLine();

    ExternalRefInfo getExternalRef();

    Message getRefMsg();

    boolean hasContent();

    void hideNow();

    void onActivateStatusChange(boolean z);

    boolean onMsgAwemeStatusChange(Message message);

    boolean onMsgCracking(Message message);

    boolean onMsgDeleted(Message message);

    boolean onMsgEdited(Message message);

    boolean onMsgHidden(Message message);

    boolean onMsgReCalled(Message message);

    void panelClear();

    void showNow();

    void updateByCurMsg();
}
