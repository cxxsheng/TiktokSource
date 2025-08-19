package X;

import android.util.Pair;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import com.bytedance.locallife.tempo2.tree.TreeStruct;
import com.bytedance.locallife.tempo2.view.css.Css;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0yeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869800yeF {
    public static final String LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsKt.removePrefix(str, (CharSequence) Constants.COLON_SEPARATOR);
    }

    public static final boolean LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsJVMKt.startsWith$default(str, Constants.COLON_SEPARATOR, false, 2, null);
    }

    public static final Map<String, Object> LIZ(NodeHolder nodeHolder) {
        Map<String, Object> nodeContext;
        Intrinsics.checkNotNullParameter(nodeHolder, "<this>");
        StretchNode stretchNode = nodeHolder.LJII;
        if (stretchNode == null || (nodeContext = stretchNode.getNodeContext()) == null || nodeContext.isEmpty()) {
            return null;
        }
        return nodeContext;
    }

    public static final Object LJII(Object obj) {
        if (obj instanceof JSONObject) {
            return LJI((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return LJFF((JSONArray) obj);
        }
        if (!Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return obj;
        }
        return null;
    }

    public static final List<Object> LJFF(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(LJII(jSONArray.get(i)));
        }
        return arrayList;
    }

    public static final Map<String, Object> LJI(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            linkedHashMap.put(key, LJII(jSONObject.get(key)));
        }
        return linkedHashMap;
    }

    public static final Css LIZIZ(NodeHolder nodeHolder) {
        String componentName;
        ProtoTree protoTree;
        Map<String, TreeStruct> subTrees;
        TreeStruct mainTree;
        ProtoTree protoTree2;
        Intrinsics.checkNotNullParameter(nodeHolder, "<this>");
        StretchNode stretchNode = nodeHolder.LJII;
        if (stretchNode == null || (componentName = stretchNode.getComponentName()) == null) {
            BaseProtoNode baseProtoNode = nodeHolder.LJIIIIZZ;
            if (baseProtoNode == null) {
                return null;
            }
            componentName = baseProtoNode.getComponentName();
        }
        if (Intrinsics.areEqual(componentName, "main")) {
            C1869320ydT c1869320ydT = nodeHolder.LJFF;
            if (c1869320ydT == null || (protoTree2 = c1869320ydT.LJIILL) == null) {
                return null;
            }
            mainTree = protoTree2.getMainTree();
        } else {
            C1869320ydT c1869320ydT2 = nodeHolder.LJFF;
            if (c1869320ydT2 == null || (protoTree = c1869320ydT2.LJIILL) == null || (subTrees = protoTree.getSubTrees()) == null) {
                return null;
            }
            mainTree = subTrees.get(componentName);
        }
        if (mainTree == null) {
            return null;
        }
        return mainTree.getCss();
    }

    public static final void LJ(C1869320ydT c1869320ydT, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(c1869320ydT, "<this>");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (c1869320ydT.LJIIJ != PreloadMode.NONE) {
            c1869320ydT.LJIIIIZZ.logPreloadError(i, errorMsg, new Pair[0]);
        } else if (c1869320ydT.LJIILIIL == TempoTemplateCard.RefreshFrom.LOAD) {
            c1869320ydT.LJIIIIZZ.logLoadError(i, errorMsg, new Pair[0]);
        } else {
            c1869320ydT.LJIIIIZZ.logUpdateError(i, errorMsg, new Pair[0]);
        }
    }
}
