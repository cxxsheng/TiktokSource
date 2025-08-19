package X;

import com.bytedance.ies.ugc.aweme.evil.node.EvilNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.tree.Css;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1868280ybn {
    public Css css;
    public int index;
    public String initCall;
    public String initScript;
    public Map<String, ? extends EvilNode> nodeMap;
    public List<String> postOrderArray;
    public String rootId;
    public final C1869100yd7 template;
    public String uniqueID;

    public Css getCss() {
        return this.css;
    }

    public final String getInitCall() {
        return this.initCall;
    }

    public final String getInitScript() {
        return this.initScript;
    }

    public Map<String, EvilNode> getNodeMap() {
        return this.nodeMap;
    }

    public final List<String> getPostOrderArray() {
        return this.postOrderArray;
    }

    public final String getRootId() {
        return this.rootId;
    }

    public final C1869100yd7 getTemplate() {
        return this.template;
    }

    public final String getUniqueID() {
        return this.uniqueID;
    }

    public void setCss(Css css) {
        this.css = css;
    }

    public final void setInitCall(String str) {
        this.initCall = str;
    }

    public final void setInitScript(String str) {
        this.initScript = str;
    }

    public void setNodeMap(Map<String, ? extends EvilNode> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.nodeMap = map;
    }

    public final void setPostOrderArray(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.postOrderArray = list;
    }

    public final void setRootId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rootId = str;
    }

    public final void setUniqueID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueID = str;
    }

    private final void nodeIndex(List<String> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EvilNode evilNode = getNodeMap().get(it.next());
            if (evilNode instanceof EvilProtoNode) {
                int i = this.index;
                this.index = i + 1;
                evilNode.setIndexOfPostOrder(i);
            } else if (evilNode instanceof C1868290ybo) {
                evilNode.getClass();
                nodeIndex(null);
                evilNode.getClass();
                nodeIndex(null);
                int i2 = this.index;
                this.index = i2 + 1;
                evilNode.setIndexOfPostOrder(i2);
            } else if (evilNode instanceof C1868300ybp) {
                evilNode.getClass();
                nodeIndex(null);
                int i3 = this.index;
                this.index = i3 + 1;
                evilNode.setIndexOfPostOrder(i3);
            }
        }
    }

    public C1868280ybn(C1869100yd7 c1869100yd7, Map<String, ? extends EvilNode> nodeMap, Css css, List<String> postOrderArray, String rootId, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(nodeMap, "nodeMap");
        Intrinsics.checkNotNullParameter(postOrderArray, "postOrderArray");
        Intrinsics.checkNotNullParameter(rootId, "rootId");
        this.template = c1869100yd7;
        this.nodeMap = nodeMap;
        this.css = css;
        this.postOrderArray = postOrderArray;
        this.rootId = rootId;
        this.initScript = str;
        this.initCall = str2;
        nodeIndex(postOrderArray);
        this.uniqueID = (c1869100yd7 == null || (str3 = c1869100yd7.LIZ) == null) ? "" : str3;
    }
}
