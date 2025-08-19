package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0juI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class LayoutInflaterFactory2C1303150juI implements LayoutInflater.Factory2 {
    public final InterfaceC1301930jsK a;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LayoutInflaterFactory2C1303150juI.class.getName());
        sb.append("{");
        sb.append(this.a);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public LayoutInflaterFactory2C1303150juI(InterfaceC1301930jsK interfaceC1301930jsK) {
        this.a = interfaceC1301930jsK;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return this.a.onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.onCreateView(view, str, context, attributeSet);
    }
}
