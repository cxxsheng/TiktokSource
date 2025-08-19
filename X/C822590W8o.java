package X;

import com.bytedance.webx.core.webview.WebViewContainer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.Map;

/* renamed from: X.0W8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822590W8o extends AbstractC822500W8f<WebViewContainer> implements InterfaceC822460W8b {
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final C822600W8p k = new AbstractC2401321Ish() { // from class: X.0W8p
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f LIZJ() {
            return this.c;
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void loadUrl(String str) {
            boolean z;
            C822590W8o c822590W8o = this.c;
            if (!c822590W8o.g && !c822590W8o.h) {
                z = true;
            } else {
                z = false;
            }
            c822590W8o.g = true;
            if (z) {
                try {
                    C0W93 c0w93 = c822590W8o.l;
                    if (c0w93 == null) {
                        C0W93 c0w932 = new C0W93(c822590W8o.a);
                        c822590W8o.l = c0w932;
                        c0w932.LIZ(0, str);
                    } else {
                        c0w93.LIZ(1, str);
                    }
                } finally {
                    this.c.g = false;
                }
            }
            super.loadUrl(str);
            if (z) {
                this.c.getClass();
            }
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void loadUrl(String str, Map<String, String> map) {
            boolean z;
            C822590W8o c822590W8o = this.c;
            if (!c822590W8o.g && !c822590W8o.h) {
                z = true;
            } else {
                z = false;
            }
            c822590W8o.h = true;
            if (z) {
                try {
                    C0W93 c0w93 = c822590W8o.l;
                    if (c0w93 == null) {
                        C0W93 c0w932 = new C0W93(c822590W8o.a);
                        c822590W8o.l = c0w932;
                        c0w932.LIZ(0, str);
                    } else {
                        c0w93.LIZ(1, str);
                    }
                } finally {
                    this.c.h = false;
                }
            }
            super.loadUrl(str, map);
            if (z) {
                this.c.getClass();
            }
        }
    };
    public C0W93 l;

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        C822540W8j.LIZ(((C822450W8a) LIZ()).getExtendableWebViewClient(), new C822620W8r(this));
        C822540W8j.LIZ(((C822450W8a) LIZ()).getExtendableWebChromeClient(), new C822630W8s(this));
        LIZLLL("loadUrl", this.k, LivePhotoEditExperiments.DEFAULT);
    }
}
