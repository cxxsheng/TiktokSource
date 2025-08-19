package com.byted.cast.linkcommon.cybergarage.upnp;

import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes43.dex */
public class AllowedValueList extends Vector {
    public AllowedValueList() {
    }

    public AllowedValue getAllowedValue(int i) {
        return (AllowedValue) get(i);
    }

    public AllowedValueList(String[] strArr) {
        for (String str : strArr) {
            add(new AllowedValue(str));
        }
    }

    public boolean isAllowed(String str) {
        Iterator it = iterator();
        while (it.hasNext()) {
            if (((AllowedValue) it.next()).getValue().equals(str)) {
                return true;
            }
        }
        return false;
    }
}
