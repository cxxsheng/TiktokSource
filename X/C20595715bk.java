package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.15bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20595715bk implements InterfaceC1902420zUr<C20596615bt> {
    public final /* synthetic */ C20595515bi LIZ;

    public C20595715bk(C20595515bi c20595515bi) {
        this.LIZ = c20595515bi;
    }

    @Override // X.InterfaceC1902420zUr
    public final void onError(Throwable th) {
        C20595515bi c20595515bi = this.LIZ;
        if (c20595515bi.g == null) {
            c20595515bi.g = new MutableLiveData<>();
        }
        c20595515bi.g.postValue(null);
    }

    @Override // X.InterfaceC1902420zUr
    public final void onSuccess(C20596615bt c20596615bt) {
        Context context;
        SharedPreferences sharedPreferencesLIZIZ;
        C20597415c1 c20597415c1;
        SharedPreferences.Editor editorEdit;
        C20596615bt c20596615bt2 = c20596615bt;
        int i = c20596615bt2.statusCode;
        if (i == 0) {
            C20597415c1 c20597415c12 = c20596615bt2.c;
            if (c20597415c12 != null) {
                C20595515bi c20595515bi = this.LIZ;
                c20595515bi.B = c20597415c12.LIZIZ;
                c20595515bi.C = c20597415c12.LIZJ;
                c20595515bi.D = c20597415c12.LJ;
                c20595515bi.E = c20597415c12.LIZLLL;
            }
            C20595515bi c20595515bi2 = this.LIZ;
            c20595515bi2.G = c20596615bt2.e;
            c20595515bi2.H = c20596615bt2.d + 1;
            c20595515bi2.w = c20596615bt2.a;
            C20597815c5 c20597815c5 = c20595515bi2.z;
            c20597815c5.getClass();
            List<C0OPH> list = c20596615bt2.b;
            if (list != null) {
                ((ArrayList) c20597815c5.LIZ).clear();
                Iterator<C0OPH> it = list.iterator();
                while (it.hasNext()) {
                    ((ArrayList) c20597815c5.LIZ).add(C0OP7.LIZIZ(it.next()));
                }
            }
            this.LIZ.Zk1().postValue(null);
            C20595515bi c20595515bi3 = this.LIZ;
            if (c20595515bi3.f == null) {
                c20595515bi3.f = new MutableLiveData<>();
            }
            c20595515bi3.f.postValue(null);
            WeakReference<Context> weakReference = this.LIZ.f4195J;
            if (weakReference != null && (context = weakReference.get()) != null && (((sharedPreferencesLIZIZ = C0OV3.LIZIZ(context)) == null || TextUtils.isEmpty("ec_coupon_detail_guide") || !sharedPreferencesLIZIZ.getBoolean("ec_coupon_detail_guide", false)) && (c20597415c1 = c20596615bt2.c) != null && !TextUtils.isEmpty(c20597415c1.LIZ))) {
                C20595515bi c20595515bi4 = this.LIZ;
                if (c20595515bi4.p == null) {
                    c20595515bi4.p = new MutableLiveData<>();
                }
                c20595515bi4.p.postValue(c20596615bt2.c.LIZ);
                SharedPreferences sharedPreferencesLIZIZ2 = C0OV3.LIZIZ(context);
                if (sharedPreferencesLIZIZ2 != null && !TextUtils.isEmpty("ec_coupon_detail_guide") && (editorEdit = sharedPreferencesLIZIZ2.edit()) != null) {
                    editorEdit.putBoolean("ec_coupon_detail_guide", true);
                    editorEdit.apply();
                }
            }
            C20595515bi c20595515bi5 = this.LIZ;
            if (c20595515bi5.f4197t.LIZ == 2) {
                c20595515bi5.al1().postValue(null);
                C20595515bi c20595515bi6 = this.LIZ;
                c20595515bi6.u = new InterfaceC1902420zUr<C20597215bz>() { // from class: X.15bo
                    @Override // X.InterfaceC1902420zUr
                    public final void onError(Throwable th) {
                        this.LIZ.LIZ.bl1().postValue(null);
                        C20595515bi c20595515bi7 = this.LIZ.LIZ;
                        c20595515bi7.A = null;
                        c20595515bi7.Zk1().postValue(null);
                        this.LIZ.LIZ.u = null;
                    }

                    @Override // X.InterfaceC1902420zUr
                    public final void onSuccess(C20597215bz c20597215bz) {
                        this.LIZ.LIZ.bl1().postValue(null);
                        this.LIZ.LIZ.cl1();
                        this.LIZ.LIZ.u = null;
                    }
                };
                C20596715bu c20596715bu = c20595515bi6.f4197t;
                InterfaceC1902420zUr<C20597215bz> interfaceC1902420zUr = c20595515bi6.u;
                c20596715bu.getClass();
                c20596715bu.LIZIZ = new WeakReference<>(interfaceC1902420zUr);
                return;
            }
            return;
        }
        if (i == 11272 && c20596615bt2.statusMessage != null) {
            C20595515bi c20595515bi7 = this.LIZ;
            if (c20595515bi7.h == null) {
                c20595515bi7.h = new MutableLiveData<>();
            }
            c20595515bi7.h.postValue(c20596615bt2.statusMessage);
            return;
        }
        C20595515bi c20595515bi8 = this.LIZ;
        if (c20595515bi8.g == null) {
            c20595515bi8.g = new MutableLiveData<>();
        }
        c20595515bi8.g.postValue(null);
    }
}
