package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroGameScreenshotSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20704115tE implements InterfaceC20704415tH {
    public final Activity a;
    public final SharePackage b;
    public final boolean c;
    public OnMicroShareEventListener d;
    public final boolean e;
    public C1089860eMH f;

    @Override // X.InterfaceC20704415tH
    public final SharePackage stealSharePackage() {
        return this.b;
    }

    @Override // X.InterfaceC20704415tH
    public final void updateSharePackage(SharePackage sharePackage, OnMicroShareEventListener onMicroShareEventListener) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (onMicroShareEventListener != null) {
            this.d = onMicroShareEventListener;
        }
        C1089860eMH c1089860eMH = this.f;
        if (c1089860eMH != null) {
            c1089860eMH.LIZIZ = sharePackage;
        }
    }

    public C20704115tE(Activity activity, MicroGameScreenshotSharePackage sharePackage, boolean z, OnMicroShareEventListener listener, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = activity;
        this.b = sharePackage;
        this.c = z;
        this.d = listener;
        this.e = z2;
    }
}
