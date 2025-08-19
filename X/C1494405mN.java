package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.style.ForegroundColorSpan;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1494405mN implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PoiCommentPageInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b A[PHI: r2
      0x002b: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean) binds: [B:16:0x0028, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L27
            java.lang.String r1 = r5.getPath()
            if (r1 == 0) goto L27
            java.lang.String r0 = "/comment"
            boolean r2 = r1.equals(r0)
        Lf:
            android.net.Uri r1 = r5.getUri()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "is_modal"
            java.lang.String r1 = r1.getQueryParameter(r0)
        L1b:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r2 == 0) goto L26
            if (r0 == 0) goto L26
            r3 = 1
        L26:
            return r3
        L27:
            r2 = 0
            if (r5 == 0) goto L2b
            goto Lf
        L2b:
            r1 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1494405mN.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Context baseContext;
        FragmentActivity fragmentActivity;
        ContextWrapper contextWrapper;
        Intent extra;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            if ((context instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (!(baseContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) baseContext) == null) {
                return false;
            }
        }
        if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
            C1493305mC c1493305mC = PoiCommentDialogFragment.Companion;
            ForegroundColorSpan foregroundColorSpan = C1494105mK.i;
            PoiCommentData poiCommentData = C1494305mM.LIZ(extra);
            c1493305mC.getClass();
            Intrinsics.checkNotNullParameter(poiCommentData, "poiCommentData");
            PoiCommentDialogFragment poiCommentDialogFragment = new PoiCommentDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("poi_comment_data", poiCommentData);
            poiCommentDialogFragment.setArguments(bundle);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            poiCommentDialogFragment.show(supportFragmentManager, (String) null);
            return true;
        }
        return true;
    }
}
