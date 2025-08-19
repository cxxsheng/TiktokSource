package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.views.RelationLabelTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1CiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class ViewOnClickListenerC2242151CiY extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {
    public final View a;
    public BaseNotice b;
    public Map<String, BaseNotice> c;
    public InterfaceC2240651Cg8 d;
    public String e;
    public final HashMap<String, String> f;
    public boolean g;
    public InterfaceC2242241Cih h;
    public Boolean i;
    public C2241631Chi j;

    public static boolean C2(int i) {
        return i == 5 || i == 6 || i == 7 || i == 8;
    }

    public static boolean k2(int i) {
        return i == 5 || i == 6;
    }

    public INoticeMobParams p2() {
        return null;
    }

    public boolean x2() {
        return this instanceof FansHolder;
    }

    public final boolean s2() {
        BaseNotice baseNotice = this.b;
        if (baseNotice == null || baseNotice.getVcdAuthStatus() != 1) {
            return false;
        }
        return true;
    }

    public final boolean z2() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(this.a.getContext(), R.string.network_unavailable).show();
            return true;
        }
        return false;
    }

    public final boolean r2() {
        Collection<Object> collectionValues;
        BaseNotice baseNotice = this.b;
        if (baseNotice == null) {
            return false;
        }
        if (baseNotice.disableInfo != null) {
            Map<String, Object> map = baseNotice.disableKeysMap;
            if (map == null || (collectionValues = map.values()) == null || !collectionValues.contains(1) || s2()) {
                return false;
            }
        } else if ((!baseNotice.itemDisable && !baseNotice.noticeDisable) || s2()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC2242151CiY(View mItemView) {
        super(mItemView);
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        this.a = mItemView;
        this.f = new HashMap<>();
        if (x2()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(mItemView, this);
        }
    }

    public final void F2(View view) {
        if (view != null) {
            view.setBackground(SkinResourceManager.INSTANCE.getDotBackground(view.getContext(), R.drawable.__res_0x7f0808e6));
        }
    }

    public static C2242211Cie q2(List list) {
        C2242211Cie c2242211Cie = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2242211Cie c2242211Cie2 = (C2242211Cie) it.next();
                if (c2242211Cie2.LJ() != 17 && c2242211Cie2.LJ() != 18 && c2242211Cie2.LJ() != 19) {
                    c2242211Cie = c2242211Cie2;
                }
            }
        }
        return c2242211Cie;
    }

    public static String w2(String str) {
        String strGroup = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d+\\d$").matcher(str);
            if (!matcher.find()) {
                return null;
            }
            strGroup = matcher.group();
            return strGroup;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.vie.bas207", "mataid", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return strGroup;
        }
    }

    public void A2(boolean z) {
        BaseNotice baseNotice;
        String nid;
        BaseNotice baseNotice2;
        if (z && this.c != null && (baseNotice = this.b) != null && (nid = baseNotice.getNid()) != null) {
            Map<String, BaseNotice> map = this.c;
            if (map != null) {
                map.put(nid, this.b);
            }
            BaseNotice baseNotice3 = this.b;
            if ((baseNotice3 == null || baseNotice3.getLastReadTime() <= 0) && (baseNotice2 = this.b) != null) {
                baseNotice2.setLastReadTime(System.currentTimeMillis() / 1000);
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View v) {
        C2240441Cfn c2240441Cfn;
        Intrinsics.checkNotNullParameter(v, "v");
        if (s2()) {
            return true;
        }
        BaseNotice baseNotice = this.b;
        if (baseNotice != null && (c2240441Cfn = baseNotice.disableInfo) != null && c2240441Cfn.LIZJ()) {
            return false;
        }
        int layoutPosition = getLayoutPosition();
        InterfaceC2240651Cg8 interfaceC2240651Cg8 = this.d;
        if (interfaceC2240651Cg8 != null && layoutPosition > -1) {
            interfaceC2240651Cg8.LIZ(layoutPosition, v, p2());
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        C14GB c14gbLIZ;
        InterfaceC2242241Cih interfaceC2242241Cih;
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() != R.id.u_o_res_0x7f0a8bbf && v.getId() != R.id.vab && v.getId() != R.id.scn && (interfaceC2242241Cih = this.h) != null) {
            interfaceC2242241Cih.LIZIZ();
        }
        A2(true);
        int id = v.getId();
        if ((id == R.id.sef || id == R.id.sev || id == R.id.seb || id == R.id.iv_avatar) && (c14gbLIZ = C2240821CgP.LIZ(this.b)) != null && !TextUtils.isEmpty(c14gbLIZ.getLabelTracking())) {
            String labelTracking = c14gbLIZ.getLabelTracking();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            eventMapBuilderNewBuilder.appendParam("label_type", labelTracking);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("label_msg_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "sendLabelMsgClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static String o2(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        String str2 = "";
        if (curUserId == null) {
            curUserId = "";
        }
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (curSecUserId != null) {
            str2 = curSecUserId;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        String strLIZIZ = UserNameUtils.LIZIZ(curUser, "");
        UrlBuilder urlBuilder = new UrlBuilder(str);
        urlBuilder.addParam("anchor_id", curUserId);
        urlBuilder.addParam("sec_anchor_id", str2);
        urlBuilder.addParam("nickname", strLIZIZ);
        urlBuilder.addParam("request_page", "message");
        String strBuild = urlBuilder.build();
        UrlBuilder urlBuilder2 = new UrlBuilder("sslocal://webcast_webview");
        urlBuilder2.addParam("url", strBuild);
        urlBuilder2.addParam("landscape_custom_gravity", ProfileManager.VERSION);
        urlBuilder2.addParam("hide_nav_bar", ProfileManager.VERSION);
        urlBuilder2.addParam("type", "popup");
        urlBuilder2.addParam("gravity", "bottom");
        urlBuilder2.addParam("height", "568");
        urlBuilder2.addParam("mask_alpha", "0.34");
        String strBuild2 = urlBuilder2.build();
        Intrinsics.checkNotNullExpressionValue(strBuild2, "build(...)");
        return strBuild2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean D2(com.ss.android.ugc.aweme.feed.model.Aweme r5, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r6) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC2242151CiY.D2(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice):boolean");
    }

    public static void i2(DmtTextView dmtTextView, RelationLabelTextView relationLabelTextView, MultiLabelView multiLabelView) {
        if (multiLabelView != null) {
            multiLabelView.setAllIconVisibility(8);
        }
        if (relationLabelTextView != null) {
            relationLabelTextView.setVisibility(8);
        }
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
            dmtTextView.setText("通讯录朋友");
        }
    }

    public final void m2(FragmentActivity fragmentActivity, User user, Bundle bundle) {
        Intrinsics.checkNotNullParameter(user, "user");
        l2(fragmentActivity, bundle, user.getUid(), user.getSecUid());
    }

    public void h2(BaseNotice baseNotice, boolean z, INoticeMobParams iNoticeMobParams) {
        C2242211Cie c2242211CieQ2;
        C2242211Cie c2242211CieQ22;
        C2242211Cie c2242211CieQ23;
        C2242211Cie c2242211CieQ24;
        AtMe atMe = baseNotice.getAtMe();
        if (atMe != null && (c2242211CieQ24 = q2(atMe.getLabelList())) != null) {
            atMe.setLabelType(c2242211CieQ24.LJ());
            atMe.setLabelText(c2242211CieQ24.LIZJ());
            atMe.setLabelTracking(c2242211CieQ24.LIZLLL());
        }
        DiggNotice diggNotice = baseNotice.getDiggNotice();
        if (diggNotice != null && (c2242211CieQ23 = q2(diggNotice.getLabelList())) != null) {
            diggNotice.setLabelType(c2242211CieQ23.LJ());
            diggNotice.setLabelText(c2242211CieQ23.LIZJ());
            diggNotice.setLabelTracking(c2242211CieQ23.LIZLLL());
        }
        CommentNotice commentNotice = baseNotice.getCommentNotice();
        if (commentNotice != null && (c2242211CieQ22 = q2(commentNotice.getLabelList())) != null) {
            commentNotice.setLabelType(c2242211CieQ22.LJ());
            commentNotice.setLabelText(c2242211CieQ22.LIZJ());
            commentNotice.setLabelTracking(c2242211CieQ22.LIZLLL());
        }
        VoteNotice voteNotice = baseNotice.getVoteNotice();
        if (voteNotice != null && (c2242211CieQ2 = q2(voteNotice.LIZIZ())) != null) {
            voteNotice.k = c2242211CieQ2.LIZLLL();
            voteNotice.l = c2242211CieQ2.LJ();
        }
        this.b = baseNotice;
        C14GB c14gbLIZ = C2240821CgP.LIZ(baseNotice);
        if (c14gbLIZ != null) {
            if (c14gbLIZ.getLabelType() != 6 && c14gbLIZ.getLabelType() != 5) {
                if (c14gbLIZ.getLabelType() != 2 && c14gbLIZ.getLabelType() != 8) {
                    if (!TextUtils.isEmpty(c14gbLIZ.getLabelTracking())) {
                        C2242281Cil.LJII(c14gbLIZ.getLabelTracking());
                    } else if (c14gbLIZ.getLabelType() == 3) {
                        C2242281Cil.LJII("fans");
                    }
                } else {
                    User user = c14gbLIZ.getUser();
                    if (user != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("label_tag", "identity_tag");
                        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
                        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                        eventMapBuilderNewBuilder.appendParam("label_type", "friend");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "showFriendLabelMob", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", ProfileManager.VERSION);
                    }
                }
            } else {
                User user2 = c14gbLIZ.getUser();
                if (user2 != null) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("label_tag", "relation_tag");
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "message");
                    eventMapBuilderNewBuilder2.appendParam("to_user_id", user2.getUid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "showRelationLabelMob", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", ProfileManager.VERSION);
                }
            }
        }
        BaseNotice baseNotice2 = this.b;
        if (baseNotice2 != null) {
            this.f.put("account_type", C2241731Chs.LJ(baseNotice2));
        }
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZLLL(baseNotice);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(androidx.fragment.app.FragmentActivity r7, android.os.Bundle r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC2242151CiY.l2(androidx.fragment.app.FragmentActivity, android.os.Bundle, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    public final C2242211Cie j2(List labelList, DmtTextView dmtTextView, RelationLabelTextView relationLabelTextView, MultiLabelView multiLabelView) {
        String userId;
        Float fValueOf;
        Float fValueOf2;
        int i;
        int iRoundToInt;
        int iRoundToInt2;
        int i2;
        int iRoundToInt3;
        int iRoundToInt4;
        Intrinsics.checkNotNullParameter(labelList, "labelList");
        if (!this.g) {
            boolean zLIZ = NotificationDetailAdaptLargeFontExp.LIZ();
            if (multiLabelView != null) {
                ArrayList arrayList = new ArrayList();
                C2242191Cic c2242191Cic = new C2242191Cic("tag_ai_clone");
                c2242191Cic.LIZJ = -2;
                c2242191Cic.LIZLLL = -2;
                c2242191Cic.LJII = "AI分身";
                if (zLIZ) {
                    fValueOf = Float.valueOf(C19448610wD.LJFF(10));
                } else {
                    fValueOf = Float.valueOf(10.0f);
                }
                c2242191Cic.LJIIIIZZ = fValueOf;
                c2242191Cic.LJIIJ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(multiLabelView.getContext(), R.color.__res_0x7f060103));
                c2242191Cic.LJIIL = new C2242161CiZ(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(multiLabelView.getContext(), R.color.__res_0x7f060118)), Double.valueOf(2.0d), 4);
                C2242171Cia c2242171Cia = new C2242171Cia(0);
                c2242171Cia.LIZ = 3.0d;
                c2242171Cia.LIZJ = 3.0d;
                c2242171Cia.LIZIZ = 1.0d;
                c2242171Cia.LIZLLL = 1.0d;
                c2242191Cic.LJFF = c2242171Cia;
                C2242181Cib c2242181Cib = new C2242181Cib(0);
                c2242181Cib.LIZ = 4.0d;
                c2242191Cic.LJ = c2242181Cib;
                arrayList.add(c2242191Cic);
                C2242191Cic c2242191Cic2 = new C2242191Cic("tag_loyal_fan");
                c2242191Cic2.LIZJ = -2;
                c2242191Cic2.LIZLLL = -2;
                c2242191Cic2.LJII = "铁粉";
                if (zLIZ) {
                    fValueOf2 = Float.valueOf(C19448610wD.LJFF(10));
                } else {
                    fValueOf2 = Float.valueOf(10.0f);
                }
                c2242191Cic2.LJIIIIZZ = fValueOf2;
                c2242191Cic2.LJIIJ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E2314E"));
                C2242161CiZ c2242161CiZ = new C2242161CiZ(null, null, 7);
                c2242161CiZ.LIZIZ = Double.valueOf(2.0d);
                C960950b0M c960950b0M = new C960950b0M(0);
                c960950b0M.LIZ = 0.5d;
                c960950b0M.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FE2C55");
                c2242161CiZ.LIZJ = c960950b0M;
                c2242191Cic2.LJIIL = c2242161CiZ;
                C2242171Cia c2242171Cia2 = new C2242171Cia(0);
                c2242171Cia2.LIZ = 3.0d;
                c2242171Cia2.LIZJ = 3.0d;
                c2242171Cia2.LIZIZ = 1.0d;
                c2242171Cia2.LIZLLL = 1.0d;
                c2242191Cic2.LJFF = c2242171Cia2;
                C2242181Cib c2242181Cib2 = new C2242181Cib(0);
                c2242181Cib2.LIZ = 4.0d;
                c2242191Cic2.LJ = c2242181Cib2;
                arrayList.add(c2242191Cic2);
                C2242221Cif c2242221Cif = new C2242221Cif("tag_fans_club");
                if (zLIZ) {
                    i = 1;
                    iRoundToInt = C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    i = 1;
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                c2242221Cif.LIZJ = iRoundToInt;
                if (zLIZ) {
                    iRoundToInt2 = C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                c2242221Cif.LIZLLL = iRoundToInt2;
                C2242181Cib c2242181Cib3 = new C2242181Cib(0);
                c2242181Cib3.LIZ = 4.0d;
                c2242221Cif.LJ = c2242181Cib3;
                arrayList.add(c2242221Cif);
                C2242221Cif c2242221Cif2 = new C2242221Cif("tag_vip");
                if (zLIZ) {
                    i2 = 1;
                    iRoundToInt3 = C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    i2 = 1;
                    iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                c2242221Cif2.LIZJ = iRoundToInt3;
                if (zLIZ) {
                    iRoundToInt4 = C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i2, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i2, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                c2242221Cif2.LIZLLL = iRoundToInt4;
                C2242181Cib c2242181Cib4 = new C2242181Cib(0);
                c2242181Cib4.LIZ = 4.0d;
                c2242221Cif2.LJ = c2242181Cib4;
                arrayList.add(c2242221Cif2);
                multiLabelView.LIZLLL(arrayList);
            }
            this.g = true;
        }
        BaseNotice baseNotice = this.b;
        if (baseNotice == null || (userId = baseNotice.getUserId()) == null) {
            userId = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        BaseNotice baseNotice2 = this.b;
        if (baseNotice2 != null) {
            objectRef.element = C2241731Chs.LJ(baseNotice2);
        }
        if (multiLabelView != null) {
            multiLabelView.setAllIconVisibility(8);
        }
        if (relationLabelTextView != null && relationLabelTextView.getVisibility() != 8) {
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            if (multiLabelView != null) {
                multiLabelView.setVisibility(8);
                return null;
            }
            return null;
        }
        C2242211Cie c2242211Cie = null;
        Iterator it = labelList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            C2242211Cie c2242211Cie2 = (C2242211Cie) it.next();
            int iLJ = c2242211Cie2.LJ();
            if (iLJ != 33) {
                switch (iLJ) {
                    case 16:
                        if (multiLabelView != null) {
                            multiLabelView.LJI("tag_loyal_fan", new ALambdaS73S1300000_48(c2242211Cie2, (C2242211Cie) userId, (String) objectRef, (Ref.ObjectRef<String>) this, (ViewOnClickListenerC2242151CiY) 11));
                            break;
                        }
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        if (multiLabelView != null) {
                            multiLabelView.LJFF("tag_fans_club", new ALambdaS73S1300000_48(c2242211Cie2, (C2242211Cie) userId, (String) objectRef, (Ref.ObjectRef<String>) this, (ViewOnClickListenerC2242151CiY) 12));
                        }
                        z = true;
                        break;
                    case 18:
                    case 19:
                        if (multiLabelView != null) {
                            multiLabelView.LJFF("tag_vip", new ALambdaS73S1300000_48(c2242211Cie2, (C2242211Cie) userId, (String) objectRef, (Ref.ObjectRef<String>) this, (ViewOnClickListenerC2242151CiY) 13));
                        }
                        z = true;
                        break;
                    default:
                        String strLIZJ = c2242211Cie2.LIZJ();
                        if (strLIZJ != null && strLIZJ.length() > 0) {
                            if (dmtTextView != null) {
                                dmtTextView.setVisibility(0);
                                dmtTextView.setText(c2242211Cie2.LIZJ());
                            }
                            c2242211Cie = c2242211Cie2;
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            } else if (multiLabelView != null) {
                multiLabelView.LJI("tag_ai_clone", new ALambdaS932S0100000_48(c2242211Cie2, 450));
            }
            c2242211Cie = c2242211Cie2;
            z = true;
        }
        if (z && multiLabelView != null) {
            multiLabelView.setVisibility(0);
        }
        return c2242211Cie;
    }

    public final void t2(User user, String str, String str2, String str3, String str4, Bundle bundle) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(user, "user");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendStagingFlag();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C21633819en.LIZ(eventMapBuilderNewBuilder, AppMonitor.INSTANCE.getCurrentActivity());
        String strLIZLLL = C2240661Cg9.LIZLLL(this.b);
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("prop_list", C2240661Cg9.LIZLLL(this.b));
        }
        if (!TextUtils.isEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("account_type", str);
        }
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str5 : setKeySet) {
                String string = bundle.getString(str5, "");
                if (!TextUtils.isEmpty(string)) {
                    eventMapBuilderNewBuilder.appendParam(str5, string);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.viewholder.BaseInterActiveNotificationHolder", "com.ss.android.ugc.aweme.socialnotice.view.viewholder.BaseInterActiveNotificationHolder", "logEnterPersonalDetail", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0470  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u2(int r16, boolean r17, java.lang.String r18, boolean r19, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC2242151CiY.u2(int, boolean, java.lang.String, boolean, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, boolean):void");
    }
}
