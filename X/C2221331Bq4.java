package X;

import java.util.Arrays;
import java.util.LinkedList;

/* renamed from: X.1Bq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221331Bq4 {
    public static byte[] LIZ(int i) {
        byte[] bArrPoll;
        if (i != 4096) {
            return new byte[i];
        }
        LinkedList<byte[]> linkedList = C2221321Bq3.e;
        synchronized (linkedList) {
            bArrPoll = linkedList.poll();
            if (bArrPoll == null) {
                bArrPoll = new byte[4096];
            }
        }
        return bArrPoll;
    }

    public static void LIZIZ(byte[] bArr) {
        if (bArr.length != 4096) {
            return;
        }
        LinkedList<byte[]> linkedList = C2221321Bq3.e;
        synchronized (linkedList) {
            if (linkedList.size() < 256) {
                Arrays.fill(bArr, (byte) 0);
                linkedList.offer(bArr);
            }
        }
    }
}
