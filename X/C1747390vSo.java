package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import t.TimonTransmit;

/* renamed from: X.0vSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747390vSo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final RemoteImageView remoteImageView, String str, final InterfaceC1747450vSu interfaceC1747450vSu) {
        if (str != null && str.length() != 0) {
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
            ConsumerC consumerC = new ConsumerC() { // from class: X.0vSp
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    final Bitmap bitmap = (Bitmap) obj;
                    RemoteImageView remoteImageView2 = remoteImageView;
                    final InterfaceC1747450vSu interfaceC1747450vSu2 = interfaceC1747450vSu;
                    TimonTransmit.android_view_View_post(remoteImageView2, new Runnable() { // from class: X.0vSr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (bitmap == null) {
                                InterfaceC1747450vSu interfaceC1747450vSu3 = interfaceC1747450vSu2;
                                if (interfaceC1747450vSu3 != null) {
                                    interfaceC1747450vSu3.onFail();
                                    return;
                                }
                                return;
                            }
                            InterfaceC1747450vSu interfaceC1747450vSu4 = interfaceC1747450vSu2;
                            if (interfaceC1747450vSu4 != null) {
                                interfaceC1747450vSu4.LIZ(new BitmapDrawable(bitmap));
                            }
                        }
                    });
                }
            };
            imFrescoUtils.getClass();
            ImFrescoUtils.LIZLLL(0, 0, consumerC, urlModel, "NewSystemImageHelper");
            return;
        }
        interfaceC1747450vSu.onFail();
    }
}
