package com.bytedance.android.live.revlink.impl.multianchor.ui;

import X.C0XNL;
import X.C1621630sBy;
import X.C175E;
import X.C20901916k2;
import X.C210116174d;
import X.C21248617yr;
import X.InterfaceC20907116ks;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class TeamPkMatchView extends ConstraintLayout {
    public static final /* synthetic */ int l = 0;
    public final InterfaceC20907116ks a;
    public C175E b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final ImageView i;
    public final HSImageView j;
    public boolean k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Gender {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Gender[] $VALUES;
        public static final Gender FEMALE;
        public static final Gender MALE;
        public static final Gender UNKNOWN;

        public static EnumEntries<Gender> getEntries() {
            return $ENTRIES;
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        static {
            Gender gender = new Gender("MALE", 0);
            MALE = gender;
            Gender gender2 = new Gender("FEMALE", 1);
            FEMALE = gender2;
            Gender gender3 = new Gender("UNKNOWN", 2);
            UNKNOWN = gender3;
            Gender[] genderArr = {gender, gender2, gender3};
            $VALUES = genderArr;
            $ENTRIES = EnumEntriesKt.enumEntries(genderArr);
        }

        public static Gender valueOf(String str) {
            return (Gender) Enum.valueOf(Gender.class, str);
        }

        public Gender(String str, int i) {
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_team_pk_match_view_bg.png");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/ttlive_team_compete_match_view_bg.png");
        StringBuilderCache.release(sb2);
        new C210116174d((IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class)), "", Gender.UNKNOWN, 0, false, false, 0, (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class)), false);
    }

    public final void setChangeTeamSupportCallback(C175E changeTeamSupportCallback) {
        Intrinsics.checkNotNullParameter(changeTeamSupportCallback, "changeTeamSupportCallback");
        this.b = changeTeamSupportCallback;
    }

    public static void E1(List list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size() - 1;
        int size2 = list.size();
        int i = 0;
        while (true) {
            if (i >= size2) {
                break;
            }
            if (((C210116174d) arrayList.get(i)).LJIIIIZZ) {
                size = i;
                break;
            }
            i++;
        }
        if (size != arrayList.size() - 1) {
            Collections.swap(list, arrayList.size() - 1, size);
        }
    }

    public static void H1(List list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((C210116174d) arrayList.get(i)).LJIIIIZZ) {
                if (i != 0) {
                    Collections.swap(list, 0, i);
                    return;
                }
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.ui.TeamPkMatchView", "com_bytedance_android_live_revlink_impl_multianchor_ui_TeamPkMatchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBattleConfigSetting(IBattleConfigSetting iBattleConfigSetting) {
        long type;
        IBattleShellConfig shellConfig;
        String name;
        IBattleShellConfig shellConfig2;
        if (iBattleConfigSetting != null && (shellConfig2 = iBattleConfigSetting.getShellConfig()) != null) {
            type = shellConfig2.getType();
        } else {
            type = 0;
        }
        ImageView imageView = null;
        if (type > 0 && iBattleConfigSetting != null && (shellConfig = iBattleConfigSetting.getShellConfig()) != null && (name = shellConfig.getName()) != null && name.length() > 0) {
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsImage");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f086bcc);
            ImageView imageView3 = this.i;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsImage");
            } else {
                imageView = imageView3;
            }
            UIUtils.updateLayout(imageView, UtilityKotlinExtentionsKt.LJIIJ(36), UtilityKotlinExtentionsKt.LJIIJ(17));
            return;
        }
        ImageView imageView4 = this.i;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsImage");
            imageView4 = null;
        }
        imageView4.setImageResource(R.drawable.__res_0x7f086bcb);
        ImageView imageView5 = this.i;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsImage");
        } else {
            imageView = imageView5;
        }
        UIUtils.updateLayout(imageView, UtilityKotlinExtentionsKt.LJIIJ(30), UtilityKotlinExtentionsKt.LJIIJ(18));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        super.onMeasure(i, i2);
        HSImageView hSImageView = this.j;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImage");
            hSImageView = null;
        }
        hSImageView.measure(View.MeasureSpec.makeMeasureSpec(C1621630sBy.LIZJ(375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(C1621630sBy.LIZJ(111.0f), 1073741824));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamPkMatchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C20901916k2.LJIJI();
        this.k = true;
        setWillNotDraw(false);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4194, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z2o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o6x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
    }

    public final void I1(List team1, List team2) {
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(team1, "team1");
        Intrinsics.checkNotNullParameter(team2, "team2");
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
            linearLayout2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        LinearLayout linearLayout3 = this.g;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
            linearLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
        LinearLayout linearLayout4 = this.h;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
            linearLayout4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout4);
        this.k = false;
        C175E c175e = this.b;
        if (c175e != null && c175e.isTeamChangeRequest()) {
            E1(team1);
            E1(team2);
        } else {
            H1(team1);
            H1(team2);
        }
        ArrayList arrayList = (ArrayList) team1;
        ArrayList arrayList2 = (ArrayList) team2;
        if (arrayList.size() + arrayList2.size() > 6) {
            HSImageView hSImageView = this.j;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImage");
                hSImageView = null;
            }
            hSImageView.setActualImageResource(R.drawable.__res_0x7f08655c);
        } else {
            HSImageView hSImageView2 = this.j;
            if (hSImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImage");
                hSImageView2 = null;
            }
            hSImageView2.setActualImageResource(R.drawable.__res_0x7f08655b);
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) team1, (Iterable) team2);
        if (listPlus.size() <= 4) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(50);
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(40);
        }
        boolean z = true;
        if ((arrayList.size() == 1 && ((C210116174d) arrayList.get(0)).LJIIIIZZ) || (arrayList2.size() == 1 && ((C210116174d) arrayList2.get(0)).LJIIIIZZ)) {
            z = false;
        }
        if (listPlus.size() <= 6) {
            LinearLayout linearLayout5 = this.d;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
                linearLayout5 = null;
            }
            linearLayout5.setVisibility(0);
            LinearLayout linearLayout6 = this.g;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
                linearLayout6 = null;
            }
            linearLayout6.setVisibility(0);
            LinearLayout linearLayout7 = this.e;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
                linearLayout7 = null;
            }
            linearLayout7.setVisibility(8);
            LinearLayout linearLayout8 = this.h;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
                linearLayout8 = null;
            }
            linearLayout8.setVisibility(8);
            LinearLayout linearLayout9 = this.c;
            if (linearLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftContainer");
                linearLayout9 = null;
            }
            ViewGroup.LayoutParams layoutParams = linearLayout9.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).weight = arrayList.size();
            LinearLayout linearLayout10 = this.f;
            if (linearLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightContainer");
                linearLayout10 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = linearLayout10.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).weight = arrayList2.size();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                LinearLayout linearLayout11 = this.d;
                if (linearLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
                    linearLayout11 = null;
                }
                D1(linearLayout11, (C210116174d) arrayList.get(i), iLJIIJ, z);
            }
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                LinearLayout linearLayout12 = this.g;
                if (linearLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
                    linearLayout12 = null;
                }
                D1(linearLayout12, (C210116174d) arrayList2.get(i2), iLJIIJ, z);
            }
            return;
        }
        LinearLayout linearLayout13 = this.d;
        if (linearLayout13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
            linearLayout13 = null;
        }
        linearLayout13.setVisibility(0);
        LinearLayout linearLayout14 = this.g;
        if (linearLayout14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
            linearLayout14 = null;
        }
        linearLayout14.setVisibility(0);
        LinearLayout linearLayout15 = this.e;
        if (linearLayout15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
            linearLayout15 = null;
        }
        linearLayout15.setVisibility(0);
        LinearLayout linearLayout16 = this.h;
        if (linearLayout16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
            linearLayout16 = null;
        }
        linearLayout16.setVisibility(0);
        int iMax = Math.max(arrayList.size(), arrayList2.size());
        for (int i3 = 0; i3 < iMax; i3++) {
            if (i3 < arrayList.size()) {
                LinearLayout linearLayout17 = this.d;
                if (linearLayout17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
                    linearLayout17 = null;
                }
                int childCount = linearLayout17.getChildCount();
                LinearLayout linearLayout18 = this.g;
                if (linearLayout18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
                    linearLayout18 = null;
                }
                if (childCount + linearLayout18.getChildCount() < 6) {
                    LinearLayout linearLayout19 = this.d;
                    if (linearLayout19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
                        linearLayout19 = null;
                    }
                    D1(linearLayout19, (C210116174d) arrayList.get(i3), iLJIIJ, z);
                } else {
                    LinearLayout linearLayout20 = this.e;
                    if (linearLayout20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
                        linearLayout20 = null;
                    }
                    D1(linearLayout20, (C210116174d) arrayList.get(i3), iLJIIJ, z);
                }
            }
            if (i3 < arrayList2.size()) {
                LinearLayout linearLayout21 = this.d;
                if (linearLayout21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
                    linearLayout21 = null;
                }
                int childCount2 = linearLayout21.getChildCount();
                LinearLayout linearLayout22 = this.g;
                if (linearLayout22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
                    linearLayout22 = null;
                }
                if (childCount2 + linearLayout22.getChildCount() < 6) {
                    LinearLayout linearLayout23 = this.g;
                    if (linearLayout23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
                        linearLayout23 = null;
                    }
                    D1(linearLayout23, (C210116174d) arrayList2.get(i3), iLJIIJ, z);
                } else {
                    LinearLayout linearLayout24 = this.h;
                    if (linearLayout24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
                        linearLayout24 = null;
                    }
                    D1(linearLayout24, (C210116174d) arrayList2.get(i3), iLJIIJ, z);
                }
            }
        }
        LinearLayout linearLayout25 = this.d;
        if (linearLayout25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
            linearLayout25 = null;
        }
        int childCount3 = linearLayout25.getChildCount();
        LinearLayout linearLayout26 = this.e;
        if (linearLayout26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
            linearLayout26 = null;
        }
        if (childCount3 > linearLayout26.getChildCount()) {
            LinearLayout linearLayout27 = this.e;
            if (linearLayout27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
                linearLayout27 = null;
            }
            View view = new View(getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
            LinearLayout linearLayout28 = this.d;
            if (linearLayout28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
                linearLayout28 = null;
            }
            int childCount4 = linearLayout28.getChildCount();
            LinearLayout linearLayout29 = this.e;
            if (linearLayout29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBottomContainer");
                linearLayout29 = null;
            }
            layoutParams3.weight = childCount4 - linearLayout29.getChildCount();
            layoutParams3.gravity = 17;
            linearLayout27.addView(view, layoutParams3);
        }
        LinearLayout linearLayout30 = this.g;
        if (linearLayout30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
            linearLayout30 = null;
        }
        int childCount5 = linearLayout30.getChildCount();
        LinearLayout linearLayout31 = this.h;
        if (linearLayout31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
            linearLayout31 = null;
        }
        if (childCount5 > linearLayout31.getChildCount()) {
            LinearLayout linearLayout32 = this.h;
            if (linearLayout32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
                linearLayout32 = null;
            }
            View view2 = new View(getContext());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, 0);
            LinearLayout linearLayout33 = this.g;
            if (linearLayout33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
                linearLayout33 = null;
            }
            int childCount6 = linearLayout33.getChildCount();
            LinearLayout linearLayout34 = this.h;
            if (linearLayout34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBottomContainer");
                linearLayout34 = null;
            }
            layoutParams4.weight = childCount6 - linearLayout34.getChildCount();
            layoutParams4.gravity = 17;
            linearLayout32.addView(view2, 0, layoutParams4);
        }
        LinearLayout linearLayout35 = this.c;
        if (linearLayout35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftContainer");
            linearLayout35 = null;
        }
        ViewGroup.LayoutParams layoutParams5 = linearLayout35.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        LinearLayout linearLayout36 = this.d;
        if (linearLayout36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTopContainer");
            linearLayout36 = null;
        }
        layoutParams6.weight = linearLayout36.getChildCount();
        LinearLayout linearLayout37 = this.f;
        if (linearLayout37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightContainer");
            linearLayout37 = null;
        }
        ViewGroup.LayoutParams layoutParams7 = linearLayout37.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        LinearLayout linearLayout38 = this.g;
        if (linearLayout38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTopContainer");
            linearLayout38 = null;
        }
        layoutParams8.weight = linearLayout38.getChildCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(android.widget.LinearLayout r13, X.C210116174d r14, int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView.D1(android.widget.LinearLayout, X.174d, int, boolean):void");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ImageView imageView = this.i;
        HSImageView hSImageView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsImage");
            imageView = null;
        }
        int left = imageView.getLeft();
        ImageView imageView2 = this.i;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsImage");
            imageView2 = null;
        }
        int width = left + (imageView2.getWidth() / 2);
        HSImageView hSImageView2 = this.j;
        if (hSImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImage");
        } else {
            hSImageView = hSImageView2;
        }
        float f = width;
        hSImageView.layout((int) (f - (getWidth() / 2.0f)), 0, (int) (f + (getWidth() / 2.0f)), getHeight());
    }
}
