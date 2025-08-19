package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.friends.ui.FindFriendsChannelListView$initVerticalView$1$channelView$1$1;
import com.ss.android.ugc.aweme.friends.ui.FindFriendsChannelView;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19380710lG extends LinearLayout {
    public String a;
    public final int b;
    public final C0XMA c;
    public final boolean d;
    public C1053803xV e;

    public final C0XMA getMob() {
        return this.c;
    }

    public final boolean getNeedContact() {
        return this.d;
    }

    public final int getTheme() {
        return this.b;
    }

    private final FragmentActivity getActivity() {
        return ObjectExtKt.tryAsFragmentActivity(getContext());
    }

    public final boolean LIZIZ() {
        String stringExtra;
        Activity activity;
        Intent intent;
        Activity activity2;
        Intent intent2;
        Context context = getContext();
        String stringExtra2 = null;
        if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (intent2 = activity2.getIntent()) != null) {
            stringExtra = intent2.getStringExtra("enter_method");
        } else {
            stringExtra = null;
        }
        Context context2 = getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (intent = activity.getIntent()) != null) {
            stringExtra2 = intent.getStringExtra("enter_from");
        }
        if (!Intrinsics.areEqual(stringExtra2, "personal_homepage") && !Intrinsics.areEqual(stringExtra2, "message_fans") && !Intrinsics.areEqual(stringExtra2, "friend_application_list") && !Intrinsics.areEqual(stringExtra2, "mutual_list") && !Intrinsics.areEqual(stringExtra2, "message_homepage")) {
            if (Intrinsics.areEqual(stringExtra2, "homepage_familiar")) {
                if (Intrinsics.areEqual(stringExtra, "click_find_more") || Intrinsics.areEqual(stringExtra, "click_familiar_add_friend_icon")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        Activity activity;
        Intent intent;
        if (C19331110dG.LIZ()) {
            Context context = getContext();
            String stringExtra = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null) {
                stringExtra = intent.getStringExtra("enter_method");
            }
            if (Intrinsics.areEqual(this.a, "follow_card_outer_push") || (Intrinsics.areEqual(this.a, "homepage_familiar") && (Intrinsics.areEqual(stringExtra, "click_add_friend_icon") || Intrinsics.areEqual(stringExtra, "click_bubble")))) {
                return true;
            }
        }
        if (C01B8.LIZ() && LIZIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.03xV, android.view.View, androidx.recyclerview.widget.RecyclerView] */
    public final void LIZ() {
        String stringExtra;
        ArrayList arrayList;
        boolean z;
        Intent intent;
        String stringExtra2;
        Intent intent2;
        Activity activity;
        Intent intent3;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (intent3 = activity.getIntent()) != null) {
            intent3.getStringExtra("enter_method");
        }
        FragmentActivity activity2 = getActivity();
        String str = "";
        if (activity2 == null || (intent2 = activity2.getIntent()) == null || (stringExtra = intent2.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        this.a = stringExtra;
        Intrinsics.areEqual(stringExtra, "homepage_familiar");
        if (LIZLLL()) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19381010lJ[] c19381010lJArr = C19380810lH.LIZ;
            C19381010lJ[] c19381010lJArr2 = (C19381010lJ[]) settingsManager.getValueSafely("find_friends_horizontal_channel_config", C19381010lJ[].class, c19381010lJArr);
            if (c19381010lJArr2 != null) {
                c19381010lJArr = c19381010lJArr2;
            }
            arrayList = new ArrayList();
            for (C19381010lJ c19381010lJ : c19381010lJArr) {
                if ((!Intrinsics.areEqual(c19381010lJ.LIZLLL(), "wechat") || ThirdApkUtils.isAppInstall(getContext(), "com.tencent.mm")) && ((!Intrinsics.areEqual(c19381010lJ.LIZLLL(), "qq") || ThirdApkUtils.isAppInstall(getContext(), "com.tencent.mobileqq")) && ((!Intrinsics.areEqual(c19381010lJ.LIZLLL(), "contact") || this.d) && (!LIZIZ() || !Intrinsics.areEqual(c19381010lJ.LIZLLL(), "qrcode"))))) {
                    arrayList.add(c19381010lJ);
                }
            }
        } else {
            SettingsManager settingsManager2 = SettingsManager.getInstance();
            C19381010lJ[] c19381010lJArr3 = C19380910lI.LIZ;
            C19381010lJ[] c19381010lJArr4 = (C19381010lJ[]) settingsManager2.getValueSafely("find_friends_channel_config", C19381010lJ[].class, c19381010lJArr3);
            if (c19381010lJArr4 != null) {
                c19381010lJArr3 = c19381010lJArr4;
            }
            arrayList = new ArrayList();
            for (C19381010lJ c19381010lJ2 : c19381010lJArr3) {
                if ((!Intrinsics.areEqual(c19381010lJ2.LIZLLL(), "wechat") || ThirdApkUtils.isAppInstall(getContext(), "com.tencent.mm")) && ((!Intrinsics.areEqual(c19381010lJ2.LIZLLL(), "qq") || ThirdApkUtils.isAppInstall(getContext(), "com.tencent.mobileqq")) && (!Intrinsics.areEqual(c19381010lJ2.LIZLLL(), "contact") || this.d))) {
                    arrayList.add(c19381010lJ2);
                }
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (intent = activity3.getIntent()) != null && (stringExtra2 = intent.getStringExtra("enter_from")) != null) {
            str = stringExtra2;
        }
        this.a = str;
        if (LIZLLL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            setOrientation(1);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C19381010lJ c19381010lJ3 = (C19381010lJ) it.next();
                    if (Intrinsics.areEqual(c19381010lJ3.LIZLLL(), "wechat") || Intrinsics.areEqual(c19381010lJ3.LIZLLL(), "qq")) {
                        break;
                    }
                }
            }
            if (this.e == null) {
                final Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ?? r3 = new RecyclerView(context2) { // from class: X.03xV
                    public float a;
                    public float b;
                    public boolean c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, null, 0);
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.HorizontalRecyclerView", "com_ss_android_ugc_aweme_friends_ui_HorizontalRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
                    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "e"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            int r1 = r7.getAction()
                            r3 = 1
                            r2 = 0
                            if (r1 == 0) goto L80
                            if (r1 == r3) goto L76
                            r0 = 2
                            if (r1 == r0) goto L24
                            r0 = 3
                            if (r1 == r0) goto L76
                        L15:
                            boolean r2 = super.onInterceptTouchEvent(r7)
                        L19:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                            if (r0 == 0) goto Lb5
                            boolean r5 = r0.booleanValue()
                            goto L96
                        L24:
                            float r5 = r7.getX()
                            float r0 = r6.a
                            float r5 = r5 - r0
                            float r4 = r7.getY()
                            float r0 = r6.b
                            float r4 = r4 - r0
                            float r1 = java.lang.Math.abs(r5)
                            float r0 = java.lang.Math.abs(r4)
                            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L6c
                            boolean r0 = r6.c
                            if (r0 != 0) goto L15
                            r1 = 0
                            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L4e
                            r0 = -1
                            boolean r0 = r6.canScrollHorizontally(r0)
                            if (r0 == 0) goto L58
                        L4e:
                            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                            if (r0 >= 0) goto L62
                            boolean r0 = r6.canScrollHorizontally(r3)
                            if (r0 != 0) goto L62
                        L58:
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r2)
                            r6.c = r3
                            goto L19
                        L62:
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r3)
                            r6.c = r2
                            goto L15
                        L6c:
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r3)
                            r6.c = r2
                            goto L15
                        L76:
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r2)
                            r6.c = r2
                            goto L15
                        L80:
                            float r0 = r7.getX()
                            r6.a = r0
                            float r0 = r7.getY()
                            r6.b = r0
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r3)
                            r6.c = r2
                            goto L15
                        L96:
                            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La8
                            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La8
                            if (r0 == 0) goto Lb4
                            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La8
                            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La8
                            if (r0 == 0) goto Lb4
                            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> La8
                            return r5
                        La8:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.fri.ui.HorizontalRecyclerView"
                            java.lang.String r0 = "com_ss_android_ugc_aweme_friends_ui_HorizontalRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        Lb4:
                            return r5
                        Lb5:
                            java.lang.NullPointerException r1 = new java.lang.NullPointerException
                            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1053803xV.onInterceptTouchEvent(android.view.MotionEvent):boolean");
                    }
                };
                r3.setLayoutManager(new LinearLayoutManager(r3.getContext(), 0, false));
                r3.setClipToPadding(false);
                r3.setPadding(DuxUnitExtensionKt.dp2px(11), 0, DuxUnitExtensionKt.dp2px(11), 0);
                this.e = r3;
            }
            C19407410pZ c19407410pZ = new C19407410pZ(arrayList, new ALambdaS922S0100000_38(this, 493));
            C1053803xV c1053803xV = this.e;
            if (c1053803xV != null) {
                c1053803xV.setAdapter(c19407410pZ);
            }
            addView(this.e);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setOrientation(1);
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C19381010lJ c19381010lJ4 = (C19381010lJ) next;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            FindFriendsChannelView findFriendsChannelView = new FindFriendsChannelView(context3, this.b);
            findFriendsChannelView.setChannelClickListener(new FindFriendsChannelListView$initVerticalView$1$channelView$1$1(this));
            if (i == arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            findFriendsChannelView.LIZ(c19381010lJ4, z);
            addView(findFriendsChannelView, new ViewGroup.LayoutParams(-1, -2));
            i = i2;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.FindFriendsChannelListView", "com_ss_android_ugc_aweme_friends_ui_FindFriendsChannelListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZJ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -951532658:
                    if (str.equals("qrcode")) {
                        C19380610lF.LIZJ(getActivity(), AccountProxyService.userService().getCurUser(), this.c.LIZ);
                        return;
                    }
                    break;
                case -791770330:
                    if (str.equals("wechat")) {
                        FragmentActivity activity = getActivity();
                        if (activity == null) {
                            return;
                        }
                        C19453610x1 c19453610x1 = C19453610x1.LIZIZ;
                        TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams(this.c.LIZ, "", 0, false, -1, null, "empty_page");
                        tokenShareDialogParams.setTargetChannelKey("weixin");
                        tokenShareDialogParams.setNeedMobShow(true);
                        c19453610x1.inviteFriendsByChannel(activity, tokenShareDialogParams);
                        return;
                    }
                    break;
                case 3616:
                    if (str.equals("qq")) {
                        FragmentActivity activity2 = getActivity();
                        if (activity2 == null) {
                            return;
                        }
                        C19453610x1 c19453610x12 = C19453610x1.LIZIZ;
                        TokenShareDialogParams tokenShareDialogParams2 = new TokenShareDialogParams(this.c.LIZ, "", 0, false, -1, null, "empty_page");
                        tokenShareDialogParams2.setTargetChannelKey("qq");
                        tokenShareDialogParams2.setNeedMobShow(true);
                        c19453610x12.inviteFriendsByChannel(activity2, tokenShareDialogParams2);
                        return;
                    }
                    break;
                case 99674:
                    if (str.equals("f2f")) {
                        C19380610lF.LIZIZ(getActivity(), this.c.LIZ);
                        return;
                    }
                    break;
                case 3524221:
                    if (str.equals("scan")) {
                        C19380610lF.LIZLLL(getActivity(), this.c.LIZ);
                        return;
                    }
                    break;
                case 951526432:
                    if (str.equals("contact")) {
                        C19380610lF.LIZ(getActivity(), this.c.LIZ, "find_friends", null);
                        return;
                    }
                    break;
            }
        }
        EnsureManager.ensureNotReachHere("match type failed..");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19380710lG(Context context, int i, C0XMA mob, boolean z, int i2) {
        String enterFrom;
        super(context, null, 0);
        if ((i2 & 8) != 0) {
            enterFrom = "";
        } else {
            enterFrom = null;
        }
        i = (i2 & 16) != 0 ? 0 : i;
        mob = (i2 & 32) != 0 ? new C0XMA() : mob;
        z = (i2 & 64) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.a = enterFrom;
        this.b = i;
        this.c = mob;
        this.d = z;
    }
}
