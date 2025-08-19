package com.byted.cast.linkcommon.cybergarage.http;

import com.byted.cast.common.ContextManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.net.Socket;

/* loaded from: classes43.dex */
public class HTTPSocketRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public HTTPServer httpServer;
    public ContextManager.CastContext mCastContext;
    public Socket sock;

    @Override // java.lang.Runnable
    public void run() throws IOException {
        HTTPSocket hTTPSocket = new HTTPSocket(this.sock);
        if (!hTTPSocket.open()) {
            return;
        }
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setSocket(hTTPSocket);
        while (hTTPRequest.read()) {
            this.httpServer.performRequestListener(hTTPRequest);
            if (!hTTPRequest.isKeepAlive()) {
                break;
            }
        }
        hTTPSocket.close();
    }

    public HTTPSocketRunnable(ContextManager.CastContext castContext, HTTPServer hTTPServer, Socket socket) {
        this.httpServer = hTTPServer;
        this.sock = socket;
        this.mCastContext = castContext;
    }
}
