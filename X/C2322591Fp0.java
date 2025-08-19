package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.OperationEnum;
import com.bytedance.ies.hunter.ability.SchemaOperation;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.model.SchemaInjectItem;
import com.bytedance.ies.hunter.model.SchemaProcessors;
import com.bytedance.ies.hunter.model.TaskItem;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Fp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322591Fp0 {
    public static void LIZ(final List schemaOperationList, HunterContext hunterContext, SchemaProcessors schemaProcessors) {
        List<TaskItem> taskList;
        InterfaceC21543219Cp interfaceC21543219Cp;
        Intrinsics.checkNotNullParameter(schemaOperationList, "schemaOperationList");
        if (schemaProcessors != null && (taskList = schemaProcessors.getTaskList()) != null) {
            for (final TaskItem taskItem : taskList) {
                String type = taskItem.getType();
                if (type == null) {
                    type = "jsb_precall";
                }
                if (Intrinsics.areEqual(type, "jsb_precall")) {
                    String jsbName = taskItem.getJsbName();
                    if (jsbName != null && jsbName.length() > 0 && (interfaceC21543219Cp = C1561920qdf.LJII) != null) {
                        interfaceC21543219Cp.LIZ(taskItem.getJsbName(), null, new InterfaceC21543119Co() { // from class: X.1Fp1
                            @Override // X.InterfaceC21543119Co
                            public final void onFailure(String e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("jsbName", taskItem.getJsbName());
                                linkedHashMap.put("message", e);
                                EnsureManager.ensureNotReachHere("HunterProcessorsFailed", linkedHashMap);
                            }

                            @Override // X.InterfaceC21543119Co
                            public final void onSuccess(JSONObject result) {
                                Object objOpt;
                                List listSplit$default;
                                JSONObject jSONObject;
                                Intrinsics.checkNotNullParameter(result, "result");
                                if (taskItem.getInject() != null && (!r0.isEmpty())) {
                                    try {
                                        List<SchemaInjectItem> inject = taskItem.getInject();
                                        List<SchemaOperation> list = schemaOperationList;
                                        for (SchemaInjectItem schemaInjectItem : inject) {
                                            String value = schemaInjectItem.getValue();
                                            if (value != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{"."}, false, 0, 6, (Object) null)) != null) {
                                                objOpt = result;
                                                int i = 0;
                                                for (Object obj : listSplit$default) {
                                                    int i2 = i + 1;
                                                    if (i < 0) {
                                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                    }
                                                    String str = (String) obj;
                                                    if ((objOpt instanceof JSONObject) && (jSONObject = (JSONObject) objOpt) != null) {
                                                        objOpt = jSONObject.opt(str);
                                                    } else {
                                                        objOpt = null;
                                                    }
                                                    i = i2;
                                                }
                                            } else {
                                                objOpt = result;
                                            }
                                            SchemaOperation schemaOperation = new SchemaOperation();
                                            schemaOperation.setOperation(OperationEnum.ADD_QUERY_ITEM);
                                            schemaOperation.setKey(schemaInjectItem.getKey());
                                            schemaOperation.setValue(String.valueOf(objOpt));
                                            list.add(schemaOperation);
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.hu.abi.HunterSchemaProcessors$Companion$processSchemaDataProcessor$1$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }, hunterContext);
                    }
                } else if (Intrinsics.areEqual(type, "edit_schema") && taskItem.getParams() != null) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(taskItem.getParams().toString()).optJSONArray("operations");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                                String strOptString = jSONObject.optString("operation");
                                String strOptString2 = jSONObject.optString("key");
                                String strOptString3 = jSONObject.optString("value");
                                if (Intrinsics.areEqual(strOptString, "add_query_item")) {
                                    SchemaOperation schemaOperation = new SchemaOperation();
                                    schemaOperation.setOperation(OperationEnum.ADD_QUERY_ITEM);
                                    schemaOperation.setKey(strOptString2);
                                    schemaOperation.setValue(strOptString3);
                                    ((ArrayList) schemaOperationList).add(schemaOperation);
                                } else if (Intrinsics.areEqual(strOptString, "delete_query_item")) {
                                    SchemaOperation schemaOperation2 = new SchemaOperation();
                                    schemaOperation2.setOperation(OperationEnum.DELETE_QUERY_ITEM);
                                    schemaOperation2.setKey(strOptString2);
                                    ((ArrayList) schemaOperationList).add(schemaOperation2);
                                }
                            }
                        }
                    } catch (Error e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.hu.abi.HunterSchemaProcessors$Companion", "processSchemaDataProcessor", "java/lang/Error", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
