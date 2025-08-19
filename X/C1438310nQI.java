package X;

import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufMessageDefinitions;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0nQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438310nQI {
    public static final /* synthetic */ int LIZJ = 0;
    public final ExternalProtobufMessageDefinitions LIZ;
    public final ExternalProtobufShrinkConfigs LIZIZ;

    public C1438310nQI(ExternalProtobufMessageDefinitions definitions, ExternalProtobufShrinkConfigs shrinkConfigs) {
        Intrinsics.checkNotNullParameter(definitions, "definitions");
        Intrinsics.checkNotNullParameter(shrinkConfigs, "shrinkConfigs");
        this.LIZ = definitions;
        this.LIZIZ = shrinkConfigs;
    }

    public final JSONObject LIZ(ExternalProtobufMessageDefinitions.Message message, ProtoReader protoReader, C1438550nQg c1438550nQg) {
        C1438550nQg c1438550nQg2;
        Map<String, C1438550nQg> map;
        Set<String> set;
        JSONObject jSONObject = new JSONObject();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                protoReader.endMessage(jBeginMessage);
                return jSONObject;
            }
            C1438280nQF c1438280nQF = message.LIZ.get(iNextTag);
            if (c1438280nQF != null && (c1438550nQg == null || (set = c1438550nQg.LIZIZ) == null || set.contains(c1438280nQF.LIZ))) {
                C1438550nQg c1438550nQg3 = null;
                if (c1438280nQF.LIZLLL) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(c1438280nQF.LIZ);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                        jSONObject.put(c1438280nQF.LIZ, jSONArrayOptJSONArray);
                    }
                    if (c1438550nQg != null) {
                        Map<String, C1438550nQg> map2 = c1438550nQg.LIZJ;
                        if (map2 != null && (c1438550nQg2 = map2.get(c1438280nQF.LIZ)) != null) {
                            C1438590nQk c1438590nQk = (C1438590nQk) c1438550nQg2.LIZLLL.get(C1438590nQk.class);
                            if (c1438590nQk == null || jSONArrayOptJSONArray.length() < c1438590nQk.LIZIZ) {
                                if (c1438550nQg != null) {
                                }
                            }
                        }
                        Map<String, C1438550nQg> map3 = c1438550nQg.LIZJ;
                        if (map3 != null) {
                            c1438550nQg3 = map3.get(c1438280nQF.LIZ);
                        }
                    }
                    jSONArrayOptJSONArray.put(LIZIZ(c1438280nQF, protoReader, c1438550nQg3));
                } else {
                    if (c1438550nQg != null && (map = c1438550nQg.LIZJ) != null) {
                        c1438550nQg3 = map.get(c1438280nQF.LIZ);
                    }
                    Object objLIZIZ = LIZIZ(c1438280nQF, protoReader, c1438550nQg3);
                    if (objLIZIZ instanceof Pair) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(c1438280nQF.LIZ);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                            jSONObject.put(c1438280nQF.LIZ, jSONObjectOptJSONObject);
                        }
                        Pair pair = (Pair) objLIZIZ;
                        String strValueOf = String.valueOf(pair.getFirst());
                        Object second = pair.getSecond();
                        if (second != null) {
                            jSONObjectOptJSONObject.put(strValueOf, second);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("decodedFieldData has null value: ");
                            sb.append(objLIZIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalArgumentException(strRelease);
                        }
                    } else {
                        jSONObject.put(c1438280nQF.LIZ, objLIZIZ);
                    }
                }
            }
            C1438450nQW.LIZIZ(protoReader);
        }
    }

    public final Object LIZIZ(C1438280nQF c1438280nQF, ProtoReader protoReader, C1438550nQg c1438550nQg) throws IOException {
        Object objLIZ;
        boolean z;
        C1438550nQg c1438550nQg2;
        C1438580nQj c1438580nQj;
        C1438550nQg c1438550nQg3;
        C1438570nQi c1438570nQi;
        int i = c1438280nQF.LIZJ;
        if (i != 20) {
            if (i == 21) {
                Pair<C1438270nQE, C1438290nQG> pair = c1438280nQF.LJFF;
                if (pair != null) {
                    C1438270nQE first = pair.getFirst();
                    C1438290nQG second = c1438280nQF.LJFF.getSecond();
                    long jBeginMessage = protoReader.beginMessage();
                    Object objLIZIZ = null;
                    Object objLIZIZ2 = null;
                    while (true) {
                        int iNextTag = protoReader.nextTag();
                        if (iNextTag == -1) {
                            protoReader.endMessage(jBeginMessage);
                            if (objLIZIZ != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (objLIZIZ2 != null) {
                                    objLIZ = new Pair(objLIZIZ, objLIZIZ2);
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
                                if (c1438550nQg != null && (c1438580nQj = (C1438580nQj) c1438550nQg.LIZLLL.get(C1438580nQj.class)) != null) {
                                    c1438550nQg2 = c1438580nQj.LIZIZ;
                                } else {
                                    c1438550nQg2 = null;
                                }
                                objLIZIZ2 = LIZIZ(second, protoReader, c1438550nQg2);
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
                            if (c1438550nQg != null && (c1438570nQi = (C1438570nQi) c1438550nQg.LIZLLL.get(C1438570nQi.class)) != null) {
                                c1438550nQg3 = c1438570nQi.LIZIZ;
                            } else {
                                c1438550nQg3 = null;
                            }
                            objLIZIZ = LIZIZ(first, protoReader, c1438550nQg3);
                        }
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("type of [");
                    sb4.append(c1438280nQF.LIZ);
                    sb4.append("] is map but lacks mapInfo");
                    String strRelease4 = StringBuilderCache.release(sb4);
                    strRelease4.toString();
                    throw new IllegalStateException(strRelease4);
                }
            } else {
                switch (i) {
                    case 0:
                        objLIZ = Boolean.valueOf(C1438450nQW.LIZ(protoReader));
                        break;
                    case 1:
                        objLIZ = protoReader.readByteArray();
                        break;
                    case 2:
                        objLIZ = Double.valueOf(Double.longBitsToDouble(protoReader.readFixed64()));
                        break;
                    case 3:
                        objLIZ = Float.valueOf(Float.intBitsToFloat(protoReader.readFixed32()));
                        break;
                    case 4:
                    case 7:
                        objLIZ = Integer.valueOf(protoReader.readVarint32());
                        break;
                    case 5:
                    case 8:
                        objLIZ = Long.valueOf(protoReader.readVarint64());
                        break;
                    case 6:
                        objLIZ = protoReader.readString();
                        break;
                    default:
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("field type [");
                        sb5.append(c1438280nQF.LIZJ);
                        sb5.append("] is not supported");
                        String strRelease5 = StringBuilderCache.release(sb5);
                        strRelease5.toString();
                        throw new IllegalStateException(strRelease5);
                }
            }
        } else {
            String str = c1438280nQF.LJ;
            if (str != null) {
                ExternalProtobufMessageDefinitions.Message messageLIZ = this.LIZ.LIZ(str);
                if (messageLIZ != null) {
                    objLIZ = LIZ(messageLIZ, protoReader, c1438550nQg);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("message with fqName [");
                    sb6.append(c1438280nQF.LJ);
                    sb6.append("] not found");
                    String strRelease6 = StringBuilderCache.release(sb6);
                    strRelease6.toString();
                    throw new IllegalStateException(strRelease6);
                }
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("field [");
                sb7.append(c1438280nQF.LIZ);
                sb7.append("] is pointing to fqName but not found in def");
                String strRelease7 = StringBuilderCache.release(sb7);
                strRelease7.toString();
                throw new IllegalStateException(strRelease7);
            }
        }
        Intrinsics.checkNotNull(objLIZ);
        return objLIZ;
    }
}
