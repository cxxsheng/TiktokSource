package X;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gtx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractViewOnClickListenerC1187620gtx extends BaseSelectItemView implements View.OnClickListener {
    public final View a;
    public FilterViewModel b;
    public boolean c;
    public int d;

    public void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void onPutCachedPool() {
        super.onPutCachedPool();
        this.a.setMinimumWidth(0);
        this.c = false;
    }

    public SelectItemStatus LJIJJ() {
        FilterViewModel filterViewModel;
        SelectStatusHelper selectStatusHelper;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ == null || !LIZIZ() || (filterViewModel = this.b) == null || (selectStatusHelper = filterViewModel.l) == null) {
            return null;
        }
        return selectStatusHelper.LIZ(renderItemLIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIJ() {
        List<RenderItem> childrenComponent;
        SelectStatusHelper selectStatusHelper;
        RenderItem renderItemLIZ = LIZ();
        String statusPath = null;
        if (renderItemLIZ != null) {
            childrenComponent = renderItemLIZ.getChildrenComponent();
        } else {
            childrenComponent = null;
        }
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null) {
            statusPath = renderItemLIZ2.getStatusPath();
        }
        if (childrenComponent == null) {
            FilterViewModel filterViewModel = this.b;
            if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                selectStatusHelper.LJIL(statusPath, LJIJJ(), false);
                return;
            }
            return;
        }
        Iterator<T> it = childrenComponent.iterator();
        while (it.hasNext()) {
            BaseSelectItemView renderView = ((RenderItem) it.next()).getRenderView();
            if (renderView != null) {
                renderView.LJIJ();
            }
        }
    }

    public AbstractViewOnClickListenerC1187620gtx(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (this.c) {
            LJIIJJI();
        } else if (LIZIZ()) {
            LJIILLIIL();
        } else {
            LJIIJJI();
        }
    }

    public final void LJJ(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static void LJJIIJZLJL(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            try {
                textView.setTextSize(1, Float.parseFloat(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.bas21", "utesi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJJIII(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            textView.setText(str);
            LJJ(textView, true);
        } else {
            LJJ(textView, false);
        }
    }

    public static void LJIL(EditText editText, String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        try {
            if (str == null) {
                editText.setText("");
                return;
            }
            double d = Double.parseDouble(str);
            if (d % 1 == 0.0d) {
                editText.setText(String.valueOf((long) d));
            } else {
                editText.setText(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.bas21", "setesafdou1", "java/lang/Exception", ProfileManager.VERSION);
            editText.setText("");
        }
    }

    public void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        this.b = viewModel;
        LJIIL(renderItem);
        LJIJJLI(viewModel, renderItem);
        if (Intrinsics.areEqual(renderItem.getDisableSelected(), Boolean.FALSE)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        }
        if (renderItem.getCurrentStatus() != null) {
            z = true;
        } else {
            z = false;
        }
        LJIILIIL(z);
        LJIIJ(renderItem);
    }

    public final void LJJI(SmartImageView smartImageView, IconStruct iconStruct) {
        String icon;
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        if (iconStruct != null) {
            icon = iconStruct.getIcon();
        } else {
            icon = null;
        }
        if (icon == null) {
            LJJ(smartImageView, false);
            return;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(icon, ".gif", false, 2, null)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(icon)));
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(icon)));
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
        }
        LJJIIZ(smartImageView, iconStruct.getWidth(), iconStruct.getHeight());
        LJJ(smartImageView, true);
    }

    public static void LJJIFFI(AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx, TextView textView, Integer num) {
        abstractViewOnClickListenerC1187620gtx.getClass();
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (num != null) {
            try {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                int iIntValue = num.intValue();
                layoutParams2.setMarginEnd(iIntValue);
                layoutParams2.rightMargin = iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.bas21", "umar2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJJIIJ(AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx, TextView textView, String str) {
        abstractViewOnClickListenerC1187620gtx.getClass();
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            StringsKt__StringsKt.isBlank(str);
        }
        try {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.bas21", "utecol", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJIIZ(View view, Float f, Float f2) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (f != null) {
            numValueOf = Integer.valueOf(C23573095k.LIZJ(f.floatValue()));
        } else {
            numValueOf = null;
        }
        if (f2 != null) {
            numValueOf2 = Integer.valueOf(C23573095k.LIZJ(f2.floatValue()));
        } else {
            numValueOf2 = null;
        }
        if (numValueOf != null && numValueOf2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = numValueOf.intValue();
                layoutParams2.height = numValueOf2.intValue();
                layoutParams = layoutParams2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
