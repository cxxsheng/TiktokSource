package X;

import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C842420WuT<T> extends EzLayoutViewHolder<T> {
    public final ViewModelLazy b;

    public final C843710WwY getRootViewModel() {
        return (C843710WwY) this.b.getValue();
    }

    public C842420WuT(int i) {
        super(i);
        this.b = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), AFLambdaS318S0000000_20.get$arr$(83), 0);
    }
}
