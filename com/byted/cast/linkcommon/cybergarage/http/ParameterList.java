package com.byted.cast.linkcommon.cybergarage.http;

import java.util.Vector;

/* loaded from: classes43.dex */
public class ParameterList extends Vector {
    public Parameter at(int i) {
        return (Parameter) get(i);
    }

    public Parameter getParameter(int i) {
        return (Parameter) get(i);
    }

    public String getValue(String str) {
        Parameter parameter = getParameter(str);
        if (parameter == null) {
            return "";
        }
        return parameter.getValue();
    }

    public Parameter getParameter(String str) {
        if (str == null) {
            return null;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            Parameter parameterAt = at(i);
            if (str.compareTo(parameterAt.getName()) == 0) {
                return parameterAt;
            }
        }
        return null;
    }
}
