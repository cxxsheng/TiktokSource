package X;

import Y.ARunnableS357S0100000_21;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.BaseMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.adapter.SearchUserViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardForSpot;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.widget.AvatarImageWithVerifyAndLive2;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.BlueVBrandInfo;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0YII, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YII extends AbsSearchViewHolder implements View.OnClickListener {
    public static final /* synthetic */ int y = 0;
    public C0YU2 h;
    public AvatarImageWithVerifyAndLive2 i;
    public LiveCircleView j;
    public FollowUserBtn k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2575m;
    public TextView n;
    public TextView o;
    public FrameLayout p;
    public User q;
    public SearchUser r;
    public SearchAdData s;

    /* renamed from: t, reason: collision with root package name */
    public final C0YIW f2576t;
    public final C19442610vF u;
    public final C0YIJ v;
    public boolean w;
    public Object x;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final View getView() {
        return this.itemView;
    }

    public final String u2() {
        LJJJIL();
        if (LJJJIL().LIZ) {
            return "general_search";
        }
        return "search_result";
    }

    public final boolean w2() {
        SearchAdData searchAdData = this.s;
        if (searchAdData != null) {
            int i = searchAdData.adStyleType;
            if (i == 3 || i == 4 || i == 13) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String t2() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", LJJJIL().LJIIL);
            jSONObject.put("search_result_id", this.q.getUid());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sea347", "buseap", "java/lang/Exception", ProfileManager.VERSION);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public final SpannableString v2() {
        if (!TextUtils.isEmpty(UserNameUtils.LIZLLL(this.q))) {
            return C1345890l1E.LIZLLL(this.i.getContext(), 0, this.r.getRemarkPosition(), UserNameUtils.LIZLLL(this.q));
        }
        return C1345890l1E.LIZLLL(this.i.getContext(), 0, this.r.getPosition(), this.q.getNickname());
    }

    public final void x2(String str) {
        String str2;
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJZ(C0Y95.LIZ(this.r));
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str);
        searchResultClickMobEventLIZIZ.LJLI(this.r.getUser().getUid());
        if (this.r.isAladdin()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        searchResultClickMobEventLIZIZ.LJLLI(str2);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(this.r.rank));
        searchResultClickMobEventLIZIZ.post();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        User user;
        String str;
        ViewEventTracker.onViewClick(view);
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (w2()) {
            FeedRawAdLogServiceImpl.LJLLI().LJJLIIIJJIZ(getContext(), String.valueOf(this.s.id), this.s.logExtra);
        }
        if (view.getId() == R.id.iv_avatar) {
            C20645015jh c20645015jhLLL = LiveOuterService.LLLLLLIL().LLL();
            User user2 = this.q;
            c20645015jhLLL.getClass();
            if (Live.showLive(user2)) {
                Bundle bundle = new Bundle();
                bundle.putString("search_id", LJJJIL().LJIIL);
                bundle.putString("search_params", t2());
                if (TextUtils.equals("general_search", u2())) {
                    str = "general";
                } else if (TextUtils.equals("search_result", u2())) {
                    str = "user";
                } else {
                    str = "";
                }
                bundle.putString("search_type", str);
                C0YGW.LIZ(getContext(), this.q, u2(), bundle);
                x2("click_into_live");
                return;
            }
        }
        C0YIW c0yiw = this.f2576t;
        if (c0yiw == null || (user = this.q) == null) {
            return;
        }
        c0yiw.LIZIZ(getAdapterPosition(), user);
        x2("click_info");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [T, android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0YIT] */
    public final void s2(SearchUser searchUser) throws Resources.NotFoundException {
        String uniqueId;
        SpannableString spannableStringLIZLLL;
        String string;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        UserVerify userVerify;
        String str;
        int i;
        int i2;
        C0YIS c0y97;
        C0YIS c0yis;
        View view;
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<MixStruct> mixStructList;
        FrameLayout frameLayout;
        final BlueVBrandInfo blueVBrandInfo;
        String string2;
        String uniqueId2;
        if (searchUser != null && searchUser.getUser() != null) {
            this.r = searchUser;
            this.q = searchUser.getUser();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (C10W6.LJJIIJ(this.q)) {
                if (TextUtils.isEmpty(this.q.getUniqueId())) {
                    uniqueId2 = this.q.getShortId();
                } else {
                    uniqueId2 = this.q.getUniqueId();
                }
                spannableStringBuilder.append((CharSequence) C1345890l1E.LIZLLL(this.itemView.getContext(), 0, this.r.getUniqidPosition(), uniqueId2));
            } else {
                spannableStringBuilder.append((CharSequence) v2());
            }
            this.l.setText(spannableStringBuilder);
            C0YIY.LIZ(this.l, this.q.getStarBillboardRank(), 4, u2(), new InterfaceC876020YIb() { // from class: X.0YIM
                @Override // X.InterfaceC876020YIb
                public final boolean onClick() {
                    User user;
                    C0YII c0yii = this.a;
                    C0YIW c0yiw = c0yii.f2576t;
                    if (c0yiw != null && (user = c0yii.q) != null) {
                        c0yiw.LIZIZ(c0yii.getAdapterPosition(), user);
                        c0yii.x2("click_info");
                        return true;
                    }
                    return true;
                }
            }, new InterfaceC876020YIb() { // from class: X.0YIT
                @Override // X.InterfaceC876020YIb
                public final boolean onClick() {
                    this.a.x2("click_star_board");
                    return true;
                }
            });
            SearchAdData searchAdData = this.s;
            if (searchAdData != null && (blueVBrandInfo = searchAdData.brandInfo) != null) {
                final TextView textView2 = this.l;
                Intrinsics.checkNotNullParameter(textView2, "textView");
                if (blueVBrandInfo.getRank() > 0 && blueVBrandInfo.getRank() <= 30) {
                    CharSequence text = textView2.getText();
                    if (text == null || (string2 = text.toString()) == null) {
                        string2 = "";
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(string2);
                    sb.append(" T");
                    objectRef.element = new SpannableStringBuilder(StringBuilderCache.release(sb));
                    C2268608nx c2268608nx = new C2268608nx(blueVBrandInfo.getRank(), blueVBrandInfo.getTagName(), 0);
                    c2268608nx.k = true;
                    c2268608nx.j = UnitUtils.dp2px(10.0d);
                    int length = string2.length() + 1;
                    int length2 = string2.length() + 2;
                    ((SpannableStringBuilder) objectRef.element).setSpan(c2268608nx, length, length2, 33);
                    ((SpannableStringBuilder) objectRef.element).setSpan(new ClickableSpan() { // from class: X.0YSB
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            String cache = SharePrefCache.inst().getBrandScheme().getCache();
                            Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
                            C029F c029fLIZ = C029G.LIZ(cache);
                            c029fLIZ.LIZ("brand_category_id", String.valueOf(blueVBrandInfo.getCategoryId()));
                            String string3 = c029fLIZ.LIZIZ().toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            if (TextUtils.isEmpty(string3)) {
                                return;
                            }
                            C2249061Cth.LIZLLL();
                            C2249061Cth.LJFF.LJIIIZ(string3);
                        }
                    }, length, length2, 33);
                    textView2.setMovementMethod(new BaseMovementMethod() { // from class: X.0hVK
                        @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                        public final boolean canSelectArbitrarily() {
                            return false;
                        }

                        @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                        public final void initialize(TextView widget, Spannable text2) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(text2, "text");
                            Selection.removeSelection(text2);
                        }

                        @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                        public final boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(buffer, "buffer");
                            Intrinsics.checkNotNullParameter(event, "event");
                            int actionMasked = event.getActionMasked();
                            if (actionMasked == 0 || actionMasked == 1) {
                                int x = (int) event.getX();
                                int y2 = (int) event.getY();
                                int totalPaddingLeft = x - widget.getTotalPaddingLeft();
                                int totalPaddingTop = y2 - widget.getTotalPaddingTop();
                                int scrollX = totalPaddingLeft + widget.getScrollX();
                                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(widget);
                                Layout layout = widget.getLayout();
                                if (layout != null) {
                                    int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
                                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    Intrinsics.checkNotNull(clickableSpanArr);
                                    if (clickableSpanArr.length == 0) {
                                        Selection.removeSelection(buffer);
                                        return false;
                                    }
                                    if (actionMasked == 1) {
                                        clickableSpanArr[0].onClick(widget);
                                        return true;
                                    }
                                    Selection.setSelection(buffer, buffer.getSpanStart(clickableSpanArr[0]), buffer.getSpanEnd(clickableSpanArr[0]));
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    textView2.setClickable(false);
                    textView2.setLongClickable(false);
                    float textSize = textView2.getTextSize();
                    final int size = c2268608nx.getSize(textView2.getPaint(), (CharSequence) objectRef.element, ((SpannableStringBuilder) r11).length() - 1, ((SpannableStringBuilder) objectRef.element).length(), textView2.getPaint().getFontMetricsInt());
                    textView2.getPaint().setTextSize(textSize);
                    TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.08cn
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r1v0, types: [T, android.text.SpannableStringBuilder, java.lang.Object] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Ref.ObjectRef<SpannableStringBuilder> objectRef2 = objectRef;
                            ?? LIZ = C2199508co.LIZ(objectRef2.element, textView2.getPaint(), textView2.getMeasuredWidth(), textView2.getMaxLines(), 1, size);
                            Intrinsics.checkNotNullExpressionValue(LIZ, "ellipsizeText2ExceptWidth(...)");
                            objectRef2.element = LIZ;
                            textView2.setText(objectRef.element);
                            textView2.requestLayout();
                        }
                    });
                }
            }
            this.f2575m.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = null;
            this.f2575m.setCompoundDrawables(null, null, null, null);
            this.f2575m.setCompoundDrawablePadding(0);
            this.f2575m.setText(this.itemView.getContext().getString(R.string.__res_0x7f112f04, C865630Xqo.LIZ(this.q.getFollowerCount())));
            if (!TextUtils.isEmpty(this.q.getCustomVerify())) {
                string = this.q.getCustomVerify();
            } else if (!TextUtils.isEmpty(this.q.getEnterpriseVerifyReason())) {
                string = this.q.getEnterpriseVerifyReason();
            } else {
                if (C10W6.LJJIIJ(this.q)) {
                    spannableStringLIZLLL = v2();
                } else {
                    if (TextUtils.isEmpty(this.q.getUniqueId())) {
                        uniqueId = this.q.getShortId();
                    } else {
                        uniqueId = this.q.getUniqueId();
                    }
                    String string3 = this.itemView.getContext().getResources().getString(R.string.__res_0x7f110ac3);
                    int iIndexOf = string3.indexOf("%1");
                    if (iIndexOf == -1) {
                        iIndexOf = 0;
                    }
                    spannableStringLIZLLL = C1345890l1E.LIZLLL(this.itemView.getContext(), iIndexOf, this.r.getUniqidPosition(), String.format(string3, uniqueId));
                }
                string = spannableStringLIZLLL.toString();
            }
            this.n.setText(string);
            SearchUser searchUser2 = this.r;
            if (searchUser2 != null && searchUser2.cardType() != 0 && this.r.rank == 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextSecondary);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198);
            }
            this.f2575m.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            this.n.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(this.q);
            int i3 = 8;
            if (TextUtils.isEmpty(strLJJIIJ)) {
                this.o.setVisibility(8);
            } else {
                Drawable drawable = this.o.getContext().getResources().getDrawable(R.drawable.__res_0x7f0856f3);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                drawable.setAlpha(128);
                if (this.n.getVisibility() != 0) {
                    this.o.setVisibility(8);
                    this.n.setVisibility(0);
                    this.n.setCompoundDrawablePadding(UnitUtils.dp2px(2.0d));
                    this.n.setCompoundDrawables(drawable, null, null, null);
                    this.n.setText(strLJJIIJ);
                } else {
                    this.o.setVisibility(0);
                    this.o.setCompoundDrawablePadding(UnitUtils.dp2px(2.0d));
                    this.o.setCompoundDrawables(drawable, null, null, null);
                    this.o.setText(strLJJIIJ);
                }
            }
            User user = this.q;
            if (user != null) {
                userVerify = new UserVerify(user.getAvatarThumb(), this.q.getCustomVerify(), this.q.getEnterpriseVerifyReason(), Integer.valueOf(this.q.getVerificationType()), this.q.getWeiboVerify(), this.q.getAccountCertInfoStruct());
            } else {
                userVerify = null;
            }
            this.i.setUserData(userVerify);
            User user2 = this.q;
            if (this.h == null) {
                FrameLayout animationWrapperView = this.i.getAnimationWrapperView();
                if (animationWrapperView == null) {
                    frameLayout = this.i;
                    animationWrapperView = this.i;
                } else {
                    frameLayout = animationWrapperView;
                }
                this.h = new C0YU2(true, frameLayout, animationWrapperView, this.j);
            }
            if (user2 != null) {
                this.h.LIZ(user2, null, null);
                LiveOuterService.LLLLLLIL().LLL().getClass();
                if (Live.showLive(user2)) {
                    getAdapterPosition();
                    if (C860360XiJ.LIZ) {
                        LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user2);
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy c921650Zyy = C921650Zyy.LIZ;
                        liveLogParamLJI.LIZJ("enter_from", LJJJIL().LJII);
                        String enterFromMerge = u2();
                        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                        liveLogParamLJI.LIZ = enterFromMerge;
                        liveLogParamLJI.LIZJ("search_keyword", LJJJIL().LJFF);
                        liveLogParamLJI.LIZIZ = "others_photo";
                        liveLogParamLJI.LIZJ("anchor_id", user2.getUid());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(user2.roomId);
                        sb2.append("");
                        liveLogParamLJI.LIZJ("room_id", StringBuilderCache.release(sb2));
                        liveLogParamLJI.LIZJ("account_type", "click");
                        liveLogParamLJI.LJ = "click";
                        liveLogParamLJI.LIZJ("search_id", LJJJIL().LJIIL);
                        liveLogParamLJI.LIZJ("search_type", LJJJIL().LIZLLL);
                        liveLogParamLJI.LIZJ("request_id", user2.getRequestId());
                        liveLogParamLJI.LIZJ("search_params", t2());
                        c921650Zyy.LIZJ(liveLogParamLJI);
                    } else {
                        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
                        livesdkLiveShowMobEvent.LJJIJIIJI(LJJJIL().LJII);
                        livesdkLiveShowMobEvent.LJLJLJ(u2());
                        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
                        livesdkLiveShowMobEvent.LJJJLZIJ("others_photo");
                        livesdkLiveShowMobEvent.LJJJJIZL(user2.getUid());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(user2.roomId);
                        sb3.append("");
                        livesdkLiveShowMobEvent.LJLJLLL(StringBuilderCache.release(sb3));
                        livesdkLiveShowMobEvent.LJLJL();
                        livesdkLiveShowMobEvent.LJJJJI("click");
                        livesdkLiveShowMobEvent.LJLL((Room) ModelXCastToKt.getFlexOriginInstance(user2.getRoom()));
                        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
                        livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
                        livesdkLiveShowMobEvent.LJJJI(user2.getRequestId());
                        livesdkLiveShowMobEvent.LJJZZIII(t2());
                        livesdkLiveShowMobEvent.post();
                    }
                    this.i.LJII(true);
                } else {
                    this.j.setVisibility(8);
                    this.i.LJII(false);
                }
            }
            if (C10W6.LJIIIZ()) {
                this.k.setVisibility(8);
            } else {
                this.u.LJ(this.q);
            }
            if (searchUser.cardType() != 0) {
                C0YIJ c0yij = this.v;
                SearchAdData searchAdData2 = this.s;
                ItemMobParam itemMobParam = LJJJIL();
                c0yij.getClass();
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                if (searchUser.cardType() != 0) {
                    c0yij.LJIIL = searchUser;
                    c0yij.LJIILIIL = searchAdData2;
                    c0yij.LJIILJJIL = itemMobParam;
                    if (searchUser.getHotSpot() == null) {
                        View view2 = c0yij.LJ;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    } else {
                        if (c0yij.LJ == null) {
                            c0yij.LIZLLL.setLayoutResource(R.layout.__res_0x7f0d30d5);
                            c0yij.LIZLLL.setLayoutInflater(new C1167820gO1(c0yij.LIZ.getContext()));
                            c0yij.LJ = c0yij.LIZLLL.inflate();
                        }
                        View view3 = c0yij.LJ;
                        if (view3 != null) {
                            if (c0yij.LJFF == null) {
                                c0yij.LJFF = new SearchAwemeCardForSpot(new C885400Yhb(view3), true);
                            }
                            view3.setVisibility(0);
                            SearchAwemeCardForSpot searchAwemeCardForSpot = c0yij.LJFF;
                            if (searchAwemeCardForSpot != null) {
                                searchAwemeCardForSpot.H0(c0yij.LJIIL, c0yij.LJIILIIL, c0yij.LJIILJJIL);
                            }
                        }
                    }
                    SearchUser searchUser3 = c0yij.LJIIL;
                    if (searchUser3 != null && searchUser3.cardType() == 0) {
                        UIUtils.setViewVisibility(c0yij.LJIIIIZZ, 8);
                    } else {
                        ViewStub viewStub = c0yij.LIZIZ;
                        if (viewStub == null && c0yij.LJIIIIZZ == null) {
                            throw new RuntimeException("CardViewStub and CardContainer must have one");
                        }
                        if (c0yij.LJIIIIZZ == null && viewStub != null) {
                            viewStub.setLayoutResource(R.layout.__res_0x7f0d30d5);
                            viewStub.setLayoutInflater(new C1167820gO1(c0yij.LIZ.getContext()));
                            c0yij.LJIIIIZZ = viewStub.inflate();
                        }
                        if (c0yij.LJIIIZ == null && (view = c0yij.LJIIIIZZ) != null) {
                            c0yij.LJIIIZ = new C885400Yhb(view);
                        }
                        SearchUser searchUser4 = c0yij.LJIIL;
                        if (searchUser4 != null) {
                            C0YIS c0yis2 = c0yij.LJIIJ;
                            if (c0yis2 != null && c0yis2.LLLIIIL(searchUser4)) {
                                c0yis = c0yij.LJIIJ;
                            } else {
                                int iCardType = searchUser4.cardType();
                                C0YIS c0yis3 = c0yij.LJIIJJI.get(iCardType);
                                c0yij.LJIIJ = c0yis3;
                                if (c0yis3 != null && c0yis3.LLLIIIL(searchUser4)) {
                                    c0yis = c0yij.LJIIJ;
                                } else {
                                    C885400Yhb c885400Yhb = c0yij.LJIIIZ;
                                    if (searchUser4.cardType() == 1) {
                                        c0y97 = new C0Y94(c885400Yhb);
                                    } else if (searchUser4.cardType() == 2) {
                                        c0y97 = new C0Y96(c885400Yhb);
                                    } else if (searchUser4.cardType() == 3) {
                                        c0y97 = new C0Y97(c885400Yhb);
                                    } else {
                                        c0y97 = null;
                                    }
                                    c0yij.LJIIJ = c0y97;
                                    c0yij.LJIIJJI.put(iCardType, c0y97);
                                    c0yis = c0yij.LJIIJ;
                                }
                            }
                            if (c0yis != null) {
                                UIUtils.setViewVisibility(c0yij.LJIIIIZZ, 0);
                                c0yis.H0(searchUser4, c0yij.LJIILIIL, c0yij.LJIILJJIL);
                            }
                        }
                    }
                    SearchUser searchUser5 = c0yij.LJIIL;
                    if (searchUser5 != null && (mixStructList = searchUser5.getMixStructList()) != null && !mixStructList.isEmpty()) {
                        if (c0yij.LJI == null) {
                            c0yij.LIZJ.setLayoutResource(R.layout.__res_0x7f0d3138);
                            c0yij.LIZJ.setLayoutInflater(new C1167820gO1(c0yij.LIZ.getContext()));
                            c0yij.LJI = c0yij.LIZJ.inflate();
                        }
                        View view4 = c0yij.LJI;
                        if (view4 != null) {
                            if (c0yij.LJII == null) {
                                int i4 = C872720Y5j.b;
                                SearchUser searchUser6 = c0yij.LJIIL;
                                Intrinsics.checkNotNull(searchUser6);
                                Intrinsics.checkNotNullParameter(searchUser6, "searchUser");
                                c0yij.LJII = new C872720Y5j(view4, searchUser6);
                            }
                            view4.setVisibility(0);
                            C872720Y5j c872720Y5j = c0yij.LJII;
                            if (c872720Y5j != null) {
                                c872720Y5j.H0(c0yij.LJIIL, c0yij.LJIILIIL, c0yij.LJIILJJIL);
                            }
                        }
                    } else {
                        UIUtils.setViewVisibility(c0yij.LJI, 8);
                    }
                    View view5 = c0yij.LJIIIIZZ;
                    if (view5 != null) {
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.xkg);
                    } else {
                        textView = null;
                    }
                    c0yij.getClass();
                    if (textView != null) {
                        if (c0yij.LJIILIIL != null) {
                            i3 = 0;
                        }
                        textView.setVisibility(i3);
                        textView.setText(R.string.__res_0x7f117248);
                        textView.getLayoutParams().height = -2;
                        textView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(textView.getContext(), 4.0f));
                    }
                    if (c0yij.LJIILIIL != null) {
                        View view6 = c0yij.LJIIIIZZ;
                        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.wy__res_0x7f0a9619)) != null) {
                            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        }
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f);
                        }
                    }
                }
            } else {
                C0YIJ c0yij2 = this.v;
                ViewUtils.LJIILJJIL(false, c0yij2.LJIIIIZZ, c0yij2.LJI, c0yij2.LJ);
            }
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
            searchResultShowMobEventLIZJ.LJZ(C0Y95.LIZ(this.r));
            searchResultShowMobEventLIZJ.LJLI(this.r.getUser().getUid());
            if (this.r.isAladdin()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            searchResultShowMobEventLIZJ.LJLLI(str);
            searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(this.r.rank));
            searchResultShowMobEventLIZJ.post();
            int i5 = 24;
            if (w2()) {
                if (this.r.cardType() != 0) {
                    i = 20;
                } else {
                    i = 24;
                }
            } else {
                i = 12;
            }
            if (!w2() || ((i2 = this.s.adStyleType) != 3 && i2 != 13)) {
                i5 = 12;
            }
            if (this.p.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
                layoutParams2.topMargin = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(getContext(), i5);
                layoutParams2.bottomMargin = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(getContext(), i);
            }
        }
    }

    public C0YII(final View view, C0YIW c0yiw) {
        super(view);
        this.w = false;
        new SearchUserViewHolder_ViewBinding(this, view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        this.i.setRequestImgSize(C10K4.LIZ(101));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        this.f2576t = c0yiw;
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) this.k, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0YIQ
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 14;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "search_result";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                return "click_follow";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                this.LIZ.f2576t.LIZLLL(user);
            }
        }, false);
        this.u = c19442610vF;
        c19442610vF.h = new C0BEF() { // from class: X.0YIV
            @Override // X.C0BEF
            public final void onClick(View view2) {
                this.LIZ.w = true;
            }
        };
        c19442610vF.k = new InterfaceC19443610vP() { // from class: X.0YIU
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i) {
                int i2 = C0YII.y;
                return false;
            }
        };
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.0YIL
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                if (this.LIZIZ.w) {
                    C19512111Fk.LIZIZ.showRemindUserCompleteProfileDialogAfterFollow(view.getContext(), this.LIZIZ.u2(), "follow", this.LIZIZ.q, followStatus.getFollowStatus());
                    this.LIZIZ.w = false;
                }
            }
        };
        c19442610vF.g = new InterfaceC880290YYm() { // from class: X.0YIP
            @Override // X.InterfaceC880290YYm
            public final void LIZ() {
                String str;
                C0YII c0yii = this.LIZ;
                if (c0yii.q.getFollowStatus() == 0) {
                    str = "click_follow_button";
                } else {
                    str = "click_cancel_follow";
                }
                c0yii.x2(str);
            }
        };
        this.v = new C0YIJ(view);
        SearchViewCheckShowService.LJI().LIZLLL(view, new ARunnableS357S0100000_21(this, 0));
    }
}
