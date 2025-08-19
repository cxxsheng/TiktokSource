package X;

import Y.ACallableS14S1300000_26;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.tabguide.ImageGuide;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.tabguide.TabImageViewModel;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180570gia extends BaseTabGuide {
    public static WeakReference<DuxPopover> LJIJ;
    public static final AtomicBoolean LJIJI = new AtomicBoolean(false);
    public final FragmentActivity LJIIIIZZ;
    public final long LJIIIZ;
    public DuxPopover LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public final Rect LJIILIIL;
    public final float LJIILJJIL;
    public final ViewOnTouchListenerC1178300gev LJIILL;
    public final C1178330gey LJIILLIIL;
    public final C1178170gei LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
    public final void LJIIJ(View view) {
    }

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
    public final boolean LIZJ() {
        String text = this.LIZIZ.getText();
        if (text == null || text.length() != 0) {
            return true;
        }
        TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
        IconInfo iconInfo = this.LIZIZ;
        String str = this.LIZJ;
        tabGuideMobHelper.getClass();
        TabGuideMobHelper.LIZIZ(iconInfo, str, "invalid_params");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
    public final boolean LJII(List<? extends TabFeedModel> list) {
        boolean zLJII = super.LJII(list);
        if (zLJII) {
            this.LIZ.storeInt(BaseTabGuide.LIZLLL(this.LIZIZ.getId()), 0);
        }
        return zLJII;
    }

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
    public final void LJIIJJI(View view) {
        DuxPopover duxPopover;
        float f;
        float screenWidth;
        if (view != null && (duxPopover = this.LJIIJ) != null) {
            duxPopover.LJII(view, 80, true, this.LJIILIIL);
            float fLIZ = C938603ev.LIZ(8);
            float f2 = this.LJIILIIL.left;
            if (f2 < fLIZ) {
                f = fLIZ - f2;
            } else {
                f = 0.0f;
            }
            this.LJIIJJI = f;
            if (r3.right > UIUtils.getScreenWidth(this.LJIIIIZZ) - fLIZ) {
                screenWidth = (UIUtils.getScreenWidth(this.LJIIIIZZ) - fLIZ) - this.LJIILIIL.right;
            } else {
                screenWidth = this.LJIIJJI;
            }
            this.LJIIJJI = screenWidth;
            this.LJIIL = 0.0f - screenWidth;
            LJIJI.set(true);
            duxPopover.show(view, 80, true, this.LJIIL, (int) this.LJIIJJI, (int) C938603ev.LIZ(4));
            this.LIZ.storeLong("last_bubble_show_time", System.currentTimeMillis());
            LJIIIIZZ(BaseTabGuide.LIZLLL(this.LIZIZ.getId()));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide, X.InterfaceC1174880gZP
    public final boolean ff(List<? extends TabFeedModel> list, Set<Integer> currentExitIdList) {
        String tabType;
        TabImageViewModel tabImageViewModelLIZIZ;
        Map<String, ImageGuide> map;
        Intrinsics.checkNotNullParameter(currentExitIdList, "currentExitIdList");
        boolean zFf = super.ff(list, currentExitIdList);
        if (zFf && (tabType = this.LIZIZ.getTabType()) != null && (tabImageViewModelLIZIZ = C1180560giZ.LIZIZ()) != null && (map = tabImageViewModelLIZIZ.b) != null && map.get(tabType) != null) {
            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
            IconInfo iconInfo = this.LIZIZ;
            String str = this.LIZJ;
            tabGuideMobHelper.getClass();
            TabGuideMobHelper.LIZIZ(iconInfo, str, "bubble_conflict");
            return false;
        }
        return zFf;
    }

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
    public final boolean LIZIZ(ExitInfo exitInfo, List<? extends TabFeedModel> list) {
        boolean zLIZIZ = super.LIZIZ(exitInfo, list);
        if (zLIZIZ && exitInfo != null) {
            long j = this.LIZ.getLong("last_bubble_show_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (j > 0 && jCurrentTimeMillis < exitInfo.getBubbleShowGapSecond() * 1000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("气泡被频控，展示间隔设定: ");
                sb.append(exitInfo.getBubbleShowGapSecond());
                sb.append(", 现间隔: ");
                sb.append(jCurrentTimeMillis / 1000);
                LJI(StringBuilderCache.release(sb));
                return false;
            }
            if (exitInfo.getDailyClickShowNum() > 0 && this.LIZ.getInt(BaseTabGuide.LIZLLL(this.LIZIZ.getId()), 0) >= exitInfo.getDailyClickShowNum() && this.LIZ.getLong("frequency_control_time_end", 0L) - LJFF().LIZJ() < 86400000) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ.getId());
                sb2.append("气泡被频控, 单天出现");
                sb2.append(exitInfo.getDailyClickShowNum());
                sb2.append("此且有点击");
                LJI(StringBuilderCache.release(sb2));
                return false;
            }
        }
        return zLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide, X.InterfaceC1174880gZP
    public final void df(Context context, DmtTabLayout.Tab tab, long j) {
        long jIntValue;
        Integer showSecond;
        Intrinsics.checkNotNullParameter(context, "context");
        IconInfo iconInfo = this.LIZIZ;
        FragmentActivity fragmentActivity = this.LJIIIIZZ;
        View viewInflate = LayoutInflater.from(fragmentActivity).inflate(R.layout.__res_0x7f0d31df, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubs);
        textView.setText(iconInfo.getText());
        final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubp);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubn);
        float fLIZ = this.LJIILJJIL;
        String iconUrl = iconInfo.getIconUrl();
        boolean z = false;
        if (iconUrl != null && iconUrl.length() != 0) {
            smartImageView.setVisibility(4);
            int i = smartImageView.getLayoutParams().width;
            Intrinsics.checkNotNull(smartImageView.getLayoutParams(), "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            fLIZ -= i + ((ViewGroup.MarginLayoutParams) r0).getMarginEnd();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(iconUrl)));
            lightenImageRequestBuilderLoad.LIZLLL = fragmentActivity;
            Intrinsics.checkNotNull(smartImageView);
            lightenImageRequestBuilderLoad.loadBitmap(new C1190740gyz(smartImageView) { // from class: X.0gio
                public final SmartImageView a;

                @Override // X.C1190740gyz, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    this.a.setVisibility(8);
                }

                @Override // X.C1190740gyz, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    this.a.setVisibility(8);
                }

                {
                    Intrinsics.checkNotNullParameter(smartImageView, "imageView");
                    this.a = smartImageView;
                }

                @Override // X.C1190740gyz, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    this.a.setVisibility(0);
                    this.a.setImageBitmap(bitmap);
                }
            });
        }
        boolean z2 = !C0Z8X.LIZ(fragmentActivity);
        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
        builder.setUseDefaultView(false);
        Intrinsics.checkNotNull(viewInflate);
        builder.setView(viewInflate);
        builder.setNeedShadow(true);
        builder.LJJIIJZLJL = true;
        ExitInfo exitInfo = iconInfo.getExitInfo();
        if (exitInfo != null && (showSecond = exitInfo.getShowSecond()) != null) {
            jIntValue = showSecond.intValue() * 1000;
        } else {
            jIntValue = this.LJIIIZ;
        }
        builder.setAutoDismissDelayMillis(jIntValue);
        builder.LJJIIJ = true;
        builder.LIZLLL(0.0f, 0.0f);
        builder.setOnDismissListener(this.LJIIZILJ);
        if (iconInfo.getClickable()) {
            int i2 = imageView.getLayoutParams().width;
            Intrinsics.checkNotNull(imageView.getLayoutParams(), "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            fLIZ -= i2 + ((ViewGroup.MarginLayoutParams) r0).getMarginStart();
            imageView.setVisibility(0);
            builder.setOnClickListener(this.LJIILLIIL);
            int i3 = this.LIZLLL.c;
            if (i3 == 0 || i3 == 2) {
                z = true;
            }
            if (!z2 ? z : !z) {
                imageView.setImageResource(R.drawable.__res_0x7f0855ed);
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f0855ee);
            }
        }
        int i4 = this.LIZLLL.c;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        fLIZ -= C938603ev.LIZ(10) * 2;
                        Intrinsics.checkNotNull(textView);
                        LJIILL(builder, textView, viewInflate, z2);
                    }
                } else {
                    fLIZ -= C938603ev.LIZ(10) * 2;
                    Intrinsics.checkNotNull(textView);
                    LJIILL(builder, textView, viewInflate, !z2);
                }
            } else {
                fLIZ -= C938603ev.LIZ(12) * 2;
                Intrinsics.checkNotNull(textView);
                LJIILJJIL(builder, textView, viewInflate, z2);
            }
        } else {
            fLIZ -= C938603ev.LIZ(12) * 2;
            Intrinsics.checkNotNull(textView);
            LJIILJJIL(builder, textView, viewInflate, !z2);
        }
        textView.setMaxWidth((int) fLIZ);
        DuxPopover duxPopoverBuild = builder.build();
        this.LJIIJ = duxPopoverBuild;
        if (duxPopoverBuild != null) {
            duxPopoverBuild.setTouchInterceptor(this.LJIILL);
        }
        LJIJ = new WeakReference<>(this.LJIIJ);
        super.df(context, tab, j);
    }

    public static void LJIILJJIL(DuxPopover.Builder builder, TextView textView, View view, boolean z) {
        int iLIZ = (int) C938603ev.LIZ(12);
        if (z) {
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        } else {
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
        }
        textView.setTextSize(13.0f);
        textView.getPaint().setFakeBoldText(true);
        view.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        builder.LJJIII = C938603ev.LIZ(15);
        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000");
    }

    public static void LJIILL(DuxPopover.Builder builder, TextView textView, View view, boolean z) {
        int iLIZ = (int) C938603ev.LIZ(10);
        if (z) {
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        } else {
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4B4D59"));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
        }
        textView.setTextSize(14.0f);
        view.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        builder.LJJIII = C938603ev.LIZ(20);
        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0gei] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0gev] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0gey] */
    public C1180570gia(Keva keva, final IconInfo iconInfo, final String str, final C1180540giX tabGuideViewModel, FragmentActivity activity) {
        super(keva, iconInfo, str, tabGuideViewModel);
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        Intrinsics.checkNotNullParameter(tabGuideViewModel, "tabGuideViewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJIIIIZZ = activity;
        this.LJIIIZ = 5000L;
        this.LJIILIIL = new Rect();
        this.LJIILJJIL = C938603ev.LIZ(272);
        this.LJIILL = new View.OnTouchListener() { // from class: X.0gev
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C1180570gia.LJIJI.set(false);
                C1180570gia.LJIJ = null;
                Task.callInBackground(new ACallableS14S1300000_26(motionEvent, this.a, iconInfo, str, 0));
                return false;
            }
        };
        this.LJIILLIIL = new DuxPopover.OnBubbleClickListener() { // from class: X.0gey
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
            public final void clickBubble() {
                DmtTabLayout.Tab tab;
                try {
                    WeakReference<DmtTabLayout.Tab> weakReference = this.LIZ.LJFF;
                    if (weakReference != null && (tab = weakReference.get()) != null) {
                        tab.LIZIZ();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.BubbleGuide$onBubbleClick$1", "clickBubble", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJIIZILJ = new DuxPopover.OnBubbleDismissListener() { // from class: X.0gei
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                Set<Integer> set = TabGuideHelper.LIZ;
                TabGuideHelper.LJIIJ(tabGuideViewModel);
                if (C1180570gia.LJIJI.compareAndSet(true, false)) {
                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                    IconInfo iconInfo2 = iconInfo;
                    String str2 = str;
                    tabGuideMobHelper.getClass();
                    TabGuideMobHelper.LJFF(iconInfo2, str2, "bubble_timeout");
                }
            }
        };
    }
}
