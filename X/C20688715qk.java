package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20688715qk implements InterfaceC20704415tH {
    public final Activity a;
    public final SharePackage b;
    public final boolean c;
    public final boolean d;
    public OnMicroShareEventListener e;
    public final Bundle f;
    public final ArrayList<String> g;
    public C1089860eMH h;

    @Override // X.InterfaceC20704415tH
    public final SharePackage stealSharePackage() {
        return this.b;
    }

    @Override // X.InterfaceC20704415tH
    public final void updateSharePackage(SharePackage sharePackage, OnMicroShareEventListener onMicroShareEventListener) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (onMicroShareEventListener != null) {
            this.e = onMicroShareEventListener;
        }
        C1089860eMH c1089860eMH = this.h;
        if (c1089860eMH != null) {
            c1089860eMH.LIZIZ = sharePackage;
        }
    }

    public C20688715qk(Activity activity, Bundle extraBundle, OnMicroShareEventListener listener, MicroAppSharePackage sharePackage, ArrayList arrayList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        this.a = activity;
        this.b = sharePackage;
        this.c = z;
        this.d = z2;
        this.e = listener;
        this.f = extraBundle;
        this.g = arrayList;
    }
}
