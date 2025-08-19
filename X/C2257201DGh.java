package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncKeyValue;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257201DGh implements C1DGR, IWRDSDecoder {
    public final ArrayList<C1DGR> a;
    public final ArrayList<IWRDSDecoder> b;
    public final C1DGR c;
    public final IWRDSDecoder d;

    @Override // X.C1DGR
    public final IMessage decode(SdkMessage sdkMessage) {
        IMessage iMessageDecode;
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        C1DGR c1dgr = this.c;
        if (c1dgr != null) {
            iMessageDecode = c1dgr.decode(sdkMessage);
            if (iMessageDecode == null) {
            }
            return iMessageDecode;
        }
        iMessageDecode = null;
        for (int i = 0; i < this.a.size() && (iMessageDecode = this.a.get(i).decode(sdkMessage)) == null; i++) {
        }
        return iMessageDecode;
    }

    public C2257201DGh(C1DGR c1dgr, IWRDSDecoder iWRDSDecoder) {
        this.c = c1dgr;
        this.d = iWRDSDecoder;
        MessagePlatform messagePlatform = MessagePlatform.LJIIJ;
        messagePlatform.getClass();
        this.a = new ArrayList<>(MessagePlatform.LIZJ);
        messagePlatform.getClass();
        this.b = new ArrayList<>(MessagePlatform.LIZLLL);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder
    public final Object decode(String key, WebcastRoomDataSyncKeyValue value) {
        Object objDecode;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        IWRDSDecoder iWRDSDecoder = this.d;
        if (iWRDSDecoder != null) {
            objDecode = iWRDSDecoder.decode(key, value);
            if (objDecode == null) {
            }
            return objDecode;
        }
        objDecode = null;
        for (int i = 0; i < this.b.size() && (objDecode = this.b.get(i).decode(key, value)) == null; i++) {
        }
        return objDecode;
    }
}
