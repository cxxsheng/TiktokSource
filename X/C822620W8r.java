package X;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0W8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C822620W8r extends AbstractC822500W8f {
    public final C822610W8q g = new C0W8P() { // from class: X.0W8q
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f LIZJ() {
            return this.c;
        }

        @Override // X.C0W8P
        public final boolean LJJI(WebView webView, String str) {
            boolean z;
            C0W93 c0w93;
            C822590W8o c822590W8o = this.c.h;
            if (!c822590W8o.i && !c822590W8o.j) {
                z = true;
            } else {
                z = false;
            }
            c822590W8o.i = true;
            try {
                boolean zLJJI = super.LJJI(webView, str);
                if (z) {
                    if (!zLJJI && (c0w93 = this.c.h.l) != null) {
                        c0w93.LIZ(1, str);
                    }
                    this.c.h.getClass();
                }
                return zLJJI;
            } finally {
                this.c.h.i = false;
            }
        }

        @Override // X.C0W8P
        public final boolean LJJ(WebView webView, WebResourceRequest webResourceRequest) {
            boolean z;
            C822590W8o c822590W8o = this.c.h;
            if (!c822590W8o.i && !c822590W8o.j) {
                z = true;
            } else {
                z = false;
            }
            c822590W8o.j = true;
            try {
                boolean zLJJ = super.LJJ(webView, webResourceRequest);
                if (z) {
                    if (!zLJJ) {
                        C822590W8o c822590W8o2 = this.c.h;
                        String string = webResourceRequest.getUrl().toString();
                        C0W93 c0w93 = c822590W8o2.l;
                        if (c0w93 != null) {
                            c0w93.LIZ(1, string);
                        }
                    }
                    this.c.h.getClass();
                }
                return zLJJ;
            } finally {
                this.c.h.j = false;
            }
        }

        @Override // X.C0W8P
        public final void LIZLLL(WebView webView, String str, boolean z) {
            C0W93 c0w93 = this.c.h.l;
            if (c0w93 != null) {
                c0w93.LIZ(1, str);
            }
            this.c.h.getClass();
            super.LIZLLL(webView, str, z);
        }
    };
    public final /* synthetic */ C822590W8o h;

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        LIZLLL("shouldOverrideUrlLoading", this.g, LivePhotoEditExperiments.DEFAULT);
        LIZLLL("doUpdateVisitedHistory", this.g, LivePhotoEditExperiments.DEFAULT);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0W8q] */
    public C822620W8r(C822590W8o c822590W8o) {
        this.h = c822590W8o;
    }
}
