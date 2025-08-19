package X;

import android.content.Context;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0opN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1492300opN {
    @JvmStatic
    public static final List<String> LIZ(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (str != null && str.length() > 0) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final void LIZIZ(Context context, final GalleryPreviewParams galleryPreviewParams) {
        List<String> list;
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        if (galleryPreviewParams != null && (list = galleryPreviewParams.LIZ) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = galleryPreviewParams.LIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(new C207595165e(0, 0L, (String) it.next(), 0, 0, null, null, null, 508));
            }
            C165W c165w = new C165W(arrayList, galleryPreviewParams.LIZJ, null, null, false, galleryPreviewParams.LJIIL, galleryPreviewParams.LJIILIIL, null, 1276);
            IPoiService.LongClickListener longClickListener = galleryPreviewParams.LJIIJJI;
            if (longClickListener != null) {
                c165w.f4245t = longClickListener;
            }
            PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, c165w, galleryPreviewParams.LJII, R.drawable.__res_0x7f084d2d, null, new InterfaceC811340VlR() { // from class: X.0opP
                @Override // X.InterfaceC811340VlR
                public final void onDialogShow() {
                }

                @Override // X.InterfaceC811340VlR
                public final void onDialogDismiss() {
                    Function0<Unit> function0 = galleryPreviewParams.LJIIZILJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            C0L25 c0l25 = new C0L25(context);
            List<String> list2 = galleryPreviewParams.LIZIZ;
            c0l25.LIZIZ(galleryPreviewParams.LIZ.size(), galleryPreviewParams.LJI, galleryPreviewParams.LJIIIZ, galleryPreviewParams.LIZLLL, list2);
            poiPreviewDialog.addIndicatorView(c0l25);
            poiPreviewDialog.setInfinityLoop(galleryPreviewParams.LJ);
            if (Intrinsics.areEqual(galleryPreviewParams.LJIILJJIL, Boolean.TRUE) && (window = poiPreviewDialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
            }
            poiPreviewDialog.setOnPoiPageSelectedListener(new AnonymousClass1664() { // from class: X.0opO
                @Override // X.AnonymousClass1664
                public final void LIZIZ(int i) {
                    Function1<Integer, Unit> function1 = galleryPreviewParams.LJIILLIIL;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                }
            });
            poiPreviewDialog.show(galleryPreviewParams.LJI);
        }
    }
}
