package Y;

import X.C0XNL;
import X.C1346260l1p;
import X.C1349630l7G;
import X.C1908630zes;
import X.C1CJM;
import X.C1CJY;
import X.C1CKQ;
import X.C20737815yf;
import X.C207526162n;
import X.C207531162s;
import X.C20833016Xl;
import X.C913410Zlg;
import X.C943803fl;
import X.InterfaceC1507250pDU;
import X.InterfaceC1881200ywd;
import X.InterfaceC1897080zMF;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.view.VisibleState;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarIconStruct;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarStruct;
import com.bytedance.locallife.poi.newdetail.widget.PoiInDoorBottomBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCardV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.multitab.tabview.InnerDrawTopTabView;
import com.ss.android.ugc.aweme.poi.model.AnchorPostExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterListScrollView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.poi.POIModel;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class ACListenerS49S0200000_37 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public ACListenerS49S0200000_37(C1CKQ c1ckq, int i) {
        this.$t = i;
        this.l1 = c1ckq;
        final Context context = c1ckq.LIZ.getContext();
        final CharSequence charSequence = c1ckq.LJIIIIZZ;
        this.l0 = new C1CJY(context, charSequence) { // from class: X.1CJM
            public CharSequence LIZ;
            public CharSequence LIZIZ;
            public Intent LIZJ;
            public char LIZLLL;
            public char LJFF;
            public Drawable LJII;
            public final Context LJIIIIZZ;
            public CharSequence LJIIIZ;
            public CharSequence LJIIJ;
            public ColorStateList LJIIJJI;
            public PorterDuff.Mode LJIIL;
            public boolean LJIILIIL;
            public boolean LJIILJJIL;
            public int LJ = 4096;
            public int LJI = 4096;
            public int LJIILL = 16;

            @Override // X.C1CJY
            public final C1CJO LIZ() {
                return null;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final boolean collapseActionView() {
                return false;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final boolean expandActionView() {
                return false;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final View getActionView() {
                return null;
            }

            @Override // android.view.MenuItem
            public final int getGroupId() {
                return 0;
            }

            @Override // android.view.MenuItem
            public final int getItemId() {
                return R.id.home;
            }

            @Override // android.view.MenuItem
            public final ContextMenu.ContextMenuInfo getMenuInfo() {
                return null;
            }

            @Override // android.view.MenuItem
            public final int getOrder() {
                return 0;
            }

            @Override // android.view.MenuItem
            public final SubMenu getSubMenu() {
                return null;
            }

            @Override // android.view.MenuItem
            public final boolean hasSubMenu() {
                return false;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final boolean isActionViewExpanded() {
                return false;
            }

            @Override // android.view.MenuItem
            public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final void setShowAsAction(int i2) {
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setShowAsActionFlags(int i2) {
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final int getAlphabeticModifiers() {
                return this.LJI;
            }

            @Override // android.view.MenuItem
            public final char getAlphabeticShortcut() {
                return this.LJFF;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final CharSequence getContentDescription() {
                return this.LJIIIZ;
            }

            @Override // android.view.MenuItem
            public final Drawable getIcon() {
                return this.LJII;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final ColorStateList getIconTintList() {
                return this.LJIIJJI;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final PorterDuff.Mode getIconTintMode() {
                return this.LJIIL;
            }

            @Override // android.view.MenuItem
            public final Intent getIntent() {
                return this.LIZJ;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final int getNumericModifiers() {
                return this.LJ;
            }

            @Override // android.view.MenuItem
            public final char getNumericShortcut() {
                return this.LIZLLL;
            }

            @Override // android.view.MenuItem
            public final CharSequence getTitle() {
                return this.LIZ;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final CharSequence getTooltipText() {
                return this.LJIIJ;
            }

            @Override // android.view.MenuItem
            public final ActionProvider getActionProvider() {
                throw new UnsupportedOperationException();
            }

            @Override // android.view.MenuItem
            public final CharSequence getTitleCondensed() {
                CharSequence charSequence2 = this.LIZIZ;
                if (charSequence2 == null) {
                    return this.LIZ;
                }
                return charSequence2;
            }

            @Override // android.view.MenuItem
            public final boolean isCheckable() {
                if ((this.LJIILL & 1) != 0) {
                    return true;
                }
                return false;
            }

            @Override // android.view.MenuItem
            public final boolean isChecked() {
                if ((this.LJIILL & 2) != 0) {
                    return true;
                }
                return false;
            }

            @Override // android.view.MenuItem
            public final boolean isEnabled() {
                if ((this.LJIILL & 16) != 0) {
                    return true;
                }
                return false;
            }

            @Override // android.view.MenuItem
            public final boolean isVisible() {
                if ((this.LJIILL & 8) == 0) {
                    return true;
                }
                return false;
            }

            public final void LIZJ() {
                Drawable drawable = this.LJII;
                if (drawable != null) {
                    if (this.LJIILIIL || this.LJIILJJIL) {
                        DrawableCompat.wrap(drawable);
                        this.LJII = drawable;
                        Drawable drawableMutate = drawable.mutate();
                        this.LJII = drawableMutate;
                        if (this.LJIILIIL) {
                            DrawableCompat.setTintList(drawableMutate, this.LJIIJJI);
                        }
                        if (this.LJIILJJIL) {
                            DrawableCompat.setTintMode(this.LJII, this.LJIIL);
                        }
                    }
                }
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final C1CJY setContentDescription(CharSequence charSequence2) {
                this.LJIIIZ = charSequence2;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setIntent(Intent intent) {
                this.LIZJ = intent;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setNumericShortcut(char c) {
                this.LIZLLL = c;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setTitle(CharSequence charSequence2) {
                this.LIZ = charSequence2;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setTitleCondensed(CharSequence charSequence2) {
                this.LIZIZ = charSequence2;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setTooltipText(CharSequence charSequence2) {
                this.LJIIJ = charSequence2;
                return this;
            }

            @Override // X.C1CJY
            public final C1CJY LIZIZ(C1CJO c1cjo) {
                throw new UnsupportedOperationException();
            }

            @Override // android.view.MenuItem
            public final MenuItem setActionProvider(ActionProvider actionProvider) {
                throw new UnsupportedOperationException();
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setActionView(int i2) {
                throw new UnsupportedOperationException();
            }

            @Override // android.view.MenuItem
            public final MenuItem setAlphabeticShortcut(char c) {
                this.LJFF = Character.toLowerCase(c);
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setCheckable(boolean z) {
                this.LJIILL = (z ? 1 : 0) | (this.LJIILL & (-2));
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setContentDescription(CharSequence charSequence2) {
                this.LJIIIZ = charSequence2;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setIcon(Drawable drawable) {
                this.LJII = drawable;
                LIZJ();
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
                throw new UnsupportedOperationException();
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final C1CJY setTooltipText(CharSequence charSequence2) {
                this.LJIIJ = charSequence2;
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setActionView(View view) {
                throw new UnsupportedOperationException();
            }

            @Override // android.view.MenuItem
            public final MenuItem setChecked(boolean z) {
                int i2;
                int i3 = this.LJIILL & (-3);
                if (z) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                this.LJIILL = i2 | i3;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setEnabled(boolean z) {
                int i2;
                int i3 = this.LJIILL & (-17);
                if (z) {
                    i2 = 16;
                } else {
                    i2 = 0;
                }
                this.LJIILL = i2 | i3;
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setIcon(int i2) {
                this.LJII = ContextCompat.getDrawable(this.LJIIIIZZ, i2);
                LIZJ();
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setIconTintList(ColorStateList colorStateList) {
                this.LJIIJJI = colorStateList;
                this.LJIILIIL = true;
                LIZJ();
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
                this.LJIIL = mode;
                this.LJIILJJIL = true;
                LIZJ();
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setTitle(int i2) {
                this.LIZ = this.LJIIIIZZ.getResources().getString(i2);
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setVisible(boolean z) {
                int i2 = 8;
                int i3 = this.LJIILL & 8;
                if (z) {
                    i2 = 0;
                }
                this.LJIILL = i3 | i2;
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setAlphabeticShortcut(char c, int i2) {
                this.LJFF = Character.toLowerCase(c);
                this.LJI = KeyEvent.normalizeMetaState(i2);
                return this;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setNumericShortcut(char c, int i2) {
                this.LIZLLL = c;
                this.LJ = KeyEvent.normalizeMetaState(i2);
                return this;
            }

            @Override // android.view.MenuItem
            public final MenuItem setShortcut(char c, char c2) {
                this.LIZLLL = c;
                this.LJFF = Character.toLowerCase(c2);
                return this;
            }

            {
                this.LJIIIIZZ = context;
                this.LIZ = charSequence;
            }

            @Override // X.C1CJY, android.view.MenuItem
            public final MenuItem setShortcut(char c, char c2, int i2, int i3) {
                this.LIZLLL = c;
                this.LJ = KeyEvent.normalizeMetaState(i2);
                this.LJFF = Character.toLowerCase(c2);
                this.LJI = KeyEvent.normalizeMetaState(i3);
                return this;
            }
        };
    }

    public static final void onClick$0(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$0(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$1(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$1(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$2(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$2(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$3(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$3(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$4(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$4(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$5(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$5(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$6(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$6(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$7(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$7(aCListenerS49S0200000_37, view);
        }
    }

    public static final void onClick$8(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS49S0200000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0200000_37.class.getName());
            LIZ$8(aCListenerS49S0200000_37, view);
        }
    }

    public static void LIZ$0(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        String simpleName;
        C1CKQ c1ckq = (C1CKQ) aCListenerS49S0200000_37.l1;
        Window.Callback callback = c1ckq.LJIIJJI;
        if (callback != null && c1ckq.LJIIL) {
            callback.onMenuItemSelected(0, (C1CJM) aCListenerS49S0200000_37.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$2(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        DitoPoiCollectGroupBuyCardV2 ditoPoiCollectGroupBuyCardV2;
        C943803fl model;
        C207526162n c207526162nLIZJ;
        Aweme awemeLIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS49S0200000_37.l0) && (model = (ditoPoiCollectGroupBuyCardV2 = (DitoPoiCollectGroupBuyCardV2) aCListenerS49S0200000_37.l1).getModel()) != null && (c207526162nLIZJ = model.LIZJ()) != null && (awemeLIZ = c207526162nLIZJ.LIZ()) != null) {
            C207531162s.LIZIZ(awemeLIZ, ditoPoiCollectGroupBuyCardV2, null);
            ditoPoiCollectGroupBuyCardV2.LJJJLZIJ("collection_goods_click", new ALambdaS921S0100000_37(c207526162nLIZJ, 326));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectGroupBuyCardV2$setClickListener$lambda$12$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectGroupBuyCardV2$setClickListener$lambda$12$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) throws JSONException {
        String simpleName;
        InnerDrawTopTabView innerDrawTopTabView = (InnerDrawTopTabView) aCListenerS49S0200000_37.l0;
        if (innerDrawTopTabView.i) {
            innerDrawTopTabView.i = false;
            ViewPager2 viewPager2 = innerDrawTopTabView.a;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(((InterfaceC1881200ywd) aCListenerS49S0200000_37.l1).position(), false);
            }
            final InnerDrawTopTabView innerDrawTopTabView2 = (InnerDrawTopTabView) aCListenerS49S0200000_37.l0;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0ywf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    innerDrawTopTabView2.i = true;
                }
            }, 200L);
            InnerDrawTopTabView innerDrawTopTabView3 = (InnerDrawTopTabView) aCListenerS49S0200000_37.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position(");
            sb.append(((InterfaceC1881200ywd) aCListenerS49S0200000_37.l1).position());
            sb.append(')');
            C913410Zlg.LIZ(innerDrawTopTabView3, "InnerDrawTopTabView", "tabClick", StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS49S0200000_37.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mul.tab60.InnerDrawTopTabView$configTabClick$1", "com_ss_android_ugc_aweme_live_multitab_tabview_InnerDrawTopTabView$configTabClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        List<DitoActionModel> actions;
        DitoNode ditoNode;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS49S0200000_37.l0)) {
            ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJZ();
            PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView = (PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1;
            int i = poiUgcSameUserRateFoldedView.C;
            int i2 = poiUgcSameUserRateFoldedView.B;
            if (i == i2) {
                DitoViewModel ditoViewModel = poiUgcSameUserRateFoldedView.getDitoViewModel();
                C1908630zes model = ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).getModel();
                if (model != null && (ditoNode = model.LIZIZ.LIZ) != null) {
                    actions = ditoNode.getActions("loadMore");
                } else {
                    actions = null;
                }
                DitoViewModel.LIZJ(ditoViewModel, actions, null, null, null, null, 30);
                View viewLJJJJZI = ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJJZI(com.ss.android.ugc.aweme.R.id.ctz);
                if (viewLJJJJZI != null) {
                    viewLJJJJZI.setVisibility(8);
                }
                View viewLJJJJZI2 = ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJJZI(com.ss.android.ugc.aweme.R.id.y0f);
                if (viewLJJJJZI2 != null) {
                    viewLJJJJZI2.setVisibility(0);
                }
                DmtStatusView dmtStatusView = (DmtStatusView) ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJJZI(com.ss.android.ugc.aweme.R.id.y0f);
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
            } else if (i > i2) {
                int i3 = i - i2;
                int i4 = poiUgcSameUserRateFoldedView.D;
                if (i3 >= i4) {
                    i3 = i4;
                }
                int i5 = i2 + i3;
                DitoViewModel ditoViewModel2 = poiUgcSameUserRateFoldedView.getDitoViewModel();
                PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView2 = (PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1;
                String groupNodeTag = poiUgcSameUserRateFoldedView2.E;
                ALambdaS974S0100000_37 aLambdaS974S0100000_37 = new ALambdaS974S0100000_37(poiUgcSameUserRateFoldedView2, 36);
                ditoViewModel2.getClass();
                Intrinsics.checkNotNullParameter(groupNodeTag, "groupNodeTag");
                ditoViewModel2.LIZ(groupNodeTag, i2, i5, VisibleState.VISIBLE, aLambdaS974S0100000_37);
            }
            ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJLZIJ("click_same_people_more_comment_button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.PoiUgcSameUserRateFoldedView$onBindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ugc_component_PoiUgcSameUserRateFoldedView$onBindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS49S0200000_37.l0)) {
            ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJZ();
            PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView = (PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1;
            if (poiUgcSameUserRateFoldedView.B > 1) {
                DitoViewModel ditoViewModel = poiUgcSameUserRateFoldedView.getDitoViewModel();
                PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView2 = (PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1;
                String groupNodeTag = poiUgcSameUserRateFoldedView2.E;
                int i = poiUgcSameUserRateFoldedView2.B;
                ALambdaS974S0100000_37 aLambdaS974S0100000_37 = new ALambdaS974S0100000_37(poiUgcSameUserRateFoldedView2, 37);
                ditoViewModel.getClass();
                Intrinsics.checkNotNullParameter(groupNodeTag, "groupNodeTag");
                ditoViewModel.LIZ(groupNodeTag, 1, i, VisibleState.GONE, aLambdaS974S0100000_37);
            }
            ((PoiUgcSameUserRateFoldedView) aCListenerS49S0200000_37.l1).LJJJLZIJ("close_same_people_more_comment_button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.PoiUgcSameUserRateFoldedView$onBindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_poi_ugc_component_PoiUgcSameUserRateFoldedView$onBindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        InterfaceC1897500zMv interfaceC1897500zMv;
        ChapterDetail chapterDetailLJIIZILJ;
        String strLJIILLIIL;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS49S0200000_37.l0) && (interfaceC1897500zMv = ((IChapterListScrollView) aCListenerS49S0200000_37.l1).e) != null && (chapterDetailLJIIZILJ = interfaceC1897500zMv.LJIIZILJ()) != null) {
            InterfaceC1897460zMr interfaceC1897460zMr = ((IChapterListScrollView) aCListenerS49S0200000_37.l1).d;
            if (interfaceC1897460zMr != null) {
                interfaceC1897460zMr.pause();
            }
            IChapterListScrollView iChapterListScrollView = (IChapterListScrollView) aCListenerS49S0200000_37.l1;
            ChapterMob chapterMob = iChapterListScrollView.a;
            if (chapterMob != null) {
                InterfaceC1897500zMv interfaceC1897500zMv2 = iChapterListScrollView.e;
                if (interfaceC1897500zMv2 != null) {
                    strLJIILLIIL = interfaceC1897500zMv2.LJIILLIIL();
                } else {
                    strLJIILLIIL = null;
                }
                chapterMob.LJIIJJI(strLJIILLIIL, 0, StringExtKt.isNotNullOrEmpty(chapterDetailLJIIZILJ.getDetail()), false, null, 0);
            }
            InterfaceC1897080zMF interfaceC1897080zMF = ((IChapterListScrollView) aCListenerS49S0200000_37.l1).b;
            if (interfaceC1897080zMF != null) {
                interfaceC1897080zMF.l8(chapterDetailLJIIZILJ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.bro24.IChapterListScrollView$addChapter$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_browse_IChapterListScrollView$addChapter$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        String str;
        boolean z;
        PoiStruct poiStruct;
        PoiInDoorBottomBar poiInDoorBottomBar = (PoiInDoorBottomBar) aCListenerS49S0200000_37.l0;
        PoiUgcBottomBarIconStruct poiUgcBottomBarIconStruct = (PoiUgcBottomBarIconStruct) aCListenerS49S0200000_37.l1;
        poiInDoorBottomBar.getClass();
        int type = poiUgcBottomBarIconStruct.getType();
        String simpleName = null;
        if (type != 1) {
            if (type != 2) {
                if (type == 3) {
                    poiInDoorBottomBar.LIZJ("click_upload_image_button");
                    InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                    Context context = poiInDoorBottomBar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    PoiBundle poiBundle = poiInDoorBottomBar.c;
                    PoiDetail poiDetail = poiInDoorBottomBar.d;
                    if (poiDetail != null && (poiStruct = poiDetail.poiStruct) != null && poiStruct.coinLabel != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC1507250pDULJJJJI.LJJJJL(context, poiBundle, "upload_image_button_click", null, z);
                }
            } else {
                poiInDoorBottomBar.LIZJ("click_shoot_button");
                InterfaceC1507250pDU interfaceC1507250pDULJJJJI2 = HostServiceUtilsKt.LJJJJI();
                Context context2 = poiInDoorBottomBar.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                interfaceC1507250pDULJJJJI2.LJIJI(context2, poiInDoorBottomBar.b, poiInDoorBottomBar.c);
            }
        } else {
            poiInDoorBottomBar.LIZJ("click_rate_button");
            PoiUgcBottomBarStruct poiUgcBottomBarStruct = poiInDoorBottomBar.a;
            if (poiUgcBottomBarStruct != null && poiUgcBottomBarStruct.getHasUserRated()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(poiInDoorBottomBar.getContext(), poiInDoorBottomBar.getResources().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11687d), 0));
            } else {
                String jumpUrl = poiUgcBottomBarIconStruct.getJumpUrl();
                if (jumpUrl != null && jumpUrl.length() != 0) {
                    poiInDoorBottomBar.LIZLLL("click_to_comment_entrance");
                    Uri.Builder builderBuildUpon = Uri.parse(poiUgcBottomBarIconStruct.getJumpUrl()).buildUpon();
                    PoiBundle poiBundle2 = poiInDoorBottomBar.c;
                    if (poiBundle2 != null) {
                        str = poiBundle2.enterId;
                    } else {
                        str = null;
                    }
                    String string = builderBuildUpon.appendQueryParameter("poi_enter_id", str).appendQueryParameter("creation_id", poiInDoorBottomBar.e).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "parse(item.jumpUrl).buil…      .build().toString()");
                    InterfaceC1507250pDU interfaceC1507250pDULJJJJI3 = HostServiceUtilsKt.LJJJJI();
                    Context context3 = poiInDoorBottomBar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    interfaceC1507250pDULJJJJI3.LJFF(context3, string).LIZ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.PoiInDoorBottomBar$getIconView$1$2", "com_bytedance_locallife_poi_newdetail_widget_PoiInDoorBottomBar$getIconView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d A[PHI: r1
      0x007d: PHI (r1v5 int) = (r1v23 int), (r1v24 int) binds: [B:10:0x0023, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f A[Catch: Exception -> 0x00a5, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a5, blocks: (B:36:0x0082, B:38:0x0088, B:41:0x0090, B:43:0x009b, B:45:0x009f), top: B:70:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0 A[LOOP:0: B:49:0x00ba->B:51:0x00c0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS49S0200000_37 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0200000_37.LIZ$6(Y.ACListenerS49S0200000_37, android.view.View):void");
    }

    public static void LIZ$7(ACListenerS49S0200000_37 aCListenerS49S0200000_37, View view) {
        String str;
        POIModel pOIModel;
        PoiBackendType poiBackendType;
        String anchorContent;
        com.ss.android.ugc.aweme.poi.model.PoiStruct poiStruct;
        com.ss.android.ugc.aweme.poi.ui.detail.component.PoiInDoorBottomBar poiInDoorBottomBar = (com.ss.android.ugc.aweme.poi.ui.detail.component.PoiInDoorBottomBar) aCListenerS49S0200000_37.l0;
        com.ss.android.ugc.aweme.poi.model.PoiUgcBottomBarIconStruct poiUgcBottomBarIconStruct = (com.ss.android.ugc.aweme.poi.model.PoiUgcBottomBarIconStruct) aCListenerS49S0200000_37.l1;
        poiInDoorBottomBar.getClass();
        int type = poiUgcBottomBarIconStruct.getType();
        String simpleName = null;
        boolean z = false;
        if (type != 1) {
            if (type != 2) {
                if (type == 3) {
                    poiInDoorBottomBar.LIZLLL("click_upload_image_button");
                    Context context = poiInDoorBottomBar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    PoiBundle poiBundle = poiInDoorBottomBar.d;
                    com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail = poiInDoorBottomBar.e;
                    if (poiDetail != null && (poiStruct = poiDetail.poiStruct) != null && poiStruct.coinLabel != null) {
                        z = true;
                    }
                    C20737815yf.LIZ(context, poiBundle, "upload_image_button_click", null, z);
                }
            } else {
                poiInDoorBottomBar.LIZLLL("click_shoot_button");
                com.ss.android.ugc.aweme.poi.model.PoiStruct poiStruct2 = poiInDoorBottomBar.c;
                if (poiStruct2 != null) {
                    pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                    pOIModel.setPoiId(poiStruct2.poiId);
                    pOIModel.setPoiAddress(poiStruct2.getAddressStr());
                    pOIModel.setPoiBackendType(C1349630l7G.LIZ(poiStruct2.poiBackendType));
                    pOIModel.setSelectPoiId(poiStruct2.poiId);
                    pOIModel.setSelectPoiName(poiStruct2.poiName);
                    pOIModel.setPoiLatitude(poiStruct2.poiLatitude);
                    pOIModel.setPoiLongitude(poiStruct2.poiLongitude);
                    pOIModel.setSourcePoiId(poiStruct2.poiId);
                    pOIModel.setSourcePoiName(poiStruct2.poiName);
                    AnchorPostExtra anchorPostExtra = poiStruct2.anchorPostExtra;
                    if (anchorPostExtra != null) {
                        anchorContent = anchorPostExtra.getAnchorContent();
                    } else {
                        anchorContent = null;
                    }
                    pOIModel.setPoiContentExtra(anchorContent);
                    C20833016Xl.LIZIZ(pOIModel, null, true);
                } else {
                    pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                }
                com.ss.android.ugc.aweme.poi.model.PoiStruct poiStruct3 = poiInDoorBottomBar.c;
                if (poiStruct3 != null) {
                    poiBackendType = poiStruct3.poiBackendType;
                } else {
                    poiBackendType = null;
                }
                pOIModel.setPoiBackendType(C1349630l7G.LIZ(poiBackendType));
                PoiBundle poiBundle2 = poiInDoorBottomBar.d;
                Context context2 = poiInDoorBottomBar.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1346260l1p.LIZ(pOIModel, poiBundle2, context2);
            }
        } else {
            poiInDoorBottomBar.LIZLLL("click_rate_button");
            com.ss.android.ugc.aweme.poi.model.PoiUgcBottomBarStruct poiUgcBottomBarStruct = poiInDoorBottomBar.b;
            if (poiUgcBottomBarStruct != null && poiUgcBottomBarStruct.getHasUserRated()) {
                DmtToast.makeNeutralToast(poiInDoorBottomBar.getContext(), poiInDoorBottomBar.getResources().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11687d)).show();
            } else {
                String jumpUrl = poiUgcBottomBarIconStruct.getJumpUrl();
                if (jumpUrl != null && jumpUrl.length() != 0) {
                    poiInDoorBottomBar.LJ("click_to_comment_entrance");
                    Uri.Builder builderBuildUpon = Uri.parse(poiUgcBottomBarIconStruct.getJumpUrl()).buildUpon();
                    PoiBundle poiBundle3 = poiInDoorBottomBar.d;
                    if (poiBundle3 != null) {
                        str = poiBundle3.enterId;
                    } else {
                        str = null;
                    }
                    String string = builderBuildUpon.appendQueryParameter("poi_enter_id", str).appendQueryParameter("creation_id", poiInDoorBottomBar.f).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    SmartRouter.buildRoute(poiInDoorBottomBar.getContext(), string).open();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0200000_37.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiInDoorBottomBar$getIconView$1$2", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiInDoorBottomBar$getIconView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS49S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
