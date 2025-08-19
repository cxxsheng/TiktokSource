package X;

import Y.ACListenerS27S0300000_26;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.ui.ScrollThroughView;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiTop1FoldViewShowEvent;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207650hQG implements InterfaceC1200810hFE {
    public final C0ZHL LIZ;
    public String LIZIZ;

    public C1207650hQG(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.LIZ = moduleContext;
        this.LIZIZ = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // X.InterfaceC1200810hFE
    public final void LIZ(String searchId, FeedStructModel top1Struct, FrameLayout viewContainer) throws Throwable {
        ?? LJFF;
        String string;
        String foldButtonText;
        Object next;
        View viewLJJIJL;
        RecyclerView recyclerView;
        Object data;
        FoldableData foldableData;
        int i;
        ViewGroup viewGroup;
        int i2;
        FusionCardData fusionCardData;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(top1Struct, "top1Struct");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        if (TopOneCardFoldOptStyle.LIZ()) {
            Iterator it = this.LIZ.LIZLLL.LIZIZ().iterator();
            while (true) {
                foldButtonText = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null) {
                viewLJJIJL = interfaceC891850Ys0.LJJIJL();
            } else {
                viewLJJIJL = null;
            }
            if (viewLJJIJL instanceof RecyclerView) {
                recyclerView = (RecyclerView) viewLJJIJL;
            } else {
                recyclerView = null;
            }
            BusinessDataItem businessDataItem = top1Struct.getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if ((data instanceof FusionCardData) && (fusionCardData = (FusionCardData) data) != null) {
                foldableData = fusionCardData.getFoldableData();
            } else {
                foldableData = null;
            }
            C1207660hQH.LIZ.getClass();
            if (TopOneCardFoldOptStyle.LIZJ()) {
                i = R.layout.__res_0x7f0d31e8;
            } else {
                TopOneCardFoldOptStyle.LIZIZ();
                i = R.layout.__res_0x7f0d31e7;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ViewUtilsKt.LJFF(i, viewContainer, true), R.id.ja0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ScrollThroughView) {
                ((ScrollThroughView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setTargetScrollView(recyclerView);
            }
            boolean z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup;
            if (z) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                viewGroup = null;
            }
            C1207660hQH.LIZ(viewGroup, foldableData);
            if (z) {
                LJFF = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                LJFF = 0;
            }
            if (TopOneCardFoldOptStyle.LIZJ()) {
                i2 = R.drawable.__res_0x7f083073;
            } else {
                i2 = R.drawable.__res_0x7f083072;
            }
            if (LJFF != 0) {
                C1207660hQH.LIZJ(LJFF, i2, foldableData);
                if (foldableData != null) {
                    foldButtonText = foldableData.getFoldButtonText();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF, R.id.hlx);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (DitoExtUtilsKt.isNotNullOrEmpty("查看全部")) {
                    textView.setText("查看全部");
                }
                if (DitoExtUtilsKt.isNotNullOrEmpty(foldButtonText)) {
                    textView.setText(foldButtonText);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF, new ACListenerS27S0300000_26((Object) LJFF, this, top1Struct, 15));
            }
        } else {
            LJFF = ViewUtilsKt.LJFF(R.layout.__res_0x7f0d01f2, viewContainer, true);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF, R.id._29h_res_0x7f0abda5);
            if (textView2 != null) {
                textView2.setCompoundDrawablePadding(8);
            } else {
                C1200500hEj.LJIIIIZZ("SearchAiFoldViewModule", "aiSearchFoldView init, tv_see_all find null!");
            }
            if (LJFF != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF, new ACListenerS27S0300000_26((Object) LJFF, this, top1Struct, 15));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aiSearchFoldView init, after viewContainer child: ");
        if (viewContainer.getChildCount() != 0) {
            string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewContainer, viewContainer.getChildCount() - 1).toString();
        } else {
            string = "viewContainer is empty!";
        }
        sb.append(string);
        sb.append(", struct[");
        sb.append(top1Struct.getIndexInFlatList());
        sb.append(", ");
        sb.append(top1Struct.getIndexInParent());
        sb.append("] log data: ");
        sb.append(top1Struct.getLog());
        sb.append(", \nmodel log: ");
        sb.append(top1Struct.getFeedModel().getLog());
        StringBuilderCache.release(sb);
        if (!Intrinsics.areEqual(this.LIZIZ, searchId)) {
            new AiTop1FoldViewShowEvent(top1Struct).post();
            this.LIZIZ = searchId;
        }
    }
}
