package com.bytedance.android.live.revlink.impl.pk.ui;

import X.AnonymousClass1701;
import X.C0XNL;
import X.C1621630sBy;
import X.C179N;
import X.C179O;
import X.C20901916k2;
import X.C20903816kL;
import X.C20982016wx;
import Y.ACListenerS80S0100000_43;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.state.SubCategoryInputType;
import com.bytedance.android.live.revlink.impl.pk.ui.PkFeedbackView;
import com.bytedance.android.livesdk.link.model.IIssueCategoryV2;
import com.bytedance.android.livesdk.link.model.IPkFeedbackIssues;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes39.dex */
public final class PkFeedbackView extends ScrollView {
    public Map<Integer, View> a;
    public String b;
    public final ArrayList<String> c;
    public ArrayList<String> d;
    public int e;
    public String f;
    public int g;
    public final ArrayList<IIssueCategoryV2> h;
    public final ArrayList<IIssueCategoryV2> i;
    public String j;
    public IPkFeedbackIssues k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f6120m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public C179O r;
    public final ACListenerS80S0100000_43 s;

    /* renamed from: t, reason: collision with root package name */
    public final ACListenerS80S0100000_43 f6121t;

    public final ArrayList<String> getSelectRandomTags() {
        return this.d;
    }

    public final String getSelectReportOther() {
        return this.j;
    }

    public final int getSelectReportSerialId() {
        return this.g;
    }

    public final String getSelectReportTag() {
        return this.f;
    }

    public final String getSelectTag() {
        return this.b;
    }

    public final Integer getSelectTagType() {
        return Integer.valueOf(this.e);
    }

    public final boolean LIZJ() {
        boolean zIsEmpty;
        if (this.o) {
            zIsEmpty = TextUtils.isEmpty(((EditText) LIZ(R.id.f_1_res_0x7f0a2c86)).getText());
        } else {
            if (LIZ(R.id.tv_subtitle).getVisibility() != 0) {
                return true;
            }
            if (this.n) {
                zIsEmpty = TextUtils.isEmpty(this.f);
            } else {
                zIsEmpty = this.c.isEmpty();
            }
        }
        return !zIsEmpty;
    }

    public final String getPkSelectTag() {
        Iterator<String> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        String strRelease = "";
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(next);
            sb.append(',');
            strRelease = StringBuilderCache.release(sb);
        }
        if (strRelease.length() > 0) {
            return strRelease.subSequence(0, strRelease.length() - 2).toString();
        }
        return strRelease;
    }

    public final String getSelectSubTag() {
        Iterator<String> it = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        String strRelease = "";
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            if (str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(str);
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            }
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strRelease, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            String strSubstring = strRelease.substring(0, strRelease.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return strRelease;
    }

    public final void setListener(C179O c179o) {
        this.r = c179o;
    }

    private final void setTagSelected(boolean z) {
        C179O c179o = this.r;
        if (c179o != null) {
            c179o.LIZIZ(z);
        }
    }

    public final void setEditText(CharSequence charSequence) {
        C179O c179o = this.r;
        if (c179o != null) {
            c179o.LIZ(charSequence);
        }
    }

    public final void setSelectRandomTags(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.d = arrayList;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PkFeedbackView", "com_bytedance_android_live_revlink_impl_pk_ui_PkFeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final TextView LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        TextView textView = new TextView(getContext());
        textView.setBackgroundResource(R.drawable.__res_0x7f08654b);
        textView.setText(tag);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215e));
        textView.setTextSize(1, 12.0f);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 18.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 6.0f);
        textView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        return textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkFeedbackView(Context context, AttributeSet attributeSet) throws Throwable {
        String str;
        boolean z;
        C20903816kL c20903816kLLJIIIZ;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        if (AnonymousClass1701.LIZ.LJIIIZ() && C20982016wx.LIZJ()) {
            str = "连线";
        } else {
            str = "PK";
        }
        this.s = new ACListenerS80S0100000_43(this, 142);
        this.f6121t = new ACListenerS80S0100000_43(this, 144);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d42ba, this, true);
        View viewLIZ = LIZ(R.id._22y_res_0x7f0abc9a);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        View viewLIZ2 = LIZ(R.id.zz8);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(8);
        }
        View viewLIZ3 = LIZ(R.id.tv_subtitle);
        if (viewLIZ3 != null) {
            viewLIZ3.setVisibility(8);
        }
        View viewLIZ4 = LIZ(R.id._25__res_0x7f0abd20);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(8);
        }
        View viewLIZ5 = LIZ(R.id.zb7);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(8);
        }
        View viewLIZ6 = LIZ(R.id.f_1_res_0x7f0a2c86);
        if (viewLIZ6 != null) {
            viewLIZ6.setVisibility(8);
        }
        TextView textView = (TextView) LIZ(R.id.f_1_res_0x7f0a2c86);
        if (textView != null) {
            textView.addTextChangedListener(new C179N() { // from class: X.179I
                @Override // X.C179N, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string;
                    super.onTextChanged(charSequence, i, i2, i3);
                    this.a.setEditText(charSequence);
                    if (charSequence != null && (string = charSequence.toString()) != null) {
                        PkFeedbackView pkFeedbackView = this.a;
                        pkFeedbackView.c.clear();
                        if (!TextUtils.isEmpty(string)) {
                            pkFeedbackView.c.add(string);
                        }
                    }
                }
            });
        }
        View viewLIZ7 = LIZ(R.id.v27);
        if (viewLIZ7 != null) {
            viewLIZ7.setVisibility(8);
        }
        TextView textView2 = (TextView) LIZ(R.id.v27);
        if (textView2 != null) {
            textView2.addTextChangedListener(new C179N() { // from class: X.179K
                @Override // X.C179N, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string;
                    super.onTextChanged(charSequence, i, i2, i3);
                    this.a.setEditText(charSequence);
                    if (charSequence != null && (string = charSequence.toString()) != null) {
                        this.a.j = string;
                    }
                }
            });
        }
        if (this.p && (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) != null && c20903816kLLJIIIZ.LJIIIIZZ() == 1 && this.q) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) LIZ(R.id.tv_title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa7a, str));
        } else {
            ((TextView) LIZ(R.id.tv_title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa81, str));
        }
    }

    public static void LJ(PkFeedbackView pkFeedbackView, View view) {
        String string;
        String string2;
        if (pkFeedbackView.n) {
            View view2 = pkFeedbackView.f6120m;
            if (view2 != null) {
                view2.setTag(Boolean.FALSE);
                view2.setBackgroundResource(R.drawable.__res_0x7f08654b);
                ((TextView) view2).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215e));
            }
            if (Intrinsics.areEqual(pkFeedbackView.f6120m, view)) {
                pkFeedbackView.f = null;
                pkFeedbackView.g = 0;
                pkFeedbackView.c.clear();
                TextView textView = (TextView) pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
                if (textView != null) {
                    textView.setText((CharSequence) null);
                }
                TextView textView2 = (TextView) pkFeedbackView.LIZ(R.id.v27);
                if (textView2 != null) {
                    textView2.setText((CharSequence) null);
                }
                View viewLIZ = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(8);
                }
                View viewLIZ2 = pkFeedbackView.LIZ(R.id._25__res_0x7f0abd20);
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(8);
                }
                View viewLIZ3 = pkFeedbackView.LIZ(R.id.v27);
                if (viewLIZ3 != null) {
                    viewLIZ3.setVisibility(8);
                }
                pkFeedbackView.f6120m = null;
                pkFeedbackView.o = false;
                pkFeedbackView.setTagSelected(true);
                return;
            }
            pkFeedbackView.c.clear();
            TextView textView3 = (TextView) pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
            if (textView3 != null) {
                textView3.setText((CharSequence) null);
            }
            TextView textView4 = (TextView) pkFeedbackView.LIZ(R.id.v27);
            if (textView4 != null) {
                textView4.setText((CharSequence) null);
            }
            pkFeedbackView.f6120m = view;
        }
        if (view.getTag() != null) {
            Object tag = view.getTag();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(tag, bool)) {
                view.setBackgroundResource(R.drawable.__res_0x7f08654b);
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView5 = (TextView) view;
                textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215e));
                textView5.setTag(bool);
                CharSequence text = textView5.getText();
                if (text != null && (string2 = text.toString()) != null) {
                    if (pkFeedbackView.n) {
                        pkFeedbackView.f = null;
                        pkFeedbackView.g = 0;
                    } else if (pkFeedbackView.c.contains(string2)) {
                        pkFeedbackView.c.remove(string2);
                    }
                }
                pkFeedbackView.setTagSelected(false);
                return;
            }
        }
        view.setBackgroundResource(R.drawable.__res_0x7f08654a);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView6 = (TextView) view;
        textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215d));
        textView6.setTag(Boolean.TRUE);
        CharSequence text2 = textView6.getText();
        if (text2 != null && (string = text2.toString()) != null) {
            if (pkFeedbackView.n) {
                pkFeedbackView.f = string;
                ArrayList<IIssueCategoryV2> arrayList = pkFeedbackView.h;
                if (arrayList != null) {
                    Iterator<IIssueCategoryV2> it = arrayList.iterator();
                    while (it.hasNext()) {
                        IIssueCategoryV2 next = it.next();
                        if (Intrinsics.areEqual(next.getIssueContent(), pkFeedbackView.f)) {
                            pkFeedbackView.g = (int) next.getReportSerialId();
                            if (Lists.isEmpty(next.getSubCategories())) {
                                if (next.getSubCategoryInputType() == SubCategoryInputType.InputText.ordinal()) {
                                    View viewLIZ4 = pkFeedbackView.LIZ(R.id._25__res_0x7f0abd20);
                                    if (viewLIZ4 != null) {
                                        viewLIZ4.setVisibility(0);
                                    }
                                    View viewLIZ5 = pkFeedbackView.LIZ(R.id.v27);
                                    if (viewLIZ5 != null) {
                                        viewLIZ5.setVisibility(0);
                                    }
                                    pkFeedbackView.o = true;
                                } else {
                                    View viewLIZ6 = pkFeedbackView.LIZ(R.id._25__res_0x7f0abd20);
                                    if (viewLIZ6 != null) {
                                        viewLIZ6.setVisibility(8);
                                    }
                                    View viewLIZ7 = pkFeedbackView.LIZ(R.id.v27);
                                    if (viewLIZ7 != null) {
                                        viewLIZ7.setVisibility(8);
                                    }
                                    pkFeedbackView.o = false;
                                }
                            }
                        }
                    }
                }
            } else if (!TextUtils.isEmpty(string)) {
                pkFeedbackView.c.add(string);
            }
        }
        pkFeedbackView.setTagSelected(true);
    }

    public static void LIZLLL(PkFeedbackView pkFeedbackView, View view) {
        String string;
        View view2 = pkFeedbackView.l;
        if (view2 != null) {
            view2.setTag(Boolean.FALSE);
            view2.setBackgroundResource(R.drawable.__res_0x7f08654b);
            ((TextView) view2).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215e));
        }
        List<IIssueCategoryV2> issuesList = null;
        if (Intrinsics.areEqual(pkFeedbackView.l, view)) {
            pkFeedbackView.f = null;
            pkFeedbackView.g = 0;
            pkFeedbackView.c.clear();
            TextView textView = (TextView) pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
            if (textView != null) {
                textView.setText((CharSequence) null);
            }
            TextView textView2 = (TextView) pkFeedbackView.LIZ(R.id.v27);
            if (textView2 != null) {
                textView2.setText((CharSequence) null);
            }
            pkFeedbackView.b = null;
            pkFeedbackView.e = 0;
            pkFeedbackView.n = false;
            pkFeedbackView.o = false;
            View viewLIZ = pkFeedbackView.LIZ(R.id.tv_subtitle);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(8);
            }
            View viewLIZ2 = pkFeedbackView.LIZ(R.id._25__res_0x7f0abd20);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            }
            ViewGroup viewGroup = (ViewGroup) pkFeedbackView.LIZ(R.id.zb7);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            View viewLIZ3 = pkFeedbackView.LIZ(R.id.zb7);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(8);
            }
            View viewLIZ4 = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
            if (viewLIZ4 != null) {
                viewLIZ4.setVisibility(8);
            }
            View viewLIZ5 = pkFeedbackView.LIZ(R.id.v27);
            if (viewLIZ5 != null) {
                viewLIZ5.setVisibility(8);
            }
            pkFeedbackView.l = null;
            pkFeedbackView.setTagSelected(false);
            return;
        }
        pkFeedbackView.f = null;
        pkFeedbackView.g = 0;
        pkFeedbackView.c.clear();
        TextView textView3 = (TextView) pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
        if (textView3 != null) {
            textView3.setText((CharSequence) null);
        }
        TextView textView4 = (TextView) pkFeedbackView.LIZ(R.id.v27);
        if (textView4 != null) {
            textView4.setText((CharSequence) null);
        }
        View viewLIZ6 = pkFeedbackView.LIZ(R.id.tv_subtitle);
        if (viewLIZ6 != null) {
            viewLIZ6.setVisibility(8);
        }
        View viewLIZ7 = pkFeedbackView.LIZ(R.id._25__res_0x7f0abd20);
        if (viewLIZ7 != null) {
            viewLIZ7.setVisibility(8);
        }
        View viewLIZ8 = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
        if (viewLIZ8 != null) {
            viewLIZ8.setVisibility(8);
        }
        View viewLIZ9 = pkFeedbackView.LIZ(R.id.v27);
        if (viewLIZ9 != null) {
            viewLIZ9.setVisibility(8);
        }
        pkFeedbackView.l = view;
        if (view.getTag() != null) {
            Object tag = view.getTag();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(tag, bool)) {
                view.setBackgroundResource(R.drawable.__res_0x7f08654b);
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView5 = (TextView) view;
                textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215e));
                textView5.setTag(bool);
                View viewLIZ10 = pkFeedbackView.LIZ(R.id.tv_subtitle);
                if (viewLIZ10 != null) {
                    viewLIZ10.setVisibility(8);
                }
                View viewLIZ11 = pkFeedbackView.LIZ(R.id._25__res_0x7f0abd20);
                if (viewLIZ11 != null) {
                    viewLIZ11.setVisibility(8);
                }
                pkFeedbackView.b = null;
                pkFeedbackView.e = 0;
                ViewGroup viewGroup2 = (ViewGroup) pkFeedbackView.LIZ(R.id.zb7);
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                View viewLIZ12 = pkFeedbackView.LIZ(R.id.zb7);
                if (viewLIZ12 != null) {
                    viewLIZ12.setVisibility(8);
                }
                View viewLIZ13 = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
                if (viewLIZ13 != null) {
                    viewLIZ13.setVisibility(8);
                }
                View viewLIZ14 = pkFeedbackView.LIZ(R.id.v27);
                if (viewLIZ14 != null) {
                    viewLIZ14.setVisibility(8);
                }
                pkFeedbackView.setTagSelected(false);
                return;
            }
        }
        view.setBackgroundResource(R.drawable.__res_0x7f08654a);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView6 = (TextView) view;
        textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06215d));
        textView6.setTag(Boolean.TRUE);
        View viewLIZ15 = pkFeedbackView.LIZ(R.id.tv_subtitle);
        if (viewLIZ15 != null) {
            viewLIZ15.setVisibility(0);
        }
        CharSequence text = textView6.getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        pkFeedbackView.b = string;
        ArrayList<IIssueCategoryV2> arrayList = pkFeedbackView.i;
        if (arrayList != null) {
            Iterator<IIssueCategoryV2> it = arrayList.iterator();
            while (it.hasNext()) {
                IIssueCategoryV2 next = it.next();
                if (Intrinsics.areEqual(next.getIssueContent(), pkFeedbackView.b)) {
                    pkFeedbackView.e = next.getFeedBackType();
                }
            }
        }
        IPkFeedbackIssues iPkFeedbackIssues = pkFeedbackView.k;
        if (iPkFeedbackIssues != null) {
            issuesList = iPkFeedbackIssues.getIssuesList();
        }
        if (issuesList != null) {
            for (IIssueCategoryV2 iIssueCategoryV2 : issuesList) {
                if (Intrinsics.areEqual(iIssueCategoryV2.getIssueContent(), pkFeedbackView.b)) {
                    if (Lists.isEmpty(iIssueCategoryV2.getSubCategories())) {
                        if (iIssueCategoryV2.getSubCategoryInputType() == SubCategoryInputType.InputText.ordinal()) {
                            View viewLIZ16 = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
                            if (viewLIZ16 != null) {
                                viewLIZ16.setVisibility(0);
                            }
                            View viewLIZ17 = pkFeedbackView.LIZ(R.id.zb7);
                            if (viewLIZ17 != null) {
                                viewLIZ17.setVisibility(8);
                            }
                            TextView textView7 = (TextView) pkFeedbackView.LIZ(R.id.tv_subtitle);
                            if (textView7 != null) {
                                textView7.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aa7f));
                            }
                            pkFeedbackView.o = true;
                        } else {
                            View viewLIZ18 = pkFeedbackView.LIZ(R.id.tv_subtitle);
                            if (viewLIZ18 != null) {
                                viewLIZ18.setVisibility(8);
                            }
                            View viewLIZ19 = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
                            if (viewLIZ19 != null) {
                                viewLIZ19.setVisibility(8);
                            }
                            View viewLIZ20 = pkFeedbackView.LIZ(R.id.zb7);
                            if (viewLIZ20 != null) {
                                viewLIZ20.setVisibility(8);
                            }
                            pkFeedbackView.n = false;
                            pkFeedbackView.o = false;
                        }
                    } else {
                        if (iIssueCategoryV2.getSubCategoryInputType() == SubCategoryInputType.InputRadio.ordinal()) {
                            pkFeedbackView.h.clear();
                            List<IIssueCategoryV2> subCategories = iIssueCategoryV2.getSubCategories();
                            if (subCategories != null) {
                                pkFeedbackView.h.addAll(subCategories);
                            }
                            pkFeedbackView.n = true;
                            TextView textView8 = (TextView) pkFeedbackView.LIZ(R.id.tv_subtitle);
                            if (textView8 != null) {
                                textView8.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aa6d));
                            }
                        } else if (iIssueCategoryV2.getSubCategoryInputType() == SubCategoryInputType.InputCheckBox.ordinal()) {
                            pkFeedbackView.n = false;
                            TextView textView9 = (TextView) pkFeedbackView.LIZ(R.id.tv_subtitle);
                            if (textView9 != null) {
                                textView9.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aa7d));
                            }
                        } else {
                            View viewLIZ21 = pkFeedbackView.LIZ(R.id.tv_subtitle);
                            if (viewLIZ21 != null) {
                                viewLIZ21.setVisibility(8);
                            }
                        }
                        ViewGroup viewGroup3 = (ViewGroup) pkFeedbackView.LIZ(R.id.zb7);
                        if (viewGroup3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                        }
                        List<IIssueCategoryV2> subCategories2 = iIssueCategoryV2.getSubCategories();
                        Intrinsics.checkNotNull(subCategories2);
                        Iterator<IIssueCategoryV2> it2 = subCategories2.iterator();
                        while (it2.hasNext()) {
                            TextView textViewLIZIZ = pkFeedbackView.LIZIZ(it2.next().getIssueContent());
                            ViewGroup viewGroup4 = (ViewGroup) pkFeedbackView.LIZ(R.id.zb7);
                            if (viewGroup4 != null) {
                                viewGroup4.addView(textViewLIZIZ);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLIZIZ, pkFeedbackView.f6121t);
                        }
                        View viewLIZ22 = pkFeedbackView.LIZ(R.id.zb7);
                        if (viewLIZ22 != null) {
                            viewLIZ22.setVisibility(0);
                        }
                        View viewLIZ23 = pkFeedbackView.LIZ(R.id.f_1_res_0x7f0a2c86);
                        if (viewLIZ23 != null) {
                            viewLIZ23.setVisibility(8);
                        }
                        pkFeedbackView.o = false;
                    }
                }
            }
        }
        pkFeedbackView.setTagSelected(true);
    }

    public final void LJFF(IPkFeedbackIssues issues, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(issues, "issues");
        this.k = issues;
        this.p = z;
        this.q = z2;
        View viewLIZ = LIZ(R.id.tv_title);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        View viewLIZ2 = LIZ(R.id.zz1);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(0);
        }
        this.i.clear();
        List<IIssueCategoryV2> issuesList = issues.getIssuesList();
        if (issuesList != null) {
            this.i.addAll(issuesList);
            Iterator<IIssueCategoryV2> it = issuesList.iterator();
            while (it.hasNext()) {
                TextView textViewLIZIZ = LIZIZ(it.next().getIssueContent());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLIZIZ, this.s);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
                ViewGroup viewGroup = (ViewGroup) LIZ(R.id.zz1);
                if (viewGroup != null) {
                    viewGroup.addView(textViewLIZIZ, layoutParams);
                }
            }
        }
    }
}
