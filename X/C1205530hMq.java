package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205530hMq {
    public static final Object LIZIZ(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            return jsonElement.toString();
        }
        if (jsonElement instanceof JsonArray) {
            return jsonElement.toString();
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isNumber()) {
                return jsonPrimitive.getAsNumber();
            }
            if (jsonPrimitive.isString()) {
                return jsonPrimitive.getAsString();
            }
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown JsonPrimitive type: ");
            sb.append(jsonElement.getClass().getCanonicalName());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unknown JsonElement type: ");
        sb2.append(jsonElement.getClass().getCanonicalName());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public static final JSONObject LIZ(AiStatusRecordInfo aiStatusRecordInfo, AiCardClientDataHolder dataHolder) {
        long jLongValue;
        List list;
        boolean z;
        boolean z2;
        Integer num;
        Number number;
        Long lValueOf;
        Number number2;
        boolean z3;
        boolean z4;
        Long l;
        Integer num2;
        Number number3;
        Number number4;
        boolean z5;
        boolean z6;
        int iIntValue;
        long jLongValue2;
        long jLongValue3;
        int i;
        Intrinsics.checkNotNullParameter(aiStatusRecordInfo, "<this>");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        int size = 0;
        if (SearchTool.LJIIJJI()) {
            Long ts_end = aiStatusRecordInfo.getTs_end();
            if (ts_end != null) {
                jLongValue3 = ts_end.longValue();
            } else {
                jLongValue3 = 0;
            }
            if (jLongValue3 > 0) {
                StringBuilder sb = new StringBuilder();
                if (aiStatusRecordInfo.getTs_send() <= 0) {
                    sb.append("ts_send 错误");
                    sb.append('\n');
                    i = 1;
                } else {
                    i = 0;
                }
                if (aiStatusRecordInfo.getTs_request_answer() <= 0) {
                    i++;
                    sb.append("ts_request_answer 错误");
                    sb.append('\n');
                }
                if (aiStatusRecordInfo.getTs_show_query() <= 0) {
                    i++;
                    sb.append("ts_show_query 错误");
                    sb.append('\n');
                }
                if (aiStatusRecordInfo.getTs_receive_answer() <= 0) {
                    i++;
                    sb.append("ts_receive_answer 错误");
                    sb.append('\n');
                }
                if (aiStatusRecordInfo.getTs_client_receive_first_card() <= 0) {
                    i++;
                    sb.append("ts_client_receive_first_card 错误");
                    sb.append('\n');
                }
                if (aiStatusRecordInfo.getTs_client_render_first_card_start() <= 0) {
                    i++;
                    sb.append("ts_client_render_first_card_start 错误");
                    sb.append('\n');
                }
                if (aiStatusRecordInfo.getTs_client_render_first_card_end() <= 0) {
                    i++;
                    sb.append("ts_client_render_first_card_end 错误");
                    sb.append('\n');
                }
                if (i > 0) {
                    Intrinsics.checkNotNullExpressionValue(String.format("性能埋点异常：\nerrorCount: %d\n%s", Arrays.copyOf(new Object[]{Integer.valueOf(i), sb.toString()}, 2)), "format(...)");
                    C1740710vI2.LJIIIZ();
                }
            }
        }
        if (aiStatusRecordInfo.getTs_show_query() <= 0) {
            aiStatusRecordInfo.setTs_show_query(aiStatusRecordInfo.getTs_send());
        }
        try {
            Long ts_answer_render_first_word = aiStatusRecordInfo.getTs_answer_render_first_word();
            if (ts_answer_render_first_word != null) {
                jLongValue = ts_answer_render_first_word.longValue();
            } else {
                jLongValue = 0;
            }
            aiStatusRecordInfo.setSend_to_answer_render_first_word(jLongValue - aiStatusRecordInfo.getTs_send());
            aiStatusRecordInfo.setSend_to_receive_first_word(aiStatusRecordInfo.getTs_receive_first_word() - aiStatusRecordInfo.getTs_send());
            aiStatusRecordInfo.setSend_to_show_query(aiStatusRecordInfo.getTs_show_query() - aiStatusRecordInfo.getTs_send());
            C011V.LIZ.getClass();
            boolean z7 = C011V.LIZIZ;
            if (!z7) {
                aiStatusRecordInfo.setSend_to_receive_answer(aiStatusRecordInfo.getTs_receive_answer() - aiStatusRecordInfo.getTs_send());
                long ts_receive_last_word = aiStatusRecordInfo.getTs_receive_last_word() - aiStatusRecordInfo.getTs_receive_first_word();
                Integer answer_length = aiStatusRecordInfo.getAnswer_length();
                if (answer_length != null) {
                    iIntValue = answer_length.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue > 0) {
                    long ts_answer_render_last_word = aiStatusRecordInfo.getTs_answer_render_last_word();
                    Long ts_answer_render_first_word2 = aiStatusRecordInfo.getTs_answer_render_first_word();
                    if (ts_answer_render_first_word2 != null) {
                        jLongValue2 = ts_answer_render_first_word2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    float f = ts_answer_render_last_word - jLongValue2;
                    Intrinsics.checkNotNull(aiStatusRecordInfo.getAnswer_length());
                    aiStatusRecordInfo.setRender_cost_per_word(Float.valueOf(f / r0.intValue()));
                    Intrinsics.checkNotNull(aiStatusRecordInfo.getAnswer_length());
                    aiStatusRecordInfo.setReceive_cost_per_word(Float.valueOf(ts_receive_last_word / r0.intValue()));
                }
            }
            aiStatusRecordInfo.setRequest_recommend_to_receive_recommend(aiStatusRecordInfo.getTs_receive_recommend() - aiStatusRecordInfo.getTs_receive_recommend_request_signal());
            HashMap<String, Object> extra = aiStatusRecordInfo.getExtra();
            if (z7) {
                aiStatusRecordInfo.setAnswer_length(null);
                aiStatusRecordInfo.setClient_answers_length(null);
                aiStatusRecordInfo.setTs_answer_render_first_word(null);
                aiStatusRecordInfo.setTs_answer_render_done(null);
                Object obj = extra.get("cnt_card_render_text_words");
                if (obj != null) {
                    if (!(obj instanceof Number)) {
                        obj = null;
                    }
                    if (obj != null) {
                        if (obj instanceof Integer) {
                            num2 = (Integer) obj;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null && num2.intValue() > 0) {
                            aiStatusRecordInfo.setAnswer_length(num2);
                            aiStatusRecordInfo.setClient_answers_length(num2);
                            Object obj2 = extra.get("tc_card_render_text_time");
                            if (obj2 instanceof Number) {
                                number3 = (Number) obj2;
                            } else {
                                number3 = null;
                            }
                            if (number3 != null) {
                                Float fValueOf = Float.valueOf(number3.floatValue());
                                if (fValueOf.floatValue() > 0.0f) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    fValueOf = null;
                                }
                                if (fValueOf != null) {
                                    aiStatusRecordInfo.setRender_cost_per_word(Float.valueOf(fValueOf.floatValue() / num2.intValue()));
                                }
                            }
                            Object obj3 = extra.get("tc_card_receive_text_time");
                            if (obj3 instanceof Number) {
                                number4 = (Number) obj3;
                            } else {
                                number4 = null;
                            }
                            if (number4 != null) {
                                Long lValueOf2 = Long.valueOf(number4.longValue());
                                if (lValueOf2.longValue() > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z5) {
                                    lValueOf2 = null;
                                }
                                if (lValueOf2 != null) {
                                    aiStatusRecordInfo.setReceive_cost_per_word(Float.valueOf(lValueOf2.longValue() / num2.intValue()));
                                }
                            }
                        }
                    }
                }
                Object obj4 = extra.get("ts_card_render_first_word");
                if (obj4 instanceof Number) {
                    number = (Number) obj4;
                } else {
                    number = null;
                }
                if (number == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(number.longValue());
                }
                aiStatusRecordInfo.setTs_answer_render_first_word(lValueOf);
                Object obj5 = extra.get("ts_card_render_last_word");
                if (obj5 != null) {
                    if ((obj5 instanceof Long) && ((Number) obj5).longValue() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        obj5 = null;
                    }
                    if (obj5 != null) {
                        if (obj5 instanceof Long) {
                            l = (Long) obj5;
                        } else {
                            l = null;
                        }
                        aiStatusRecordInfo.setTs_answer_render_done(l);
                    }
                }
                Object obj6 = extra.get("ts_card_receive_first_word");
                if (obj6 instanceof Number) {
                    number2 = (Number) obj6;
                } else {
                    number2 = null;
                }
                if (number2 != null) {
                    Long lValueOf3 = Long.valueOf(number2.longValue());
                    if (lValueOf3.longValue() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        lValueOf3 = null;
                    }
                    if (lValueOf3 != null) {
                        long jLongValue4 = lValueOf3.longValue();
                        if (jLongValue4 >= aiStatusRecordInfo.getTs_send()) {
                            aiStatusRecordInfo.setSend_to_receive_answer(jLongValue4 - aiStatusRecordInfo.getTs_send());
                        }
                    }
                }
            }
            Object obj7 = extra.get("cnt_card_render_origin_text_words");
            if (obj7 != null) {
                if ((obj7 instanceof Integer) && ((Number) obj7).intValue() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    obj7 = null;
                }
                if (obj7 != null) {
                    if (obj7 instanceof Integer) {
                        num = (Integer) obj7;
                    } else {
                        num = null;
                    }
                    aiStatusRecordInfo.setOriginal_answer_length(num);
                }
            }
            Object obj8 = extra.get("card_render_status");
            if (obj8 instanceof List) {
                list = (List) obj8;
            } else {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj9 : list) {
                    int iIntValue2 = ((Number) obj9).intValue();
                    if (iIntValue2 != 1 && iIntValue2 != 7 && iIntValue2 != 8) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList.add(obj9);
                    }
                }
                size = arrayList.size();
            }
            aiStatusRecordInfo.setCnt_card_render_fail(size);
            return aiStatusRecordInfo.toJSONObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.dat.ais2", "getSendMobData", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AiStatusRecordInfo sendMob error ");
            sb2.append(e);
            C1200500hEj.LIZ(StringBuilderCache.release(sb2));
            return null;
        }
    }
}
