package X;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05DU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05DU<T> extends RecyclerView.ViewHolder {
    public final T a;
    public final View b;
    public final Map<String, String> c;
    public final C1294160jfn d;
    public final TextView e;
    public final TextView f;
    public final EditText g;
    public final TextView h;
    public Field i;
    public final LinearLayout j;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(java.lang.reflect.Field r4) {
        /*
            r3 = this;
            android.widget.EditText r0 = r3.g
            if (r0 == 0) goto L35
            android.text.Editable r0 = r0.getText()
        L8:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            android.widget.TextView r1 = r3.h
            if (r1 == 0) goto L25
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L32
            X.0jfn r0 = r3.d
            r0.getClass()
            boolean r0 = X.C1294160jfn.LIZ(r2, r4)
            if (r0 != 0) goto L32
            r0 = 0
        L22:
            r1.setVisibility(r0)
        L25:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r0 = r4.getName()
            r1.put(r0, r2)
            return
        L32:
            r0 = 8
            goto L22
        L35:
            r0 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C05DU.h2(java.lang.reflect.Field):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05DU(T t2, View itemView, Map<String, String> cacheFiledValue, C1294160jfn typeConfig) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cacheFiledValue, "cacheFiledValue");
        Intrinsics.checkNotNullParameter(typeConfig, "typeConfig");
        this.a = t2;
        this.b = itemView;
        this.c = cacheFiledValue;
        this.d = typeConfig;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqe);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqr);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.squ);
        this.g = editText;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uiz);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqf);
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher(this) { // from class: X.05DW
                public final /* synthetic */ C05DU<T> a;

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                {
                    this.a = this;
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String name;
                    C05DU<T> c05du = this.a;
                    Field field = c05du.i;
                    if (field != null) {
                        c05du.h2(field);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("modify ");
                        Field field2 = c05du.i;
                        if (field2 != null) {
                            name = field2.getName();
                        } else {
                            name = null;
                        }
                        sb.append(name);
                        sb.append(" ,value ");
                        sb.append((Object) editable);
                        StringBuilderCache.release(sb);
                        c05du.c.put(field.getName(), String.valueOf(editable));
                    }
                }
            });
        }
    }
}
