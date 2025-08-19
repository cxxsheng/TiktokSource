package X;

import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishSerialQueue;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0w8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773300w8b {
    public static boolean LIZ;

    public static void LIZ() {
        C1771850w6G.LJIIIIZZ("clear task on userSwitch");
        MomentPublishSerialQueue momentPublishSerialQueue = MomentPublishManager.LIZIZ;
        momentPublishSerialQueue.LIZJ.clear();
        Iterator it = ((ArrayList) momentPublishSerialQueue.LIZLLL).iterator();
        while (it.hasNext()) {
            C1773360w8h c1773360w8h = (C1773360w8h) it.next();
            c1773360w8h.LJ("publish task cancel");
            c1773360w8h.LJI = true;
            c1773360w8h.LJIIJ = null;
        }
        ((C1786510wTu) C1773240w8V.LIZ.LIZ.getValue()).LIZ();
    }
}
