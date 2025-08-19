package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1462205hB extends ConstraintLayout {
    public final C20640815j1 a;
    public final List<C1462005h9> b;
    public InterfaceC1462105hA c;
    public final LinearLayout d;
    public final RadiusLayout e;
    public final LinearLayout f;
    public final DuxTextView g;
    public final View h;
    public final DuxImageView i;
    public final DuxButton j;
    public String k;
    public final AObjectS142S0100000_2 l;

    public final C20640815j1 getParams() {
        return this.a;
    }

    public final void setOnConfirmButtonClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, onClickListener);
    }

    public final void setOnItemSelectListener(InterfaceC1462105hA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public final void setConfirmText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.j.setText(title);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.g.setText(title);
    }

    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ViewExtensionsKt.expandTouchArea(this.h, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, onClickListener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.Bottom2TabReplacePanel", "com_ss_android_ugc_aweme_homepage_edit_editpanel_Bottom2TabReplacePanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (z) {
            i = R.drawable.__res_0x7f08240a;
            i2 = R.drawable.__res_0x7f08240e;
        } else {
            i = R.drawable.__res_0x7f08240b;
            i2 = R.drawable.__res_0x7f08240f;
        }
        int i8 = R.color.__res_0x7f060df0;
        if (z) {
            i3 = R.color.__res_0x7f060df0;
            i4 = R.color.__res_0x7f060dec;
            i5 = R.drawable.__res_0x7f081848;
            i6 = R.color.__res_0x7f060dea;
            i7 = R.drawable.__res_0x7f08240c;
        } else {
            i3 = R.color.__res_0x7f060df1;
            i4 = R.color.__res_0x7f060ded;
            i5 = R.drawable.__res_0x7f08184b;
            i8 = R.color.__res_0x7f060df1;
            i6 = R.color.__res_0x7f060deb;
            i7 = R.drawable.__res_0x7f08240d;
        }
        this.d.setBackgroundResource(i);
        this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i3));
        this.h.setBackgroundResource(i5);
        this.i.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i8));
        this.e.setBackgroundResource(i2);
        for (C1462005h9 c1462005h9 : this.b) {
            c1462005h9.getTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i6));
            c1462005h9.getDividerView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i4));
            c1462005h9.getRadioView().setButtonDrawable(i7);
        }
    }

    public final void setItems(List<Pair<String, String>> tabIdAndNameList) {
        boolean zJg0;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(tabIdAndNameList, "tabIdAndNameList");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f);
        ((ArrayList) this.b).clear();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            zJg0 = bottomTabAbility.jg0();
        } else {
            zJg0 = true;
        }
        int i4 = 0;
        for (Object obj : tabIdAndNameList) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List<C1462005h9> list = this.b;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1462005h9 c1462005h9 = new C1462005h9(context, (Pair) obj);
            if (zJg0) {
                i = R.color.__res_0x7f060dea;
                i2 = R.color.__res_0x7f060dec;
                i3 = R.drawable.__res_0x7f08240c;
            } else {
                i = R.color.__res_0x7f060deb;
                i2 = R.color.__res_0x7f060ded;
                i3 = R.drawable.__res_0x7f08240d;
            }
            c1462005h9.getTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1462005h9.getContext(), i));
            c1462005h9.getDividerView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1462005h9.getContext(), i2));
            c1462005h9.getRadioView().setButtonDrawable(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1462005h9, new ACListenerS40S0100000_2(this, 2324));
            if (i4 == tabIdAndNameList.size() - 1) {
                ViewExtensionsKt.makeGone(c1462005h9.d);
            }
            this.f.addView(c1462005h9);
            ((ArrayList) list).add(c1462005h9);
            i4 = i5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1462205hB(X.C20640815j1 r12, androidx.fragment.app.FragmentActivity r13) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1462205hB.<init>(X.15j1, androidx.fragment.app.FragmentActivity):void");
    }
}
