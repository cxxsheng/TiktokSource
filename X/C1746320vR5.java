package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746320vR5 extends C1745190vPG {
    public static final C1746330vR6 LJFF = new AbstractC1744410vO0<C1746320vR5>() { // from class: X.0vR6
        @Override // X.AbstractC1744410vO0
        public final C1746320vR5 LIZ() {
            return new C1746320vR5();
        }
    };

    public C1746320vR5() {
        this.LJ = "res_download_thread";
    }

    public static C1746320vR5 LIZJ() {
        return LJFF.LIZIZ();
    }

    public final void LIZIZ(final String str, InterfaceC1746370vRA interfaceC1746370vRA) {
        HashMap<String, RunnableC1744890vOm> map;
        if (TextUtils.isEmpty(str)) {
            C558610Lom c558610Lom = new C558610Lom(4);
            c558610Lom.LIZ(-25L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "download resourceUrl is null";
            interfaceC1746370vRA.LIZJ(c558620Lon);
            return;
        }
        if (!TextUtils.isEmpty(str) && this.LIZJ != null) {
            if (this.LIZJ.containsKey(AbstractC1746400vRD.LJJ(str)) && (map = this.LIZJ) != null) {
                RunnableC1744890vOm runnableC1744890vOm = map.get(AbstractC1746400vRD.LJJ(str));
                if (runnableC1744890vOm instanceof AbstractC1746400vRD) {
                    ((AbstractC1746400vRD) runnableC1744890vOm).LJJIFFI(interfaceC1746370vRA);
                    return;
                }
                return;
            }
        }
        AbstractC1746400vRD abstractC1746400vRD = new AbstractC1746400vRD(str) { // from class: X.0vR7

            /* renamed from: m, reason: collision with root package name */
            public static final /* synthetic */ int f3722m = 0;
            public CallbackRunnable _d_p;
            public final String l;

            @Override // X.AbstractC1746400vRD
            public final String LJIJJLI() {
                if (TextUtils.isEmpty(this.f)) {
                    this.f = C1746310vR4.LIZIZ();
                }
                String mDownloadFilePath = this.f;
                Intrinsics.checkNotNullExpressionValue(mDownloadFilePath, "mDownloadFilePath");
                return mDownloadFilePath;
            }

            @Override // X.AbstractC1746400vRD, X.InterfaceC1746370vRA
            public final void LIZJ(C558620Lon c558620Lon2) {
                super.LIZJ(c558620Lon2);
                LJIILIIL();
            }

            @Override // X.AbstractC1746400vRD
            public final boolean LJIILJJIL(String str2) {
                return new File(this.f, LJJI(str2)).exists();
            }

            @Override // X.AbstractC1746400vRD
            public final String LJJI(String str2) {
                if (!TextUtils.isEmpty(this.l)) {
                    String strLJ = C0IF4.LJ(this.l);
                    Intrinsics.checkNotNull(strLJ);
                    return strLJ;
                }
                if (str2 != null) {
                    return str2;
                }
                return "";
            }

            {
                Intrinsics.checkNotNullParameter(str, "resourceUrl");
                this.l = str;
                this.a = AbstractC1746400vRD.LJJ(str);
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(arrayList);
                this.e = urlModel;
            }

            @Override // X.AbstractC1746400vRD
            public final String LJIJJ(String str2) {
                if (!C1900090zR6.LJIILL(str2)) {
                    str2 = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('/');
                sb.append(C0IF4.LJ(this.l));
                return StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1746400vRD, X.InterfaceC1746370vRA
            public final void onSuccess(String str2, UrlModel urlModel) {
                super.onSuccess(str2, urlModel);
                LJIILIIL();
            }
        };
        abstractC1746400vRD.LJJIFFI(interfaceC1746370vRA);
        LIZ(abstractC1746400vRD);
    }
}
