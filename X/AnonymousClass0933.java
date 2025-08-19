package X;

import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodePanelPresenter$initRecyclerView$1$1;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0933, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0933 extends RecyclerView.Adapter<AnonymousClass0934> {
    public final QContext a;
    public final String b;
    public final AnonymousClass0936 c;
    public final List<C092A> d;
    public final Lazy e;

    public final LandscapeActivityVM LLLLIL() {
        return (LandscapeActivityVM) this.e.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C092A) ((ArrayList) this.d).get(i)).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AnonymousClass0934 holder = (AnonymousClass0934) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.onUnbind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        final AnonymousClass0934 anonymousClass0934;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                anonymousClass0934 = new AnonymousClass0934(0, layoutInflaterFrom, parent);
            } else {
                final QContext qContext = this.a;
                final String str = this.b;
                final LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(parent.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
                anonymousClass0934 = new AnonymousClass0934(qContext, str, layoutInflaterFrom2, parent) { // from class: X.0931
                    public final String c;
                    public final SmartImageView d;
                    public final DuxTextView e;
                    public final DuxTextView f;
                    public final DuxTextView g;
                    public final View h;
                    public final LottieAnimationView i;
                    public final Lazy j;

                    @Override // X.AnonymousClass0934
                    public final void onUnbind() {
                        this.a = null;
                        this.i.cancelAnimation();
                    }

                    @Override // X.AnonymousClass0934
                    public final void i2(boolean z) {
                        if (z) {
                            ViewExtensionsKt.LJIIIIZZ(this.h);
                            ViewExtensionsKt.makeGone(this.f);
                            this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.ConstTextInverse));
                            this.i.setImageAssetsFolder("player_anim");
                            this.i.setAnimation("player_anim/long_video_sequences_playing_white.json");
                            this.i.playAnimation();
                            return;
                        }
                        this.i.pauseAnimation();
                        ViewExtensionsKt.LJIIIIZZ(this.f);
                        ViewExtensionsKt.makeGone(this.h);
                        this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060096));
                    }

                    @Override // X.AnonymousClass0934
                    public final void h2(C092A data, AnonymousClass0936 listener) {
                        LVideoBriefStruct lVideoBriefStruct;
                        AlbumInfoStruct albumInfoStruct;
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        EpisodeInfoStructNew episodeInfoStructNew = data.LIZIZ;
                        this.a = episodeInfoStructNew;
                        if (episodeInfoStructNew != null) {
                            if (PaymentUnPaid2BuyOptExperiment.LIZ()) {
                                ViewExtensionsKt.makeGone(this.g);
                            } else {
                                C23613096y.LIZJ(episodeInfoStructNew.cornerMarkV2, this.g, false);
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(episodeInfoStructNew.cover));
                            lightenImageRequestBuilderLoad.resize(this.d.getWidth(), this.d.getHeight());
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.cornersRadius(UnitUtils.dp2px(4.0d));
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.into(this.d);
                            lightenImageRequestBuilderLoad.display();
                            Context context = this.e.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            this.e.setText(C2313708vE.LIZLLL(context, this.c, episodeInfoStructNew, null, true));
                            AnonymousClass0944 value = ((LandscapeActivityVM) this.j.getValue()).D.getValue();
                            if (value != null && (lVideoBriefStruct = value.a) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.status == 2) {
                                ViewExtensionsKt.makeGone(this.f);
                            } else {
                                ViewExtensionsKt.LJIIIIZZ(this.f);
                                if (2 == episodeInfoStructNew.cornerMarkV2) {
                                    this.f.setText(C2313708vE.LIZ((int) episodeInfoStructNew.duration));
                                } else {
                                    DuxTextView duxTextView = this.f;
                                    long j = episodeInfoStructNew.updateTime;
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(j * 1000);
                                    String str2 = new SimpleDateFormat("MM-dd", Locale.getDefault()).format(calendar.getTime());
                                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                    duxTextView.setText(str2);
                                }
                            }
                            i2(this.b);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS18S0200000_4(listener, this, 214));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d2311, layoutInflaterFrom2, parent);
                        Intrinsics.checkNotNullParameter(qContext, "qContext");
                        Intrinsics.checkNotNullParameter(str, "episodeType");
                        Intrinsics.checkNotNullParameter(layoutInflaterFrom2, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.c = str;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zd_);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zkr);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b_m_res_0x7f0a1305);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e8_);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlz);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlw);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                        this.i = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(qContext, 352));
                    }
                };
            }
        } else {
            final LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(parent.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom3, "from(...)");
            anonymousClass0934 = new AnonymousClass0934(layoutInflaterFrom3, parent) { // from class: X.0932
                public final DuxTextView c;
                public final DuxTextView d;
                public final View e;
                public final LottieAnimationView f;
                public final DuxTextView g;
                public final View h;

                @Override // X.AnonymousClass0934
                public final void onUnbind() {
                    this.a = null;
                    this.f.cancelAnimation();
                }

                @Override // X.AnonymousClass0934
                public final void i2(boolean z) {
                    if (z) {
                        ViewExtensionsKt.makeGone(this.c);
                        ViewExtensionsKt.LJIIIIZZ(this.e);
                        this.g.setText(this.c.getText());
                        this.f.setImageAssetsFolder("player_anim");
                        this.f.setAnimation("player_anim/long_video_sequences_playing_white.json");
                        this.f.playAnimation();
                        ViewExtensionsKt.LJIIIIZZ(this.h);
                        return;
                    }
                    ViewExtensionsKt.LJIIIIZZ(this.c);
                    ViewExtensionsKt.makeGone(this.e);
                    this.f.pauseAnimation();
                    ViewExtensionsKt.makeGone(this.h);
                }

                @Override // X.AnonymousClass0934
                public final void h2(C092A data, AnonymousClass0936 listener) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    EpisodeInfoStructNew episodeInfoStructNew = data.LIZIZ;
                    this.a = episodeInfoStructNew;
                    if (episodeInfoStructNew != null) {
                        this.c.setText(String.valueOf(episodeInfoStructNew.seq));
                        C23613096y.LJ(episodeInfoStructNew.cornerMarkV2, this.d);
                        i2(this.b);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS18S0200000_4(listener, this, 213));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d230c, layoutInflaterFrom3, parent);
                    Intrinsics.checkNotNullParameter(layoutInflaterFrom3, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xt1);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e8_);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tln);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlw);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    this.f = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tl__res_0x7f0a8107);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_7_res_0x7f0ac436);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                }
            };
        }
        anonymousClass0934.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(anonymousClass0934, this) { // from class: X.0935
            public final AObjectS144S0100000_4 a;
            public final /* synthetic */ AnonymousClass0933 b;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.b.LLLLIL().E.observe(this.b.a.activity(), this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.b.LLLLIL().E.removeObserver(this.a);
            }

            {
                this.b = this;
                this.a = new AObjectS144S0100000_4(anonymousClass0934, 91);
            }
        });
        return anonymousClass0934;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0179  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0933.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public AnonymousClass0933(QContext context, String episodeType, OEpisodePanelPresenter$initRecyclerView$1$1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episodeType, "episodeType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = episodeType;
        this.c = listener;
        this.d = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 351));
    }
}
