package X;

import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ofn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486360ofn extends BaseLiveMessage implements C07WH {
    public C1486360ofn(ProtoReader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        byte[] byteArray = reader.readByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "decodeBytes(...)");
        ProtoReader protoReader = new ProtoReader();
        protoReader.setup(new C12XH(byteArray));
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 1) {
                    C1438450nQW.LIZIZ(protoReader);
                } else {
                    Intrinsics.checkNotNull(protoReader);
                    setBaseMessage((ICommonMessageData) C21248617yr.LIZIZ(protoReader, ICommonMessageData.class));
                    break;
                }
            } else {
                break;
            }
        }
        protoReader.endMessage(jBeginMessage);
        setType(new IMessageType() { // from class: X.0ofo
            @Override // com.bytedance.android.live.api.IMessageType
            public final int getIntType() {
                return -1;
            }

            @Override // com.bytedance.android.live.api.IMessageType
            public final int getIntTypeExt() {
                return -1;
            }

            @Override // com.bytedance.android.live.api.IMessageType
            public final String getWsMethod() {
                String method = this.a.baseMessage.method;
                Intrinsics.checkNotNullExpressionValue(method, "method");
                return method;
            }
        });
    }
}
