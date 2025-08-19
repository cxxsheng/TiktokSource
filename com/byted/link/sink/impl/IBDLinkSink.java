package com.byted.link.sink.impl;

import android.content.Context;
import com.byted.cast.common.api.IActionListener;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.IMediaServiceListener;
import com.byted.cast.common.api.IReverseControl;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IPreemptListener;
import com.byted.cast.common.sink.ISendResultListener;
import com.byted.link.sink.api.BDLinkServiceInfo;
import com.byted.link.sink.api.IActionControl;
import com.byted.link.sink.api.IMessageListener;
import java.util.List;

/* loaded from: classes43.dex */
public interface IBDLinkSink {
    void destroy();

    IActionControl getActionControl();

    List<BDLinkServiceInfo> getRegisterList();

    void init(Context context, Config config);

    boolean notifyPreempt(boolean z, ClientInfo clientInfo);

    void send(BDLinkServiceInfo bDLinkServiceInfo, String str, ISendResultListener iSendResultListener);

    void sendDramaInfo();

    String sendSync(BDLinkServiceInfo bDLinkServiceInfo, String str);

    void setActionListener(IActionListener iActionListener);

    void setBrowseDataListener(IBrowseDataListener iBrowseDataListener);

    void setMediaServiceEnable(boolean z);

    void setMediaServiceListener(IMediaServiceListener iMediaServiceListener);

    void setMessageListener(IMessageListener iMessageListener);

    void setPreemptListener(IPreemptListener iPreemptListener);

    void setPrivateChannel(String str);

    void setReverseControl(IReverseControl iReverseControl);

    void setServerListener(IServerListener iServerListener);

    void setServerListener(com.byted.cast.common.sink.IServerListener iServerListener);

    void setSsdpPrivateChannel(String str);

    void startServer(String str);

    void startSsdpServer(String str);

    void stopServer();

    void stopSsdpServer();

    void upDateServerName(String str);
}
