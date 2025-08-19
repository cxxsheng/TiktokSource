package com.bytedance.android.live.network.response.pb;

import X.C1438450nQW;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;

/* loaded from: classes25.dex */
public class ProtoResponse {

    @SerializedName("body")
    public byte[] body;

    @SerializedName("header")
    public ProtoHeader header;

    public static ProtoResponse createFrom(ProtoReader protoReader) throws IOException {
        ProtoResponse protoResponse = new ProtoResponse();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 1) {
                    if (iNextTag != 2) {
                        C1438450nQW.LIZIZ(protoReader);
                    } else {
                        protoResponse.body = protoReader.readByteArray();
                    }
                } else {
                    ProtoHeader protoHeader = new ProtoHeader();
                    long jBeginMessage2 = protoReader.beginMessage();
                    while (true) {
                        int iNextTag2 = protoReader.nextTag();
                        if (iNextTag2 != -1) {
                            switch (iNextTag2) {
                                case 1:
                                    protoHeader.statusCode = (int) protoReader.readVarint64();
                                    break;
                                case 2:
                                    protoHeader.message = protoReader.readString();
                                    break;
                                case 3:
                                    protoHeader.prompts = protoReader.readString();
                                    break;
                                case 4:
                                    protoHeader.alert = protoReader.readString();
                                    break;
                                case 5:
                                    protoHeader.now = protoReader.readVarint64();
                                    break;
                                case 6:
                                    protoHeader.extraJsonString = protoReader.readString();
                                    break;
                                default:
                                    C1438450nQW.LIZIZ(protoReader);
                                    break;
                            }
                        } else {
                            protoReader.endMessage(jBeginMessage2);
                            if (protoHeader.statusCode != -1) {
                                if (protoHeader.now != -1) {
                                    protoResponse.header = protoHeader;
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
                if (protoResponse.header == null) {
                    ProtoHeader protoHeader2 = new ProtoHeader();
                    protoResponse.header = protoHeader2;
                    protoHeader2.now = System.currentTimeMillis();
                    protoResponse.header.statusCode = 0;
                }
                return protoResponse;
            }
        }
    }
}
