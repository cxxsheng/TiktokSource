package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829470WZa {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C831200WcN LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0WcN] */
    public C829470WZa(FragmentActivity context, String businessId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = context;
        this.LIZIZ = businessId;
        this.LIZJ = "ProfileSideBarRouteManager";
        this.LIZLLL = "profile_normal";
        this.LJ = new AbsOpenResultCallback() { // from class: X.0WcN
            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                super.onSuccess();
                C0XOZ sideBarBridge = HomeSideBarServiceProxy.INSTANCE.getSideBarBridge();
                C829470WZa c829470WZa = this.LIZ;
                sideBarBridge.LJIIJ(0, c829470WZa.LIZIZ, c829470WZa.LIZLLL, "");
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                super.onFail(str, str2);
                C0XP6 c0xp6 = C0XP6.LIZIZ;
                String str3 = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("businessId:");
                sb.append(this.LIZ.LIZIZ);
                sb.append(", url: ");
                sb.append(str);
                sb.append(", error: ");
                sb.append(str2);
                c0xp6.LIZ(str3, StringBuilderCache.release(sb));
                C0XOZ sideBarBridge = HomeSideBarServiceProxy.INSTANCE.getSideBarBridge();
                C829470WZa c829470WZa = this.LIZ;
                String str4 = c829470WZa.LIZIZ;
                String str5 = c829470WZa.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("url:");
                sb2.append(str);
                sb2.append(", error:");
                sb2.append(str2);
                sb2.append('}');
                sideBarBridge.LJIIJ(1, str4, str5, StringBuilderCache.release(sb2));
            }
        };
    }
}
