package X;

import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;

/* renamed from: X.0nQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438330nQK {

    @SerializedName("header")
    public C1438350nQM LIZ;

    @SerializedName("body")
    public byte[] LIZIZ;

    public static C1438330nQK LIZ(ProtoReader protoReader) throws IOException {
        C1438330nQK c1438330nQK = new C1438330nQK();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 1) {
                    if (iNextTag != 2) {
                        C1438450nQW.LIZIZ(protoReader);
                    } else {
                        c1438330nQK.LIZIZ = protoReader.readByteArray();
                    }
                } else {
                    C1438350nQM c1438350nQM = new C1438350nQM();
                    long jBeginMessage2 = protoReader.beginMessage();
                    while (true) {
                        int iNextTag2 = protoReader.nextTag();
                        if (iNextTag2 != -1) {
                            switch (iNextTag2) {
                                case 1:
                                    c1438350nQM.LIZ = (int) protoReader.readVarint64();
                                    break;
                                case 2:
                                    c1438350nQM.LIZIZ = protoReader.readString();
                                    break;
                                case 3:
                                    c1438350nQM.LIZJ = protoReader.readString();
                                    break;
                                case 4:
                                    c1438350nQM.LIZLLL = protoReader.readString();
                                    break;
                                case 5:
                                    c1438350nQM.LJ = protoReader.readVarint64();
                                    break;
                                case 6:
                                    c1438350nQM.LJFF = protoReader.readString();
                                    break;
                                default:
                                    C1438450nQW.LIZIZ(protoReader);
                                    break;
                            }
                        } else {
                            protoReader.endMessage(jBeginMessage2);
                            if (c1438350nQM.LIZ != -1) {
                                if (c1438350nQM.LJ != -1) {
                                    c1438330nQK.LIZ = c1438350nQM;
                                } else {
                                    throw new IOException("Invalid protobuf data: missing header.now!");
                                }
                            } else {
                                throw new IOException("Invalid protobuf data: missing header.statusCode!");
                            }
                        }
                    }
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                if (c1438330nQK.LIZ != null) {
                    return c1438330nQK;
                }
                throw new IOException("Invalid protobuf data: response.header is null!");
            }
        }
    }
}
