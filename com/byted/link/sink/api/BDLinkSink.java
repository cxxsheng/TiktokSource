package com.byted.link.sink.api;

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
import com.byted.cast.common.sink.ISourceDeviceInfoListener;
import com.byted.link.sink.impl.BDLinkSinkImpl;
import com.byted.link.sink.impl.IBDLinkSink;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSink implements IBDLinkSink {
    public BDLinkSinkImpl impl = new BDLinkSinkImpl();

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void destroy() {
        this.impl.destroy();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public IActionControl getActionControl() {
        return this.impl.getActionControl();
    }

    public int getPort() {
        return this.impl.getHTTPPort();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public List<BDLinkServiceInfo> getRegisterList() {
        return this.impl.getRegisterList();
    }

    public BDLinkServiceInfo getServiceInfo() {
        return this.impl.getServiceInfo();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void sendDramaInfo() throws JSONException {
        this.impl.sendDramaInfo();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void stopServer() throws JSONException {
        this.impl.stopServer();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void stopSsdpServer() {
        this.impl.stopSsdpServer();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setActionListener(IActionListener iActionListener) {
        this.impl.setActionListener(iActionListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setBrowseDataListener(IBrowseDataListener iBrowseDataListener) {
        this.impl.setBrowseDataListener(iBrowseDataListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setMediaServiceEnable(boolean z) {
        this.impl.setMediaServiceEnable(z);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setMediaServiceListener(IMediaServiceListener iMediaServiceListener) {
        this.impl.setMediaServiceListener(iMediaServiceListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setMessageListener(IMessageListener iMessageListener) {
        this.impl.setMessageListener(iMessageListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setPreemptListener(IPreemptListener iPreemptListener) {
        this.impl.setPreemptListener(iPreemptListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setPrivateChannel(String str) {
        this.impl.setPrivateChannel(str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setReverseControl(IReverseControl iReverseControl) {
        this.impl.setReverseControl(iReverseControl);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setServerListener(IServerListener iServerListener) {
        this.impl.setServerListener(iServerListener);
    }

    public void setSourceDeviceInfoListener(ISourceDeviceInfoListener iSourceDeviceInfoListener) {
        this.impl.setSourceDeviceInfoListener(iSourceDeviceInfoListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setSsdpPrivateChannel(String str) {
        this.impl.setSsdpPrivateChannel(str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void startServer(String str) throws JSONException {
        this.impl.startServer(str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void startSsdpServer(String str) {
        this.impl.startSsdpServer(str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void upDateServerName(String str) {
        this.impl.upDateServerName(str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setServerListener(com.byted.cast.common.sink.IServerListener iServerListener) {
        this.impl.setServerListener(iServerListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void init(Context context, Config config) throws JSONException {
        this.impl.init(context, config);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public boolean notifyPreempt(boolean z, ClientInfo clientInfo) {
        return this.impl.notifyPreempt(z, clientInfo);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public String sendSync(BDLinkServiceInfo bDLinkServiceInfo, String str) {
        return this.impl.sendSync(bDLinkServiceInfo, str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void send(BDLinkServiceInfo bDLinkServiceInfo, String str, ISendResultListener iSendResultListener) throws JSONException {
        this.impl.send(bDLinkServiceInfo, str, iSendResultListener);
    }
}
