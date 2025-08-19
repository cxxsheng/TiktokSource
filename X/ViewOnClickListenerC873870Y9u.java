package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ReplacementSpan;
import android.view.Surface;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchVideoCardViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.playbox.SearchVideoPlayBox;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0Y9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC873870Y9u extends AbstractC874350YBq implements View.OnClickListener, InterfaceC874230YBe, InterfaceC880830YaE, C0Y11, InterfaceC869950Xxm {
    public final InterfaceC1477705jg A;
    public InterfaceC868510XvS B;
    public final C874210YBc C;
    public final boolean D;
    public ItemMobParam E;
    public TextView i;
    public FrameLayout j;
    public TextView k;
    public SmartCircleImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2551m;
    public TagLayout n;
    public ImageView o;
    public LinearLayout p;
    public TextView q;
    public TextView r;
    public SearchVideoPlayBox s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f2552t;
    public boolean u;
    public boolean v;
    public SearchResultParam w;
    public boolean x;
    public final String y;
    public boolean z;

    @Override // X.AbstractC874340YBp
    public final boolean o2(String str, Video video) {
        return false;
    }

    @Override // X.AbstractC874350YBq
    public final void u2() {
        this.z = true;
    }

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        p2();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        return this.E;
    }

    @Override // X.InterfaceC874230YBe
    public final View LLLLIIL() {
        return this.s;
    }

    @Override // X.AbstractC874350YBq
    public final boolean t2() {
        return this.z;
    }

    @Override // X.AbstractC874350YBq
    public final void w2() {
        D2();
    }

    @Override // X.InterfaceC874230YBe
    public final int V1() {
        return getAdapterPosition();
    }

    @Override // X.AbstractC874350YBq, X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(201);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final String r2() {
        T t2 = this.a;
        if (t2 != 0) {
            return ((Aweme) t2).getAid();
        }
        return "";
    }

    @Override // X.InterfaceC874230YBe
    public final boolean isPlaying() {
        C0YWY c0ywy;
        IPlayerManager iPlayerManager;
        SearchVideoPlayBox searchVideoPlayBox = this.s;
        if (searchVideoPlayBox == null || (c0ywy = searchVideoPlayBox.i) == null || (iPlayerManager = c0ywy.LJI) == null || !iPlayerManager.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // X.C0Y11
    public final void jb() {
        C874210YBc c874210YBc = this.C;
        if (c874210YBc != null) {
            c874210YBc.c = false;
            ScrollStateObserver.a aVar = c874210YBc.h;
            if (aVar != null) {
                ((C882640Yd9) aVar).LJIIJ = c874210YBc.LJIIJJI();
            }
        }
    }

    @Override // X.InterfaceC874230YBe
    public final void pause() {
        C874210YBc c874210YBc;
        if (this.v && (c874210YBc = this.C) != null && c874210YBc.LJIILLIIL()) {
            SearchVideoPlayBox searchVideoPlayBox = this.s;
            if (searchVideoPlayBox != null) {
                searchVideoPlayBox.LJII();
            }
            this.C.c = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D2() {
        T t2 = this.a;
        if (t2 != 0 && ((Aweme) t2).getStatistics() != null) {
            this.k.setText(C865630Xqo.LIZ(((Aweme) this.a).getStatistics().getDiggCount()));
        }
    }

    @Override // X.InterfaceC874230YBe
    public final void play() {
        SearchVideoPlayBox searchVideoPlayBox;
        if (this.v && (searchVideoPlayBox = this.s) != null) {
            QmiHandler.removeMessages2(searchVideoPlayBox.f9456m, 16);
            Message message = new Message();
            message.what = 16;
            message.obj = searchVideoPlayBox.n;
            searchVideoPlayBox.f9456m.sendMessage(message);
            EventBusWrapper.post(new C873320Y7r());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onViewAttachedToWindow() {
        String str;
        if (C1975207hj.LIZ((Aweme) this.a) && !this.x) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) this.a);
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = this.h;
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (CommonAdDataBaseUtils.LJJJJL((Aweme) this.a)) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "";
            }
            iFeedRawAdLogServiceLJLLI.LJJLIIIJLLLLLLLZ(context, creativeIdStr, str, awemeRawAdLIZIZ.getLogExtra());
            FeedRawAdLogServiceImpl.LJLLI().LJIILL("show", awemeRawAdLIZIZ.getTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
        }
        this.x = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final void p2() {
        Video video;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null) {
            if (video.getOriginCover() != null && video.getOriginCover().getUrlList() != null && video.getOriginCover().getUrlList().size() != 0 && !TextUtils.isEmpty(video.getOriginCover().getUrlList().get(0))) {
                m2(video.getOriginCover(), "SearchVideoCover", null);
            } else {
                this.b.setImageResource(R.color.__res_0x7f060040);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final void q2() {
        int i;
        AwemeRawAd awemeRawAdLIZIZ;
        String topTitle;
        boolean z;
        T t2 = this.a;
        if (t2 == 0) {
            return;
        }
        if (!C1975207hj.LIZ((Aweme) t2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, null);
            this.j.setClickable(false);
            TextView textView = this.r;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ((Aweme) this.a);
            if (this.r == null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y___res_0x7f0aa4cf);
                viewStub.setLayoutResource(R.layout.__res_0x7f0d312b);
                this.r = (TextView) viewStub.inflate();
            }
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getLabel() != null && !TextUtils.isEmpty(awemeRawAdLIZIZ2.getLabel().getLabelName())) {
                this.r.setText(awemeRawAdLIZIZ2.getLabel().getLabelName());
            } else {
                this.r.setText(R.string.__res_0x7f110299);
            }
            TextView textView2 = this.r;
            if (CommonAdDataBaseUtils.LJJJJL((Aweme) this.a)) {
                i = 8;
            } else {
                i = 0;
            }
            UIUtils.setViewVisibility(textView2, i);
        }
        p2();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        int i2 = 3;
        String keyword = "";
        if (!this.u && C873890Y9w.LIZ(true)) {
            this.i.setVisibility(0);
            MentionTextView mentionTextView = (MentionTextView) this.i;
            Aweme aweme = (Aweme) this.a;
            SearchResultParam searchResultParam = this.w;
            if (searchResultParam != null) {
                keyword = searchResultParam.getKeyword();
            }
            int adapterPosition = getAdapterPosition();
            if (!this.u) {
                i2 = 4;
            }
            C870560Xyl.LIZIZ(adapterPosition, i2, aweme, mentionTextView, UGCMonitor.TYPE_VIDEO, keyword);
        } else {
            T t3 = this.a;
            if (t3 != 0) {
                if (TextUtils.isEmpty(((Aweme) t3).getDesc())) {
                    this.i.setText("");
                    if (!this.D || !((Aweme) this.a).isMixAweme()) {
                        this.i.setVisibility(8);
                    }
                } else {
                    LinearLayout linearLayout = this.p;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    this.i.setVisibility(0);
                    if (!((Aweme) this.a).isHashTag()) {
                        ((Aweme) this.a).convertChallengeToHashTag();
                    }
                    if (((Aweme) this.a).getPosition() != null) {
                        this.i.setText(C1345890l1E.LIZLLL(this.h, 0, ((Aweme) this.a).getPosition(), ((Aweme) this.a).getDesc()));
                    } else {
                        this.i.setText(((Aweme) this.a).getDesc());
                    }
                }
                C1699130uCy.LIZ((Aweme) this.a, this.i, false);
                TextView textView3 = this.i;
                if (C1975207hj.LIZ((Aweme) this.a) && !CommonAdDataBaseUtils.LJJJJL((Aweme) this.a) && textView3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) this.a)) != null && !TextUtils.isEmpty(awemeRawAdLIZIZ.getTopTitle())) {
                    String topTitle2 = awemeRawAdLIZIZ.getTopTitle();
                    if (textView3.getText() != null && !TextUtils.isEmpty(textView3.getText().toString().trim())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeRawAdLIZIZ.getTopTitle());
                        sb.append(" | ");
                        topTitle = StringBuilderCache.release(sb);
                        z = true;
                    } else {
                        topTitle = awemeRawAdLIZIZ.getTopTitle();
                        z = false;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) topTitle);
                    spannableStringBuilder.append(textView3.getText());
                    final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060198);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    final float fDp2px = UnitUtils.dp2px(12.0d);
                    ReplacementSpan replacementSpan = new ReplacementSpan(fDp2px, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) { // from class: X.04BL
                        public final float a;
                        public final Integer b;
                        public TextPaint c;

                        public final TextPaint LIZ(Paint paint) {
                            if (TextSpanOpt.LIZ()) {
                                if (this.c == null) {
                                    this.c = new TextPaint();
                                }
                                this.c.set(paint);
                                this.c.setTextSize(this.a);
                                Integer num = this.b;
                                if (num != null) {
                                    this.c.setColor(num.intValue());
                                }
                                return this.c;
                            }
                            TextPaint textPaint = new TextPaint(paint);
                            textPaint.set(paint);
                            textPaint.setTextSize(this.a);
                            Integer num2 = this.b;
                            if (num2 == null) {
                                return textPaint;
                            }
                            textPaint.setColor(num2.intValue());
                            return textPaint;
                        }

                        {
                            this.a = fDp2px;
                            this.b = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        }

                        @Override // android.text.style.ReplacementSpan
                        public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                            CharSequence charSequenceSubSequence;
                            if (TextSpanOpt.LIZ()) {
                                charSequenceSubSequence = charSequence.toString().subSequence(i3, i4);
                            } else {
                                charSequenceSubSequence = charSequence.subSequence(i3, i4);
                            }
                            return (int) LIZ(paint).measureText(charSequenceSubSequence.toString());
                        }

                        @Override // android.text.style.ReplacementSpan
                        public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                            TextPaint textPaintLIZ = LIZ(paint);
                            Paint.FontMetricsInt fontMetricsInt = textPaintLIZ.getFontMetricsInt();
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            canvas.drawText(charSequence, i3, i4, f, (i6 - (((((fontMetricsInt.descent + i6) + i6) + fontMetricsInt.ascent) / 2.0f) - ((((fontMetricsInt2.top + i6) + i6) + fontMetricsInt2.bottom) / 2.0f))) - 0, textPaintLIZ);
                        }
                    };
                    spannableStringBuilder.setSpan(foregroundColorSpan, 0, topTitle2.length(), 17);
                    if (z) {
                        spannableStringBuilder.setSpan(replacementSpan, topTitle2.length(), topTitle2.length() + 3, 17);
                    }
                    if (textView3 instanceof MentionTextView) {
                        ((MentionTextView) textView3).setMaxSize(spannableStringBuilder.length());
                    }
                    try {
                        textView3.setText(spannableStringBuilder);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sea137", "sedes1saf1", "java/lang/Exception", ProfileManager.VERSION);
                        C1181120gjT.LIZJ("SearchVideoCardViewHolder", "", e);
                    }
                    UIUtils.setViewVisibility(textView3, 0);
                }
            }
        }
        User author = ((Aweme) this.a).getAuthor();
        if (author != null) {
            if (this.f2552t && C10W6.LJJIIJ(author)) {
                this.f2551m.setText(author.getUniqueId());
            } else {
                this.f2551m.setText(author.getNickname());
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(author.getAvatarThumb()));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.callerId("SearchVideoAvatar");
            lightenImageRequestBuilderLoad.into(this.l);
            lightenImageRequestBuilderLoad.display();
        }
        this.n.setEventType(this.y);
        if (((Aweme) this.a).getVideoLabels() != null) {
            TagLayout tagLayout = this.n;
            Aweme aweme2 = (Aweme) this.a;
            tagLayout.LIZLLL(aweme2, aweme2.getVideoLabels(), new C0YA1(16));
        }
        if ((this.u && C0YA2.LIZ((Aweme) this.a)) || (!this.u && C0YA2.LIZIZ((Aweme) this.a))) {
            this.q.setVisibility(0);
            this.k.setVisibility(8);
            VideoTag videoTag = ((Aweme) this.a).getVideo().getVideoTag();
            int iDip2Px = (int) UIUtils.dip2Px(this.h, 5.0f);
            this.q.setTypeface(Typeface.DEFAULT_BOLD);
            this.q.setPadding(iDip2Px, 0, iDip2Px, 0);
            this.q.setText(videoTag.getTitle());
            this.q.setTextColor(C2(videoTag.getFontColor(), R.color.Primary2));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(C2(videoTag.getBackgroundColor(), R.color.Primary2));
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(this.itemView.getContext(), 2.0f));
            this.q.setBackground(gradientDrawable);
        } else if (!((Aweme) this.a).isAwemeFromXiGua()) {
            this.k.setVisibility(0);
            this.q.setVisibility(8);
            D2();
        } else {
            this.k.setVisibility(8);
            this.q.setVisibility(0);
            this.q.setTypeface(Typeface.DEFAULT);
            this.q.setPadding(0, 0, 0, 0);
            this.q.setBackground(null);
            this.q.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060198));
            this.q.setText(R.string.__res_0x7f1179c0);
        }
        T t4 = this.a;
        if (t4 != 0 && ((Aweme) t4).isMixAweme() && !C1699130uCy.LJIILL((Aweme) this.a) && C1699130uCy.LIZJ()) {
            this.o.setVisibility(0);
        } else {
            this.o.setVisibility(8);
        }
        this.itemView.setOutlineProvider(new C10838045p(UnitUtils.dp2px(2.0d)));
        this.itemView.setClipToOutline(true);
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam itemMobParam) {
        this.E = itemMobParam;
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        C874210YBc c874210YBc = this.C;
        if (c874210YBc != null) {
            c874210YBc.c = true;
        }
    }

    @Override // X.InterfaceC880830YaE
    public final void LLLII(boolean z) {
        SearchVideoPlayBox searchVideoPlayBox;
        if (!z && this.v && (searchVideoPlayBox = this.s) != null) {
            searchVideoPlayBox.LJII();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            z2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC873870Y9u.class.getName());
            z2(this, view);
        }
    }

    @Override // X.AbstractC874350YBq
    public final void v2(float f) {
        if (this.i.getAlpha() == f || this.f2552t) {
            return;
        }
        this.i.setAlpha(f);
        this.f2551m.setAlpha(f);
        this.k.setAlpha(f);
        this.l.setAlpha(f);
        this.n.setAlpha(f);
    }

    public final void A2(InterfaceC872300Y3t interfaceC872300Y3t) {
        if (this.s != null) {
            final SearchVideoPlayBox searchVideoPlayBox = this.s;
            searchVideoPlayBox.h = new C0Y12(this);
            searchVideoPlayBox.v = interfaceC872300Y3t;
            searchVideoPlayBox.o = null;
            WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), searchVideoPlayBox);
            QmiHandler.setName2(weakHandler, "SearchVideoPlayBox_initPlayBox_mHandler");
            searchVideoPlayBox.f9456m = weakHandler;
            searchVideoPlayBox.g = searchVideoPlayBox;
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(searchVideoPlayBox);
            searchVideoPlayBox.i = new C0YWY(searchVideoPlayBox.g, searchVideoPlayBox);
            videoSurfaceHolderImplLJJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0Y10
                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    throw null;
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    SearchVideoPlayBox searchVideoPlayBox2 = searchVideoPlayBox;
                    if (searchVideoPlayBox2.x) {
                        searchVideoPlayBox2.LJIIL();
                    }
                    EventBusWrapper.unregister(searchVideoPlayBox);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    onSurfaceDestroyed();
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i, int i2) {
                    searchVideoPlayBox.getClass();
                    if (searchVideoPlayBox.n.getVideo() != null) {
                        C878690YSi.LIZIZ(r0.n.getVideo().getHeight() / searchVideoPlayBox.n.getVideo().getWidth(), i, i2, searchVideoPlayBox.g);
                    }
                    EventBusWrapper.register(searchVideoPlayBox);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(int i, int i2) {
                    if (searchVideoPlayBox.n.getVideo() != null) {
                        C878690YSi.LIZIZ(r0.n.getVideo().getHeight() / searchVideoPlayBox.n.getVideo().getWidth(), i, i2, searchVideoPlayBox.g);
                    }
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    onSurfaceAvailable(i, i2);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    onSurfaceTextureSizeChanged(i, i2);
                }
            });
            this.s.setPlayVideoObserver(this);
        }
    }

    public final int C2(String str, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.Primary2);
        try {
            if (!TextUtils.isEmpty(str)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sea137", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("this color is invalid", "", e);
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
    }

    public ViewOnClickListenerC873870Y9u(View view, InterfaceC1477705jg interfaceC1477705jg) {
        super(view);
        this.f2552t = true;
        this.C = new C874210YBc(this);
        this.D = C1699130uCy.LIZJ();
        new SearchVideoCardViewHolder_ViewBinding(this, view);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.c = true;
        this.y = "";
        this.A = interfaceC1477705jg;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        this.b.setAnimationListener(this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void z2(final X.ViewOnClickListenerC873870Y9u r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC873870Y9u.z2(X.0Y9u, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2(int r5, com.ss.android.ugc.aweme.feed.model.Aweme r6, boolean r7) {
        /*
            r4 = this;
            r4.bind(r6, r5)
            if (r6 != 0) goto L6
            return
        L6:
            r4.a = r6
            r0 = 1
            r4.z = r0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L86
            T r0 = r4.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.feed.model.Video r2 = r0.getVideo()
            int r0 = r2.getWidth()
            if (r0 == 0) goto L83
            int r0 = r2.getHeight()
            if (r0 == 0) goto L83
            int r1 = r2.getWidth()
            int r0 = r2.getHeight()
            if (r1 != r0) goto L75
            r2 = 1065353216(0x3f800000, float:1.0)
        L31:
            com.bytedance.lighten.loader.SmartImageView r0 = r4.b
            android.view.ViewParent r1 = r0.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout r1 = (com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout) r1
            r1.setWhRatio(r2)
        L42:
            boolean r0 = r4.z
            if (r0 == 0) goto L49
            r4.q2()
        L49:
            boolean r0 = r4.v
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.playbox.SearchVideoPlayBox r3 = r4.s
            if (r3 == 0) goto L74
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.playbox.SearchVideoPlayBox r0 = r3.g
            r2 = 0
            r0.setVisibility(r2)
            X.0YWY r0 = r3.i
            r0.LJIILIIL(r6)
            r3.n = r6
            X.0YWY r1 = r3.i
            java.lang.String r0 = r3.getEventType()
            r1.LJII = r0
            com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper r0 = r3.j
            r0.LIZ = r2
            boolean r0 = r3.x
            if (r0 == 0) goto L71
            r3.LJIIL()
        L71:
            r3.getShareInfo()
        L74:
            return
        L75:
            int r1 = r2.getWidth()
            int r0 = r2.getHeight()
            if (r1 < r0) goto L83
            r2 = 1068121457(0x3faa3d71, float:1.33)
            goto L31
        L83:
            r2 = 1060110336(0x3f300000, float:0.6875)
            goto L31
        L86:
            r2 = 1061158912(0x3f400000, float:0.75)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC873870Y9u.x2(int, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }
}
