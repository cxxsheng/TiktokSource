package X;

import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.conv.store.IConvStore;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0edU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1100530edU<CONV_TYPE extends IConversationModel, MSG_TYPE extends IMessageModel> {
    IConvStore<CONV_TYPE> getConvStore();

    int getInboxType();

    C1100420edJ getPaasInternalContext();

    String getPigeonBizType();

    PigeonOptions getPigeonOptions();

    IMProxyClient getProxyClient();

    Function0<PigeonSessionInfo> getSessionInfoGetter();

    boolean isConvTypeValid(int i);

    boolean isForCMode();

    CONV_TYPE mapConversation(IMProxyConversation iMProxyConversation);

    MSG_TYPE mapMessage(IMProxyMessage iMProxyMessage);
}
