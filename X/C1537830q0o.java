package X;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537830q0o implements C1G1A {
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0WA6] */
    public static C0WA6 LIZJ(C1531470pqY c1531470pqY) {
        final WebResourceResponse webResourceResponseLJ;
        byte[] bArrLIZ;
        String str;
        final LoadFrom loadFrom;
        if (c1531470pqY != null) {
            webResourceResponseLJ = c1531470pqY.LJ();
            bArrLIZ = c1531470pqY.LIZ();
            str = c1531470pqY.LIZJ;
        } else {
            webResourceResponseLJ = null;
            bArrLIZ = null;
            str = null;
        }
        if (str == "cdn") {
            loadFrom = LoadFrom.Online;
        } else {
            loadFrom = LoadFrom.Offline;
        }
        if (webResourceResponseLJ == null || bArrLIZ == null) {
            return null;
        }
        return new C0WAR() { // from class: X.0WA6
            @Override // X.C0WAR
            public final LoadFrom LIZ() {
                return loadFrom;
            }

            @Override // X.C0WAR
            public final String LIZIZ() {
                String encoding = webResourceResponseLJ.getEncoding();
                Intrinsics.checkNotNullExpressionValue(encoding, "response.encoding");
                return encoding;
            }

            @Override // X.C0WAR
            public final InputStream getData() {
                InputStream data = webResourceResponseLJ.getData();
                Intrinsics.checkNotNullExpressionValue(data, "response.data");
                return data;
            }

            @Override // X.C0WAR
            public final Map<String, String> getHeaders() {
                Map<String, String> responseHeaders = webResourceResponseLJ.getResponseHeaders();
                Intrinsics.checkNotNullExpressionValue(responseHeaders, "response.responseHeaders");
                return responseHeaders;
            }

            @Override // X.C0WAR
            public final String getMimeType() {
                String mimeType = webResourceResponseLJ.getMimeType();
                Intrinsics.checkNotNullExpressionValue(mimeType, "response.mimeType");
                return mimeType;
            }

            @Override // X.C0WAR
            public final String getReasonPhrase() {
                if (TextUtils.isEmpty(webResourceResponseLJ.getReasonPhrase())) {
                    return "ok";
                }
                String reasonPhrase = webResourceResponseLJ.getReasonPhrase();
                Intrinsics.checkNotNullExpressionValue(reasonPhrase, "{\n                      …ase\n                    }");
                return reasonPhrase;
            }

            @Override // X.C0WAR
            public final int getStatusCode() {
                if (webResourceResponseLJ.getStatusCode() == 0) {
                    return CameraPositionSearchWaitTime.DEFAULT;
                }
                return webResourceResponseLJ.getStatusCode();
            }
        };
    }

    @Override // X.C1G1A
    public final C0WAR LIZ(InterfaceC1526160phz interfaceC1526160phz, LoadFrom loadFrom) {
        boolean z;
        WebResourceResponse webResourceResponseLoadResource;
        String strValueOf = String.valueOf(interfaceC1526160phz.getUrl());
        LoadFrom loadFrom2 = LoadFrom.Auto;
        boolean z2 = false;
        if (loadFrom != loadFrom2 && loadFrom != LoadFrom.Offline) {
            z = false;
        } else {
            z = true;
        }
        if (loadFrom == loadFrom2 || loadFrom == LoadFrom.Online) {
            z2 = true;
        }
        C1531460pqX c1531460pqXLIZIZ = null;
        if (z && (webResourceResponseLoadResource = C1537540q0L.LIZ.loadResource(strValueOf)) != null) {
            return new C0WA7(webResourceResponseLoadResource);
        }
        RequestConfig requestConfig = new RequestConfig(AnnieResType.STATIC);
        requestConfig.LIZIZ = !z;
        requestConfig.LIZLLL = true ^ z2;
        AbstractC1534390pvG abstractC1534390pvGLJII = ResourceLoaderHelper.LJII(strValueOf, requestConfig);
        if (abstractC1534390pvGLJII != null) {
            c1531460pqXLIZIZ = abstractC1534390pvGLJII.LIZIZ();
        }
        return LIZJ(c1531460pqXLIZIZ);
    }

    @Override // X.C1G1A
    public final C1FSC LIZIZ(InterfaceC1508420pFN interfaceC1508420pFN, InterfaceC1508420pFN interfaceC1508420pFN2, InterfaceC1526160phz interfaceC1526160phz, LoadFrom loadFrom) {
        boolean z;
        WebResourceResponse webResourceResponseLoadResource;
        String strValueOf = String.valueOf(interfaceC1526160phz.getUrl());
        LoadFrom loadFrom2 = LoadFrom.Auto;
        boolean z2 = false;
        if (loadFrom != loadFrom2 && loadFrom != LoadFrom.Offline) {
            z = false;
        } else {
            z = true;
        }
        if (loadFrom == loadFrom2 || loadFrom == LoadFrom.Online) {
            z2 = true;
        }
        if (z && (webResourceResponseLoadResource = C1537540q0L.LIZ.loadResource(strValueOf)) != null) {
            interfaceC1508420pFN.accept(new C0WA7(webResourceResponseLoadResource));
            return null;
        }
        RequestConfig requestConfig = new RequestConfig(AnnieResType.STATIC);
        requestConfig.LIZIZ = !z;
        requestConfig.LIZLLL = !z2;
        final AbstractC1534390pvG abstractC1534390pvGLJI = ResourceLoaderHelper.LJI(strValueOf, requestConfig, new ALambdaS504S0200000_31(interfaceC1508420pFN, (InterfaceC1508420pFN<C0WAR>) this, (C1537830q0o) 3));
        return new C1FSC() { // from class: X.0q0q
            @Override // X.C1FSC
            public final void release() {
                AbstractC1534390pvG abstractC1534390pvG = abstractC1534390pvGLJI;
                if (abstractC1534390pvG != null) {
                    abstractC1534390pvG.LIZ();
                }
            }
        };
    }
}
