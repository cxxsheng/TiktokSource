package X;

import Y.ACListenerS58S0100000_21;
import Y.AConsumerS106S0100000_19;
import Y.ATListenerS627S0100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.j;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.forward.vh.BaseForwardViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Y5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractViewOnAttachStateChangeListenerC872800Y5r extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener, C0YJ2, C0Y66, InterfaceC887930Ylg, WeakHandler.IHandler {
    public final C0Y1C A;
    public final Context B;
    public final Rect C;
    public final int[] D;
    public C0YU2 E;
    public final InterfaceC868510XvS F;
    public Aweme G;
    public final WeakHandler H;
    public List<Comment> I;

    /* renamed from: J, reason: collision with root package name */
    public List<User> f2501J;
    public boolean K;
    public boolean L;
    public final C872770Y5o M;
    public final InterfaceC872300Y3t N;

    /* renamed from: O, reason: collision with root package name */
    public String f2502O;
    public final boolean P;
    public final C19442610vF Q;
    public WidgetManager R;
    public C0Y6K S;
    public AConsumerS106S0100000_19 T;
    public boolean U;
    public MotionEvent V;
    public MotionEvent W;
    public ViewGroup a;
    public ViewGroup b;
    public AvatarImageView c;
    public TextView d;
    public DiggLayout e;
    public LongPressLayout f;
    public AvatarImageView g;
    public LiveCircleView h;
    public TextView i;
    public MentionTextView j;
    public TextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2503m;
    public ImageView n;
    public TextView o;
    public ViewGroup p;
    public ImageView q;
    public TextView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f2504t;
    public FollowFeedCommentLayout u;
    public FollowUserBtn v;
    public View w;
    public int x;
    public TextView y;
    public ImageView z;

    public boolean A2() {
        return this instanceof C872810Y5s;
    }

    public void D2() {
    }

    public abstract void F2();

    public void H2() {
    }

    public void i2() {
    }

    @Override // X.C0YJ2
    public final /* synthetic */ void onStop() {
    }

    public void p2() {
    }

    @Override // X.C0Y66
    public void pauseAnimation() {
    }

    public void x2(View view) {
    }

    @Override // X.C0Y66
    public final InterfaceC872300Y3t Y() {
        return this.N;
    }

    @Override // X.C0Y66
    public final Context getContext() {
        return this.B;
    }

    @Override // X.C0Y66
    public final C0Y1C getMode() {
        return this.A;
    }

    public String u2() {
        return this.f2502O;
    }

    @Override // X.C0Y66
    public final boolean M() {
        return this.N.M();
    }

    @Override // X.C0YJ2
    public final void onPause() {
        this.S.onPause();
    }

    @Override // X.C0YJ2
    public final void onResume() {
        this.S.onResume();
    }

    @Override // X.C0Y66
    public void startAnimation() {
        C0YU2 c0yu2 = this.E;
        if (c0yu2 != null) {
            c0yu2.LJI();
        }
    }

    @Override // X.C0Y66
    public void stopAnimation() {
        C0YU2 c0yu2 = this.E;
        if (c0yu2 != null) {
            c0yu2.LIZJ();
        }
    }

    public final boolean C2() {
        C0Y6K c0y6k = this.S;
        if (c0y6k == null) {
            return false;
        }
        return c0y6k.LIZJ();
    }

    @Override // X.C0Y66
    public final void N() {
        if (this.A.LIZ(1)) {
            this.u.LJII();
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void T1() {
        this.u.LJFF();
        this.L = true;
    }

    @Override // X.C0Y66
    public final boolean isActive() {
        if (this.K && this.N.isActive()) {
            return true;
        }
        return false;
    }

    public final void k2() {
        DiggLayout diggLayout = this.e;
        if (diggLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(diggLayout);
        }
        this.M.LIZIZ(this.G);
    }

    public void G2() {
        if (this.A.LIZ(1) && this.P) {
            this.w.setVisibility(0);
        } else {
            this.w.setVisibility(8);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void l0() {
        FollowFeedCommentLayout followFeedCommentLayout;
        if (A2() && (followFeedCommentLayout = this.u) != null) {
            followFeedCommentLayout.LIZIZ();
        }
        k2();
    }

    public void s2() {
        k2();
        if (!A2()) {
            r2();
            N0();
        }
        o2();
    }

    @Override // X.InterfaceC887930Ylg
    public final void N0() {
        TextView textView;
        if (A2()) {
            FollowFeedCommentLayout followFeedCommentLayout = this.u;
            if (followFeedCommentLayout != null) {
                followFeedCommentLayout.LIZJ();
                return;
            }
            return;
        }
        String strLIZ = C877450YNo.LIZ(this.G);
        if (TextUtils.isEmpty(strLIZ) || (textView = this.o) == null) {
            return;
        }
        textView.setText(strLIZ);
    }

    @Override // X.C0Y66
    public final Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.itemView, this.D);
        Rect rect = this.C;
        int[] iArr = this.D;
        int i = iArr[0];
        rect.set(i, iArr[1], this.itemView.getWidth() + i, this.D[1] + this.itemView.getHeight());
        return this.C;
    }

    public void o2() {
        if (C21629519e6.LJJJJZ(this.G)) {
            this.p.setVisibility(0);
            this.r.setText(C877450YNo.LIZJ(this.G));
        } else {
            this.p.setVisibility(8);
        }
    }

    public List<String> v2() {
        ArrayList arrayList = new ArrayList();
        if (A2()) {
            arrayList.add(this.B.getString(R.string.__res_0x7f117fff));
        }
        if (!C21629519e6.LJJJJLL(this.G) && C10W6.LJIIL(this.G)) {
            arrayList.add(this.B.getString(R.string.__res_0x7f11b5cf));
        }
        return arrayList;
    }

    public final String w2() {
        if (this.G.getForwardItem() != null && this.G.getForwardItem().getAuthor() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@");
            sb.append(UserNameUtils.LIZ(this.G.getForwardItem().getAuthor()));
            sb.append(": ");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public void l2() {
        if (this.z != null) {
            if (!TextUtils.equals(this.N.getIdentifier(), "key_container_follow") && !TextUtils.equals(this.N.getIdentifier(), "key_container_dynamic") && !TextUtils.equals(this.N.getIdentifier(), "key_container_familiar")) {
                this.z.setVisibility(8);
            } else if (!C877450YNo.LJI(this.G) && C10W6.LJIIL(this.G)) {
                this.z.setVisibility(0);
            } else {
                this.z.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLLIILLL() {
        if (this.y == null) {
            return;
        }
        if (this.G.getAwemeType() == 13 && this.G.getForwardItem() != null) {
            if (C877450YNo.LJI(this.G.getForwardItem())) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (privacyPermissionService.LIZ(this.G.getForwardItem())) {
                    this.y.setVisibility(0);
                    this.y.setText(this.B.getString(R.string.__res_0x7f118af5));
                    return;
                } else if (privacyPermissionService.LJIIJJI(this.G.getForwardItem())) {
                    this.y.setVisibility(0);
                    this.y.setText(this.B.getString(R.string.__res_0x7f113401));
                    return;
                } else {
                    this.y.setVisibility(8);
                    return;
                }
            }
            if (PrivacyPermissionService.LIZIZ.LJIIJJI(this.G.getForwardItem())) {
                C1975607hn c1975607hn = C1975607hn.LIZ;
                Aweme forwardItem = this.G.getForwardItem();
                c1975607hn.getClass();
                if (C1975607hn.LIZ(forwardItem)) {
                    this.y.setVisibility(0);
                    this.y.setText(this.B.getString(R.string.__res_0x7f113401));
                    return;
                }
            }
            this.y.setVisibility(8);
            return;
        }
        this.y.setVisibility(8);
    }

    public void r2() {
        if (this.s == null || this.G.getAuthor() == null) {
            return;
        }
        if (C877450YNo.LJI(this.G)) {
            this.s.setImageResource(R.drawable.__res_0x7f08424b);
        } else {
            this.s.setImageResource(R.drawable.__res_0x7f084220);
        }
        if (C877450YNo.LJII(this.G)) {
            this.s.setAlpha(0.5f);
            this.s.setEnabled(false);
        } else {
            this.s.setAlpha(1.0f);
            this.s.setEnabled(true);
        }
        int iLIZLLL = C877450YNo.LIZLLL(this.G);
        if (iLIZLLL != 2) {
            if (iLIZLLL != 3) {
                this.f2504t.setVisibility(8);
                return;
            }
            this.f2504t.setVisibility(0);
            this.f2504t.setTextSize(1, 12.0f);
            this.f2504t.setText(C877450YNo.LJ(this.G));
            return;
        }
        this.f2504t.setVisibility(0);
        this.f2504t.setTextSize(1, 10.0f);
        this.f2504t.setText(R.string.__res_0x7f11b76a);
    }

    public final void m2() {
        boolean z;
        if (this.A.LIZ(1)) {
            this.b.setVisibility(0);
            if (this.E == null) {
                if (this.G.getAuthor() != null && this.G.getAuthor().isLive()) {
                    z = true;
                } else {
                    z = false;
                }
                this.E = new C0YU2(z, this.g, this.c, this.h);
            }
            if (C877450YNo.LJIIIIZZ(this.G)) {
                if (this.G.getAuthor() != null) {
                    AvatarImageView avatarImageView = this.g;
                    UrlModel avatarThumb = this.G.getAuthor().getAvatarThumb();
                    int i = this.x;
                    FrescoHelper.LIZLLL(avatarImageView, avatarThumb, i, i, null);
                }
                FollowStatisticsServiceImpl.LJJI().LJI(this.G);
            } else if (this.G.getAuthor() != null) {
                AvatarImageView avatarImageView2 = this.c;
                UrlModel avatarThumb2 = this.G.getAuthor().getAvatarThumb();
                int i2 = this.x;
                FrescoHelper.LIZLLL(avatarImageView2, avatarThumb2, i2, i2, null);
            }
            if (this.T == null) {
                this.T = new AConsumerS106S0100000_19(this, 234);
            }
            this.E.LIZ(this.G.getAuthor(), this.T, this.G);
            if (this.G.getAuthor() != null) {
                this.i.setText(UserNameUtils.LIZ(this.G.getAuthor()));
                if (TextUtils.equals(u2(), "homepage_follow")) {
                    InterfaceC876020YIb interfaceC876020YIb = new InterfaceC876020YIb() { // from class: X.0Y65
                        @Override // X.InterfaceC876020YIb
                        public final boolean onClick() {
                            AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r = this.a;
                            InterfaceC868510XvS interfaceC868510XvS = abstractViewOnAttachStateChangeListenerC872800Y5r.F;
                            TextView textView = abstractViewOnAttachStateChangeListenerC872800Y5r.i;
                            View view = abstractViewOnAttachStateChangeListenerC872800Y5r.itemView;
                            Aweme aweme = abstractViewOnAttachStateChangeListenerC872800Y5r.G;
                            interfaceC868510XvS.LJIILIIL(textView, view, aweme, aweme.getAuthor());
                            return false;
                        }
                    };
                    if (this.G.getAuthor() != null) {
                        C0Z1W.LIZ().initStarBillBoardRank(this.i, this.G.getAuthor().getStarBillboardRank(), 4, u2(), interfaceC876020YIb);
                    }
                }
            }
        } else {
            this.a.setVisibility(8);
        }
        MentionTextView mentionTextView = this.j;
        Aweme aweme = this.G;
        if (aweme != null) {
            if (!aweme.isHashTag()) {
                aweme.convertChallengeToHashTag();
            }
            if (!TextUtils.isEmpty(aweme.getDesc())) {
                mentionTextView.setText(aweme.getDesc());
                mentionTextView.setVisibility(0);
                C0Z1W.LIZ().checkEmoji(mentionTextView);
                mentionTextView.setSpanSize(UIUtils.sp2px(this.B, 15.0f));
                mentionTextView.setSpanStyle(1);
                mentionTextView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView.getResources(), R.color.SDQuaternary));
                mentionTextView.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.B, R.color.__res_0x7f0601f2));
                mentionTextView.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0Y6B
                    @Override // X.InterfaceC1220540hl3
                    public final void onClick(View view, TextExtraStruct textExtraStruct) {
                        AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r = this.LIZ;
                        InterfaceC868510XvS interfaceC868510XvS = abstractViewOnAttachStateChangeListenerC872800Y5r.F;
                        if (interfaceC868510XvS != null) {
                            interfaceC868510XvS.LJIILL(view, abstractViewOnAttachStateChangeListenerC872800Y5r.itemView, abstractViewOnAttachStateChangeListenerC872800Y5r.G, textExtraStruct, null);
                        }
                    }
                });
                mentionTextView.LJJIFFI(j.LIZ(this.G), new C861070XjS(true));
                mentionTextView.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            mentionTextView.setVisibility(8);
        }
    }

    public void t2() {
        String string;
        Aweme aweme;
        TextView textView = this.k;
        Context context = this.B;
        long createTime = this.G.getCreateTime() * 1000;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(createTime);
        if (calendar.get(1) < Calendar.getInstance().get(1)) {
            SimpleDateFormat simpleDateFormat = C207520162h.LIZ;
            synchronized (simpleDateFormat) {
                string = simpleDateFormat.format(calendar.getTime());
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - createTime;
            if (jCurrentTimeMillis <= 60000) {
                string = context.getString(R.string.just_now);
            } else if (jCurrentTimeMillis <= 3600000) {
                string = context.getString(R.string.minutes_ago, Long.valueOf(jCurrentTimeMillis / 60000));
            } else if (jCurrentTimeMillis <= 86400000) {
                string = context.getString(R.string.hours_ago, Long.valueOf(jCurrentTimeMillis / 3600000));
            } else if (jCurrentTimeMillis <= 259200000) {
                string = context.getString(R.string.__res_0x7f1122b9, Long.valueOf(jCurrentTimeMillis / 86400000));
            } else {
                SimpleDateFormat simpleDateFormat2 = C207520162h.LIZLLL;
                synchronized (simpleDateFormat2) {
                    string = simpleDateFormat2.format(calendar.getTime());
                }
            }
        }
        textView.setText(string);
        if (this.A.LIZ(1)) {
            this.u.setVisibility(0);
            this.u.setEventType(this.f2502O);
            this.u.LIZ(this.G, this.I, this.f2501J, this.F);
        } else {
            this.u.setVisibility(8);
        }
        C872770Y5o c872770Y5o = this.M;
        if (c872770Y5o != null) {
            c872770Y5o.LIZLLL = this.u.getLayoutLikes();
        }
        m2();
        Aweme aweme2 = this.G;
        if (aweme2 != null && aweme2.getAuthor() != null && !TextUtils.isEmpty(this.G.getAuthor().getRelationLabel())) {
            this.d.setVisibility(0);
            this.d.setText(this.G.getAuthor().getRelationLabel());
        } else {
            this.d.setVisibility(8);
        }
        l2();
        p2();
        s2();
        LLLLIILLL();
        H2();
        G2();
        FollowUserBtn followUserBtn = this.v;
        if (followUserBtn != null && followUserBtn.getVisibility() == 0 && (aweme = this.G) != null && aweme.getAuthor() != null) {
            this.Q.LJ(this.G.getAuthor());
        }
        i2();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what == 0) {
            D2();
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void y(Aweme aweme) {
        this.M.LIZLLL(aweme);
    }

    @Override // X.InterfaceC887930Ylg
    public final void Q(int i) {
        this.u.LJ(i);
        this.L = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.K = true;
        this.S.onAttach();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.K = false;
        this.S.onDetach();
        DiggLayout diggLayout = this.e;
        if (diggLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(diggLayout);
        }
    }

    public void z2(View view) {
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocl);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_t_res_0x7f0a5f91);
        this.c = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3de_res_0x7f0abee2);
        this.e = (DiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f6p);
        this.f = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p23);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfe);
        this.g = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3z6_res_0x7f0ac27b);
        this.h = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._31x_res_0x7f0ac2c2);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_user_name);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._24a_res_0x7f0abcd2);
        this.j = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f55);
        this.f2503m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15j_res_0x7f0ab6b6);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mr4);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1y6_res_0x7f0ab5b5);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ock);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jyl);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2an_res_0x7f0ab824);
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x37);
        this.f2504t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_6_res_0x7f0abde6);
        this.u = (FollowFeedCommentLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocf);
        this.v = (FollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbj);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.otl);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1q7_res_0x7f0ab474);
        this.z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.myl);
        this.x = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705dc);
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLZ(int i, Boolean bool) {
        this.u.LIZLLL(i, bool);
        this.L = true;
    }

    public final void q2(MentionTextView mentionTextView, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        if (!aweme.isHashTag()) {
            aweme.convertChallengeToHashTag();
        }
        mentionTextView.setText(String.format("%s%s", w2(), aweme.getDesc()));
        mentionTextView.setVisibility(0);
        C0Z1W.LIZ().checkEmoji(mentionTextView);
        mentionTextView.setSpanSize(UIUtils.sp2px(this.B, 15.0f));
        mentionTextView.setSpanStyle(1);
        mentionTextView.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.B, R.color.__res_0x7f0601f2));
        mentionTextView.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0Y6A
            @Override // X.InterfaceC1220540hl3
            public final void onClick(View view, TextExtraStruct textExtraStruct) {
                AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r = this.LIZ;
                InterfaceC868510XvS interfaceC868510XvS = abstractViewOnAttachStateChangeListenerC872800Y5r.F;
                if (interfaceC868510XvS != null) {
                    interfaceC868510XvS.LJIILL(view, abstractViewOnAttachStateChangeListenerC872800Y5r.itemView, abstractViewOnAttachStateChangeListenerC872800Y5r.G, textExtraStruct, null);
                }
            }
        });
        int length = w2().length();
        ArrayList arrayList = new ArrayList();
        List listLIZ = j.LIZ(aweme);
        if (!CollectionUtils.isEmpty(listLIZ)) {
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                TextExtraStruct textExtraStructM943clone = textExtraStruct.m943clone();
                textExtraStructM943clone.setStart(textExtraStruct.getStart() + length);
                textExtraStructM943clone.setEnd(textExtraStruct.getEnd() + length);
                arrayList.add(textExtraStructM943clone);
            }
        }
        TextExtraStruct textExtraStruct2 = new TextExtraStruct();
        textExtraStruct2.setStart(0);
        textExtraStruct2.setEnd(length);
        textExtraStruct2.setType(2);
        textExtraStruct2.setUserId(aweme.getAuthorUid());
        arrayList.add(0, textExtraStruct2);
        mentionTextView.LJJIFFI(arrayList, new C861070XjS(true));
        mentionTextView.setMovementMethod(LinkMovementMethod.getInstance());
        C1699130uCy.LIZ(this.G.getForwardItem(), mentionTextView, true);
    }

    public final void h2(float f, float f2, View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = (int) UIUtils.dip2Px(this.B, f);
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(this.B, f2);
    }

    public final void I2(int i, int i2, View view) {
        int[] iArr = new int[2];
        float f = i / i2;
        int screenWidth = UIUtils.getScreenWidth(this.B);
        float fDip2Px = UIUtils.dip2Px(this.B, 16.0f);
        if (i > i2) {
            int i3 = (int) (screenWidth - (fDip2Px * 2.0f));
            iArr[0] = i3;
            iArr[1] = (int) (i3 / f);
        } else {
            int i4 = (int) (screenWidth - (fDip2Px * 2.0f));
            iArr[0] = i4;
            iArr[1] = i4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.width = iArr[0];
        marginLayoutParams.height = iArr[1];
        marginLayoutParams.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }

    public AbstractViewOnAttachStateChangeListenerC872800Y5r(FollowFeedLayout followFeedLayout, InterfaceC872300Y3t interfaceC872300Y3t, InterfaceC868510XvS interfaceC868510XvS, InterfaceC872790Y5q interfaceC872790Y5q) {
        super(followFeedLayout);
        this.A = new C0Y1C(1);
        this.C = new Rect();
        this.D = new int[2];
        this.P = true;
        this.S = new C0Y6K() { // from class: X.0Y6N
            @Override // X.C0Y6K
            public final void LIZ(Aweme aweme, String str, String str2) {
            }

            @Override // X.C0Y6K
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.C0Y6K
            public final /* synthetic */ boolean LIZJ() {
                return false;
            }

            @Override // X.C0Y6K
            public final void onAttach() {
            }

            @Override // X.C0Y6K
            public final void onDetach() {
            }

            @Override // X.C0Y6K
            public final void onPause() {
            }

            @Override // X.C0Y6K
            public final void onResume() {
            }
        };
        this.U = false;
        ATListenerS627S0100000_21 aTListenerS627S0100000_21 = new ATListenerS627S0100000_21(this, 8);
        this.N = interfaceC872300Y3t;
        Context context = interfaceC872300Y3t.getContext();
        this.B = context;
        this.F = interfaceC868510XvS;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseForwardViewHolder_<init>_mHandler");
        this.H = weakHandler;
        x2(followFeedLayout);
        new BaseForwardViewHolder_ViewBinding(this, followFeedLayout);
        z2(followFeedLayout);
        followFeedLayout.setOnAttachStateChangeListener(this);
        F2();
        this.M = new C872770Y5o(context, this.l, this.f2503m, interfaceC872790Y5q, A2());
        LongPressLayout longPressLayout = this.f;
        if (longPressLayout != null) {
            longPressLayout.setTapListener(aTListenerS627S0100000_21);
            this.f.setDisabilityOnClickListener(new ACListenerS58S0100000_21(this, 104));
        }
        this.Q = new C19442610vF((InterfaceC1382030lxW) this.v, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0Y6I
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return this.LIZ.u2();
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                InterfaceC868510XvS interfaceC868510XvS2 = this.LIZ.F;
                if (interfaceC868510XvS2 != null) {
                    interfaceC868510XvS2.LIZJ();
                }
            }
        }, false);
        this.R = WidgetManager.of((FragmentActivity) context, this.itemView);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    @Override // X.InterfaceC887930Ylg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(com.ss.android.ugc.aweme.feed.model.AwemeStatus r7, com.ss.android.ugc.aweme.base.model.UrlModel r8, int r9, int r10) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r1 = r0.getStatus()
            int r0 = r7.getPrivateStatus()
            r1.setPrivateStatus(r0)
        L15:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            r0.setLabelPrivate(r8)
            r2 = 1
            r4 = 11
            r3 = 14
            if (r8 == 0) goto Lc1
            com.ss.android.ugc.aweme.feed.model.AwemeLabelModel r1 = new com.ss.android.ugc.aweme.feed.model.AwemeLabelModel
            r1.<init>()
            if (r9 != r3) goto Lb5
            r1.setLabelType(r3)
        L2b:
            r1.setUrlModels(r8)
        L2e:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.G
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r5.videoLabels
            if (r0 != 0) goto L3b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.videoLabels = r0
        L3b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            if (r0 == 0) goto L51
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            int r0 = r0.size()
            r5 = 0
            if (r0 != 0) goto L65
            if (r1 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            r0.add(r5, r1)
        L51:
            if (r8 == 0) goto L5d
            java.util.List r0 = r8.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L64
        L5d:
            android.widget.TextView r1 = r6.y
            r0 = 8
            r1.setVisibility(r0)
        L64:
            return
        L65:
            if (r1 == 0) goto L95
            r5 = 0
        L68:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            int r0 = r0.size()
            if (r5 >= r0) goto L51
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            java.lang.Object r0 = r0.get(r5)
            com.ss.android.ugc.aweme.feed.model.AwemeLabelModel r0 = (com.ss.android.ugc.aweme.feed.model.AwemeLabelModel) r0
            if (r0 == 0) goto L8b
            int r0 = r0.getLabelType()
            r1.getLabelType()
            if (r0 == r2) goto L8b
            if (r0 == r4) goto L8b
            if (r0 != r3) goto L92
        L8b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            r0.set(r5, r1)
        L92:
            int r5 = r5 + 1
            goto L68
        L95:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.G
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            java.util.Iterator r1 = r0.iterator()
        L9d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.AwemeLabelModel r0 = (com.ss.android.ugc.aweme.feed.model.AwemeLabelModel) r0
            if (r10 != r2) goto L9d
            int r0 = r0.getLabelType()
            if (r0 != r2) goto L9d
            r1.remove()
            goto L9d
        Lb5:
            if (r9 != r4) goto Lbc
            r1.setLabelType(r4)
            goto L2b
        Lbc:
            r1.setLabelType(r2)
            goto L2b
        Lc1:
            r1 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnAttachStateChangeListenerC872800Y5r.p1(com.ss.android.ugc.aweme.feed.model.AwemeStatus, com.ss.android.ugc.aweme.base.model.UrlModel, int, int):void");
    }

    public void j2(Aweme aweme, List<Comment> list, List<User> list2, String str, String str2) {
        if (aweme == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f2502O = str;
        this.G = aweme;
        this.I = list;
        this.f2501J = list2;
        this.S.LIZ(aweme, str, str2);
        t2();
        this.L = false;
    }
}
