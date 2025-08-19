package X;

import android.util.SparseArray;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.protobuf.ExternalProtobufMessageDefinitions;
import com.bytedance.android.annie.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nQJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438320nQJ implements IExternalProtobufDecoder {
    public static final /* synthetic */ int LIZJ = 0;
    public final ExternalProtobufMessageDefinitions LIZ;
    public final ExternalProtobufShrinkConfigs LIZIZ;

    public C1438320nQJ(ExternalProtobufMessageDefinitions definitions, ExternalProtobufShrinkConfigs shrinkConfigs) {
        Intrinsics.checkNotNullParameter(definitions, "definitions");
        Intrinsics.checkNotNullParameter(shrinkConfigs, "shrinkConfigs");
        this.LIZ = definitions;
        this.LIZIZ = shrinkConfigs;
    }

    @Override // com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder
    public final boolean LIZ(String dataMessageName, String str) {
        Intrinsics.checkNotNullParameter(dataMessageName, "dataMessageName");
        if (this.LIZ.LIZ(dataMessageName) == null) {
            return false;
        }
        if (str != null && this.LIZ.LIZ(str) == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder
    public final JSONObject LIZIZ(String messageName, byte[] body) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messageName, "messageName");
        ProtoReader protoReader = new ProtoReader();
        protoReader.setup(new C12XH(body));
        ExternalProtobufMessageDefinitions.Message messageLIZ = this.LIZ.LIZ(messageName);
        if (messageLIZ != null) {
            return LIZJ(messageLIZ, protoReader, null, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data message [");
        sb.append(messageName);
        sb.append("] definition not found");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final JSONObject LIZJ(ExternalProtobufMessageDefinitions.Message message, ProtoReader protoReader, C1438460nQX c1438460nQX, boolean z) throws JSONException, IOException {
        Object jSONObject;
        Set<String> set;
        C1438460nQX c1438460nQX2;
        Map<String, C1438460nQX> map;
        Set<String> set2;
        JSONObject jSONObject2 = new JSONObject();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            C1438460nQX c1438460nQX3 = null;
            if (iNextTag == -1) {
                protoReader.endMessage(jBeginMessage);
                if (z) {
                    SparseArray<C1438340nQL> sparseArray = message.LIZ;
                    for (int i = 0; i < sparseArray.size(); i++) {
                        C1438340nQL c1438340nQLValueAt = sparseArray.valueAt(i);
                        if (c1438340nQLValueAt != null && !jSONObject2.has(c1438340nQLValueAt.LIZ) && (c1438460nQX == null || (set = c1438460nQX.LIZIZ) == null || set.contains(sparseArray.valueAt(i).LIZ))) {
                            if (c1438340nQLValueAt.LIZLLL) {
                                jSONObject2.put(c1438340nQLValueAt.LIZ, new JSONArray());
                            } else {
                                int i2 = c1438340nQLValueAt.LIZJ;
                                if (i2 != 21) {
                                    switch (i2) {
                                        case 0:
                                            jSONObject = Boolean.FALSE;
                                            break;
                                        case 1:
                                        case 6:
                                            jSONObject = "";
                                            break;
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 7:
                                        case 8:
                                            jSONObject = 0;
                                            break;
                                        default:
                                            jSONObject = -1;
                                            break;
                                    }
                                } else {
                                    jSONObject = new JSONObject();
                                }
                                if ((!Intrinsics.areEqual(jSONObject, (Object) (-1))) && jSONObject != null) {
                                    jSONObject2.put(c1438340nQLValueAt.LIZ, jSONObject);
                                }
                            }
                        }
                    }
                }
                return jSONObject2;
            }
            C1438340nQL c1438340nQL = message.LIZ.get(iNextTag);
            if (c1438340nQL != null && (c1438460nQX == null || (set2 = c1438460nQX.LIZIZ) == null || set2.contains(c1438340nQL.LIZ))) {
                if (c1438340nQL.LIZLLL) {
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(c1438340nQL.LIZ);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                        jSONObject2.put(c1438340nQL.LIZ, jSONArrayOptJSONArray);
                    }
                    if (c1438460nQX != null) {
                        Map<String, C1438460nQX> map2 = c1438460nQX.LIZJ;
                        if (map2 != null && (c1438460nQX2 = map2.get(c1438340nQL.LIZ)) != null) {
                            C1438510nQc c1438510nQc = (C1438510nQc) c1438460nQX2.LIZLLL.get(C1438510nQc.class);
                            if (c1438510nQc == null || jSONArrayOptJSONArray.length() < c1438510nQc.LIZIZ) {
                                if (c1438460nQX != null) {
                                }
                            }
                        }
                        Map<String, C1438460nQX> map3 = c1438460nQX.LIZJ;
                        if (map3 != null) {
                            c1438460nQX3 = map3.get(c1438340nQL.LIZ);
                        }
                    }
                    jSONArrayOptJSONArray.put(LIZLLL(c1438340nQL, protoReader, c1438460nQX3, z));
                } else {
                    if (c1438460nQX != null && (map = c1438460nQX.LIZJ) != null) {
                        c1438460nQX3 = map.get(c1438340nQL.LIZ);
                    }
                    Object objLIZLLL = LIZLLL(c1438340nQL, protoReader, c1438460nQX3, z);
                    if (objLIZLLL instanceof Pair) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(c1438340nQL.LIZ);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                            jSONObject2.put(c1438340nQL.LIZ, jSONObjectOptJSONObject);
                        }
                        Pair pair = (Pair) objLIZLLL;
                        String strValueOf = String.valueOf(pair.getFirst());
                        Object second = pair.getSecond();
                        if (second != null) {
                            jSONObjectOptJSONObject.put(strValueOf, second);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("decodedFieldData has null value: ");
                            sb.append(objLIZLLL);
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalArgumentException(strRelease);
                        }
                    } else {
                        jSONObject2.put(c1438340nQL.LIZ, objLIZLLL);
                    }
                }
            }
            C1438450nQW.LIZIZ(protoReader);
        }
    }

    public final Object LIZLLL(C1438340nQL c1438340nQL, ProtoReader protoReader, C1438460nQX c1438460nQX, boolean z) throws IOException {
        Object objLIZJ;
        boolean z2;
        C1438460nQX c1438460nQX2;
        C1438500nQb c1438500nQb;
        C1438460nQX c1438460nQX3;
        C1438490nQa c1438490nQa;
        int i = c1438340nQL.LIZJ;
        if (i != 20) {
            if (i == 21) {
                Pair<C1438360nQN, C1438370nQO> pair = c1438340nQL.LJFF;
                if (pair != null) {
                    C1438360nQN first = pair.getFirst();
                    C1438370nQO second = c1438340nQL.LJFF.getSecond();
                    long jBeginMessage = protoReader.beginMessage();
                    Object objLIZLLL = null;
                    Object objLIZLLL2 = null;
                    while (true) {
                        int iNextTag = protoReader.nextTag();
                        if (iNextTag == -1) {
                            protoReader.endMessage(jBeginMessage);
                            if (objLIZLLL != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                if (objLIZLLL2 != null) {
                                    objLIZJ = new Pair(objLIZLLL, objLIZLLL2);
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("malformed data: value of type [");
                                    sb.append(second);
                                    sb.append("] in map is null");
                                    String strRelease = StringBuilderCache.release(sb);
                                    strRelease.toString();
                                    throw new IllegalStateException(strRelease);
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("malformed data: key of type [");
                                sb2.append(first);
                                sb2.append("] in map is null");
                                String strRelease2 = StringBuilderCache.release(sb2);
                                strRelease2.toString();
                                throw new IllegalStateException(strRelease2);
                            }
                        } else if (iNextTag != 1) {
                            if (iNextTag == 2) {
                                if (c1438460nQX != null && (c1438500nQb = (C1438500nQb) c1438460nQX.LIZLLL.get(C1438500nQb.class)) != null) {
                                    c1438460nQX2 = c1438500nQb.LIZIZ;
                                } else {
                                    c1438460nQX2 = null;
                                }
                                objLIZLLL2 = LIZLLL(second, protoReader, c1438460nQX2, z);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("unknown tag [");
                                sb3.append(iNextTag);
                                sb3.append("] for map");
                                String strRelease3 = StringBuilderCache.release(sb3);
                                strRelease3.toString();
                                throw new IllegalStateException(strRelease3);
                            }
                        } else {
                            if (c1438460nQX != null && (c1438490nQa = (C1438490nQa) c1438460nQX.LIZLLL.get(C1438490nQa.class)) != null) {
                                c1438460nQX3 = c1438490nQa.LIZIZ;
                            } else {
                                c1438460nQX3 = null;
                            }
                            objLIZLLL = LIZLLL(first, protoReader, c1438460nQX3, z);
                        }
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("type of [");
                    sb4.append(c1438340nQL.LIZ);
                    sb4.append("] is map but lacks mapInfo");
                    String strRelease4 = StringBuilderCache.release(sb4);
                    strRelease4.toString();
                    throw new IllegalStateException(strRelease4);
                }
            } else {
                switch (i) {
                    case 0:
                        objLIZJ = Boolean.valueOf(C1438450nQW.LIZ(protoReader));
                        break;
                    case 1:
                        objLIZJ = protoReader.readByteArray();
                        break;
                    case 2:
                        objLIZJ = Double.valueOf(Double.longBitsToDouble(protoReader.readFixed64()));
                        break;
                    case 3:
                        objLIZJ = Float.valueOf(Float.intBitsToFloat(protoReader.readFixed32()));
                        break;
                    case 4:
                    case 7:
                        objLIZJ = Integer.valueOf(protoReader.readVarint32());
                        break;
                    case 5:
                    case 8:
                        objLIZJ = Long.valueOf(protoReader.readVarint64());
                        break;
                    case 6:
                        objLIZJ = protoReader.readString();
                        break;
                    default:
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("field type [");
                        sb5.append(c1438340nQL.LIZJ);
                        sb5.append("] is not supported");
                        String strRelease5 = StringBuilderCache.release(sb5);
                        strRelease5.toString();
                        throw new IllegalStateException(strRelease5);
                }
            }
        } else {
            String str = c1438340nQL.LJ;
            if (str != null) {
                ExternalProtobufMessageDefinitions.Message messageLIZ = this.LIZ.LIZ(str);
                if (messageLIZ != null) {
                    objLIZJ = LIZJ(messageLIZ, protoReader, c1438460nQX, z);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("message with fqName [");
                    sb6.append(c1438340nQL.LJ);
                    sb6.append("] not found");
                    String strRelease6 = StringBuilderCache.release(sb6);
                    strRelease6.toString();
                    throw new IllegalStateException(strRelease6);
                }
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("field [");
                sb7.append(c1438340nQL.LIZ);
                sb7.append("] is pointing to fqName but not found in def");
                String strRelease7 = StringBuilderCache.release(sb7);
                strRelease7.toString();
                throw new IllegalStateException(strRelease7);
            }
        }
        Intrinsics.checkNotNullExpressionValue(objLIZJ, "when (field.type) {\n    … is not supported\")\n    }");
        return objLIZJ;
    }

    @Override // com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder
    public final JSONObject createResponseObject(byte[] body, String dataMessageName, String str, String str2, String str3, boolean z, boolean z2, String str4) throws JSONException, IOException {
        ExternalProtobufMessageDefinitions.Message messageLIZ;
        JSONArray jSONArray;
        ExternalProtobufMessageDefinitions.Message messageLIZ2;
        C1438460nQX c1438460nQX;
        C1438460nQX c1438460nQX2;
        String str5;
        C1429820nCb c1429820nCb;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(dataMessageName, "dataMessageName");
        JSONObject jSONObject = new JSONObject();
        ProtoReader protoReader = new ProtoReader();
        protoReader.setup(new C12XH(body));
        C1438330nQK c1438330nQKLIZ = C1438330nQK.LIZ(protoReader);
        Intrinsics.checkNotNullExpressionValue(c1438330nQKLIZ, "createFrom(\n            …y.create(body))\n        )");
        jSONObject.put("status_code", c1438330nQKLIZ.LIZ.LIZ);
        if (c1438330nQKLIZ.LIZ.LIZ == 0) {
            ExternalProtobufMessageDefinitions.Message messageLIZ3 = this.LIZ.LIZ(dataMessageName);
            if (messageLIZ3 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("now", c1438330nQKLIZ.LIZ.LJ);
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                if (z2) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = null;
                }
                byte[] bArr = c1438330nQKLIZ.LIZIZ;
                if (bArr != null) {
                    protoReader.setup(new C12XH(bArr));
                    long jBeginMessage = protoReader.beginMessage();
                    while (true) {
                        int iNextTag = protoReader.nextTag();
                        if (iNextTag == -1) {
                            break;
                        }
                        if (iNextTag != 1) {
                            if (iNextTag == 2 && str != null && (messageLIZ2 = this.LIZ.LIZ(str)) != null) {
                                ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs = this.LIZIZ;
                                if (str3 != null) {
                                    c1438460nQX = (C1438460nQX) ((LinkedHashMap) externalProtobufShrinkConfigs.LIZ).get(str3);
                                } else {
                                    externalProtobufShrinkConfigs.getClass();
                                    c1438460nQX = null;
                                }
                                JSONObject jSONObjectLIZJ = LIZJ(messageLIZ2, protoReader, c1438460nQX, z);
                                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    jSONObject2.put(next, jSONObjectLIZJ.get(next));
                                }
                            } else {
                                C1438450nQW.LIZIZ(protoReader);
                            }
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs2 = this.LIZIZ;
                            if (str2 != null) {
                                c1438460nQX2 = (C1438460nQX) ((LinkedHashMap) externalProtobufShrinkConfigs2.LIZ).get(str2);
                            } else {
                                externalProtobufShrinkConfigs2.getClass();
                                c1438460nQX2 = null;
                            }
                            JSONObject jSONObjectLIZJ2 = LIZJ(messageLIZ3, protoReader, c1438460nQX2, z);
                            if (z2) {
                                if (jSONArray != null) {
                                    jSONArray.put(jSONObjectLIZJ2);
                                }
                            } else {
                                jSONObject.put("data", jSONObjectLIZJ2);
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("data_message_name", dataMessageName);
                            jSONObject3.put("complete_idl_fields", z);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("duration", jCurrentTimeMillis2);
                            JSONObject jSONObject5 = new JSONObject();
                            AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get("host");
                            if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str5 = c1429820nCb.LIZ) == null) {
                                str5 = "88888";
                            }
                            jSONObject5.put("virtual_aid", str5);
                            interfaceC1458630nx4LJZ.LIZIZ(null, "latch_pb_decode_time", str4, jSONObject3, jSONObject4, null, jSONObject5, 1, null);
                        }
                    }
                    protoReader.endMessage(jBeginMessage);
                    if (z2) {
                        jSONObject.put("data", jSONArray);
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("data message [");
                sb.append(dataMessageName);
                sb.append("] definition not found");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        } else {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("message", c1438330nQKLIZ.LIZ.LIZIZ);
            jSONObject6.put("prompts", c1438330nQKLIZ.LIZ.LIZJ);
            jSONObject6.put("alert", c1438330nQKLIZ.LIZ.LIZLLL);
            jSONObject.put("data", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("now", c1438330nQKLIZ.LIZ.LJ);
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject7);
            if (str != null) {
                messageLIZ = this.LIZ.LIZ(str);
            } else {
                messageLIZ = null;
            }
            String str6 = c1438330nQKLIZ.LIZ.LJFF;
            if (messageLIZ != null && str6 != null && str6.length() != 0) {
                JSONObject jSONObject8 = new JSONObject(str6);
                Iterator<String> itKeys2 = jSONObject8.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "json.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject7.put(next2, jSONObject8.get(next2));
                }
            }
        }
        return jSONObject;
    }
}
