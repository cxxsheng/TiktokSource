package com.alibaba.android.vlayout;

import java.util.List;

/* loaded from: classes46.dex */
public abstract class LayoutHelperFinder {
    public abstract LayoutHelper getLayoutHelper(int i);

    public abstract List<LayoutHelper> getLayoutHelpers();

    public abstract List<LayoutHelper> reverse();

    public abstract void setLayouts(List<LayoutHelper> list);
}
