package X;

import X.C0SDQ;
import Y.AConsumerS137S0100000_50;
import Y.AObjectS293S0100000_50;
import android.content.Context;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewViewModel;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308341FGz extends AbsPreviewViewHolder implements ByteXGenericLifecycleObserver {
    public final InterfaceC719760S5b A;
    public final DraftPreviewViewModel o;
    public ViewPager p;
    public FrameLayout q;
    public C677530Qb6 r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f4871t;
    public TextView u;
    public final ArrayList<String> v;
    public final VEImagePublishEditPresenter w;
    public int x;
    public final CompositeDisposable y;
    public C2308301FGv z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            stopVideo();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    public final void recyclerItem() throws IllegalStateException {
        C2308301FGv c2308301FGv = this.z;
        if (c2308301FGv != null) {
            c2308301FGv.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void stopVideo() {
        i2(this.e);
        View view = this.itemView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1FGy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    C2308301FGv c2308301FGv = this.a.z;
                    if (c2308301FGv != null) {
                        MediaPlayer mediaPlayer = c2308301FGv.a;
                        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(c2308301FGv.a);
                        }
                        QmiHandler.removeCallbacksAndMessages2(c2308301FGv.e, null);
                    }
                }
            });
        }
        InterfaceC719760S5b interfaceC719760S5b = this.A;
        if (interfaceC719760S5b != null) {
            interfaceC719760S5b.pause(false);
        }
        InterfaceC719760S5b interfaceC719760S5b2 = this.A;
        if (interfaceC719760S5b2 != null) {
            interfaceC719760S5b2.hide();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    public final void k2() {
        C2308301FGv c2308301FGv;
        C2308301FGv c2308301FGv2;
        if (this.f) {
            if (!TextUtils.isEmpty(this.h)) {
                CreativeStyleToastFactory.LIZJ(this.itemView.getContext(), this.h);
            }
            if (!this.c) {
                return;
            }
            AwemeDraft awemeDraft = this.d;
            if (awemeDraft != null) {
                DraftPreviewViewModel draftPreviewViewModel = this.o;
                draftPreviewViewModel.getClass();
                draftPreviewViewModel.e.setValue(awemeDraft);
            }
            VideoPublishEditModel videoPublishEditModel = this.e;
            TextView textView = null;
            if (videoPublishEditModel != null) {
                if ((!this.v.isEmpty()) && videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() <= 1 && videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() > 1) {
                    LinearLayout linearLayout = this.s;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndex");
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(0);
                } else {
                    LinearLayout linearLayout2 = this.s;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndex");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(8);
                }
                InterfaceC719760S5b interfaceC719760S5b = this.A;
                if (interfaceC719760S5b != null) {
                    interfaceC719760S5b.se(videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size(), true);
                }
                InterfaceC719760S5b interfaceC719760S5b2 = this.A;
                if (interfaceC719760S5b2 != null) {
                    interfaceC719760S5b2.show();
                }
                InterfaceC719760S5b interfaceC719760S5b3 = this.A;
                if (interfaceC719760S5b3 != null) {
                    interfaceC719760S5b3.resume();
                }
            }
            if (!this.g) {
                final VideoPublishEditModel videoPublishEditModel2 = this.e;
                if (videoPublishEditModel2 != null) {
                    if (videoPublishEditModel2.getImageAlbumData() != null && !C410370FwG.LIZ(videoPublishEditModel2.getImageAlbumData().getImageAlbumItems())) {
                        TextView textView2 = this.u;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("totalNum");
                        } else {
                            textView = textView2;
                        }
                        textView.setText(String.valueOf(videoPublishEditModel2.getImageAlbumData().getImageAlbumItems().size()));
                        this.y.add(Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.ImageDraftPreviewHolder$generatePreviewImage$1
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(final ObservableEmitter<Pair<Integer, C0SDQ>> emitter) {
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                VEImagePublishEditPresenter vEImagePublishEditPresenter = this.LIZ.w;
                                if (vEImagePublishEditPresenter != null) {
                                    VideoPublishEditModel model = videoPublishEditModel2;
                                    Function2<Integer, C0SDQ, Unit> function2 = new Function2<Integer, C0SDQ, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.ImageDraftPreviewHolder$generatePreviewImage$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, C0SDQ c0sdq) {
                                            int iIntValue = num.intValue();
                                            C0SDQ path = c0sdq;
                                            Intrinsics.checkNotNullParameter(path, "path");
                                            emitter.onNext(new Pair<>(Integer.valueOf(iIntValue), path));
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    Function2<Integer, String, Unit> function22 = new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.ImageDraftPreviewHolder$generatePreviewImage$1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                                            num.intValue();
                                            String msg = str;
                                            Intrinsics.checkNotNullParameter(msg, "msg");
                                            ObservableEmitter<Pair<Integer, C0SDQ>> observableEmitter = emitter;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("VEImagePublishEditPresenterError");
                                            sb.append(msg);
                                            observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    Intrinsics.checkNotNullParameter(model, "model");
                                    VEImagePublishEditPresenter.LJII(vEImagePublishEditPresenter, model, "", null, null, null, null, null, function2, function22, 16);
                                }
                            }
                        }).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS137S0100000_50((Function1) AFLambdaS373S0000000_17.get$arr$(102), 53)).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(this, videoPublishEditModel2, 55), 53), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(574), 53)));
                    }
                    this.g = true;
                    AbsPreviewViewHolder.j2(this.e);
                    return;
                }
                return;
            }
        }
        if (this.f && (c2308301FGv = this.z) != null) {
            MediaPlayer mediaPlayer = c2308301FGv.a;
            if ((mediaPlayer == null || !mediaPlayer.isPlaying()) && (c2308301FGv2 = this.z) != null) {
                c2308301FGv2.LIZ(0);
            }
        }
    }

    public final void r2(boolean z, boolean z2) {
        if (z) {
            this.c = true;
            this.o.al1(true);
            if (z2) {
                m2();
                return;
            }
            return;
        }
        this.c = false;
        this.o.al1(false);
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    public final void o2(AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel) throws IllegalStateException, Resources.NotFoundException {
        C2308301FGv c2308301FGv = this.z;
        if (c2308301FGv != null) {
            c2308301FGv.LIZIZ();
        }
        this.g = false;
        if (awemeDraft != null) {
            this.d = awemeDraft;
        }
        if (videoPublishEditModel != null) {
            this.e = videoPublishEditModel;
            if (videoPublishEditModel.getImageAlbumData() != null && !C410370FwG.LIZ(videoPublishEditModel.getImageAlbumData().getImageAlbumItems())) {
                this.v.clear();
                Iterator<ImageEditBean> it = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
                while (it.hasNext()) {
                    String editPath = it.next().getEditPath();
                    if (FileUtils.LIZJ(editPath)) {
                        this.v.add(editPath);
                    }
                }
                TextView textView = null;
                if ((!this.v.isEmpty()) && videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() <= 1 && videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() > 1) {
                    LinearLayout linearLayout = this.s;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndex");
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(0);
                } else {
                    LinearLayout linearLayout2 = this.s;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndex");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(8);
                }
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.r = new C677530Qb6(context, this.v);
                ViewPager viewPager = this.p;
                if (viewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager = null;
                }
                C677530Qb6 c677530Qb6 = this.r;
                if (c677530Qb6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c677530Qb6 = null;
                }
                viewPager.setAdapter(c677530Qb6);
                C677530Qb6 c677530Qb62 = this.r;
                if (c677530Qb62 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c677530Qb62 = null;
                }
                c677530Qb62.notifyDataSetChanged();
                TextView textView2 = this.f4871t;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentNum");
                } else {
                    textView = textView2;
                }
                textView.setText(ProfileManager.VERSION);
                this.x = 0;
            } else {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114f09, this.itemView.getContext());
            }
            C0R3T c0r3t = this.a;
            if (c0r3t.f) {
                this.f = true;
                c0r3t.f = false;
            }
            String draftPrimaryKey = videoPublishEditModel.getDraftPrimaryKey();
            Intrinsics.checkNotNullExpressionValue(draftPrimaryKey, "getDraftPrimaryKey(...)");
            c0r3t.getClass();
            HashMap<String, Boolean> map = c0r3t.e;
            if (map != null && Intrinsics.areEqual(map.get(draftPrimaryKey), Boolean.TRUE)) {
                r2(true, false);
                k2();
                return;
            }
            final Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.o.al1(false);
            this.k = false;
            this.l = true;
            p2();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C751200TRz.LIZIZ(System.currentTimeMillis(), context2, this.d, new DraftLoadFrom(0, true), new InterfaceC429150GlS() { // from class: X.1FH2
                @Override // X.InterfaceC429150GlS
                public final void LIZ() {
                }

                @Override // X.InterfaceC429150GlS
                public final void onFinish() {
                }

                @Override // X.InterfaceC429150GlS
                public final void onFailed(String str) {
                    this.LIZ.q2();
                    this.LIZ.h2();
                    this.LIZ.r2(false, false);
                    C2308341FGz c2308341FGz = this.LIZ;
                    if (c2308341FGz.f) {
                        CreativeStyleToastFactory.LIZJ(context2, str);
                    } else {
                        c2308341FGz.h = str;
                    }
                }

                @Override // X.InterfaceC429150GlS
                public final void onSuccess(AwemeDraft awemeDraft2) {
                    EditReportModel editReportModel;
                    int iLJJIIZI;
                    this.LIZ.l2(awemeDraft2);
                    C2308341FGz c2308341FGz = this.LIZ;
                    AwemeDraft awemeDraft3 = c2308341FGz.d;
                    if (awemeDraft3 != null) {
                        awemeDraft3.LLLFZ(new SecureRandom().nextInt(UserPublishActiveness.INVALID_VALUE));
                    }
                    VideoPublishEditModel videoPublishEditModel2 = c2308341FGz.e;
                    if (videoPublishEditModel2 != null && (editReportModel = videoPublishEditModel2.getEditReportModel()) != null) {
                        AwemeDraft awemeDraft4 = c2308341FGz.d;
                        if (awemeDraft4 != null) {
                            iLJJIIZI = awemeDraft4.LJJIIZI();
                        } else {
                            iLJJIIZI = 0;
                        }
                        editReportModel.setDraftId(iLJJIIZI);
                    }
                    C2308341FGz c2308341FGz2 = this.LIZ;
                    long j = jCurrentTimeMillis;
                    VideoPublishEditModel videoPublishEditModel3 = c2308341FGz2.e;
                    if (j > 0) {
                        CreativeMonitorExperiment.LJII("draft_feed_recover_draft", new ALambdaS38S0100100_9(j, videoPublishEditModel3, 5));
                    }
                    this.LIZ.q2();
                    this.LIZ.h2();
                    C2308341FGz c2308341FGz3 = this.LIZ;
                    c2308341FGz3.h = "";
                    c2308341FGz3.r2(true, true);
                    C2308341FGz c2308341FGz4 = this.LIZ;
                    if (c2308341FGz4.e != null) {
                        c2308341FGz4.k2();
                    }
                }
            }, null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2308341FGz(C0R3T parentAdapter, View itemView, DraftPreviewViewModel viewModel, ObjectContainer objectContainer) throws Resources.NotFoundException {
        InterfaceC719760S5b interfaceC719760S5b;
        LineProgressBar lineProgressBar;
        super(parentAdapter, itemView);
        Intrinsics.checkNotNullParameter(parentAdapter, "parentAdapter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.o = viewModel;
        this.v = new ArrayList<>();
        new ArrayList();
        this.y = new CompositeDisposable();
        ViewPager viewPager = null;
        if (objectContainer != null) {
            interfaceC719760S5b = (InterfaceC719760S5b) objectContainer.LJIILIIL(null, InterfaceC719760S5b.class);
        } else {
            interfaceC719760S5b = null;
        }
        this.A = interfaceC719760S5b;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this.w = new VEImagePublishEditPresenter((ComponentActivity) context, false, false, 14);
        this.h = "";
        View view = this.itemView;
        if (view != null) {
            lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u2k);
        } else {
            lineProgressBar = null;
        }
        this.i = lineProgressBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4lx_res_0x7f0ac688);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zjv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4l1_res_0x7f0ac68c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.s = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndex");
            linearLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.fgs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f4871t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        LinearLayout linearLayout2 = this.s;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndex");
            linearLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id._02__res_0x7f0ab014);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ViewPager viewPager2 = this.p;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setOffscreenPageLimit(2);
        TextView textView = this.f4871t;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentNum");
            textView = null;
        }
        textView.setText(ProfileManager.VERSION);
        Object context2 = this.itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) context2).getLifecycle().addObserver(this);
        ViewPager viewPager3 = this.p;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager = viewPager3;
        }
        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0SC8
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                InterfaceC719760S5b interfaceC719760S5b2;
                if (i != 0) {
                    if (i == 1 && (interfaceC719760S5b2 = this.a.A) != null) {
                        interfaceC719760S5b2.pause(true);
                        return;
                    }
                    return;
                }
                InterfaceC719760S5b interfaceC719760S5b3 = this.a.A;
                if (interfaceC719760S5b3 == null) {
                    return;
                }
                interfaceC719760S5b3.resume();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C2308341FGz c2308341FGz = this.a;
                c2308341FGz.x = i;
                TextView textView2 = c2308341FGz.f4871t;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentNum");
                    textView2 = null;
                }
                textView2.setText(String.valueOf(i + 1));
                InterfaceC719760S5b interfaceC719760S5b2 = this.a.A;
                if (interfaceC719760S5b2 != null) {
                    interfaceC719760S5b2.J7(0.0f, i);
                }
            }
        });
        if (interfaceC719760S5b != null) {
            C694510R5y<Integer> c694510R5yQa = interfaceC719760S5b.qa();
            if (c694510R5yQa != null) {
                Object context3 = this.itemView.getContext();
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                c694510R5yQa.observe((LifecycleOwner) context3, new AObjectS293S0100000_50(this, 10));
            }
            C694510R5y<Integer> c694510R5yQT = interfaceC719760S5b.qT();
            if (c694510R5yQT != null) {
                Object context4 = this.itemView.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                c694510R5yQT.observe((LifecycleOwner) context4, new AObjectS293S0100000_50(this, 11));
            }
        }
    }
}
