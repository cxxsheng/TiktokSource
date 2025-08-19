package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Vector;

/* loaded from: classes43.dex */
public class ArgumentList extends Vector {
    public ContextManager.CastContext mCastContext;

    public ArgumentList(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
    }

    public Argument getArgument(int i) {
        return (Argument) get(i);
    }

    public Argument getArgument(String str) {
        int size = size();
        for (int i = 0; i < size; i++) {
            Argument argument = getArgument(i);
            String name = argument.getName();
            if (name != null && name.equals(str)) {
                return argument;
            }
        }
        return null;
    }

    public void set(ArgumentList argumentList) {
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            Argument argument2 = getArgument(argument.getName());
            if (argument2 != null) {
                argument2.setValue(argument.getValue());
            }
        }
    }

    public void setReqArgs(ArgumentList argumentList) {
        int size = size();
        for (int i = 0; i < size; i++) {
            Argument argument = getArgument(i);
            if (argument.isInDirection()) {
                Argument argument2 = argumentList.getArgument(argument.getName());
                if (argument2 == null) {
                    argument.setValue("");
                } else {
                    argument.setValue(argument2.getValue());
                }
            }
        }
    }

    public void setResArgs(ArgumentList argumentList) {
        int size = size();
        for (int i = 0; i < size; i++) {
            Argument argument = getArgument(i);
            if (argument.isOutDirection()) {
                String name = argument.getName();
                Argument argument2 = argumentList.getArgument(name);
                if (argument2 != null) {
                    argument.setValue(argument2.getValue());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Argument \"");
                    sb.append(name);
                    sb.append("\" missing.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        }
    }
}
