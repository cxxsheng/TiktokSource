package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import kotlin.Deprecated;

/* renamed from: X.0ujj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1719440ujj {
    void clear();

    boolean draftContentIsEmpty();

    @Deprecated(message = "引用回复的逻辑，收敛在了refMsgApi里，draft不要区分这些类型，draft只做好草稿的职责即可，见DraftServiceManager")
    Message getReferMessage();

    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注refrenceInfo的行为")
    MsgRefInfoWrapper getReferenceInfo();
}
