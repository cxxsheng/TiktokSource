package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718740uib {
    public static final ItemInputMenu LIZJ(LinearLayout popList, int i) {
        Intrinsics.checkNotNullParameter(popList, "popList");
        if (i != 0) {
            View view = new View(popList.getContext());
            Context context = popList.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ZoomUtils.LJ(context, 0.5d));
            view.setBackground(ContextCompat.getDrawable(popList.getContext(), R.color.__res_0x7f0600f2));
            popList.addView(view, layoutParams);
        }
        ItemInputMenu itemInputMenuLIZ = C2167408Uj.LIZ(popList, false);
        ViewGroup.LayoutParams layoutParams2 = itemInputMenuLIZ.getLayoutParams();
        Context context2 = popList.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams2.height = ZoomUtils.LJI(context2, 44);
        return itemInputMenuLIZ;
    }

    public static final void LJ(ItemInputMenu item, String str, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.setText(str);
        if (z) {
            item.setLeftVisible(0);
        } else {
            item.setLeftVisible(8);
        }
    }

    public static final ItemInputMenu LIZIZ(InterfaceC1718760uid rootView, ViewGroup inputMenu, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inputMenu, "inputMenu");
        View view = new View(inputMenu.getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rootView.LIZ().getContext(), R.color.__res_0x7f060188));
        Context context = inputMenu.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJ = ZoomUtils.LJ(context, 0.5d);
        Context context2 = inputMenu.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        inputMenu.addView(view, new LinearLayout.LayoutParams(iLJ, ZoomUtils.LJI(context2, 17)));
        ItemInputMenu itemInputMenuLIZ = C2167408Uj.LIZ(inputMenu, true);
        if (z) {
            itemInputMenuLIZ.setTextSize(11.0f);
        }
        return itemInputMenuLIZ;
    }

    public static final void LJFF(ItemInputMenu item, String str, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.setText(str);
        if (z) {
            item.setTextSize(11.0f);
            Context context = item.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            item.setMinimumWidth(ZoomUtils.LJI(context, 80));
        } else {
            TextView textView = item.getTextView();
            if (textView != null) {
                Context context2 = item.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setMinWidth(ZoomUtils.LJI(context2, 80));
            }
            Context context3 = item.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iLJI = ZoomUtils.LJI(context3, 12);
            item.setPadding(iLJI, 0, iLJI, 0);
            new ViewOnTouchListenerC1362880lSd().LIZ(item);
        }
        item.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(item.getContext(), R.color.TextPrimary));
        item.measure(0, 0);
    }

    public static final LinearLayout LIZ(InterfaceC1718760uid rootView, boolean z, LayoutInflater inflater, View view) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ad4, rootView.LIZ(), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (z) {
            if (rootView.LJ() != null) {
                rootView.LJ().setVisibility(8);
            }
            linearLayout.setVisibility(0);
            rootView.LJI(Boolean.TRUE);
        } else {
            linearLayout.setVisibility(8);
            rootView.LJI(Boolean.FALSE);
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView.LIZ(), view);
        }
        rootView.LIZ().addView(linearLayout, 0);
        return linearLayout;
    }

    public static final ImageView LIZLLL(InterfaceC1718760uid rootView, boolean z, LayoutInflater inflater, boolean z2, View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(onGlobalLayoutListener, "onGlobalLayoutListener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1af3, rootView.LIZIZ(), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (z) {
            if (z2) {
                imageView.setSelected(true);
                imageView.setActivated(false);
            } else {
                imageView.setEnabled(false);
                imageView.setAlpha(0.34f);
            }
        } else {
            imageView.setSelected(false);
            imageView.setActivated(false);
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView.LIZIZ(), view);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
            }
        }
        rootView.LIZIZ().addView(imageView, 0);
        return imageView;
    }
}
