package X;

import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;

/* renamed from: X.12Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19782512Lk {

    @SerializedName("header")
    public C19782612Ll LIZ;

    @SerializedName("body")
    public byte[] LIZIZ;

    public static C19782512Lk LIZ(ProtoReader protoReader) throws IOException {
        C19782512Lk c19782512Lk = new C19782512Lk();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 1) {
                    if (iNextTag != 2) {
                        C1438450nQW.LIZIZ(protoReader);
                    } else {
                        c19782512Lk.LIZIZ = protoReader.readByteArray();
                    }
                } else {
                    C19782612Ll c19782612Ll = new C19782612Ll();
                    long jBeginMessage2 = protoReader.beginMessage();
                    while (true) {
                        int iNextTag2 = protoReader.nextTag();
                        if (iNextTag2 != -1) {
                            switch (iNextTag2) {
                                case 1:
                                    c19782612Ll.LIZ = (int) protoReader.readVarint64();
                                    break;
                                case 2:
                                    c19782612Ll.LIZIZ = protoReader.readString();
                                    break;
                                case 3:
                                    c19782612Ll.LIZJ = protoReader.readString();
                                    break;
                                case 4:
                                    c19782612Ll.LIZLLL = protoReader.readString();
                                    break;
                                case 5:
                                    c19782612Ll.LJ = protoReader.readVarint64();
                                    break;
                                case 6:
                                    c19782612Ll.LJFF = protoReader.readString();
                                    break;
                                default:
                                    C1438450nQW.LIZIZ(protoReader);
                                    break;
                            }
                        } else {
                            protoReader.endMessage(jBeginMessage2);
                            if (c19782612Ll.LIZ != -1) {
                                if (c19782612Ll.LJ != -1) {
                                    c19782512Lk.LIZ = c19782612Ll;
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
                if (c19782512Lk.LIZ == null) {
                    C19782612Ll c19782612Ll2 = new C19782612Ll();
                    c19782512Lk.LIZ = c19782612Ll2;
                    c19782612Ll2.LJ = System.currentTimeMillis();
                    c19782512Lk.LIZ.LIZ = 0;
                }
                return c19782512Lk;
            }
        }
    }
}
