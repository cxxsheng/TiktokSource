package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserAwemeCover;
import com.ss.android.ugc.aweme.profile.settings.SpecialAccountStatusNewStyleSetting;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10RI, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RI {
    public static final C10RI LIZ = new C10RI();
    public static final Map<String, SpannableStringBuilder> LIZIZ = new HashMap();

    @JvmStatic
    public static final boolean LJIILJJIL(Collection<?> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILL(User user) {
        if (user != null && user.getShowArtistPlaylist() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJJIIJZLJL(User user) {
        if (user == null) {
            return false;
        }
        return !C192374107t.LIZJ(user);
    }

    @JvmStatic
    public static final void LIZIZ(Throwable th) {
        if (th == null) {
            return;
        }
        if (th instanceof Exception) {
            CrashlyticsWrapper.catchException((Exception) th);
        } else {
            CrashlyticsWrapper.logException(th);
        }
    }

    @JvmStatic
    public static final int LJIIIZ(User user) {
        if (user == null) {
            return 0;
        }
        if (C192241102q.LIZJ(user)) {
            return user.getFansCount();
        }
        return user.getFollowerCount();
    }

    @JvmStatic
    public static final boolean LJIILIIL(Activity activity) {
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Integer LJ(List<? extends CardEntry> list) {
        if (list != null) {
            for (CardEntry cardEntry : list) {
                if (cardEntry.type == 30) {
                    try {
                        String str = cardEntry.cardData;
                        if (str == null) {
                            str = "";
                        }
                        return Integer.valueOf(new JSONObject(str).optInt("life_homepage_type"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pan2", "glifhom1pagtyfcar", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int LJI(Exception exc) {
        int iLIZ = C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc);
        if (exc instanceof ApiServerException) {
            return ((ApiException) exc).getErrorCode();
        }
        if (exc instanceof JSONParseException) {
            return ((ApiException) exc).getErrorCode();
        }
        if (!(exc instanceof JSONException)) {
            return iLIZ;
        }
        return 23;
    }

    @JvmStatic
    public static final String LJIJJLI(User user) {
        if (user == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(user.getNickname());
        sb.append('\t');
        sb.append(user.getUid());
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final boolean LJJIIJ(User user) {
        if (user == null) {
            return false;
        }
        if (C19295010Tx.LJJIJ(user)) {
            return true;
        }
        if ((!user.isBlock() && !user.isBlocked() && !C10W6.LJIJJ(user)) || !((Boolean) SpecialAccountStatusNewStyleSetting.LIZ.getValue()).booleanValue() || C10W6.LJJI(user)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LIZ(int i) {
        switch (i) {
            case 0:
                return "ACTION_DOWN";
            case 1:
                return "ACTION_UP";
            case 2:
                return "ACTION_MOVE";
            case 3:
                return "ACTION_CANCEL";
            case 4:
                return "ACTION_OUTSIDE";
            case 5:
            case 6:
            default:
                int i2 = (65280 & i) >> 8;
                int i3 = i & 255;
                if (i3 != 5) {
                    if (i3 != 6) {
                        return Integer.toString(i);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ACTION_POINTER_UP(");
                    sb.append(i2);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ACTION_POINTER_DOWN(");
                sb2.append(i2);
                sb2.append(')');
                return StringBuilderCache.release(sb2);
            case 7:
                return "ACTION_HOVER_MOVE";
            case 8:
                return "ACTION_SCROLL";
            case 9:
                return "ACTION_HOVER_ENTER";
            case 10:
                return "ACTION_HOVER_EXIT";
            case 11:
                return "ACTION_BUTTON_PRESS";
            case 12:
                return "ACTION_BUTTON_RELEASE";
        }
    }

    public static String LJII(Exception exc) {
        String message;
        if (exc == null) {
            return "";
        }
        if (exc instanceof ApiServerException) {
            String errorMsg = ((ApiServerException) exc).getErrorMsg();
            if (errorMsg == null) {
                return "ApiServerException errorMsg is Empty";
            }
            return errorMsg;
        }
        if (exc instanceof JSONParseException) {
            Throwable cause = exc.getCause();
            if (cause != null && (message = cause.getMessage()) != null) {
                return message;
            }
            return "JSONParseException message is empty";
        }
        String message2 = exc.getMessage();
        if (message2 != null && message2.length() != 0) {
            String message3 = exc.getMessage();
            if (message3 == null) {
                return "";
            }
            return message3;
        }
        String simpleName = exc.getClass().getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJIIIIZZ(int r4) {
        /*
            X.0bEk r0 = com.ss.android.ugc.aweme.profile.experiment.cardentry.CardEntryTitleMaxWidthWhiteList.LIZ
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r3 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.profile.experiment.cardentry.CardEntryTitleMaxWidthWhiteList.LIZIZ
            java.lang.Object r0 = r2.getValue()
            X.0bEk r0 = (X.C969870bEk) r0
            if (r0 == 0) goto L61
            java.util.List r0 = r0.LIZJ()
        L12:
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r2.getValue()
            X.0bEk r0 = (X.C969870bEk) r0
            if (r0 == 0) goto L4b
            java.util.List r1 = r0.LIZJ()
            if (r1 == 0) goto L4b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r1 = r1.contains(r0)
            r0 = 1
            if (r1 != r0) goto L4b
            java.lang.Object r0 = r2.getValue()
            X.0bEk r0 = (X.C969870bEk) r0
            if (r0 == 0) goto L5e
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L5e
            int r0 = r0.intValue()
        L43:
            r3.getClass()
            int r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LJIIJJI(r0)
            return r0
        L4b:
            java.lang.Object r0 = r2.getValue()
            X.0bEk r0 = (X.C969870bEk) r0
            if (r0 == 0) goto L5e
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L5e
            int r0 = r0.intValue()
            goto L43
        L5e:
            r0 = 74
            goto L43
        L61:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10RI.LJIIIIZZ(int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.feed.model.Aweme LJIIJ(com.ss.android.ugc.aweme.profile.model.User r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L38
            java.lang.String r1 = r6.getUid()
            java.lang.String r0 = r6.getSecUid()
        Lb:
            boolean r0 = LJIIZILJ(r1, r0)
            r1 = 1
            if (r0 != 0) goto L36
            if (r6 == 0) goto L69
            boolean r0 = r6.isBlock
            if (r0 == r1) goto L1e
            boolean r0 = r6.isBlocked()
            if (r0 != r1) goto L36
        L1e:
            r1 = 0
        L1f:
            if (r6 == 0) goto L69
            com.ss.android.ugc.aweme.profile.model.UserAwemeCover r0 = r6.getDynamicCover()
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.getAwemeInfo()
            if (r0 == 0) goto L69
            int r0 = r0.length()
            if (r0 == 0) goto L69
            if (r1 == 0) goto L69
            goto L3b
        L36:
            r1 = 1
            goto L1f
        L38:
            r1 = r5
            r0 = r5
            goto Lb
        L3b:
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> L5a
            com.google.gson.Gson r2 = r0.getGson()     // Catch: java.lang.Exception -> L5a
            if (r6 == 0) goto L58
            com.ss.android.ugc.aweme.profile.model.UserAwemeCover r0 = r6.getDynamicCover()     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L58
            java.lang.String r1 = r0.getAwemeInfo()     // Catch: java.lang.Exception -> L5a
        L4f:
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.feed.model.Aweme.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L5a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Exception -> L5a
            return r0
        L58:
            r1 = r5
            goto L4f
        L5a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.pan.ut.pan2"
            java.lang.String r0 = "gusvicov"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
        L69:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10RI.LJIIJ(com.ss.android.ugc.aweme.profile.model.User):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    @JvmStatic
    public static final Aweme LJIIJJI(User user) {
        if (user != null && !TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId()) && user.getAwemeCover() != null) {
            UserAwemeCover awemeCover = user.getAwemeCover();
            Intrinsics.checkNotNull(awemeCover);
            if (!TextUtils.isEmpty(awemeCover.getAwemeInfo())) {
                try {
                    Gson gson = GsonProvider.CC.get().getGson();
                    UserAwemeCover awemeCover2 = user.getAwemeCover();
                    Intrinsics.checkNotNull(awemeCover2);
                    return (Aweme) gson.fromJson(awemeCover2.getAwemeInfo(), Aweme.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pan2", "hafuviplinpropag", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJIJ(User user) {
        if (user != null && !user.userDeleted && !C19295010Tx.LJJIJ(user) && AccountProxyService.userService().isLogin() && !TextUtils.isEmpty(user.getUid()) && !Intrinsics.areEqual(user.getUid(), AccountProxyService.userService().getCurSecUserId()) && user.getVerificationType() != 2 && user.getVerificationType() != 3 && user.getVerificationType() != 6 && !C10W6.LJJI(user) && !user.isNoRecommendUser() && !user.isBlock && !user.isBlocked()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(Aweme aweme, Aweme aweme2) {
        if (aweme != aweme2) {
            if (aweme != null && aweme2 != null && TextUtils.equals(aweme.getAid(), aweme2.getAid()) && TextUtils.equals(aweme.getProfileUid(), aweme2.getProfileUid())) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIZILJ(String str, String str2) {
        if (AccountProxyService.userService().isLogin()) {
            if (TextUtils.equals(str, AccountProxyService.userService().getCurUserId()) || TextUtils.equals(str2, AccountProxyService.userService().getCurSecUserId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIJJ(int i, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            float f = i;
            layoutParams.width = (int) UIUtils.dip2Px(view.getContext(), f);
            layoutParams.height = (int) UIUtils.dip2Px(view.getContext(), f);
        }
    }

    public static float LJFF(Fragment fragment, boolean z) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return -1.0f;
        }
        if (C2209211BRs.LIZ(activity).f.LIZJ("USER") && z) {
            iLIZIZ = HomepageCommonService.LJII().LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        try {
            ApplicationUtil applicationUtil = ApplicationUtil.INSTANCE;
            return ((((ScreenUtils.getFullScreenHeight(applicationUtil.getApplication()) - ScreenUtils.getStatusBarHeight()) - applicationUtil.getApplication().getResources().getDimension(R.dimen.uikit_default_title_bar_height)) - applicationUtil.getApplication().getResources().getDimension(R.dimen.__res_0x7f070960)) - iLIZIZ) - ScreenUtils.getNavigationBarHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pan2", "gmaxliarehe", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(e);
            return 0.0f;
        }
    }

    @JvmStatic
    public static final List<CardEntry> LIZJ(List<? extends CardEntry> list, List<Integer> list2) {
        if (!LJIILJJIL(list) && !LJIILJJIL(list2)) {
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(list);
            for (CardEntry cardEntry : list) {
                int i = cardEntry.type;
                if (i != 120 && (i != 124 || SchoolService.INSTANCE.LIZLLL().LIZLLL())) {
                    linkedHashMap.put(Integer.valueOf(cardEntry.type), cardEntry);
                }
            }
            Intrinsics.checkNotNull(list2);
            Iterator<Integer> it = list2.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (linkedHashMap.get(Integer.valueOf(iIntValue)) != null) {
                    Object obj = linkedHashMap.get(Integer.valueOf(iIntValue));
                    Intrinsics.checkNotNull(obj);
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    @JvmStatic
    public static final List<CardEntry> LIZLLL(List<? extends CardEntry> list, List<Integer> list2) {
        if (LJIILJJIL(list)) {
            return null;
        }
        if (LJIILJJIL(list2)) {
            C10RI c10ri = LIZ;
            Intrinsics.checkNotNull(list);
            c10ri.getClass();
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (CardEntry cardEntry : list) {
                    if (cardEntry.type != 120) {
                        arrayList.add(cardEntry);
                    }
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Intrinsics.checkNotNull(list2);
        Iterator<Integer> it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(Integer.valueOf(it.next().intValue()));
        }
        Intrinsics.checkNotNull(list);
        for (CardEntry cardEntry2 : list) {
            int i = cardEntry2.type;
            if (i != 120 && (i != 124 || SchoolService.INSTANCE.LIZLLL().LIZLLL())) {
                if (!hashSet.contains(Integer.valueOf(cardEntry2.type))) {
                    arrayList2.add(cardEntry2);
                }
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final boolean LJIIL(User user, String str, String str2) {
        if (user != null) {
            if (TextUtils.isEmpty(str) || TextUtils.equals(str, user.getUid())) {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(user.getSecUid()) && !TextUtils.equals(str2, user.getSecUid())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJIJI(C10RI c10ri, SmartImageView smartImageView, int i) {
        c10ri.getClass();
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        Drawable drawable = ContextCompat.getDrawable(smartImageView.getContext(), i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            Context context = smartImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DrawableCompat.setTint(drawableMutate, C12ZW.LIZIZ(R.color.__res_0x7f060187, context));
            smartImageView.setImageDrawable(drawableMutate);
        }
    }

    @JvmStatic
    public static final void LJJIII(int i, TextView textView, String stringText, String simpleText) {
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(stringText, "stringText");
        Intrinsics.checkNotNullParameter(simpleText, "simpleText");
        if (textView == null) {
            return;
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(16, 2, 5);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(20);
        }
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), i);
        if (drawable != null) {
            drawable.setBounds(0, 0, iLJIILIIL, iLJIILIIL);
        } else {
            drawable = null;
        }
        C2180508Zk c2180508Zk = new C2180508Zk(drawable, UnitUtils.dp2px(4.0d));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(stringText);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2180508Zk, 0, 1, 17);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(' ');
        sb2.append(simpleText);
        SpannableString spannableString2 = new SpannableString(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, c2180508Zk, 0, 1, 17);
        ProfileLargeFontModeUtil.LJJI(ProfileLargeFontModeUtil.LIZ, textView, spannableString, spannableString2);
    }

    public static void LJJIIZ(String eventName, String type, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
        if (i == i2) {
            return;
        }
        String strC = O.C("profile_count_mismatch_", eventName);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("real_count", i2);
        eventMapBuilderNewBuilder.appendParam("display_count", i);
        eventMapBuilderNewBuilder.appendParam("mismatch_count", i - i2);
        eventMapBuilderNewBuilder.appendParam("is_self", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strC, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.utils.PandaUtils", "com.ss.android.ugc.aweme.profile.panda.utils.PandaUtils", "tryReportCountMismatch", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "0");
    }

    @JvmStatic
    public static final void LJIL(TextView textView, C10RJ c10rj, C10RJ c10rj2, String stringText, String stringCacheKey) {
        Intrinsics.checkNotNullParameter(stringText, "stringText");
        Intrinsics.checkNotNullParameter(stringCacheKey, "stringCacheKey");
        if (textView != null && c10rj.LIZ != null && c10rj2.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c10rj);
            sb.append(',');
            sb.append(c10rj2);
            sb.append(',');
            sb.append(stringCacheKey);
            sb.append(',');
            sb.append(textView.getTextSize());
            String strRelease = StringBuilderCache.release(sb);
            HashMap map = (HashMap) LIZIZ;
            if (map.containsKey(strRelease)) {
                textView.setText((CharSequence) map.get(strRelease), TextView.BufferType.SPANNABLE);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PLACEHOLDER1");
            sb2.append(stringText);
            sb2.append("PLACEHOLDER2");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb2));
            CenterImageSpan centerImageSpan = new CenterImageSpan(c10rj.LIZ);
            int i = c10rj.LIZLLL;
            int i2 = c10rj.LJ;
            centerImageSpan.a = i;
            centerImageSpan.b = i2;
            WeakReference<Drawable> weakReference = centerImageSpan.e;
            if (weakReference != null) {
                weakReference.clear();
            }
            centerImageSpan.LIZ(c10rj.LIZIZ, c10rj.LIZJ);
            spannableStringBuilder.setSpan(centerImageSpan, StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, "PLACEHOLDER1", 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, "PLACEHOLDER1", 0, false, 6, (Object) null) + 12, 17);
            CenterImageSpan centerImageSpan2 = new CenterImageSpan(c10rj2.LIZ);
            int i3 = c10rj2.LIZLLL;
            int i4 = c10rj2.LJ;
            centerImageSpan2.a = i3;
            centerImageSpan2.b = i4;
            WeakReference<Drawable> weakReference2 = centerImageSpan2.e;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            centerImageSpan2.LIZ(c10rj2.LIZIZ, c10rj2.LIZJ);
            spannableStringBuilder.setSpan(centerImageSpan2, StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, "PLACEHOLDER2", 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, "PLACEHOLDER2", 0, false, 6, (Object) null) + 12, 17);
            map.put(strRelease, spannableStringBuilder);
            textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        }
    }

    @JvmStatic
    public static final void LJJ(TextView textView, int i, int i2, boolean z, float f, int i3, Pair pair) throws Resources.NotFoundException {
        if (textView == null) {
            return;
        }
        String string = textView.getResources().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LJJI(textView, i, string, String.valueOf(i2), z, f, i3, pair);
    }

    @JvmStatic
    public static final void LJJIFFI(boolean z, TextView textView, Drawable drawable, int i, float f, int i2, Pair pair) throws Resources.NotFoundException {
        if (textView == null) {
            return;
        }
        String string = textView.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LJJII(z, textView, drawable, string, String.valueOf(i), f, i2, pair);
    }

    @JvmStatic
    public static final void LJJI(TextView textView, int i, String stringText, String stringCacheKey, boolean z, float f, int i2, Pair pair) {
        Intrinsics.checkNotNullParameter(stringText, "stringText");
        Intrinsics.checkNotNullParameter(stringCacheKey, "stringCacheKey");
        if (textView == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(',');
        sb.append(stringCacheKey);
        sb.append(',');
        sb.append(z);
        sb.append(',');
        sb.append(textView.getTextSize());
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = (HashMap) LIZIZ;
        if (map.containsKey(strRelease)) {
            textView.setText((CharSequence) map.get(strRelease), TextView.BufferType.SPANNABLE);
            return;
        }
        C2252908lQ c2252908lQ = new C2252908lQ(textView, i, z, pair);
        c2252908lQ.e = f;
        c2252908lQ.d = i2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(stringText);
        spannableStringBuilder.setSpan(c2252908lQ, 0, stringText.length(), 17);
        map.put(strRelease, spannableStringBuilder);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    @JvmStatic
    public static final void LJJII(boolean z, TextView textView, Drawable drawable, String stringText, String stringCacheKey, float f, int i, Pair pair) {
        Intrinsics.checkNotNullParameter(stringText, "stringText");
        Intrinsics.checkNotNullParameter(stringCacheKey, "stringCacheKey");
        if (textView == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stringCacheKey);
        sb.append(',');
        sb.append(true);
        sb.append(',');
        sb.append(textView.getTextSize());
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = (HashMap) LIZIZ;
        if (map.containsKey(strRelease)) {
            textView.setText((CharSequence) map.get(strRelease), TextView.BufferType.SPANNABLE);
            return;
        }
        C2252908lQ c2252908lQ = new C2252908lQ(textView, drawable, pair);
        c2252908lQ.e = f;
        c2252908lQ.d = i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(stringText);
        spannableStringBuilder.setSpan(c2252908lQ, 0, stringText.length(), 17);
        if (z) {
            map.put(strRelease, spannableStringBuilder);
        }
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }
}
