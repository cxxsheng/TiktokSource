package X;

import Y.ACListenerS50S0200000_38;
import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.HometownStruct;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.LocationStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19268110Jo implements InterfaceC19362810iN {
    public static final int LJIIJJI;
    public static final int LJIIL;
    public static final int LJIILIIL;
    public final int LIZ;
    public final int LIZIZ;
    public final Context LIZJ;
    public final LinearLayout LIZLLL;
    public final boolean LJ;
    public ShapeDrawable LJFF;
    public Integer LJI;
    public int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    public final int LJIIIIZZ() {
        if (this.LJIIJ) {
            return R.color.__res_0x7f060078;
        }
        if (this.LJIIIIZZ) {
            return R.color.BGInputReverse;
        }
        return R.color.__res_0x7f060040;
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LJIIJJI = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 6.0f);
        LJIIL = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 5.0f);
        LJIILIIL = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 3.0f);
    }

    public final DmtTextView LJI() {
        int i;
        DmtTextView dmtTextView = new DmtTextView(this.LIZLLL.getContext());
        int i2 = LJIIL;
        dmtTextView.setPadding(i2, 0, i2, 0);
        dmtTextView.setTextSize(1, 11.0f);
        Resources resources = this.LIZJ.getResources();
        if (this.LJIIJ) {
            i = R.color.__res_0x7f060095;
        } else if (this.LJIIIIZZ) {
            i = R.color.TextReverse2;
        } else {
            i = R.color.__res_0x7f06028d;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
        dmtTextView.setGravity(17);
        Context context = dmtTextView.getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.LIZIZ);
        if (!TiktokSkinHelper.isNightMode()) {
            gradientDrawable.setStroke((int) UIUtils.dip2Px(context, 0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060040));
        }
        dmtTextView.setBackground(gradientDrawable);
        return dmtTextView;
    }

    @Override // X.InterfaceC19362810iN
    public final void LIZIZ(Integer num) {
        this.LJI = num;
    }

    public final boolean LJIIJJI(User user) {
        if (user.getShowGenderStrategy() == 0 && user.getGender() == 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ(User user) {
        if (user.getUserAge() != null && user.getUserAge().intValue() > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL(User user) {
        if (!user.isHideCity()) {
            if (!TextUtils.isEmpty(user.getIsoCountryCode()) || !TextUtils.isEmpty(user.getCity())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Drawable LJIIIZ(int i) {
        int i2;
        Context context = this.LIZJ;
        if (context == null) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            i2 = R.drawable.__res_0x7f0850b8;
        } else {
            i2 = R.drawable.__res_0x7f0850ab;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i2);
        if (this.LJI != null && drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, this.LJI.intValue()));
            return drawableMutate;
        }
        return drawable;
    }

    public static int LJIILIIL(C19268510Js c19268510Js) {
        Drawable drawable;
        if (TextUtils.isEmpty(c19268510Js.LIZIZ)) {
            return 0;
        }
        int iMeasureText = ((int) c19268510Js.LIZJ.getPaint().measureText(c19268510Js.LIZIZ)) + c19268510Js.LIZJ.getPaddingLeft() + c19268510Js.LIZJ.getPaddingRight();
        int i = c19268510Js.LIZ;
        if (i == 1 || i == 0) {
            Drawable[] compoundDrawables = c19268510Js.LIZJ.getCompoundDrawables();
            if (compoundDrawables.length > 0 && (drawable = compoundDrawables[0]) != null) {
                return iMeasureText + drawable.getIntrinsicWidth() + LJIILIIL;
            }
        }
        return iMeasureText;
    }

    public static String LJFF(User user) {
        if (TextUtils.isEmpty(user.getIsoCountryCode())) {
            return user.getCity();
        }
        if (!TextUtils.equals(user.getIsoCountryCode(), "CN")) {
            return user.getCountry();
        }
        if (TextUtils.equals(user.getProvince(), "台湾")) {
            return user.getProvince();
        }
        if (TextUtils.isEmpty(user.getProvince()) && (TextUtils.equals(user.getCityName(), "香港") || TextUtils.equals(user.getCityName(), "澳门"))) {
            return user.getCityName();
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(user.getProvince())) {
            arrayList.add(user.getProvince());
        }
        if (!TextUtils.isEmpty(user.getCityName()) && !TextUtils.equals(user.getProvince(), user.getCityName())) {
            arrayList.add(user.getCityName());
        }
        if (!TextUtils.isEmpty(user.getDistrict())) {
            arrayList.add(user.getDistrict());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (i == 2) {
                return sb.toString();
            }
            if (i != 0) {
                sb.append("·");
            }
            i++;
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // X.InterfaceC19362810iN
    public final void LIZ(int i, User user) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZLLL);
        this.LIZLLL.setVisibility(0);
        if (user == null) {
            return;
        }
        LJ(i, LJII(user, false));
    }

    public final void LJ(int i, List<C19268510Js> list) {
        Collections.sort(list, new Comparator<C19268510Js>() { // from class: X.10Ju
            @Override // java.util.Comparator
            public final int compare(C19268510Js c19268510Js, C19268510Js c19268510Js2) {
                return c19268510Js.LIZ - c19268510Js2.LIZ;
            }
        });
        this.LJII = i;
        if (list.isEmpty()) {
            this.LIZLLL.setVisibility(8);
            return;
        }
        int iLJIILIIL = 0;
        int iLJIILIIL2 = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C19268510Js c19268510Js = list.get(i2);
            int i3 = c19268510Js.LIZ;
            if (i3 == 3) {
                iLJIILIIL = LJIILIIL(c19268510Js);
            } else if (i3 == 10) {
                iLJIILIIL2 = LJIILIIL(c19268510Js);
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            C19268510Js c19268510Js2 = list.get(i4);
            int iLJIILIIL3 = LJIILIIL(c19268510Js2);
            int i5 = this.LJII;
            if (iLJIILIIL3 <= i5 && (c19268510Js2.LIZ != 3 || iLJIILIIL + iLJIILIIL2 + LJIIJJI <= i5 || iLJIILIIL >= i5 || iLJIILIIL2 >= i5)) {
                int i6 = LJIIJJI;
                this.LJII = i5 - (iLJIILIIL3 + i6);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, this.LIZ);
                if (i4 > 0) {
                    layoutParams.leftMargin = i6;
                }
                if (this.LJ) {
                    layoutParams.setMarginStart(i6);
                }
                if (!this.LJIIIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19268510Js2.LIZJ, null);
                    c19268510Js2.LIZJ.setClickable(false);
                }
                this.LIZLLL.addView(c19268510Js2.LIZJ, layoutParams);
            }
        }
        this.LIZLLL.invalidate();
    }

    public final void LIZLLL(User user, List<C19268510Js> list) {
        String lightImageUrl;
        String str;
        if (user.getPersonalTagList() != null) {
            for (PersonalTagStruct personalTagStruct : user.getPersonalTagList()) {
                DmtTextView dmtTextViewLJI = LJI();
                final C19268510Js c19268510Js = new C19268510Js(10000, dmtTextViewLJI);
                ((GradientDrawable) dmtTextViewLJI.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                if (TiktokSkinHelper.isNightMode()) {
                    lightImageUrl = personalTagStruct.getTagImageUrl();
                } else {
                    lightImageUrl = personalTagStruct.getLightImageUrl();
                }
                if (!TextUtils.isEmpty(lightImageUrl)) {
                    Uri uri = Uri.parse(lightImageUrl);
                    if (this.LJFF == null) {
                        ShapeDrawable shapeDrawable = new ShapeDrawable();
                        this.LJFF = shapeDrawable;
                        shapeDrawable.setIntrinsicWidth(PandaViewUtils.LJIIL(12.0f));
                        this.LJFF.setIntrinsicHeight(PandaViewUtils.LJIIL(12.0f));
                        this.LJFF.setAlpha(0);
                    }
                    dmtTextViewLJI.setCompoundDrawablesWithIntrinsicBounds(this.LJFF, (Drawable) null, (Drawable) null, (Drawable) null);
                    dmtTextViewLJI.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 4.0f));
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                    lightenImageRequestBuilderLIZJ.with(this.LIZJ);
                    lightenImageRequestBuilderLIZJ.resize(PandaViewUtils.LJIIL(12.0f), PandaViewUtils.LJIIL(12.0f));
                    lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.10Jq
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            c19268510Js.LIZJ.setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(this.b.LIZJ.getResources(), bitmap), (Drawable) null, (Drawable) null, (Drawable) null);
                            c19268510Js.LIZJ.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.b.LIZJ, 4.0f));
                        }
                    });
                }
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
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.RecommendTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.RecommendTagLayoutManagerImpl", "addCommonTag", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/util/List;)V", "0");
                dmtTextViewLJI.setText(personalTagStruct.getText());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJI, new ACListenerS50S0200000_38(user, personalTagStruct, 23));
                ((ArrayList) list).add(c19268510Js);
            }
        }
    }

    @Override // X.InterfaceC19362810iN
    public final void LIZJ(int i, User user) {
        List<C19268510Js> listLJII;
        boolean z;
        int i2;
        CharSequence string;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZLLL);
        this.LIZLLL.setVisibility(0);
        if (user == null) {
            return;
        }
        if (AccountProxyService.userService().isMe(user.getUid())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (LJIIJJI(user) && user.getShowGenderStrategy() != 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                boolean zLJIIJ = LJIIJ(user);
                int i3 = !zLJIIJ ? 1 : 0;
                if (zLJIIJ) {
                    string = this.LIZJ.getString(R.string.__res_0x7f11038d, user.getUserAge());
                } else {
                    Context context = this.LIZJ;
                    int gender = user.getGender();
                    if (gender != 1) {
                        if (gender != 2) {
                            i2 = 0;
                        } else {
                            i2 = R.string.__res_0x7f113068;
                        }
                    } else {
                        i2 = R.string.__res_0x7f11566b;
                    }
                    string = context.getString(i2);
                }
                DmtTextView dmtTextViewLJI = LJI();
                C19268510Js c19268510Js = new C19268510Js(i3, dmtTextViewLJI);
                GradientDrawable gradientDrawable = (GradientDrawable) dmtTextViewLJI.getBackground();
                Resources resources = this.LIZJ.getResources();
                user.getGender();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, LJIIIIZZ()));
                dmtTextViewLJI.setCompoundDrawablesWithIntrinsicBounds(LJIIIZ(user.getGender()), (Drawable) null, (Drawable) null, (Drawable) null);
                dmtTextViewLJI.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 1.5f));
                dmtTextViewLJI.setText(string);
                arrayList.add(c19268510Js);
            } else if (LJIIJ(user)) {
                DmtTextView dmtTextViewLJI2 = LJI();
                C19268510Js c19268510Js2 = new C19268510Js(2, dmtTextViewLJI2);
                GradientDrawable gradientDrawable2 = (GradientDrawable) dmtTextViewLJI2.getBackground();
                Resources resources2 = this.LIZJ.getResources();
                user.getGender();
                gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, LJIIIIZZ()));
                dmtTextViewLJI2.setText(this.LIZJ.getString(R.string.__res_0x7f11038d, user.getUserAge()));
                arrayList.add(c19268510Js2);
            }
            if (!LJIIJJI(user)) {
                arrayList2.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f1135d9), 4));
            }
            if (TextUtils.isEmpty(user.getBirthday()) || C452930Hii.LIZ(user.getBirthday()) <= 0) {
                arrayList2.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f116cd1), 1));
            }
            int i4 = 3;
            if (C2401111IsM.LIZIZ.LLFFF()) {
                if (LJIIL(user)) {
                    DmtTextView dmtTextViewLJI3 = LJI();
                    C19268510Js c19268510Js3 = new C19268510Js(3, dmtTextViewLJI3);
                    ((GradientDrawable) dmtTextViewLJI3.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                    String strLJFF = LJFF(user);
                    if (!TextUtils.isEmpty(strLJFF)) {
                        dmtTextViewLJI3.setText(this.LIZJ.getString(R.string.__res_0x7f116f72, strLJFF));
                        arrayList.add(c19268510Js3);
                    }
                } else {
                    arrayList2.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f116f6e), 2));
                }
                if (!LJIIL(user) && user.getHometownVisible() == 0 && user.getHometownStruct() != null) {
                    DmtTextView dmtTextViewLJI4 = LJI();
                    C19268510Js c19268510Js4 = new C19268510Js(3, dmtTextViewLJI4);
                    ((GradientDrawable) dmtTextViewLJI4.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                    HometownStruct hometownStruct = user.getHometownStruct();
                    Intrinsics.checkNotNullParameter(hometownStruct, "hometownStruct");
                    String strLIZ = C1323800kRb.LIZ(new LocationStruct(hometownStruct.country, hometownStruct.province, hometownStruct.city, hometownStruct.district), 2);
                    if (!TextUtils.isEmpty(strLIZ)) {
                        dmtTextViewLJI4.setText(this.LIZJ.getString(R.string.__res_0x7f116f3f, strLIZ));
                        arrayList.add(c19268510Js4);
                    }
                } else if (user.getHometownStruct() == null && user.getHometownVisible() == 0 && LJIIL(user)) {
                    arrayList2.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f116f3c), 2));
                }
            } else if (LJIIL(user)) {
                DmtTextView dmtTextViewLJI5 = LJI();
                C19268510Js c19268510Js5 = new C19268510Js(3, dmtTextViewLJI5);
                ((GradientDrawable) dmtTextViewLJI5.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                CharSequence charSequenceLJFF = LJFF(user);
                if (!TextUtils.isEmpty(charSequenceLJFF)) {
                    dmtTextViewLJI5.setText(charSequenceLJFF);
                    arrayList.add(c19268510Js5);
                }
            } else {
                arrayList2.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f116f6e), 2));
            }
            if ((!TextUtils.isEmpty(user.getSchoolName())) && user.getSchoolInfoShowRange() != 3) {
                DmtTextView dmtTextViewLJI6 = LJI();
                C19268510Js c19268510Js6 = new C19268510Js(10, dmtTextViewLJI6);
                ((GradientDrawable) dmtTextViewLJI6.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                dmtTextViewLJI6.setText(user.getSchoolName());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJI6, null);
                if (!TextUtils.isEmpty(user.getSchoolId())) {
                    SchoolService schoolService = SchoolService.INSTANCE;
                    if (schoolService.LJIIZILJ() != null && schoolService.LJIIZILJ().LIZ(Boolean.TRUE, "profile")) {
                        dmtTextViewLJI6.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f085078, 0, 0, 0);
                        dmtTextViewLJI6.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 1.5f));
                        dmtTextViewLJI6.setTag(10);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJI6, null);
                arrayList.add(c19268510Js6);
            } else if (!(!TextUtils.isEmpty(user.getSchoolName()))) {
                arrayList2.add(new Pair(this.LIZJ.getString(R.string.__res_0x7f1115d9), 3));
            }
            LIZLLL(user, arrayList);
            listLJII = arrayList;
            if (arrayList2.size() > 0) {
                Collections.sort(arrayList2, new AComparatorS72S0000000_19(60));
                DmtTextView dmtTextViewLJI7 = LJI();
                C19268510Js c19268510Js7 = new C19268510Js(10001, dmtTextViewLJI7);
                if (!LargeFontModeService.LIZ().isLargeFontMode()) {
                    i4 = 4;
                }
                if (arrayList.size() < i4) {
                    StringBuilder sb = new StringBuilder();
                    int iMin = Math.min(arrayList2.size(), 2);
                    sb.append((String) ((Pair) arrayList2.get(0)).first);
                    for (int i5 = 1; i5 < iMin; i5++) {
                        sb.append("、");
                        sb.append((String) ((Pair) arrayList2.get(i5)).first);
                    }
                    c19268510Js7.LIZJ.setText(this.LIZJ.getString(R.string.__res_0x7f116128, sb.toString()));
                } else {
                    dmtTextViewLJI7.setText(R.string.__res_0x7f116129);
                }
                ((GradientDrawable) c19268510Js7.LIZJ.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.__res_0x7f060040));
                c19268510Js7.LIZJ.setCompoundDrawablePadding(4);
                c19268510Js7.LIZJ.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f084fb0, 0, 0, 0);
                c19268510Js7.LIZJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.__res_0x7f06028d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19268510Js7.LIZJ, null);
                arrayList.add(c19268510Js7);
                listLJII = arrayList;
            }
        } else {
            listLJII = LJII(user, true);
        }
        LJ(i, listLJII);
    }

    public final List<C19268510Js> LJII(User user, boolean z) {
        int i;
        ArrayList arrayList = new ArrayList();
        if (AccountProxyService.userService().isLogin()) {
            int i2 = 0;
            if (LJIIJJI(user) && LJIIJ(user)) {
                DmtTextView dmtTextViewLJI = LJI();
                C19268510Js c19268510Js = new C19268510Js(0, dmtTextViewLJI);
                GradientDrawable gradientDrawable = (GradientDrawable) dmtTextViewLJI.getBackground();
                Resources resources = this.LIZJ.getResources();
                user.getGender();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, LJIIIIZZ()));
                if (user.getShowGenderStrategy() != 1) {
                    dmtTextViewLJI.setCompoundDrawablesWithIntrinsicBounds(LJIIIZ(user.getGender()), (Drawable) null, (Drawable) null, (Drawable) null);
                    dmtTextViewLJI.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 1.5f));
                }
                c19268510Js.LIZIZ = this.LIZJ.getString(R.string.__res_0x7f11038d, user.getUserAge());
                dmtTextViewLJI.setText(this.LIZJ.getString(R.string.__res_0x7f11038d, user.getUserAge()));
                arrayList.add(c19268510Js);
            } else if (LJIIJJI(user) && user.getShowGenderStrategy() != 1) {
                DmtTextView dmtTextViewLJI2 = LJI();
                C19268510Js c19268510Js2 = new C19268510Js(1, dmtTextViewLJI2);
                GradientDrawable gradientDrawable2 = (GradientDrawable) dmtTextViewLJI2.getBackground();
                Resources resources2 = this.LIZJ.getResources();
                user.getGender();
                gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, LJIIIIZZ()));
                dmtTextViewLJI2.setCompoundDrawablesWithIntrinsicBounds(LJIIIZ(user.getGender()), (Drawable) null, (Drawable) null, (Drawable) null);
                dmtTextViewLJI2.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.LIZJ, 1.5f));
                int gender = user.getGender();
                if (gender != 1) {
                    if (gender != 2) {
                        i = 0;
                    } else {
                        i = R.string.__res_0x7f113068;
                    }
                } else {
                    i = R.string.__res_0x7f11566b;
                }
                dmtTextViewLJI2.setText(i);
                Context context = this.LIZJ;
                int gender2 = user.getGender();
                if (gender2 != 1) {
                    if (gender2 == 2) {
                        i2 = R.string.__res_0x7f113068;
                    }
                } else {
                    i2 = R.string.__res_0x7f11566b;
                }
                c19268510Js2.LIZIZ = context.getString(i2);
                arrayList.add(c19268510Js2);
            } else if (LJIIJ(user)) {
                DmtTextView dmtTextViewLJI3 = LJI();
                C19268510Js c19268510Js3 = new C19268510Js(2, dmtTextViewLJI3);
                GradientDrawable gradientDrawable3 = (GradientDrawable) dmtTextViewLJI3.getBackground();
                Resources resources3 = this.LIZJ.getResources();
                user.getGender();
                gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, LJIIIIZZ()));
                dmtTextViewLJI3.setText(this.LIZJ.getString(R.string.__res_0x7f11038d, user.getUserAge()));
                c19268510Js3.LIZIZ = this.LIZJ.getString(R.string.__res_0x7f11038d, user.getUserAge());
                arrayList.add(c19268510Js3);
            }
            if (LJIIL(user)) {
                String strLJFF = LJFF(user);
                if (!TextUtils.isEmpty(strLJFF)) {
                    DmtTextView dmtTextViewLJI4 = LJI();
                    C19268510Js c19268510Js4 = new C19268510Js(3, dmtTextViewLJI4);
                    ((GradientDrawable) dmtTextViewLJI4.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                    dmtTextViewLJI4.setText(strLJFF);
                    c19268510Js4.LIZIZ = strLJFF;
                    arrayList.add(c19268510Js4);
                }
            }
            if (C2401111IsM.LIZIZ.LLFFF() && !TextUtils.isEmpty(user.getHometownFellowship())) {
                DmtTextView dmtTextViewLJI5 = LJI();
                C19268510Js c19268510Js5 = new C19268510Js(3, dmtTextViewLJI5);
                ((GradientDrawable) dmtTextViewLJI5.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                dmtTextViewLJI5.setText(user.getHometownFellowship());
                c19268510Js5.LIZIZ = user.getHometownFellowship();
                arrayList.add(c19268510Js5);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("profile_type", 1);
                eventMapBuilderNewBuilder.appendParam("tag_type", "tongxiang");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_profile_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.RecommendTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.RecommendTagLayoutManagerImpl", "createTagsForOther", "(Lcom/ss/android/ugc/aweme/profile/model/User;Z)Ljava/util/List;", "0");
            }
            if (!TextUtils.isEmpty(user.getSchoolName())) {
                DmtTextView dmtTextViewLJI6 = LJI();
                C19268510Js c19268510Js6 = new C19268510Js(10, dmtTextViewLJI6);
                ((GradientDrawable) dmtTextViewLJI6.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), LJIIIIZZ()));
                dmtTextViewLJI6.setText(user.getSchoolName());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJI6, null);
                c19268510Js6.LIZIZ = user.getSchoolName();
                arrayList.add(c19268510Js6);
            }
        }
        if (z) {
            LIZLLL(user, arrayList);
        }
        return arrayList;
    }

    public C19268110Jo(final LinearLayout linearLayout, final int i, boolean z, boolean z2, boolean z3) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LIZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 20.0f);
        this.LIZIZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 2.0f);
        this.LJ = false;
        this.LJI = null;
        this.LJII = UserPublishActiveness.INVALID_VALUE;
        this.LJIIIIZZ = false;
        this.LJIIIZ = true;
        this.LJIIJ = false;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = z3;
        Context context = linearLayout.getContext();
        this.LIZJ = context;
        this.LIZLLL = linearLayout;
        if (i < Integer.MAX_VALUE) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(linearLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10Jr
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int childCount = linearLayout.getChildCount() - 1;
                    int i2 = 0;
                    int measuredWidth = 0;
                    while (true) {
                        if (i2 >= linearLayout.getChildCount()) {
                            break;
                        }
                        measuredWidth += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2).getMeasuredWidth();
                        if (i2 > 0) {
                            measuredWidth += C19268110Jo.LJIIJJI;
                        }
                        if (measuredWidth >= i) {
                            childCount = i2 - 1;
                            break;
                        }
                        i2++;
                    }
                    while (true) {
                        childCount++;
                        if (childCount < linearLayout.getChildCount()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, childCount);
                        } else {
                            linearLayout.invalidate();
                            return;
                        }
                    }
                }
            });
            this.LJ = C1069280dp5.LIZ(linearLayout.getContext());
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
