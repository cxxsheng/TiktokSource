package com.byted.cast.common;

import android.os.Bundle;
import android.text.TextUtils;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* loaded from: classes3.dex */
public class DialSinkReceiver {
    public static String sourceAddress = "";

    public static void post() {
        if (TextUtils.isEmpty(sourceAddress)) {
            return;
        }
        String[] strArrSplit = sourceAddress.split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        if (strArrSplit.length == 2) {
            try {
                DatagramSocket datagramSocket = new DatagramSocket();
                try {
                    String str = strArrSplit[0];
                    int i = Integer.parseInt(strArrSplit[1]);
                    byte[] bytes = "dial link success".getBytes();
                    datagramSocket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName(str), i));
                    datagramSocket.close();
                } finally {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void parseDialIntent(Bundle bundle) {
        if (bundle != null) {
            sourceAddress = bundle.getString("com.amazon.extra.DIAL_PARAM");
        }
    }
}
