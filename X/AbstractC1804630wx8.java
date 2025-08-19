package X;

import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;

/* renamed from: X.0wx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1804630wx8 {
    public LynxContext mContext;
    public LynxGroup mGroup;

    public abstract void destroy();

    public abstract long getExtensionDelegatePtr();

    public abstract void setUp();

    public AbstractC1804630wx8(LynxContext lynxContext, LynxGroup lynxGroup, BehaviorRegistry behaviorRegistry) {
        this.mContext = lynxContext;
        this.mGroup = lynxGroup;
    }
}
