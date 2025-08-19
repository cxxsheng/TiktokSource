package X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.RedDotAnimationStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.ActionConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.PanelItemStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.SwitchEntranceConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel.LifeMallTopToolsPanel;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987110bgY extends AbstractEntranceItem {
    public SmartImageView LJIJ;
    public TextView LJIJI;
    public String LJIJJ;
    public final CopyOnWriteArraySet<String> LJIJJLI;
    public final int LJIL;
    public int LJJ;
    public LifeMallTopToolsPanel LJJI;
    public Animator LJJIFFI;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final int LJII() {
        return this.LJIL;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJIJ() {
        this.LJIJJLI.clear();
        super.LJIJ();
    }

    public final void LJJIFFI() {
        for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LJIJ, this.LJIJI})) {
            if (view != null) {
                view.setVisibility(0);
                view.setRotation(0.0f);
                if (view != null) {
                    view.setAlpha(1.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJIJI() {
        Bundle arguments;
        ActionConfig action;
        SwitchEntranceConfig switchEntranceConfig;
        Integer value;
        super.LJIJI();
        LJIILJJIL("c47327.d34549");
        LJIIL();
        int i = this.LJJ;
        if (i != 1 && (i != 2 || (value = LJIIIZ().d.getValue()) == null || value.intValue() != -1)) {
            if (this.LJJ == 3) {
                LJI(true);
                return;
            }
            return;
        }
        this.LJJ = 3;
        String showName = null;
        this.LJIJJ = null;
        EntranceStruct entranceStruct = this.LJIILIIL;
        if (entranceStruct != null && (action = entranceStruct.getAction()) != null && (switchEntranceConfig = action.getSwitchEntranceConfig()) != null) {
            LJJI(1, switchEntranceConfig);
        }
        ViewGroup viewGroup = this.LJ;
        if (viewGroup == null) {
            return;
        }
        C987240bgl c987240bgl = LifeMallTopToolsPanel.Companion;
        FragmentManager childFragmentManager = this.LIZJ.getFragment().getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        EntranceStruct entranceStruct2 = this.LJIILIIL;
        if (entranceStruct2 != null) {
            showName = entranceStruct2.getShowName();
        }
        if (showName == null) {
            showName = "";
        }
        NearbyPageType pageType = this.LIZJ.getPageType();
        c987240bgl.getClass();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewGroup, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr2);
        int i2 = iArr2[0];
        Rect rect = new Rect(i2, iArr2[1], viewGroup.getWidth() + i2, iArr2[1] + viewGroup.getHeight());
        int height = iArr[1] + viewGroup.getHeight() + DuxUnitExtensionKt.dp2px(6);
        LifeMallTopToolsPanel lifeMallTopToolsPanel = new LifeMallTopToolsPanel();
        if (lifeMallTopToolsPanel.getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = lifeMallTopToolsPanel.getArguments();
        }
        lifeMallTopToolsPanel.setArguments(arguments);
        Bundle arguments2 = lifeMallTopToolsPanel.getArguments();
        if (arguments2 != null) {
            arguments2.putParcelable("key_page_type", pageType);
            arguments2.putString("key_show_name", showName);
            arguments2.putInt("key_top_offset_in_window", height);
            arguments2.putParcelable("key_target_location_on_screen", rect);
        }
        lifeMallTopToolsPanel.showNow(childFragmentManager, "LifeMallTopToolsPanel");
        this.LJJI = lifeMallTopToolsPanel;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJI(boolean z) {
        LifeMallTopToolsPanel lifeMallTopToolsPanel = this.LJJI;
        if (lifeMallTopToolsPanel != null) {
            lifeMallTopToolsPanel.close(z);
        }
        this.LJJ = 1;
    }

    public static TimeInterpolator LJJ(boolean z) {
        if (z) {
            return new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        }
        return new PathInterpolator(0.33f, 0.0f, 0.83f, 0.83f);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJIJJ(Integer num) {
        EntranceStruct entranceStruct;
        List<EntranceConfig> entranceConfigList;
        if (num != null) {
            if (num.intValue() == 4 || num.intValue() == 3) {
                String title = null;
                this.LJJI = null;
                this.LJIJJ = null;
                if (this.LJJ != 1 && (entranceStruct = this.LJIILIIL) != null && (entranceConfigList = entranceStruct.getEntranceConfigList()) != null) {
                    EntranceStruct entranceStruct2 = this.LJIILIIL;
                    if (entranceStruct2 != null) {
                        title = entranceStruct2.getTitle();
                    }
                    LJJI(2, new SwitchEntranceConfig(entranceConfigList, title));
                    this.LJJ = 1;
                }
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LIZLLL(EntranceStruct data) {
        EntranceConfig entranceConfigLIZ;
        C2226908hE c2226908hELJIIIIZZ;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJIJJLI.clear();
        this.LJIILIIL = data;
        List<EntranceConfig> entranceConfigList = data.getEntranceConfigList();
        String title = data.getTitle();
        if (this.LJJ == 1 && (entranceConfigLIZ = C987100bgX.LIZ(entranceConfigList, this.LIZJ.LJ())) != null) {
            Animator animator = this.LJJIFFI;
            if (animator != null) {
                animator.cancel();
            }
            LJJII(entranceConfigLIZ, title);
            UrlModel image = entranceConfigLIZ.getImage();
            if (image != null) {
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                c2226908hELJIIIIZZ = NearbyFeedPreloadManager.LJIIIIZZ(image);
            } else {
                c2226908hELJIIIIZZ = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELJIIIIZZ);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.LIZIZ();
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJ(EntranceStruct data) {
        EntranceStruct entranceStruct;
        GrouponRedDotStruct redDot;
        RedDotAnimationStruct animation;
        List listListOf;
        List<EntranceConfig> entranceConfigList;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(data);
        if (this.LJIILL && (entranceStruct = this.LJIILIIL) != null && (redDot = entranceStruct.getRedDot()) != null && (animation = redDot.getAnimation()) != null) {
            DuxImageView duxImageView = this.LJII;
            if (duxImageView != null && duxImageView.getVisibility() == 0) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.LJII);
            } else {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LJIIIIZZ, this.LJIIIZ});
            }
            EntranceStruct entranceStruct2 = this.LJIILIIL;
            if (entranceStruct2 != null) {
                entranceConfigList = entranceStruct2.getEntranceConfigList();
            } else {
                entranceConfigList = null;
            }
            LJIIJ(entranceConfigList, animation, new C987200bgh(this.LJIJ, this.LJIJI, listListOf));
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final boolean LJFF(String id) {
        ActionConfig action;
        List<PanelItemStruct> detailList;
        Intrinsics.checkNotNullParameter(id, "id");
        EntranceStruct entranceStruct = this.LJIILIIL;
        String showName = null;
        if (entranceStruct != null) {
            showName = entranceStruct.getShowName();
        }
        if (!Intrinsics.areEqual(showName, id)) {
            EntranceStruct entranceStruct2 = this.LJIILIIL;
            if (entranceStruct2 != null && (action = entranceStruct2.getAction()) != null && (detailList = action.getDetailList()) != null) {
                for (Object obj : detailList) {
                    if (Intrinsics.areEqual(((PanelItemStruct) obj).getShowName(), id)) {
                        if (obj == null) {
                            return false;
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final View LJIIIIZZ(String entranceName) {
        String showName;
        ActionConfig action;
        List<PanelItemStruct> detailList;
        Intrinsics.checkNotNullParameter(entranceName, "entranceName");
        EntranceStruct entranceStruct = this.LJIILIIL;
        if (entranceStruct != null) {
            showName = entranceStruct.getShowName();
        } else {
            showName = null;
        }
        if (Intrinsics.areEqual(showName, entranceName)) {
            return this.LJ;
        }
        EntranceStruct entranceStruct2 = this.LJIILIIL;
        if (entranceStruct2 != null && (action = entranceStruct2.getAction()) != null && (detailList = action.getDetailList()) != null) {
            Iterator<T> it = detailList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((PanelItemStruct) it.next()).getShowName(), entranceName)) {
                    return this.LJ;
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJIIZILJ(boolean z) {
        ActionConfig action;
        SwitchEntranceConfig switchEntranceConfig;
        List<PanelItemStruct> detailList;
        Object next;
        EntranceStruct entranceStruct = this.LJIILIIL;
        if (entranceStruct != null && !Intrinsics.areEqual(this.LJIILJJIL, Boolean.valueOf(z))) {
            List<EntranceConfig> entranceConfigList = entranceStruct.getEntranceConfigList();
            String title = entranceStruct.getTitle();
            C2226908hE c2226908hELJIIIIZZ = null;
            if (DitoExtUtilsKt.isNotNullOrEmpty(this.LJIJJ)) {
                ActionConfig action2 = entranceStruct.getAction();
                if (action2 != null && (detailList = action2.getDetailList()) != null) {
                    Iterator<T> it = detailList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((PanelItemStruct) next).getShowName(), this.LJIJJ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    PanelItemStruct panelItemStruct = (PanelItemStruct) next;
                    if (panelItemStruct != null) {
                        entranceConfigList = panelItemStruct.getEntranceConfigList();
                        title = panelItemStruct.getShortTitle();
                    }
                }
            } else if (this.LJJ == 3 && (action = entranceStruct.getAction()) != null && (switchEntranceConfig = action.getSwitchEntranceConfig()) != null) {
                entranceConfigList = switchEntranceConfig.getEntranceConfig();
                title = switchEntranceConfig.getTitle();
            }
            EntranceConfig entranceConfigLIZ = C987100bgX.LIZ(entranceConfigList, this.LIZJ.LJ());
            if (entranceConfigLIZ != null) {
                LJJII(entranceConfigLIZ, title);
                UrlModel image = entranceConfigLIZ.getImage();
                if (image != null) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                    c2226908hELJIIIIZZ = NearbyFeedPreloadManager.LJIIIIZZ(image);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELJIIIIZZ);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.LIZIZ();
            }
        }
        this.LJIILJJIL = Boolean.valueOf(z);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LJIILLIIL(ElementGuideBubbleStruct bubble, boolean z) {
        String showName;
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        String target = bubble.getTarget();
        if (target == null) {
            target = "";
        }
        if (LJFF(target)) {
            EntranceStruct entranceStruct = this.LJIILIIL;
            if (entranceStruct != null) {
                showName = entranceStruct.getShowName();
            } else {
                showName = null;
            }
            if (!Intrinsics.areEqual(target, showName) && this.LJJ != 3) {
                LIZIZ(target, z);
            }
        }
    }

    public final void LJJII(EntranceConfig entranceConfig, String str) {
        Integer titleWeight;
        TextView textView;
        Integer numLIZLLL;
        UrlModel image;
        LJJIFFI();
        super.LIZ();
        AbstractEntranceItem.LJIJJLI(this.LJIJI);
        SmartImageView smartImageView = this.LJIJ;
        if (smartImageView != null && (image = entranceConfig.getImage()) != null) {
            NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(NearbyFeedPreloadManager.LJIIIIZZ(image));
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            if (LJIIIZ().Yk1()) {
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f084a93);
            }
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        String textColor = entranceConfig.getTextColor();
        if (textColor != null && (numLIZLLL = C1002920c63.LIZLLL(textColor, "#BF161823")) != null) {
            int iIntValue = numLIZLLL.intValue();
            TextView textView2 = this.LJIJI;
            if (textView2 != null) {
                textView2.setTextColor(iIntValue);
            }
        }
        if (str != null && (textView = this.LJIJI) != null) {
            textView.setText(str);
        }
        EntranceStruct entranceStruct = this.LJIILIIL;
        if (entranceStruct != null && (titleWeight = entranceStruct.getTitleWeight()) != null) {
            C044V.LIZ(titleWeight.intValue(), this.LJIJI);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem
    public final void LIZIZ(String viewId, boolean z) {
        List<EntranceConfig> entranceConfigList;
        String showName;
        EntranceStruct entranceStruct;
        ActionConfig action;
        List<PanelItemStruct> detailList;
        Object next;
        ActionConfig action2;
        List<PanelItemStruct> detailList2;
        Object next2;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        String title = null;
        Boolean second = null;
        if (z) {
            if (this.LJJ != 2) {
                EntranceStruct entranceStruct2 = this.LJIILIIL;
                if (entranceStruct2 != null && (action2 = entranceStruct2.getAction()) != null && (detailList2 = action2.getDetailList()) != null) {
                    Iterator<T> it = detailList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(((PanelItemStruct) next2).getShowName(), viewId)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    PanelItemStruct panelItemStruct = (PanelItemStruct) next2;
                    if (panelItemStruct != null) {
                        this.LJIJJ = viewId;
                        this.LJJ = 2;
                        List<EntranceConfig> entranceConfigList2 = panelItemStruct.getEntranceConfigList();
                        String shortTitle = panelItemStruct.getShortTitle();
                        String title2 = panelItemStruct.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        if (shortTitle == null) {
                            shortTitle = title2;
                        }
                        LJJI(3, new SwitchEntranceConfig(entranceConfigList2, shortTitle));
                    }
                }
                EntranceStruct entranceStruct3 = this.LJIILIIL;
                if (entranceStruct3 != null) {
                    showName = entranceStruct3.getShowName();
                } else {
                    showName = null;
                }
                if (!Intrinsics.areEqual(viewId, showName) && !this.LJIJJLI.contains(viewId) && entranceStruct3 != null && (entranceStruct = this.LJIILIIL) != null && (action = entranceStruct.getAction()) != null && (detailList = action.getDetailList()) != null) {
                    Iterator<T> it2 = detailList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((PanelItemStruct) next).getShowName(), viewId)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    PanelItemStruct panelItemStruct2 = (PanelItemStruct) next;
                    if (panelItemStruct2 != null) {
                        this.LJIJJLI.add(viewId);
                        NearbyPageType pageType = this.LIZJ.getPageType();
                        boolean z2 = this.LJIILL;
                        Pair<ElementGuideBubbleStruct, Boolean> value = LJIIIZ().e.getValue();
                        if (value != null) {
                            second = value.getSecond();
                        }
                        C987120bgZ.LIZJ(entranceStruct3, pageType, z2, C547560LSt.LIZLLL(second, false), null, panelItemStruct2.getTrackParams());
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.LJJ == 1) {
            return;
        }
        this.LJIJJ = null;
        EntranceStruct entranceStruct4 = this.LJIILIIL;
        if (entranceStruct4 == null || (entranceConfigList = entranceStruct4.getEntranceConfigList()) == null) {
            return;
        }
        EntranceStruct entranceStruct5 = this.LJIILIIL;
        if (entranceStruct5 != null) {
            title = entranceStruct5.getTitle();
        }
        LJJI(4, new SwitchEntranceConfig(entranceConfigList, title));
        this.LJJ = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(int r26, final com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.SwitchEntranceConfig r27) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C987110bgY.LJJI(int, com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.SwitchEntranceConfig):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C987110bgY(Context context, ViewGroup container, InterfaceC973680bKt pageContext) {
        SmartImageView smartImageView;
        super(context, container, pageContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k0z);
        } else {
            smartImageView = null;
        }
        this.LJIJ = smartImageView;
        ViewGroup viewGroup2 = this.LJI;
        this.LJIJI = viewGroup2 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tv_title) : null;
        this.LJIJJLI = new CopyOnWriteArraySet<>();
        this.LJIL = 2;
        this.LJJ = 1;
    }
}
