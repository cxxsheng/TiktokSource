package X;

import Y.ACListenerS22S0400000_38;
import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.ProfileTagColorConfigSettings;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.10Jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19268010Jn implements InterfaceC19362810iN {
    public static final int LJIILJJIL;
    public final int LIZ;
    public final int LIZIZ;
    public final Context LIZJ;
    public final LinearLayout LIZLLL;
    public ShapeDrawable LJ;
    public View.OnClickListener LJFF;
    public View.OnClickListener LJI;
    public List<PersonalTagStruct> LJII;
    public final Set<Integer> LJIIIIZZ;
    public final Set<Integer> LJIIIZ;
    public boolean LJIIJ;
    public List<C19268610Jt> LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;

    @Override // X.InterfaceC19362810iN
    public final void LIZ(int i, User user) {
    }

    @Override // X.InterfaceC19362810iN
    public final void LIZIZ(Integer num) {
    }

    @Override // X.InterfaceC19362810iN
    public final void LIZJ(int i, User user) {
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LJIILJJIL = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 6.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 5.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 3.0f);
    }

    public final DmtTextView LJ() {
        DmtTextView dmtTextView = new DmtTextView(this.LIZLLL.getContext());
        dmtTextView.setGravity(17);
        Context context = dmtTextView.getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.LIZIZ);
        if (!TiktokSkinHelper.isNightMode()) {
            gradientDrawable.setStroke((int) UIUtils.dip2Px(context, 0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060040));
        }
        dmtTextView.setBackground(gradientDrawable);
        ProfileLargeFontModeUtil.LIZ.getClass();
        dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(12));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.TextSecondary));
        dmtTextView.setPadding(PandaViewUtils.LJIIL(4.0f), 0, PandaViewUtils.LJIIL(4.0f), 0);
        return dmtTextView;
    }

    public C19268010Jn(LinearLayout linearLayout) {
        ProfileLargeFontModeUtil.LIZ.getClass();
        this.LIZ = ProfileLargeFontModeUtil.LJIILIIL(20);
        this.LIZIZ = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 2.0f);
        this.LJIIIIZZ = new HashSet();
        this.LJIIIZ = new HashSet();
        this.LJIIJ = true;
        this.LJIILIIL = "";
        Context context = linearLayout.getContext();
        this.LIZJ = context;
        this.LIZLLL = linearLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int LJFF(PersonalTagStruct personalTagStruct) {
        String backgroundColorLight;
        if (TiktokSkinHelper.isNightMode()) {
            backgroundColorLight = personalTagStruct.getBackgroundColorDark();
        } else {
            backgroundColorLight = personalTagStruct.getBackgroundColorLight();
        }
        if (backgroundColorLight != null && !backgroundColorLight.isEmpty()) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColorLight);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileTagLayoutManagerImpl", "getCommonBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZJ("ProfileTagLayoutManager", "getCommonBackgroundColor error", e);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060040);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060040);
    }

    public final List<Pair<String, Integer>> LJII(User user) {
        ArrayList arrayList = new ArrayList();
        if (user.getGender() == 0) {
            arrayList.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f1135d9), 4));
        }
        if (TextUtils.isEmpty(user.getBirthday()) || C452930Hii.LIZ(user.getBirthday()) <= 0) {
            arrayList.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f116cd1), 1));
        }
        if (user.isHideCity() || (TextUtils.isEmpty(user.getIsoCountryCode()) && TextUtils.isEmpty(user.getCity()))) {
            arrayList.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f116f6e), 2));
        }
        if (!user.isSchoolReverse() && !(!TextUtils.isEmpty(user.getSchoolName()))) {
            arrayList.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f1115d9), 3));
        }
        return arrayList;
    }

    public final int LJI(PersonalTagStruct personalTagStruct, int i) {
        String textColorLight;
        if (TiktokSkinHelper.isNightMode()) {
            textColorLight = personalTagStruct.getTextColorDark();
        } else {
            textColorLight = personalTagStruct.getTextColorLight();
        }
        if (textColorLight != null && !textColorLight.isEmpty()) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColorLight);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileTagLayoutManagerImpl", "getCommonTextColor", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZJ("ProfileTagLayoutManager", "getCommonTextColor error", e);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, i);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, i);
    }

    public static void LJIIIIZZ(C19268610Jt c19268610Jt, User user, PersonalTagStruct personalTagStruct) {
        String str;
        int i;
        if (c19268610Jt != null && user != null && personalTagStruct != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (AccountProxyService.userService().isMe(user.getUid())) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            eventMapBuilder.appendParam("enter_from", str);
            eventMapBuilder.appendParam("to_user_id", user.getUid());
            eventMapBuilder.appendParam("type", c19268610Jt.LIZ);
            eventMapBuilder.appendParam("tag_text", c19268610Jt.LIZIZ.getText());
            if (personalTagStruct.getAction() != null && !TextUtils.isEmpty(personalTagStruct.getAction())) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilder.appendParam("with_link", i);
            eventMapBuilder.appendParam(C552101ym.LIZ(personalTagStruct.getMobParams()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_social_tag_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "mobSocialTagClick", "(Lcom/ss/android/ugc/aweme/profile/util/ProfileTagLayoutManagerImpl$Tag;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/profile/model/PersonalTagStruct;)V", "0");
        }
    }

    public final void LJIIIZ(C19268610Jt c19268610Jt, User user, PersonalTagStruct personalTagStruct) {
        String str;
        if (user != null && !((HashSet) this.LJIIIZ).contains(Integer.valueOf(c19268610Jt.LIZ)) && this.LJIIJ) {
            ((HashSet) this.LJIIIZ).add(Integer.valueOf(c19268610Jt.LIZ));
            String string = c19268610Jt.LIZIZ.getText().toString();
            int i = 0;
            if (c19268610Jt.LIZ == 999 && string.isEmpty()) {
                string = this.LIZJ.getString(R.string.__res_0x7f116128, c19268610Jt.LIZIZ.getTag(R.id.u1z));
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (AccountProxyService.userService().isMe(user.getUid())) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            eventMapBuilder.appendParam("enter_from", str);
            eventMapBuilder.appendParam("to_user_id", user.getUid());
            eventMapBuilder.appendParam("type", c19268610Jt.LIZ);
            if (personalTagStruct.getAction() != null && !TextUtils.isEmpty(personalTagStruct.getAction())) {
                i = 1;
            }
            eventMapBuilder.appendParam("with_link", i);
            eventMapBuilder.appendParam("tag_text", string);
            eventMapBuilder.appendParam(C552101ym.LIZ(personalTagStruct.getMobParams()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_social_tag_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "mobSocialTagShow", "(Lcom/ss/android/ugc/aweme/profile/util/ProfileTagLayoutManagerImpl$Tag;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/profile/model/PersonalTagStruct;)V", "0");
        }
    }

    public final void LIZLLL(User user, List<C19268610Jt> list, boolean z) {
        List<PersonalTagStruct> list2;
        String lightImageUrl;
        String str;
        if (user != null && (list2 = user.personalTagList) != null) {
            this.LJIIL = new ArrayList().toString();
            for (PersonalTagStruct personalTagStruct : list2) {
                if (personalTagStruct != null && personalTagStruct.getTagType() != 0) {
                    if (personalTagStruct.getTagType() == 4) {
                        Boolean boolValueOf = Boolean.valueOf(z);
                        DmtTextView dmtTextViewLJ = LJ();
                        C19268610Jt c19268610Jt = new C19268610Jt(4, dmtTextViewLJ);
                        if (((Boolean) ProfileTagColorConfigSettings.LIZ.getValue()).booleanValue()) {
                            ((GradientDrawable) dmtTextViewLJ.getBackground()).setColor(LJFF(personalTagStruct));
                            dmtTextViewLJ.setTextColor(LJI(personalTagStruct, R.color.TextSecondary));
                        } else {
                            ((GradientDrawable) dmtTextViewLJ.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.__res_0x7f060040));
                        }
                        dmtTextViewLJ.setText(user.getSchoolName());
                        this.LJIILIIL = user.getSchoolName();
                        if (this.LJFF != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJ, new ACListenerS22S0400000_38(personalTagStruct, user, c19268610Jt, this, 3));
                        }
                        if (boolValueOf.booleanValue()) {
                            if (!TextUtils.isEmpty(user.getSchoolId())) {
                                SchoolService schoolService = SchoolService.INSTANCE;
                                if (schoolService.LJIIZILJ() != null && schoolService.LJIIZILJ().LIZ(Boolean.TRUE, "profile")) {
                                    Drawable drawable = ContextCompat.getDrawable(dmtTextViewLJ.getContext(), R.drawable.__res_0x7f085078);
                                    if (drawable != null) {
                                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                                    }
                                    dmtTextViewLJ.setCompoundDrawables(drawable, null, null, null);
                                    dmtTextViewLJ.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 1.5f));
                                    dmtTextViewLJ.setTag(4);
                                }
                            }
                        } else {
                            user.getSchoolName();
                        }
                        ArrayList arrayList = (ArrayList) list;
                        if (arrayList.size() > 0 && ((C19268610Jt) arrayList.get(arrayList.size() - 1)).LIZ == 0) {
                            arrayList.add(arrayList.size() - 1, c19268610Jt);
                        } else {
                            arrayList.add(c19268610Jt);
                        }
                        LJIIIZ(c19268610Jt, user, personalTagStruct);
                    } else if (personalTagStruct.getTagType() == 999) {
                        if (z) {
                            List<Pair<String, Integer>> listLJII = LJII(user);
                            if (!C410370FwG.LIZ(listLJII)) {
                                this.LJIIL = listLJII.toString();
                                Collections.sort(listLJII, new AComparatorS72S0000000_19(59));
                                DmtTextView dmtTextViewLJ2 = LJ();
                                C19268610Jt c19268610Jt2 = new C19268610Jt(999, dmtTextViewLJ2);
                                dmtTextViewLJ2.setTag(999);
                                LargeFontModeService.LIZ().isLargeFontMode();
                                ArrayList arrayList2 = (ArrayList) list;
                                arrayList2.size();
                                StringBuilder sb = new StringBuilder();
                                ArrayList arrayList3 = (ArrayList) listLJII;
                                int iMin = Math.min(arrayList3.size(), 2);
                                sb.append((String) ((Pair) arrayList3.get(0)).first);
                                for (int i = 1; i < iMin; i++) {
                                    sb.append("、");
                                    sb.append((String) ((Pair) arrayList3.get(i)).first);
                                }
                                c19268610Jt2.LIZIZ.setTag(R.id.u1z, sb.toString());
                                Drawable drawable2 = ContextCompat.getDrawable(c19268610Jt2.LIZIZ.getContext(), R.drawable.__res_0x7f084fb0);
                                if (drawable2 != null) {
                                    float intrinsicWidth = drawable2.getIntrinsicWidth();
                                    ProfileLargeFontModeUtil.LIZ.getClass();
                                    drawable2.setBounds(0, 0, (int) (intrinsicWidth * ProfileLargeFontModeUtil.LJIJJ()), (int) (drawable2.getIntrinsicHeight() * ProfileLargeFontModeUtil.LJIJJ()));
                                }
                                c19268610Jt2.LIZIZ.setCompoundDrawables(drawable2, null, null, null);
                                c19268610Jt2.LIZIZ.setCompoundDrawablePadding(PandaViewUtils.LJIIL(4.0f));
                                if (((Boolean) ProfileTagColorConfigSettings.LIZ.getValue()).booleanValue()) {
                                    ((GradientDrawable) c19268610Jt2.LIZIZ.getBackground()).setColor(LJFF(personalTagStruct));
                                    c19268610Jt2.LIZIZ.setTextColor(LJI(personalTagStruct, R.color.__res_0x7f060198));
                                } else {
                                    ((GradientDrawable) c19268610Jt2.LIZIZ.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060040));
                                    c19268610Jt2.LIZIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060198));
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19268610Jt2.LIZIZ, new ACListenerS22S0400000_38(personalTagStruct, user, c19268610Jt2, this, 4));
                                arrayList2.add(c19268610Jt2);
                                LJIIIZ(c19268610Jt2, user, personalTagStruct);
                            }
                        }
                    } else {
                        int tagType = personalTagStruct.getTagType();
                        DmtTextView dmtTextViewLJ3 = LJ();
                        final C19268610Jt c19268610Jt3 = new C19268610Jt(tagType, dmtTextViewLJ3);
                        if (((Boolean) ProfileTagColorConfigSettings.LIZ.getValue()).booleanValue()) {
                            ((GradientDrawable) dmtTextViewLJ3.getBackground()).setColor(LJFF(personalTagStruct));
                            dmtTextViewLJ3.setTextColor(LJI(personalTagStruct, R.color.TextSecondary));
                        } else {
                            ((GradientDrawable) dmtTextViewLJ3.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.__res_0x7f060040));
                        }
                        if (TiktokSkinHelper.isNightMode()) {
                            lightImageUrl = personalTagStruct.getTagImageUrl();
                        } else {
                            lightImageUrl = personalTagStruct.getLightImageUrl();
                        }
                        if (!TextUtils.isEmpty(lightImageUrl)) {
                            Uri uri = Uri.parse(lightImageUrl);
                            if (this.LJ == null) {
                                ShapeDrawable shapeDrawable = new ShapeDrawable();
                                this.LJ = shapeDrawable;
                                ProfileLargeFontModeUtil.LIZ.getClass();
                                shapeDrawable.setIntrinsicWidth(ProfileLargeFontModeUtil.LJIILIIL(12));
                                this.LJ.setIntrinsicHeight(ProfileLargeFontModeUtil.LJIILIIL(12));
                                this.LJ.setAlpha(0);
                            }
                            dmtTextViewLJ3.setCompoundDrawablesWithIntrinsicBounds(this.LJ, (Drawable) null, (Drawable) null, (Drawable) null);
                            dmtTextViewLJ3.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 4.0f));
                            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                            lightenImageRequestBuilderLIZJ.with(this.LIZJ);
                            lightenImageRequestBuilderLIZJ.resize(PandaViewUtils.LJIIL(12.0f), PandaViewUtils.LJIIL(12.0f));
                            lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.10Jp
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    BitmapDrawable bitmapDrawable = new BitmapDrawable(this.b.LIZJ.getResources(), bitmap);
                                    ProfileLargeFontModeUtil.LIZ.getClass();
                                    bitmapDrawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12));
                                    c19268610Jt3.LIZIZ.setCompoundDrawables(bitmapDrawable, null, null, null);
                                    c19268610Jt3.LIZIZ.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.b.LIZJ, 4.0f));
                                }
                            });
                        }
                        if (!((HashSet) this.LJIIIIZZ).contains(Integer.valueOf(personalTagStruct.getTagType())) && personalTagStruct.getTagType() == 0) {
                            ((HashSet) this.LJIIIIZZ).add(Integer.valueOf(personalTagStruct.getTagType()));
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            if (AccountProxyService.userService().isMe(user.getUid())) {
                                str = "personal_homepage";
                            } else {
                                str = "others_homepage";
                            }
                            eventMapBuilder.appendParam("enter_from", str);
                            eventMapBuilder.appendParam("link_type", personalTagStruct.getLinkype());
                            eventMapBuilder.appendParam("label_type", "personal_info_label");
                            eventMapBuilder.appendParam("author_id", user.getUid());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "logShowForTag", "(Lcom/ss/android/ugc/aweme/profile/model/PersonalTagStruct;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                        }
                        ViewCompat.setAccessibilityDelegate(dmtTextViewLJ3, new AccessibilityDelegateCompat() { // from class: X.0hEC
                            @Override // androidx.core.view.AccessibilityDelegateCompat
                            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                                accessibilityNodeInfoCompat.setRoleDescription("");
                                accessibilityNodeInfoCompat.setHintText("");
                            }
                        });
                        dmtTextViewLJ3.setText(personalTagStruct.getText());
                        if (!TextUtils.isEmpty(personalTagStruct.getAction())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJ3, new ACListenerS22S0400000_38(personalTagStruct, user, c19268610Jt3, this, 5));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(personalTagStruct.getText());
                            sb2.append(dmtTextViewLJ3.getContext().getString(R.string.__res_0x7f116d4a));
                            dmtTextViewLJ3.setContentDescription(StringBuilderCache.release(sb2));
                        } else if (z && personalTagStruct.getTagType() != 6) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJ3, new ACListenerS22S0400000_38(personalTagStruct, user, c19268610Jt3, this, 2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(personalTagStruct.getText());
                            sb3.append(dmtTextViewLJ3.getContext().getString(R.string.__res_0x7f116d4a));
                            dmtTextViewLJ3.setContentDescription(StringBuilderCache.release(sb3));
                        }
                        ((ArrayList) list).add(c19268610Jt3);
                        LJIIIZ(c19268610Jt3, user, personalTagStruct);
                    }
                }
            }
        }
    }
}
