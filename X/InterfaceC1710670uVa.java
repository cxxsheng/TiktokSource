package X;

import X.C05I4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import java.util.List;

/* renamed from: X.0uVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1710670uVa<S extends C05I4> extends InterfaceC1710750uVi, InterfaceC1710620uVV {
    void afterBind(C581680Mkt<C05I4> c581680Mkt, int i, List<? extends Object> list);

    void beforeBind(C581680Mkt<C05I4> c581680Mkt, int i, List<? extends Object> list);

    void bindState(C581680Mkt<C05I4> c581680Mkt, int i, List<? extends Object> list);

    View createView(Context context, ViewGroup viewGroup);

    String getCellType();

    ViewGroup.LayoutParams getLayoutParams();

    int getStubOrContainerId();

    void logOnceWhenAttachToWindow(Message message);

    void setClickListener(ViewGroup viewGroup);

    void viewCreated(ViewGroup viewGroup);
}
