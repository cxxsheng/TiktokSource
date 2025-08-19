package X;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.UriType;
import com.bytedance.ug.sdk.deeplink.resolver.ResolverType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21722719t8 {
    public static Application LIZ;
    public static UriType LIZIZ = UriType.ILLEGAL;
    public static final C21722619t7 LIZJ = new InterfaceC21721119ss() { // from class: X.19t7
        @Override // X.InterfaceC21721119ss
        public final void LIZ() {
            C21720919sq.LIZJ(this);
            C462750HyY.LJI(RunnableC21724319tO.a);
        }
    };

    public static Application LIZ() {
        Application application = LIZ;
        if (application != null) {
            return application;
        }
        "Application has not init".toString();
        throw new IllegalStateException("Application has not init");
    }

    public static void LIZIZ(Uri uri, boolean z) {
        if (uri != null) {
            UriType uriType = LIZIZ;
            UriType uriType2 = UriType.ILLEGAL;
            if (uriType == uriType2) {
                if (!TextUtils.isEmpty(uri.getScheme())) {
                    C21723419tF c21723419tF = C21729119uA.LIZ;
                    InterfaceC21723319tE interfaceC21723319tE = c21723419tF.LIZ.get(ResolverType.TYPE_APP_LINK);
                    InterfaceC21723319tE interfaceC21723319tE2 = c21723419tF.LIZ.get(ResolverType.TYPE_DEEP_LINK);
                    if (interfaceC21723319tE != null && interfaceC21723319tE.LIZ(uri)) {
                        uriType2 = UriType.APP_LINKS;
                        LIZIZ = uriType2;
                    } else if (interfaceC21723319tE2 != null && interfaceC21723319tE2.LIZ(uri)) {
                        uriType2 = UriType.URI_SCHEME;
                        LIZIZ = uriType2;
                    } else {
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ZlinkApi setCallUri uri=");
                sb.append(uri);
                C462740HyX.LIZ("ZlinkApi", StringBuilderCache.release(sb));
                C21721319su.LIZJ(uriType2, uri.toString());
            }
        }
        if (z && C21721219st.LIZ() != null && C21721219st.LIZ().isConfirmedPrivacy()) {
            C462750HyY.LIZLLL().postDelayed(new Runnable() { // from class: X.19tB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC21723119tC interfaceC21723119tC = (InterfaceC21723119tC) C21722819t9.LIZIZ(InterfaceC21723119tC.class);
                    if (interfaceC21723119tC != null) {
                        interfaceC21723119tC.LIZJ();
                    }
                }
            }, 1000L);
        }
    }
}
