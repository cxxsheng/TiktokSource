package X;

import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DFK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DFK {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(PayloadItem payloadItem) {
        List<C1603020rhx> headers;
        Object next;
        if (payloadItem == null || (headers = payloadItem.getHeaders()) == null) {
            return null;
        }
        Iterator<T> it = headers.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1603020rhx) next).LIZ, "compress_type")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null) {
            return null;
        }
        return c1603020rhx.LIZIZ;
    }

    @JvmStatic
    public static final PayloadItem LIZIZ(LiveWsMessage liveWsMessage) {
        ArrayList arrayList = new ArrayList();
        List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
        if (list != null) {
            for (LiveWsMessage.MsgHeader msgHeader : list) {
                Intrinsics.checkNotNullExpressionValue(msgHeader, "msgHeader");
                arrayList.add(new C1603020rhx(msgHeader.a, msgHeader.b));
            }
        }
        String str = liveWsMessage.g;
        String str2 = liveWsMessage.f;
        if (liveWsMessage.h == null) {
            liveWsMessage.h = new byte[1];
        }
        return new PayloadItem(str, str2, liveWsMessage.h, arrayList, liveWsMessage.b, liveWsMessage.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0132  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1DFF LIZJ(final int r8, android.content.Context r9, java.lang.String r10, java.lang.String r11, java.util.Map r12, java.util.Map r13, final X.InterfaceC2257021DFp r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DFK.LIZJ(int, android.content.Context, java.lang.String, java.lang.String, java.util.Map, java.util.Map, X.1DFp):X.1DFF");
    }
}
