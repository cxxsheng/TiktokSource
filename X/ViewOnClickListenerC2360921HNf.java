package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.jedi.ext.widget.WidgetLifecycleAwareLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS100S1000000_51;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.1HNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class ViewOnClickListenerC2360921HNf extends C0D2H implements ViewModelFactoryOwner<C1300380jpp>, View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final Function0<Unit> a;
    public final InterfaceC1893780zGv b;
    public final Function0<Unit> c;
    public final String d;
    public final CommentColorMode e;
    public final C1E69 f;
    public final C1E69 g;
    public final C1E69 h;
    public final C1E69 i;
    public final Lazy j;
    public final C1E69 k;
    public final C1E69 l;

    /* renamed from: m, reason: collision with root package name */
    public final WidgetLifecycleAwareLazy f4980m;
    public final int n;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // X.C0D2H, com.bytedance.widget.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.bytedance.widget.Widget
    public final int getLayoutId() {
        return this.n;
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return new ViewModelProvider.Factory() { // from class: X.0jpp
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new GifEmojiListViewModel();
            }
        };
    }

    public final C2263741DcH LJFF() {
        return (C2263741DcH) this.j.getValue();
    }

    public final EditText LJI() {
        return (EditText) this.k.LIZ(this, o[4]);
    }

    public final View LJII() {
        return this.f.LIZ(this, o[0]);
    }

    public final DmtStatusView LJIIIIZZ() {
        return (DmtStatusView) this.h.LIZ(this, o[2]);
    }

    public final GifEmojiListViewModel LJIIIZ() {
        return (GifEmojiListViewModel) this.f4980m.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ViewOnClickListenerC2360921HNf.class, "mResultLayout", "getMResultLayout()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ViewOnClickListenerC2360921HNf.class, "mRecyclerView", "getMRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ViewOnClickListenerC2360921HNf.class, "mStatusView", "getMStatusView()Lcom/bytedance/ies/dmt/ui/widget/DmtStatusView;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ViewOnClickListenerC2360921HNf.class, "mInputBarContainer", "getMInputBarContainer()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ViewOnClickListenerC2360921HNf.class, "mEditText", "getMEditText()Landroid/widget/EditText;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ViewOnClickListenerC2360921HNf.class, "mClear", "getMClear()Landroid/widget/ImageView;", 0);
        Reflection.property1(propertyReference1Impl6);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.widget.Widget
    public final void onCreate() {
        super.onCreate();
        LJI().addTextChangedListener(this);
        LJI().setOnEditorActionListener(this);
        C1E69 c1e69 = this.l;
        KProperty<?>[] kPropertyArr = o;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1e69.LIZ(this, kPropertyArr[5]), this);
        RecyclerView recyclerView = (RecyclerView) this.g.LIZ(this, kPropertyArr[1]);
        recyclerView.addItemDecoration(new C931240aER());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 0));
        recyclerView.setAdapter(LJFF());
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3);
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        dmtTextView.setText(R.string.__res_0x7f112af5);
        DmtTextView dmtTextView2 = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        dmtTextView2.setText(R.string.__res_0x7f112b06);
        DmtStatusView dmtStatusViewLJIIIIZZ = LJIIIIZZ();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(dmtTextView2);
        builderCreateDefaultBuilder.setErrorView(dmtTextView);
        dmtStatusViewLJIIIIZZ.setBuilder(builderCreateDefaultBuilder);
        LJII().setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060004, this.e));
        this.i.LIZ(this, kPropertyArr[3]).setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060004, this.e));
        LJI().setHintTextColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060198, this.e));
        LJI().setTextColor(CommentColorUtil.LIZ(getContext(), R.color.TextPrimary, this.e));
        Context context = getContext();
        Drawable drawable = ((ImageView) this.l.LIZ(this, kPropertyArr[5])).getDrawable();
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        CommentColorUtil.LIZLLL(context, drawable, R.color.TextPrimary, this.e);
        GifEmojiListViewModel gifEmojiListViewModelLJIIIZ = LJIIIZ();
        String awemeId = this.d;
        gifEmojiListViewModelLJIIIZ.getClass();
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        gifEmojiListViewModelLJIIIZ.setState(new ALambdaS100S1000000_51(awemeId, 5));
        ListMiddleware<GifEmojiListState, GifEmoji, Payload> listMiddleware = LJIIIZ().e;
        C2263741DcH c2263741DcHLJFF = LJFF();
        final ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 268);
        final ALambdaS987S0100000_51 aLambdaS987S0100000_51 = new ALambdaS987S0100000_51(this, 48);
        final ALambdaS987S0100000_51 aLambdaS987S0100000_512 = new ALambdaS987S0100000_51(this, 49);
        ListListener<GifEmoji, IdentitySubscriber> listListener = new ListListener<GifEmoji, IdentitySubscriber>(aLambdaS935S0100000_51, aLambdaS987S0100000_51, aLambdaS987S0100000_512) { // from class: X.0Daj
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS935S0100000_51;
                this.LIZIZ = aLambdaS987S0100000_51;
                this.LIZJ = aLambdaS987S0100000_512;
            }
        };
        final ALambdaS935S0100000_51 aLambdaS935S0100000_512 = new ALambdaS935S0100000_51(this, 269);
        final ALambdaS987S0100000_51 aLambdaS987S0100000_513 = new ALambdaS987S0100000_51(this, 50);
        final AFLambdaS457S0000000_42 aFLambdaS457S0000000_42 = AFLambdaS457S0000000_42.get$arr$(24);
        listMiddleware.subscribe(this, c2263741DcHLJFF, false, getUniqueOnlyGlobal(), listListener, new ListListener<GifEmoji, IdentitySubscriber>(aLambdaS935S0100000_512, aLambdaS987S0100000_513, aFLambdaS457S0000000_42) { // from class: X.16KW
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS935S0100000_512;
                this.LIZIZ = aLambdaS987S0100000_513;
                this.LIZJ = aFLambdaS457S0000000_42;
            }
        }, new ALambdaS987S0100000_51(this, 51), null, null, null);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        LJ(editable);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2360921HNf.class.getName());
            LIZLLL(this, view);
        }
    }

    public final void LJ(Editable editable) {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            LJIIIZ().al1();
            LJIIIIZZ().showError();
            C0D2H.LIZIZ(LJII());
            return;
        }
        if (editable != null && editable.length() != 0) {
            if (editable.length() > 8) {
                LJIIIIZZ().showEmpty();
                LJIIIZ().al1();
                C0D2H.LIZIZ(LJII());
                return;
            } else {
                LJIIIZ().Zk1(UGCMonitor.EVENT_COMMENT);
                LJIIIIZZ().showLoading();
                GifEmojiListViewModel gifEmojiListViewModelLJIIIZ = LJIIIZ();
                gifEmojiListViewModelLJIIIZ.getClass();
                gifEmojiListViewModelLJIIIZ.withState(new ALambdaS523S0200000_51(editable, gifEmojiListViewModelLJIIIZ, 49));
                return;
            }
        }
        LJIIIIZZ().showEmpty();
        LJIIIZ().al1();
        C0D2H.LIZ(LJII());
    }

    public static void LIZLLL(ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf, View view) {
        String simpleName;
        Editable editableText = viewOnClickListenerC2360921HNf.LJI().getEditableText();
        if (editableText != null) {
            editableText.clear();
        }
        C0D2H.LIZ(viewOnClickListenerC2360921HNf.LJII());
        viewOnClickListenerC2360921HNf.a.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC2360921HNf.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.gif3.SearchGifWidget", "com_ss_android_ugc_aweme_social_gif_SearchGifWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        Editable editableText;
        if (i == 3) {
            if (LJIIIIZZ().isShowingError() || LJIIIIZZ().isShowingError2() || LJIIIIZZ().isShowingError3()) {
                if (textView != null) {
                    editableText = textView.getEditableText();
                } else {
                    editableText = null;
                }
                LJ(editableText);
                return true;
            }
            return false;
        }
        return false;
    }

    public ViewOnClickListenerC2360921HNf(Function0 exitSearchGifMode, C1060980dbh gifEmojiActionListener, Function0 dismiss, String awemeId, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(exitSearchGifMode, "exitSearchGifMode");
        Intrinsics.checkNotNullParameter(gifEmojiActionListener, "gifEmojiActionListener");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.a = exitSearchGifMode;
        this.b = gifEmojiActionListener;
        this.c = dismiss;
        this.d = awemeId;
        this.e = colorMode;
        this.f = new C1E69(R.id.of4);
        this.g = new C1E69(R.id.vp__res_0x7f0a8e5a);
        this.h = new C1E69(R.id.uje);
        this.i = new C1E69(R.id.lwr);
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS882S0100000_51(this, 330));
        this.k = new C1E69(R.id.w9o);
        this.l = new C1E69(R.id.w9n);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GifEmojiListViewModel.class);
        ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(this, orCreateKotlinClass, 212);
        this.f4980m = new WidgetLifecycleAwareLazy(this, aLambdaS532S0200000_7, new ALambdaS128S0400000_7(this, aLambdaS532S0200000_7, orCreateKotlinClass, AFLambdaS411S0000000_51.get$arr$(118), 42));
        this.n = R.layout.__res_0x7f0d0482;
    }
}
