package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.linkcommon.cybergarage.xml.Node;

/* loaded from: classes43.dex */
public class AllowedValue {
    public Node allowedValueNode;

    public Node getAllowedValueNode() {
        return this.allowedValueNode;
    }

    public String getValue() {
        return getAllowedValueNode().getValue();
    }

    public AllowedValue(Node node) {
        this.allowedValueNode = node;
    }

    public void setValue(String str) {
        getAllowedValueNode().setValue(str);
    }

    public AllowedValue(String str) {
        this.allowedValueNode = new Node("allowedValue");
        setValue(str);
    }

    public static boolean isAllowedValueNode(Node node) {
        return "allowedValue".equals(node.getName());
    }
}
