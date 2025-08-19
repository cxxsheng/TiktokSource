package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.util.HashMap;

/* renamed from: X.1HNI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HNI extends LayoutInflater implements InterfaceC2360871HNa {
    public final Object[] LIZ;

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new C1HNI(this, context, true);
    }

    @Override // android.view.LayoutInflater
    public final View onCreateView(String str, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
        Context context;
        View viewCreateView;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object[] objArr = this.LIZ;
        View viewCreateView2 = null;
        if (objArr != null && objArr.length > 0) {
            context = (Context) objArr[0];
        } else {
            context = null;
        }
        if (context == null) {
            context = getContext();
        }
        C1HNW c1hnw = (C1HNW) ((HashMap) C19514011Gd.LIZ).get(str);
        if (c1hnw != null) {
            viewCreateView = c1hnw.createView(this, context, attributeSet);
        } else {
            viewCreateView = null;
        }
        if (viewCreateView != null && C1HNQ.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("direct[");
            sb.append(str);
            sb.append("][span: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("]: ");
            sb.append(viewCreateView);
            C1HNS.LIZ(StringBuilderCache.release(sb));
        }
        if (viewCreateView != null) {
            return viewCreateView;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        for (String str2 : C2283271EIo.LIZ) {
            try {
                viewCreateView2 = createView(str, str2, attributeSet);
            } catch (ClassNotFoundException unused) {
            }
            if (viewCreateView2 != null) {
                break;
            }
        }
        if (viewCreateView2 != null && C1HNQ.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("travel[");
            sb2.append(str);
            sb2.append("][span: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb2.append("]: ");
            sb2.append(viewCreateView2);
            C1HNS.LIZ(StringBuilderCache.release(sb2));
        }
        if (viewCreateView2 != null) {
            return viewCreateView2;
        }
        return super.onCreateView(str, attributeSet);
    }

    public C1HNI(LayoutInflater layoutInflater, Context context, boolean z) {
        String str;
        Field field;
        super(layoutInflater, context);
        C1HNK c1hnkLIZIZ = C1HNH.LIZIZ();
        Object[] objArr = null;
        if (c1hnkLIZIZ.LIZ() && (field = c1hnkLIZIZ.LIZLLL.LIZJ) != null) {
            try {
                objArr = (Object[]) field.get(this);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getConstructorArgs failed: ");
                sb.append(e.getLocalizedMessage());
                C1HNS.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        this.LIZ = objArr;
        if (C1HNQ.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (z) {
                str = "clone ";
            } else {
                str = "create ";
            }
            sb2.append(str);
            sb2.append(layoutInflater);
            sb2.append(" ==> ");
            sb2.append(this);
            sb2.append(", ");
            sb2.append(objArr);
            C1HNS.LIZ(StringBuilderCache.release(sb2));
        }
    }
}
