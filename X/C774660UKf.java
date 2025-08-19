package X;

import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.following.ui.moreOption.factory.ItemFactoryType;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0UKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C774660UKf {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC793230UxK LIZ(ItemFactoryType type, final Context context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C774650UKe.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new AbstractC793230UxK(context) { // from class: X.0UxI
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // X.AbstractC793230UxK
                        public final View LIZ(AbstractViewOnClickListenerC19455010xF item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            View viewInflate = View.inflate(this.LIZ.get(), R.layout.__res_0x7f0d2a91, null);
                            viewInflate.setTag(item.getTag());
                            if (item.LIZIZ() != 0) {
                                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xox)).setImageDrawable(ContextCompat.getDrawable(viewInflate.getContext(), item.LIZIZ()));
                            }
                            if (item.LIZJ() != 0) {
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xps);
                                textView.setText(textView.getContext().getString(item.LIZLLL()));
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), item.LIZJ()));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, item);
                            return viewInflate;
                        }
                    };
                }
                throw new NoWhenBranchMatchedException();
            }
            return new AbstractC793230UxK(context) { // from class: X.10xE
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.AbstractC793230UxK
                public final View LIZ(AbstractViewOnClickListenerC19455010xF item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return LIZJ(item, null);
                }

                @Override // X.AbstractC793230UxK
                public final void LIZIZ(List items, ViewGroup container) throws Throwable {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(items, "items");
                    if (((ArrayList) items).isEmpty()) {
                        return;
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, UnitUtils.dp2px(56.0d));
                    Iterator it = items.iterator();
                    while (it.hasNext()) {
                        final AbstractViewOnClickListenerC19455010xF abstractViewOnClickListenerC19455010xF = (AbstractViewOnClickListenerC19455010xF) it.next();
                        View viewLIZJ = LIZJ(abstractViewOnClickListenerC19455010xF, container);
                        ViewGroup.LayoutParams layoutParams2 = viewLIZJ.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = layoutParams;
                        }
                        container.addView(viewLIZJ, layoutParams2);
                        if (abstractViewOnClickListenerC19455010xF instanceof TopSwitchOption) {
                            ((DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.right_switch)).setChecked(abstractViewOnClickListenerC19455010xF.a.LIZLLL.isTop);
                            C556160Lkp.LIZ.LJJL(C08CP.LIZ(new ALambdaS922S0100000_38(abstractViewOnClickListenerC19455010xF, 420)), new AObjectS175S0100000_38(viewLIZJ, 78));
                        }
                        if (ViewCompat.getAccessibilityDelegate(viewLIZJ) == null) {
                            ViewCompat.setAccessibilityDelegate(viewLIZJ, new AccessibilityDelegateCompat() { // from class: X.0zQV
                                @Override // androidx.core.view.AccessibilityDelegateCompat
                                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                                    Class cls;
                                    Intrinsics.checkNotNullParameter(host, "host");
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    super.onInitializeAccessibilityNodeInfo(host, info);
                                    if (abstractViewOnClickListenerC19455010xF.LIZIZ() != 0) {
                                        cls = Button.class;
                                    } else {
                                        cls = Switch.class;
                                    }
                                    info.setClassName(cls.getName());
                                    Intrinsics.checkNotNullExpressionValue(C817760Vvn.LJFF(abstractViewOnClickListenerC19455010xF.LIZLLL()), "getString(...)");
                                    if (!StringsKt__StringsKt.isBlank(r1)) {
                                        info.setContentDescription(C817760Vvn.LJFF(abstractViewOnClickListenerC19455010xF.LIZLLL()));
                                    }
                                }
                            });
                        }
                    }
                }

                public final View LIZJ(AbstractViewOnClickListenerC19455010xF abstractViewOnClickListenerC19455010xF, ViewGroup viewGroup) throws Throwable {
                    View viewLIZ = abstractViewOnClickListenerC19455010xF.LIZ(viewGroup);
                    if (viewLIZ != null) {
                        return viewLIZ;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.get()), R.layout.__res_0x7f0d2a92, viewGroup, false);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title)).setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getText(abstractViewOnClickListenerC19455010xF.LIZLLL()));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), abstractViewOnClickListenerC19455010xF.LIZJ()));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(abstractViewOnClickListenerC19455010xF.getTag());
                    if (abstractViewOnClickListenerC19455010xF.LIZIZ() != 0) {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon)).setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.right_switch).setVisibility(8);
                        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon)).setImageResource(abstractViewOnClickListenerC19455010xF.LIZIZ());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, abstractViewOnClickListenerC19455010xF);
                    } else {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon)).setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.right_switch).setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.right_switch), abstractViewOnClickListenerC19455010xF);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, abstractViewOnClickListenerC19455010xF);
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            };
        }
        return new AbstractC793230UxK(context) { // from class: X.0UxJ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC793230UxK
            public final View LIZ(AbstractViewOnClickListenerC19455010xF item) {
                Intrinsics.checkNotNullParameter(item, "item");
                View viewInflate = View.inflate(this.LIZ.get(), R.layout.__res_0x7f0d2a90, null);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title)).setText(viewInflate.getContext().getString(item.LIZLLL()));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewInflate.getContext(), item.LIZJ()));
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.image)).setImageResource(item.LIZIZ());
                viewInflate.setTag(item.getTag());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, item);
                return viewInflate;
            }

            @Override // X.AbstractC793230UxK
            public final void LIZIZ(List items, ViewGroup container) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(items, "items");
                int iDp2px = UnitUtils.dp2px(4.0d);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, UnitUtils.dp2px(80.0d));
                layoutParams.setMarginStart(iDp2px);
                layoutParams.setMarginEnd(iDp2px);
                layoutParams.weight = 1.0f;
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    container.addView(LIZ((AbstractViewOnClickListenerC19455010xF) it.next()), layoutParams);
                }
            }
        };
    }
}
