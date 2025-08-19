package com.byted.cast.linkcommon.cybergarage.xml;

import java.util.Vector;

/* loaded from: classes43.dex */
public class NodeList extends Vector {
    public Node getNode(int i) {
        if (i < size()) {
            return (Node) get(i);
        }
        return null;
    }

    public synchronized Node getEndsWith(String str) {
        if (str == null) {
            return null;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            Node node = getNode(i);
            String name = node.getName();
            if (name != null && name.endsWith(str)) {
                return node;
            }
        }
        return null;
    }

    public synchronized Node getNode(String str) {
        if (str == null) {
            return null;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            Node node = getNode(i);
            if (str.compareTo(node.getName()) == 0) {
                return node;
            }
        }
        return null;
    }
}
