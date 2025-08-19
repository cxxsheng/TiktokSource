package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.AConsumerS137S0100000_50;
import Y.ATListenerS654S0100000_50;
import android.content.Context;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionTagSupportSwitch;
import com.ss.android.ugc.aweme.setting.CustomTagLengthLimit;
import com.ss.android.ugc.aweme.setting.TagCreationTabOrder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.tag.EnableFixTagCountAB;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelNetwork;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagViewPagerHelper;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerDragCloseView$Event;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS11S0100200_50;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1G45, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G45 implements View.OnClickListener {
    public final Context a;
    public final ViewGroup b;
    public final boolean c;
    public final C1G4F d;
    public final C2311471FTa e;
    public final CompositeDisposable f;
    public C1375690lnI g;
    public final Lazy h;
    public String i;
    public boolean j;
    public ViewPager k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TabLayout f4887m;
    public final C1378105Ku n;
    public final InfiniTagViewPagerHelper o;
    public boolean p;
    public List<? extends View> q;

    public final C1920900zyf LIZJ() {
        return (C1920900zyf) this.h.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (!this.f.isDisposed()) {
            this.f.dispose();
        }
    }

    public final void LJ() {
        Editable text;
        Editable text2;
        Editable text3;
        Editable text4;
        this.j = true;
        if (this.c) {
            InfiniTagViewPagerHelper infiniTagViewPagerHelper = this.o;
            EditText editText = infiniTagViewPagerHelper.LJII;
            if (editText != null && (text4 = editText.getText()) != null) {
                text4.clear();
            }
            DmtEditText dmtEditText = infiniTagViewPagerHelper.LIZIZ;
            if (dmtEditText != null && (text3 = dmtEditText.getText()) != null) {
                text3.clear();
            }
            EditText editText2 = infiniTagViewPagerHelper.LIZLLL;
            if (editText2 != null && (text2 = editText2.getText()) != null) {
                text2.clear();
            }
            EditText editText3 = infiniTagViewPagerHelper.LJFF;
            if (editText3 != null && (text = editText3.getText()) != null) {
                text.clear();
            }
            View view = infiniTagViewPagerHelper.LIZJ;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = infiniTagViewPagerHelper.LJI;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = infiniTagViewPagerHelper.LJ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            ViewPager viewPager = this.k;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setCurrentItem(0);
        }
        this.d.LIZLLL();
        this.e.endTransition(new C696830REw());
        C1375690lnI c1375690lnI = this.g;
        if (c1375690lnI != null) {
            c1375690lnI.LIZ(false);
        }
    }

    public final void onDragEvent(IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event) {
        if (iInfoStickerDragCloseView$Event == IInfoStickerDragCloseView$Event.CLOSE) {
            this.d.LJI();
        }
    }

    public final int LIZLLL(int i) {
        List<C1919460zwL> list = LIZJ().LIZ;
        Map<Integer, C1919460zwL> map = C1920900zyf.LIZIZ;
        return CollectionsKt___CollectionsKt.indexOf((List<? extends C1919460zwL>) list, C1920900zyf.LIZIZ.get(Integer.valueOf(i)));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1G45.class.getName());
            LIZ(this, view);
        }
    }

    public final void LJI(final long j) {
        this.j = false;
        this.e.startTransition(new C696830REw() { // from class: X.1FGd
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void onShowEnd() {
                C1G45 c1g45 = this.LIZ;
                long j2 = j;
                c1g45.getClass();
                CreativeMonitorExperiment.LJII("tool_performance_tag_panel_enter", new ALambdaS11S0100200_50(SystemClock.elapsedRealtime(), j2, c1g45, 0));
                c1g45.p = false;
            }
        });
        C1375690lnI c1375690lnI = this.g;
        if (c1375690lnI != null) {
            c1375690lnI.LIZ(true);
        }
        if (this.c) {
            TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0lkm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final EditText editText;
                    ViewPager viewPager = this.a.k;
                    if (viewPager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager = null;
                    }
                    if (viewPager.getCurrentItem() != this.a.LIZLLL(1) || (editText = this.a.o.LJII) == null) {
                        return;
                    }
                    editText.requestFocus();
                    TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0li0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(editText);
                            if (windowInsetsController != null) {
                                windowInsetsController.show(WindowInsetsCompat.Type.ime());
                            }
                        }
                    });
                }
            });
        }
        LJFF(null);
    }

    public final void LJFF(ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct) {
        Object next;
        List<? extends View> list = this.q;
        String str = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InfiniCameraPositionTagContainerView) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        if (view != null) {
            InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = (InfiniCameraPositionTagContainerView) view;
            if (shootPositionTagInteractionStickerStruct != null) {
                str = shootPositionTagInteractionStickerStruct.shootPositionId;
            }
            infiniCameraPositionTagContainerView.q = new C19898212mX(str, false);
            infiniCameraPositionTagContainerView.LIZJ();
            infiniCameraPositionTagContainerView.LIZLLL(!TextUtils.equals(infiniCameraPositionTagContainerView.p, infiniCameraPositionTagContainerView.a.LJ().getUuid()));
            infiniCameraPositionTagContainerView.p = infiniCameraPositionTagContainerView.a.LJ().getUuid();
        }
    }

    public final void LIZIZ(String str, boolean z) {
        this.d.LJIIIIZZ(str, z);
        C1G4F c1g4f = this.d;
        TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
        tagInteractionStickerStruct.customTag = new CustomTagInteractionStickerStruct(str);
        tagInteractionStickerStruct.title = str;
        tagInteractionStickerStruct.orientation = 0;
        tagInteractionStickerStruct.type = 1;
        c1g4f.LJIIL(tagInteractionStickerStruct);
        this.d.LJI();
    }

    public static void LIZ(C1G45 c1g45, View view) {
        String simpleName;
        if (view != null) {
            c1g45.getClass();
            view.getId();
        }
        c1g45.d.LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1g45.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.InfiniTagPanel", "com_ss_android_ugc_aweme_tools_infini_tag_InfiniTagPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [X.1G4N] */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.1G4L] */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.1G4P] */
    public C1G45(final Context context, ViewGroup rootView, boolean z, InfiniTagPanelScene.AnonymousClass3 listener) throws Throwable {
        C1378105Ku c1378105Ku;
        Iterable tabOrderList;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = rootView;
        this.c = z;
        this.d = listener;
        this.e = new C2311471FTa(rootView, 0L, 0L, 14);
        this.f = new CompositeDisposable();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(640));
        this.i = "custom";
        if (z) {
            c1378105Ku = null;
        } else {
            c1378105Ku = new C1378105Ku(this);
        }
        this.n = c1378105Ku;
        final InfiniTagViewPagerHelper infiniTagViewPagerHelper = new InfiniTagViewPagerHelper(z);
        this.o = infiniTagViewPagerHelper;
        this.p = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.luk), this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zzn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f4887m = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.n6n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelPanelOutside");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4300));
        if (z) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y3p);
            ViewCompat.setOnApplyWindowInsetsListener(rootView, new OnApplyWindowInsetsListener() { // from class: X.0hhR
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    if (insets.isVisible(WindowInsetsCompat.Type.ime())) {
                        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
                        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
                        int measuredHeight = (v.getMeasuredHeight() - insets2.bottom) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        View view2 = this.a.l;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("labelPanelOutside");
                            view2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = measuredHeight;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            Intrinsics.checkNotNull(view3);
                            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                            if (layoutParams2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                                marginLayoutParams.topMargin = measuredHeight;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                    return insets;
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.s3l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.k = viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewPager, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS40S0100000_2(this, 4301));
        C1920900zyf configHelper = LIZJ();
        final C1G4D c1g4d = new C1G4D(this);
        Intrinsics.checkNotNullParameter(configHelper, "configHelper");
        ArrayList arrayList = new ArrayList();
        ((ArrayList) configHelper.LIZ).clear();
        int i2 = 2;
        int i3 = 4;
        int i4 = 3;
        if (z) {
            if (CameraPositionTagSupportSwitch.INSTANCE.isOpen()) {
                tabOrderList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 8});
            } else {
                tabOrderList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4});
            }
        } else {
            tabOrderList = TagCreationTabOrder.getTabOrderList();
        }
        Iterator it = tabOrderList.iterator();
        while (it.hasNext()) {
            C1919460zwL c1919460zwL = C1920900zyf.LIZIZ.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (c1919460zwL != null) {
                ((ArrayList) configHelper.LIZ).add(c1919460zwL);
                i = c1919460zwL.LIZ;
            } else {
                i = 1;
            }
            if (i != 1) {
                if (i != i2) {
                    if (i != i4) {
                        if (i != i3) {
                            if (i == 5) {
                                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = new InfiniCameraPositionTagContainerView(context, c1g4d);
                                infiniCameraPositionTagContainerView.setTag(R.id.bb2, "shoot_position");
                                arrayList.add(infiniCameraPositionTagContainerView);
                            }
                        } else if (infiniTagViewPagerHelper.LIZ) {
                            C430780Go5 c430780Go5 = new C430780Go5(context);
                            c430780Go5.setTag(R.id.bb2, "custom");
                            arrayList.add(c430780Go5);
                            c430780Go5.getEditText().addTextChangedListener(new TextWatcher() { // from class: X.1G47
                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                                }

                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    String string;
                                    C1G4O c1g4o = c1g4d;
                                    if (editable != null) {
                                        string = editable.toString();
                                    } else {
                                        string = null;
                                    }
                                    c1g4o.onTextChange(string);
                                }
                            });
                            if (((Boolean) EnableFixTagCountAB.LIZ.getValue()).booleanValue()) {
                                EditText editText = c430780Go5.getEditText();
                                InputFilter[] filters = editText.getFilters();
                                Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
                                editText.setFilters((InputFilter[]) ArraysKt___ArraysJvmKt.plus((C1885890z4C[]) filters, new InputFilter() { // from class: X.0z4C
                                    @Override // android.text.InputFilter
                                    public final CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
                                        CharSequence charSequenceSubSequence = charSequence.subSequence(i5, i6);
                                        for (int i9 = 0; i9 < charSequenceSubSequence.length(); i9++) {
                                            if (Character.isISOControl(charSequenceSubSequence.charAt(i9))) {
                                                if (charSequence instanceof SpannableStringBuilder) {
                                                    int i10 = i6 - 1;
                                                    if (i5 > i10) {
                                                        return charSequence;
                                                    }
                                                    while (true) {
                                                        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                                                        if (Character.isISOControl(spannableStringBuilder.charAt(i10))) {
                                                            spannableStringBuilder.delete(i10, i10 + 1);
                                                        }
                                                        if (i10 == i5) {
                                                            return charSequence;
                                                        }
                                                        i10--;
                                                    }
                                                } else {
                                                    StringBuilder sb = new StringBuilder();
                                                    while (i5 < i6) {
                                                        if (!Character.isISOControl(charSequence.charAt(i5))) {
                                                            sb.append(charSequence.charAt(i5));
                                                        }
                                                        i5++;
                                                    }
                                                    String string = sb.toString();
                                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                    return string;
                                                }
                                            }
                                        }
                                        return null;
                                    }
                                }));
                            }
                            EditText editText2 = c430780Go5.getEditText();
                            InputFilter[] filters2 = editText2.getFilters();
                            Intrinsics.checkNotNullExpressionValue(filters2, "getFilters(...)");
                            final int i5 = CustomTagLengthLimit.get();
                            editText2.setFilters((InputFilter[]) ArraysKt___ArraysJvmKt.plus((InputFilter.LengthFilter[]) filters2, new InputFilter.LengthFilter(i5) { // from class: X.05Vg
                                @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
                                public final CharSequence filter(CharSequence source, int i6, int i7, Spanned dest, int i8, int i9) {
                                    Intrinsics.checkNotNullParameter(source, "source");
                                    Intrinsics.checkNotNullParameter(dest, "dest");
                                    if (getMax() - (dest.length() - (i9 - i8)) < i7 - i6) {
                                        CreativeStyleToastFactory.LIZJ(context, "字数超过限制");
                                    }
                                    return super.filter(source, i6, i7, dest, i8, i9);
                                }
                            }));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c430780Go5.getSureBtn(), new ACListenerS40S0100000_2(c1g4d, 4314));
                            infiniTagViewPagerHelper.LJII = c430780Go5.getEditText();
                        } else {
                            C05L1 c05l1 = new C05L1(context, new C05L0() { // from class: X.1G4P
                                @Override // X.C05L0
                                public final void LIZJ() {
                                    c1g4d.LIZ();
                                }

                                @Override // X.C05L0
                                public final void LIZLLL() {
                                    c1g4d.LIZ();
                                    C1G4K.LJFF(c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), "custom");
                                }

                                @Override // X.C05L0
                                public final void LIZIZ() {
                                    CreationData creationData = c1g4d.getCreationData();
                                    Integer numValueOf = Integer.valueOf(c1g4d.LJJJJLI());
                                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                                    CreativeMonitorExperiment.LJII("history_tag_show", new ALambdaS98S1200000_16("custom", creationData, numValueOf, 38));
                                }

                                @Override // X.C05L0
                                public final void LIZ(C1396660mL7 user) {
                                    Intrinsics.checkNotNullParameter(user, "user");
                                    c1g4d.LJIIJJI(user);
                                }
                            });
                            c05l1.setTag(R.id.bb2, "custom");
                            arrayList.add(c05l1);
                        }
                    } else {
                        C1G4Z c1g4z = new C1G4Z(context, new InterfaceC2330531G4i() { // from class: X.1G4L
                            @Override // X.InterfaceC2330531G4i
                            public final String LIZIZ() {
                                return c1g4d.LIZIZ();
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final HashMap<String, C2318551FiU> LIZJ() {
                                return c1g4d.LIZJ();
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final CreationData getCreationData() {
                                return c1g4d.getCreationData();
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final int getCurrentLocation() {
                                return c1g4d.LJJJJLI();
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final InfiniTagPanelNetwork LIZ() {
                                return (InfiniTagPanelNetwork) infiniTagViewPagerHelper.LJIIIIZZ.getValue();
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final void LIZLLL() {
                                C1G4K.LJI(getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), "goods");
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final void LJI(String searchKeyword) {
                                Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                                c1g4d.LJII(searchKeyword, "goods");
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final void LJ(String searchKeyword) {
                                Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                                c1g4d.LJII(searchKeyword, "goods");
                                C1G4K.LJFF(getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), "goods");
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final void LJII(C1396610mL2 tagInfo, String searchKeyword) {
                                Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
                                Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                                if (!tagInfo.LJI) {
                                    tagInfo.LJI = true;
                                    if (searchKeyword.length() == 0) {
                                        C1G4K.LJIIIZ("goods", c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), tagInfo.LIZIZ(), c1g4d.LIZIZ(), -1, null, null, null);
                                    } else {
                                        C1G4K.LJIILJJIL("goods", searchKeyword, c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), tagInfo.LIZIZ(), null, c1g4d.LIZIZ(), null, -1, null);
                                    }
                                }
                            }

                            @Override // X.InterfaceC2330531G4i
                            public final void LJFF(C1396610mL2 productTag, String searchKeyword) {
                                String str;
                                Intrinsics.checkNotNullParameter(productTag, "productTag");
                                Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                                String strLIZIZ = c1g4d.LIZIZ();
                                if (!TextUtils.isEmpty(searchKeyword)) {
                                    C1G4K.LJIIL("goods", searchKeyword, Integer.valueOf(c1g4d.LJJJJLI()), c1g4d.getCreationData(), productTag.LIZIZ(), null, strLIZIZ, null, null, -1, null);
                                    str = "tag_rec";
                                } else {
                                    C1G4K.LJII("goods", c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), productTag.LIZIZ(), c1g4d.LIZIZ(), -1, null, null, null, null);
                                    str = "tag_suppose";
                                }
                                if (c1g4d.LJFF()) {
                                    CreationData creationData = c1g4d.getCreationData();
                                    String str2 = C1G4Q.LIZ.get(4);
                                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                    C1G4K.LIZJ(str2, str, creationData, Integer.valueOf(c1g4d.LJJJJLI()), productTag.LIZIZ(), strLIZIZ, null, -1, null);
                                }
                                c1g4d.LJIIIIZZ(productTag);
                            }
                        });
                        c1g4z.setTag(R.id.bb2, "goods");
                        arrayList.add(c1g4z);
                        infiniTagViewPagerHelper.LIZLLL = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g4z, R.id.zzc);
                        infiniTagViewPagerHelper.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g4z, R.id.swp);
                    }
                } else {
                    C20795816Jd c20795816JdLJ = PoiSearchService.LJII().LJ(context, new ALambdaS239S0300000_16(infiniTagViewPagerHelper, context, c1g4d, 316), new InterfaceC20796016Jf() { // from class: X.1G4M
                        @Override // X.InterfaceC20796016Jf
                        public final void LIZJ() {
                            String string;
                            Editable text;
                            C1G4O c1g4o = c1g4d;
                            DmtEditText dmtEditText = infiniTagViewPagerHelper.LIZIZ;
                            if (dmtEditText == null || (text = dmtEditText.getText()) == null || (string = text.toString()) == null) {
                                string = "";
                            }
                            c1g4o.LJII(string, "poi");
                        }

                        @Override // X.InterfaceC20796016Jf
                        public final void LIZLLL(PoiStruct poiStruct) {
                            String string;
                            boolean z2;
                            Editable text;
                            DmtEditText dmtEditText = infiniTagViewPagerHelper.LIZIZ;
                            if (dmtEditText == null || (text = dmtEditText.getText()) == null || (string = text.toString()) == null) {
                                string = "";
                            }
                            if (string.length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            String str = null;
                            if (z2) {
                                CreationData creationData = c1g4d.getCreationData();
                                Integer numValueOf = Integer.valueOf(c1g4d.LJJJJLI());
                                if (poiStruct != null) {
                                    str = poiStruct.poiId;
                                }
                                C1G4K.LJIIIZ("poi", creationData, numValueOf, str, c1g4d.LIZIZ(), -1, null, null, null);
                                return;
                            }
                            CreationData creationData2 = c1g4d.getCreationData();
                            Integer numValueOf2 = Integer.valueOf(c1g4d.LJJJJLI());
                            if (poiStruct != null) {
                                str = poiStruct.poiId;
                            }
                            C1G4K.LJIILJJIL("poi", string, creationData2, numValueOf2, str, null, c1g4d.LIZIZ(), null, -1, null);
                        }

                        @Override // X.InterfaceC20796016Jf
                        public final void LIZIZ(PoiStruct poiStruct) {
                            String string;
                            String str;
                            Editable text;
                            if (poiStruct != null) {
                                InfiniTagViewPagerHelper infiniTagViewPagerHelper2 = infiniTagViewPagerHelper;
                                C1G4O c1g4o = c1g4d;
                                DmtEditText dmtEditText = infiniTagViewPagerHelper2.LIZIZ;
                                if (dmtEditText == null || (text = dmtEditText.getText()) == null || (string = text.toString()) == null) {
                                    string = "";
                                }
                                String strLIZIZ = c1g4o.LIZIZ();
                                if (!TextUtils.isEmpty(string)) {
                                    C1G4K.LJIIL("poi", string, Integer.valueOf(c1g4o.LJJJJLI()), c1g4o.getCreationData(), poiStruct.poiId, null, strLIZIZ, null, null, -1, null);
                                    str = "tag_rec";
                                } else {
                                    C1G4K.LJII("poi", c1g4o.getCreationData(), Integer.valueOf(c1g4o.LJJJJLI()), poiStruct.poiId, c1g4o.LIZIZ(), -1, null, null, null, null);
                                    str = "tag_suppose";
                                }
                                if (c1g4o.LJFF()) {
                                    CreationData creationData = c1g4o.getCreationData();
                                    String str2 = C1G4Q.LIZ.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                    C1G4K.LIZJ(str2, str, creationData, Integer.valueOf(c1g4o.LJJJJLI()), poiStruct.poiId, strLIZIZ, null, -1, null);
                                }
                                c1g4o.LJIIIZ(poiStruct);
                            }
                        }

                        @Override // X.InterfaceC20796016Jf
                        public final void LIZ(String str, boolean z2) {
                            if (!TextUtils.isEmpty(str)) {
                                CreationData creationData = c1g4d.getCreationData();
                                Intrinsics.checkNotNull(str);
                                C1G4K.LJIIJJI("poi", str, 30L, z2, creationData, Integer.valueOf(c1g4d.LJJJJLI()), c1g4d.LIZIZ());
                            }
                        }
                    });
                    Intrinsics.checkNotNull(c20795816JdLJ);
                    infiniTagViewPagerHelper.LIZIZ = (DmtEditText) c20795816JdLJ.findViewWithTag(ProfileManager.VERSION);
                    infiniTagViewPagerHelper.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20795816JdLJ, R.id.t99);
                    DmtEditText dmtEditText = infiniTagViewPagerHelper.LIZIZ;
                    if (dmtEditText != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtEditText, new ATListenerS654S0100000_50(c1g4d, 6));
                    }
                    c20795816JdLJ.setTag(R.id.bb2, "poi");
                    arrayList.add(c20795816JdLJ);
                }
            } else {
                ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a = new ViewOnClickListenerC2330451G4a(context, new InterfaceC2330591G4o() { // from class: X.1G4N
                    @Override // X.InterfaceC2330591G4o
                    public final String LIZIZ() {
                        return c1g4d.LIZIZ();
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final int LJJJJLI() {
                        return c1g4d.LJJJJLI();
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final CreationData getCreationData() {
                        return c1g4d.getCreationData();
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final InfiniTagPanelNetwork LIZ() {
                        return (InfiniTagPanelNetwork) infiniTagViewPagerHelper.LJIIIIZZ.getValue();
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final void LIZLLL() {
                        C1G4K.LJI(getCreationData(), Integer.valueOf(LJJJJLI()), "user");
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final void LJ(String searchKeyword) {
                        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                        c1g4d.LJII(searchKeyword, "user");
                        C1G4K.LJFF(getCreationData(), Integer.valueOf(LJJJJLI()), "user");
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final void LIZJ(C1396660mL7 userInfo, String searchKeyword) {
                        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                        if (searchKeyword.length() == 0) {
                            C1G4K.LJIIIZ("user", c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), userInfo.LIZJ(), c1g4d.LIZIZ(), Integer.valueOf(userInfo.LIZIZ()), null, null, null);
                            return;
                        }
                        C1G4K.LJIILJJIL("user", searchKeyword, c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), userInfo.LIZJ(), null, c1g4d.LIZIZ(), null, userInfo.LIZIZ(), null);
                    }

                    @Override // X.InterfaceC2330591G4o
                    public final void LJFF(C1396660mL7 userInfo, String searchKeyword) {
                        String str;
                        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                        String strLIZIZ = c1g4d.LIZIZ();
                        if (!TextUtils.isEmpty(searchKeyword)) {
                            C1G4K.LJIIL("user", searchKeyword, Integer.valueOf(c1g4d.LJJJJLI()), c1g4d.getCreationData(), userInfo.LIZJ(), null, strLIZIZ, null, null, userInfo.LIZIZ(), null);
                            str = "tag_rec";
                        } else {
                            C1G4K.LJII("user", c1g4d.getCreationData(), Integer.valueOf(c1g4d.LJJJJLI()), userInfo.LIZJ(), c1g4d.LIZIZ(), Integer.valueOf(userInfo.LIZIZ()), null, null, null, null);
                            str = "tag_suppose";
                        }
                        if (c1g4d.LJFF()) {
                            CreationData creationData = c1g4d.getCreationData();
                            String str2 = C1G4Q.LIZ.get(2);
                            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                            C1G4K.LIZJ(str2, str, creationData, Integer.valueOf(c1g4d.LJJJJLI()), userInfo.LIZJ(), strLIZIZ, null, Integer.valueOf(userInfo.LIZIZ()), null);
                        }
                        c1g4d.LJIIJ(userInfo);
                    }
                });
                viewOnClickListenerC2330451G4a.setTag(R.id.bb2, "user");
                arrayList.add(viewOnClickListenerC2330451G4a);
                infiniTagViewPagerHelper.LJFF = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnClickListenerC2330451G4a, R.id.zzc);
                infiniTagViewPagerHelper.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnClickListenerC2330451G4a, R.id.swp);
            }
            i4 = 3;
            i2 = 2;
            i3 = 4;
        }
        this.q = CollectionsKt___CollectionsKt.toList(arrayList);
        C1G46 c1g46 = new C1G46(this);
        ViewPager viewPager2 = this.k;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(c1g46);
        ViewPager viewPager3 = this.k;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(c1g46);
        TabLayout tabLayout = this.f4887m;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewPager viewPager4 = this.k;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager4 = null;
        }
        tabLayout.setupWithViewPager(viewPager4);
        int size = ((ArrayList) LIZJ().LIZ).size();
        for (int i6 = 0; i6 < size; i6++) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i6);
            C1919460zwL c1919460zwL2 = (C1919460zwL) ((ArrayList) LIZJ().LIZ).get(i6);
            if (c1919460zwL2.LIZ == 5) {
                if (tabAt != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d448c, null, false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS66S0100000_29(this, 64));
                    tabAt.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    View customView = tabAt.getCustomView();
                    if (customView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customView, new LinearLayout.LayoutParams(-2, -2));
                    }
                }
            } else if (tabAt != null) {
                tabAt.setText(c1919460zwL2.LIZIZ);
            }
        }
        c1g46.onPageSelected(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.y3p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ViewPager viewPager5 = this.k;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager5 = null;
        }
        C1375690lnI c1375690lnI = new C1375690lnI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, viewPager5, true);
        c1375690lnI.LIZ(false);
        Observable<IInfoStickerDragCloseView$Event> observableHide = c1375690lnI.LIZIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        Disposable disposableSubscribe = observableHide.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS913S0100000_29(this, 1088), 54), C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.f.add(disposableSubscribe);
        this.g = c1375690lnI;
    }
}
