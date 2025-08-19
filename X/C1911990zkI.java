package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0zkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911990zkI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(BaseDitoModel baseDitoModel) {
        DitoNode ditoNode;
        List<DitoActionModel> actions;
        Object next;
        Object obj;
        Object obj2;
        Object obj3;
        Map map;
        if (baseDitoModel == null || (ditoNode = baseDitoModel.LIZIZ.LIZ) == null || (actions = ditoNode.getActions("refresh")) == null) {
            return null;
        }
        Iterator<T> it = actions.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((DitoActionModel) next).getType(), "request")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        DitoActionModel ditoActionModel = (DitoActionModel) next;
        if (ditoActionModel == null) {
            return null;
        }
        if (ditoActionModel.getDitoParams() == null) {
            Map<String, Object> params = ditoActionModel.getParams();
            if (params != null) {
                obj2 = params.get("dito_params");
            } else {
                obj2 = null;
            }
            if (TypeIntrinsics.isMutableMap(obj2) && (map = (Map) obj2) != null) {
                obj3 = map.get("status_view_tag");
            } else {
                obj3 = null;
            }
            if (!(obj3 instanceof String)) {
                return null;
            }
            return (String) obj3;
        }
        Map<String, Object> ditoParams = ditoActionModel.getDitoParams();
        if (ditoParams != null) {
            obj = ditoParams.get("status_view_tag");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public static String LIZ(BaseDitoModel baseDitoModel) {
        List<DitoActionModel> arrayList;
        Map<String, Object> ditoParams;
        Object obj;
        List<Map> list;
        Object obj2;
        if (baseDitoModel == null) {
            return null;
        }
        DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
        if (ditoNode == null || (arrayList = ditoNode.getActions("refresh")) == null) {
            arrayList = new ArrayList<>();
        }
        for (DitoActionModel ditoActionModel : arrayList) {
            if (Intrinsics.areEqual(ditoActionModel.getType(), "request")) {
                if (ditoActionModel.getDitoParams() == null) {
                    Map<String, Object> params = ditoActionModel.getParams();
                    if (params != null) {
                        obj2 = params.get("dito_params");
                    } else {
                        obj2 = null;
                    }
                    if (TypeIntrinsics.isMutableMap(obj2)) {
                        ditoParams = (Map) obj2;
                    }
                    obj = null;
                    if (TypeIntrinsics.isMutableList(obj) && (list = (List) obj) != null) {
                        for (Map map : list) {
                            if (Intrinsics.areEqual(map.get("type"), "refresh")) {
                                return (String) map.get("node");
                            }
                        }
                    }
                } else {
                    ditoParams = ditoActionModel.getDitoParams();
                }
                if (ditoParams != null) {
                    obj = ditoParams.get("node_update_map");
                } else {
                    obj = null;
                }
                if (TypeIntrinsics.isMutableList(obj)) {
                    continue;
                }
            }
        }
        return null;
    }
}
