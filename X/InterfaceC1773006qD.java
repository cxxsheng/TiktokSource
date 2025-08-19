package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

/* renamed from: X.06qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1773006qD {
    boolean LIZ(BusinessConfigure businessConfigure);

    boolean LIZIZ(BusinessConfigure businessConfigure, String str);

    C1613206Df LIZJ();

    void LIZLLL(String str, String str2, BusinessConfigure businessConfigure, Map<String, String> map);

    BusinessMsgView LJFF(Context context, int i, AttributeSet attributeSet);

    BizAdMsgPanelViewManager LJII(Context context, ViewGroup viewGroup, DataCenter dataCenter);

    String LJIIIIZZ(Long l);
}
