package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.tab.ChangeType;
import com.ss.android.ugc.aweme.discover.tab.HotTabColorType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTC extends FrameLayout implements View.OnClickListener, InterfaceC1193530h3U {
    public HotTabColorType A;
    public int a;
    public List<C0BTD> b;
    public C0BTD c;
    public ViewGroup d;
    public SmartImageView e;
    public TextView f;
    public ViewGroup g;
    public SmartImageView h;
    public TextView i;
    public ViewGroup j;
    public SmartImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1401m;
    public C0BTF n;
    public View o;
    public View p;
    public View q;
    public View r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f1402t;
    public View u;
    public View v;
    public View w;
    public View x;
    public View y;
    public HotTabColorType z;

    public final boolean LJIIJJI() {
        List<C0BTD> list = this.b;
        if (list == null || list.size() != 2) {
            return false;
        }
        return true;
    }

    public final boolean LJIIL() {
        List<C0BTD> list = this.b;
        if (list == null || list.size() != 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r8 = this;
            int r2 = r8.a
            r1 = 0
            r4 = 1
            if (r2 == 0) goto L48
            r0 = -1
            if (r2 == r0) goto L48
            r7 = 0
            if (r2 != r4) goto L49
            r6 = 1
        Ld:
            r5 = 2
            if (r2 != r5) goto L46
            r3 = 1
        L11:
            boolean r0 = r8.LJIIJJI()
            if (r0 == 0) goto L4b
            java.util.List<X.0BTD> r0 = r8.b
            if (r0 == 0) goto L2e
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            X.0BTD r2 = (X.C0BTD) r2
            if (r2 == 0) goto L2e
            com.bytedance.lighten.loader.SmartImageView r1 = r8.e
            com.ss.android.ugc.aweme.discover.tab.HotTabColorType r0 = r8.z
            java.lang.String r0 = r2.LIZ(r7, r0)
            LJIJ(r0, r1)
        L2e:
            java.util.List<X.0BTD> r0 = r8.b
            if (r0 == 0) goto L45
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            X.0BTD r2 = (X.C0BTD) r2
            if (r2 == 0) goto L45
            com.bytedance.lighten.loader.SmartImageView r1 = r8.k
            com.ss.android.ugc.aweme.discover.tab.HotTabColorType r0 = r8.z
            java.lang.String r0 = r2.LIZ(r3, r0)
            LJIJ(r0, r1)
        L45:
            return
        L46:
            r3 = 0
            goto L11
        L48:
            r7 = 1
        L49:
            r6 = 0
            goto Ld
        L4b:
            boolean r0 = r8.LJIIL()
            if (r0 == 0) goto L96
            java.util.List<X.0BTD> r0 = r8.b
            if (r0 == 0) goto L68
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            X.0BTD r2 = (X.C0BTD) r2
            if (r2 == 0) goto L68
            com.bytedance.lighten.loader.SmartImageView r1 = r8.e
            com.ss.android.ugc.aweme.discover.tab.HotTabColorType r0 = r8.z
            java.lang.String r0 = r2.LIZ(r7, r0)
            LJIJ(r0, r1)
        L68:
            java.util.List<X.0BTD> r0 = r8.b
            if (r0 == 0) goto L7f
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            X.0BTD r2 = (X.C0BTD) r2
            if (r2 == 0) goto L7f
            com.bytedance.lighten.loader.SmartImageView r1 = r8.h
            com.ss.android.ugc.aweme.discover.tab.HotTabColorType r0 = r8.z
            java.lang.String r0 = r2.LIZ(r6, r0)
            LJIJ(r0, r1)
        L7f:
            java.util.List<X.0BTD> r0 = r8.b
            if (r0 == 0) goto L96
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            X.0BTD r2 = (X.C0BTD) r2
            if (r2 == 0) goto L96
            com.bytedance.lighten.loader.SmartImageView r1 = r8.k
            com.ss.android.ugc.aweme.discover.tab.HotTabColorType r0 = r8.z
            java.lang.String r0 = r2.LIZ(r3, r0)
            LJIJ(r0, r1)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BTC.LJIIZILJ():void");
    }

    @Override // X.InterfaceC1193530h3U
    public final void enableClick(boolean z) {
        this.f1401m = z;
    }

    @Override // X.InterfaceC1193530h3U
    public void setTabChangedListener(C0BTF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    @Override // X.InterfaceC1193530h3U
    public final C0BTC LIZ(HotTabColorType colorType) {
        Intrinsics.checkNotNullParameter(colorType, "colorType");
        LJ(colorType);
        return this;
    }

    @Override // X.InterfaceC1193530h3U
    public final void LJ(HotTabColorType colorType) {
        Intrinsics.checkNotNullParameter(colorType, "colorType");
        LJIJI(colorType);
        this.A = colorType;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJI(this, view);
        } else {
            OperateMonitor.onClick(view, C0BTC.class.getName());
            LJI(this, view);
        }
    }

    @Override // X.InterfaceC1193530h3U
    public void setMargin(int i) {
        FrameLayout frameLayout = this.s;
        if (frameLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.rightMargin = i;
    }

    public final Drawable LJII(boolean z) {
        int i;
        int i2;
        if (TiktokSkinHelper.isNightMode()) {
            Context context = getContext();
            if (z) {
                i2 = R.drawable.__res_0x7f08255c;
            } else {
                i2 = R.drawable.__res_0x7f08255e;
            }
            return ContextCompat.getDrawable(context, i2);
        }
        Context context2 = getContext();
        if (z) {
            i = R.drawable.__res_0x7f08255d;
        } else {
            i = R.drawable.__res_0x7f08255f;
        }
        return ContextCompat.getDrawable(context2, i);
    }

    public final Drawable LJIIIIZZ(boolean z) {
        if (!z) {
            return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082576);
        }
        if (TiktokSkinHelper.isNightMode()) {
            return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082573);
        }
        return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082574);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.tab.HotTabLayout", "com_ss_android_ugc_aweme_hotspot_hotsearch_tab_HotTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1193530h3U
    public final void LIZIZ(List<C0BTD> list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (!list.isEmpty()) {
            this.b = list;
            String str6 = "";
            if (LJIIJJI()) {
                ArrayList arrayList = (ArrayList) list;
                C0BTD c0btd = (C0BTD) arrayList.get(0);
                C0BTD c0btd2 = (C0BTD) arrayList.get(1);
                TextView textView = this.f;
                if (textView != null) {
                    if (c0btd == null || (str5 = c0btd.LIZIZ) == null) {
                        str5 = "";
                    }
                    textView.setText(str5);
                }
                ViewGroup viewGroup = this.g;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                TextView textView2 = this.l;
                if (textView2 != null) {
                    if (c0btd2 != null && (str4 = c0btd2.LIZIZ) != null) {
                        str6 = str4;
                    }
                    textView2.setText(str6);
                }
                View view = this.x;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.y;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else if (LJIIL()) {
                ArrayList arrayList2 = (ArrayList) list;
                C0BTD c0btd3 = (C0BTD) arrayList2.get(0);
                C0BTD c0btd4 = (C0BTD) arrayList2.get(1);
                C0BTD c0btd5 = (C0BTD) arrayList2.get(2);
                TextView textView3 = this.f;
                if (textView3 != null) {
                    if (c0btd3 == null || (str3 = c0btd3.LIZIZ) == null) {
                        str3 = "";
                    }
                    textView3.setText(str3);
                }
                TextView textView4 = this.i;
                if (textView4 != null) {
                    if (c0btd4 == null || (str2 = c0btd4.LIZIZ) == null) {
                        str2 = "";
                    }
                    textView4.setText(str2);
                }
                ViewGroup viewGroup2 = this.g;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                TextView textView5 = this.l;
                if (textView5 != null) {
                    if (c0btd5 != null && (str = c0btd5.LIZIZ) != null) {
                        str6 = str;
                    }
                    textView5.setText(str6);
                }
                View view3 = this.x;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.y;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            }
            this.a = -1;
            this.c = null;
        }
    }

    public final void LJIILJJIL(ChangeType changeType) {
        C0BTD c0btd;
        if (this.a == 0) {
            return;
        }
        LJIIJ(this, R.id.kus);
        this.a = 0;
        List<C0BTD> list = this.b;
        if (list != null && list.size() > 0) {
            List<C0BTD> list2 = this.b;
            if (list2 != null) {
                c0btd = list2.get(0);
            } else {
                c0btd = null;
            }
            this.c = c0btd;
        }
        if (LJIIL()) {
            View view = this.x;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.y;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        C0BTF c0btf = this.n;
        if (c0btf != null) {
            c0btf.LIZ(this.c, changeType);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setBackground(LJIIIIZZ(true));
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextColor(LJIIIZ(true, this.z));
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(LJIIIIZZ(false));
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setTextColor(LJIIIZ(false, this.z));
        }
        ViewGroup viewGroup3 = this.j;
        if (viewGroup3 != null) {
            viewGroup3.setBackground(LJIIIIZZ(false));
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(LJIIIZ(false, this.z));
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.p;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.q;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.r;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        LJIIZILJ();
    }

    public final void LJIILL(ChangeType changeType) {
        if (this.a == 1) {
            return;
        }
        LJIIJ(this, R.id.kuw);
        this.a = 1;
        C0BTD c0btd = null;
        if (LJIIJJI()) {
            List<C0BTD> list = this.b;
            if (list != null) {
                c0btd = list.get(0);
            }
            this.c = c0btd;
        } else if (LJIIL()) {
            View view = this.x;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.y;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            List<C0BTD> list2 = this.b;
            if (list2 != null) {
                c0btd = list2.get(1);
            }
            this.c = c0btd;
        }
        C0BTF c0btf = this.n;
        if (c0btf != null) {
            c0btf.LIZ(this.c, changeType);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setBackground(LJIIIIZZ(false));
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextColor(LJIIIZ(false, this.z));
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(LJIIIIZZ(true));
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setTextColor(LJIIIZ(true, this.z));
        }
        ViewGroup viewGroup3 = this.j;
        if (viewGroup3 != null) {
            viewGroup3.setBackground(LJIIIIZZ(false));
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(LJIIIZ(false, this.z));
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.p;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.q;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        View view6 = this.r;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        LJIIZILJ();
    }

    public final void LJIILLIIL(ChangeType changeType) {
        if (this.a == 2) {
            return;
        }
        LJIIJ(this, R.id.kuz);
        this.a = 2;
        C0BTD c0btd = null;
        if (LJIIJJI()) {
            List<C0BTD> list = this.b;
            if (list != null) {
                c0btd = list.get(1);
            }
            this.c = c0btd;
        } else if (LJIIL()) {
            View view = this.x;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.y;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            List<C0BTD> list2 = this.b;
            if (list2 != null) {
                c0btd = list2.get(2);
            }
            this.c = c0btd;
        }
        C0BTF c0btf = this.n;
        if (c0btf != null) {
            c0btf.LIZ(this.c, changeType);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setBackground(LJIIIIZZ(false));
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextColor(LJIIIZ(false, this.z));
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(LJIIIIZZ(false));
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setTextColor(LJIIIZ(false, this.z));
        }
        ViewGroup viewGroup3 = this.j;
        if (viewGroup3 != null) {
            viewGroup3.setBackground(LJIIIIZZ(true));
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(LJIIIZ(true, this.z));
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.p;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.q;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.r;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        LJIIZILJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(com.ss.android.ugc.aweme.discover.tab.HotTabColorType r8) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BTC.LJIJI(com.ss.android.ugc.aweme.discover.tab.HotTabColorType):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BTC(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.f1401m = true;
        HotTabColorType hotTabColorType = HotTabColorType.LIGHT;
        this.z = hotTabColorType;
        this.A = hotTabColorType;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d160c, this, true);
        this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kuq);
        this.f1402t = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kum);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ku3);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ku4);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kuu);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kus);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        this.d = viewGroup;
        this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kur);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kut);
        textView.getPaint().setFakeBoldText(true);
        this.f = textView;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kuw);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, this);
        this.g = viewGroup2;
        this.h = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kuv);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kux);
        textView2.getPaint().setFakeBoldText(true);
        this.i = textView2;
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kuz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, this);
        this.j = viewGroup3;
        this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kuy);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ku0);
        textView3.getPaint().setFakeBoldText(true);
        this.l = textView3;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kt1);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kt2);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kt3);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kt4);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ku1);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ku2);
    }

    public static void LJIIJ(C0BTC c0btc, int i) {
        c0btc.getClass();
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(c0btc.f1402t);
        constraintSet.connect(R.id.kup, 1, i, 1, 0);
        constraintSet.connect(R.id.kup, 2, i, 2, 0);
        constraintSet.connect(R.id.kup, 4, i, 4, (int) UIUtils.dip2Px(c0btc.getContext(), 2.0f));
        ConstraintLayout constraintLayout = c0btc.f1402t;
        if (constraintLayout != null) {
            constraintSet.applyTo(constraintLayout);
        }
    }

    public static void LJIILIIL(View view, String str) {
        try {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.hot1.tab.HotTabLayout", "setColorSafe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIJ(String str, SmartImageView smartImageView) {
        if (smartImageView != null) {
            if (str != null && str.length() != 0) {
                smartImageView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.callerId("hotspot_search_ai");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            smartImageView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1193530h3U
    public final void LJFF(String stickyColor, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(stickyColor, "stickyColor");
        View view = this.u;
        if (view == null) {
            return;
        }
        LJIILIIL(view, stickyColor);
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
        View view2 = this.v;
        if (view2 != null) {
            if (!z) {
                i2 = 4;
            }
            view2.setVisibility(i2);
        }
    }

    public final int LJIIIZ(boolean z, HotTabColorType hotTabColorType) {
        if (z) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e3f);
        }
        if (C0BTE.LIZ[hotTabColorType.ordinal()] == 1) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e41);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e40);
    }

    @Override // X.InterfaceC1193530h3U
    public final void LIZLLL(String str, ChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        List<C0BTD> list = this.b;
        if (list != null) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C0BTD) it.next()).LIZ, str)) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                LJIILLIIL(changeType);
                                return;
                            }
                        } else if (LJIIJJI()) {
                            LJIILLIIL(changeType);
                            return;
                        } else if (LJIIL()) {
                            LJIILL(changeType);
                            return;
                        }
                    } else {
                        LJIILJJIL(changeType);
                        return;
                    }
                }
                i++;
            }
        }
    }

    public static void LJI(C0BTC c0btc, View view) {
        String simpleName;
        if (view == null) {
            c0btc.getClass();
        } else if (c0btc.f1401m) {
            int id = view.getId();
            if (id == R.id.kus) {
                c0btc.LJIILJJIL(ChangeType.CLICK);
            } else if (id == R.id.kuw) {
                c0btc.LJIILL(ChangeType.CLICK);
            } else if (id == R.id.kuz) {
                c0btc.LJIILLIIL(ChangeType.CLICK);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0btc.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.tab.HotTabLayout", "com_ss_android_ugc_aweme_hotspot_hotsearch_tab_HotTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1193530h3U
    public final void LIZJ(String stickyColor, String disappearColor, boolean z) {
        HotTabColorType hotTabColorType;
        Intrinsics.checkNotNullParameter(stickyColor, "stickyColor");
        Intrinsics.checkNotNullParameter(disappearColor, "disappearColor");
        View view = this.u;
        if (view == null) {
            return;
        }
        if (z) {
            LJIILIIL(view, stickyColor);
            LJIJI(this.A);
            return;
        }
        this.A = this.z;
        LJIILIIL(view, disappearColor);
        if (TiktokSkinHelper.isNightMode()) {
            hotTabColorType = HotTabColorType.DARK;
        } else {
            hotTabColorType = HotTabColorType.LIGHT;
        }
        LJIJI(hotTabColorType);
    }
}
