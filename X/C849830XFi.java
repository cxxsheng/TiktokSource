package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849830XFi implements InterfaceC849840XFj {
    public static final C849830XFi LIZ = new C849830XFi();

    public static void LIZLLL(LinearLayout linearLayout, int i) {
        linearLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.sidebar.templateui.SideBarModuleContainerFactory.createModuleContainer()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* JADX WARN: Type inference failed for: r12v15, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r16v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r16v12, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r16v3, types: [X.03wv, android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r16v4, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r16v5, types: [android.view.View, android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r16v6, types: [android.view.View, android.view.ViewGroup, com.ss.android.ugc.aweme.views.RoundedFrameLayout] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v78, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent] */
    @Override // X.InterfaceC849840XFj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup LJIIL(android.content.Context r31, android.view.ViewGroup r32, int r33, boolean r34, X.C849850XFk r35, com.ss.android.ugc.aweme.sidebar.LiteComponentManager<com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent> r36, X.C0XGF r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C849830XFi.LJIIL(android.content.Context, android.view.ViewGroup, int, boolean, X.0XFk, com.ss.android.ugc.aweme.sidebar.LiteComponentManager, X.0XGF):android.view.ViewGroup");
    }

    public static int LJI() {
        if (HomeSideBarUiStyle.LIZ()) {
            return 12;
        }
        return 16;
    }

    public static int LJFF(int i) {
        return (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), i);
    }

    public static int LJII(int i) {
        int iLJI = i + (LJI() * 2);
        if (iLJI > 288) {
            return 59;
        }
        if (iLJI > 272) {
            return 54;
        }
        return 48;
    }

    public static void LIZ(int i, View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        if (i < 0) {
            viewGroup.addView(view);
        } else {
            viewGroup.addView(view, i);
        }
    }

    public static void LIZIZ(View view, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        viewGroup.addView(view, layoutParams);
    }

    public static void LJ(BaseSideBarCellComponent component, View cellView, C849850XFk module, C0XGF c0xgf) {
        List<String> listLJII;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(cellView, "cellView");
        Intrinsics.checkNotNullParameter(module, "module");
        component.LJJJJ(cellView, module.LJII());
        String strLJIIIZ = module.LJIIIZ();
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        component.LJJJJI(strLJIIIZ, module.LJII());
        if (c0xgf != null && (listLJII = module.LJII()) != null && !listLJII.isEmpty()) {
            c0xgf.LIZ(component, listLJII);
        }
    }
}
