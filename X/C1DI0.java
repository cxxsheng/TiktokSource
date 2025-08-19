package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DI0, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DI0 {
    public C19867812hd LIZ;
    public PayloadItem LIZIZ;
    public boolean LIZJ;
    public final SdkResponse LIZLLL;
    public final List<IMessage> LJ;
    public final C2257341DGv LJFF;

    public final String LIZIZ() {
        C19867812hd c19867812hd = this.LIZ;
        List<C1603020rhx> headers = null;
        if (c19867812hd != null) {
            headers = c19867812hd.LIZJ;
        } else {
            PayloadItem payloadItem = this.LIZIZ;
            if (payloadItem != null) {
                headers = payloadItem.getHeaders();
            }
        }
        String strLIZJ = C2257601DHv.LIZJ(headers);
        if (strLIZJ == null) {
            return this.LIZLLL.internal_ext;
        }
        return strLIZJ;
    }

    public final String LIZ() {
        List<C1603020rhx> headers;
        Object next;
        String str;
        C19867812hd c19867812hd = this.LIZ;
        if (c19867812hd != null) {
            headers = c19867812hd.LIZJ;
        } else {
            PayloadItem payloadItem = this.LIZIZ;
            if (payloadItem != null) {
                headers = payloadItem.getHeaders();
            } else {
                headers = null;
            }
        }
        if (headers != null) {
            Iterator<T> it = headers.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals("im-cursor", ((C1603020rhx) next).LIZ, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1603020rhx c1603020rhx = (C1603020rhx) next;
            if (c1603020rhx != null && (str = c1603020rhx.LIZIZ) != null) {
                return str;
            }
        }
        return this.LIZLLL.cursor;
    }

    public /* synthetic */ C1DI0(SdkResponse sdkResponse, List list) {
        this(sdkResponse, list, new C2257341DGv());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1DI0(SdkResponse response, List<? extends IMessage> decodeMessages, C2257341DGv sdkStat) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(decodeMessages, "decodeMessages");
        Intrinsics.checkNotNullParameter(sdkStat, "sdkStat");
        this.LIZLLL = response;
        this.LJ = decodeMessages;
        this.LJFF = sdkStat;
    }
}
