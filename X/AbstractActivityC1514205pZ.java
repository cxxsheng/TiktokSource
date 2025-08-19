package X;

import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.NonRecurrNumberPicker;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.05pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractActivityC1514205pZ extends ActivityC1298470jmk {
    public static final Regex v = new Regex("(\\d{4})-(\\d{1,2})-(\\d{1,2})");
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1192m;
    public ArrayList<String> n;
    public ArrayList<String> o;
    public Integer p;
    public boolean r;
    public int s;
    public String q = "";

    /* renamed from: t, reason: collision with root package name */
    public final C1514305pa f1193t = new C1514305pa(this);
    public final C1514405pb u = new C1514405pb(this);

    public abstract int B4();

    public abstract NonRecurrNumberPicker H4();

    public void L4() {
    }

    public abstract void N4(boolean z, boolean z2);

    public abstract void V4(int i);

    public abstract boolean a4(boolean z, boolean z2);

    public abstract int getLayout();

    public abstract TextView h4();

    public abstract View k4();

    public abstract TextView l4();

    public abstract View n4();

    public Animation o4() {
        return null;
    }

    public abstract View q4();

    public abstract ImageView r4();

    public abstract View t4();

    public abstract NonRecurrNumberPicker w4();

    public boolean d4() {
        finish();
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    public final int v4() {
        if (this.h != this.i || this.k != this.l) {
            return 1;
        }
        return 0;
    }

    public final boolean M4() {
        int iF4 = F4();
        int iE4 = E4();
        if (iF4 <= 0 || iE4 <= 0) {
            return false;
        }
        int i = this.j;
        if (iF4 >= i && (iF4 != i || iE4 > this.g)) {
            return false;
        }
        return true;
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.ba.tee15", "com_ss_android_ugc_aweme_teen_profile_editprofile_base_TeenProfileBaseCompletedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        if (!M4()) {
            h4().setVisibility(8);
        } else {
            h4().setVisibility(0);
            h4().setText(j4());
        }
    }

    public void c4() {
        if (M4() && this.f != 0) {
            k4().setBackgroundResource(R.drawable.__res_0x7f085e79);
            l4().setText(R.string.__res_0x7f1189ce);
            l4().setTextColor(-1);
        }
    }

    public final int E4() {
        int i;
        String string;
        ArrayList<String> arrayList = this.o;
        if (arrayList == null || (i = this.i - 1) >= arrayList.size() || i < 0) {
            return -1;
        }
        ArrayList<String> arrayList2 = this.o;
        if (arrayList2 == null || (string = arrayList2.get(i)) == null) {
            string = getString(R.string.__res_0x7f1189cd, Integer.valueOf(this.g));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (Intrinsics.areEqual(string, getResources().getString(R.string.__res_0x7f1189c3))) {
            return 0;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Integer.parseInt(strSubstring);
    }

    public final int F4() throws NumberFormatException {
        int i;
        ArrayList<String> arrayList = this.n;
        int i2 = -1;
        if (arrayList == null || (i = (this.l - this.j) + 20) >= arrayList.size() || i < 0) {
            return -1;
        }
        String str = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String str2 = str;
        if (Intrinsics.areEqual(str2, getResources().getString(R.string.__res_0x7f1189c3))) {
            return 0;
        }
        try {
            String strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^0-9]").matcher(str2).replaceAll("");
            Intrinsics.checkNotNull(strReplaceAll);
            int i3 = Integer.parseInt(strReplaceAll);
            if (i != 0) {
                return i3;
            }
            i2 = i3 - 1;
            return i2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.ba.tee15", "gsel1ye", "java/lang/Exception", ProfileManager.VERSION);
            return i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String j4() {
        /*
            r7 = this;
            int r0 = r7.j
            int r2 = r0 * 12
            int r0 = r7.g
            int r2 = r2 + r0
            int r0 = r7.F4()
            int r1 = r0 * 12
            int r0 = r7.E4()
            int r1 = r1 + r0
            int r2 = r2 - r1
            int r6 = r2 / 12
            int r5 = r2 % 12
            if (r6 != 0) goto L28
            android.content.res.Resources r1 = r7.getResources()
            r0 = 2131855819(0x7f1189cb, float:1.9345352E38)
            java.lang.String r0 = r1.getString(r0)
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L28:
            r4 = 6
            r1 = 1
            r3 = 0
            if (r1 > r6) goto L69
            if (r6 >= r4) goto L44
            r0 = 1
        L30:
            r2 = 2131855809(0x7f1189c1, float:1.9345332E38)
            if (r0 == 0) goto L56
            if (r5 >= r4) goto L46
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1[r3] = r0
            java.lang.String r0 = r7.getString(r2, r1)
            goto L24
        L44:
            r0 = 0
            goto L30
        L46:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1[r3] = r0
            r0 = 2131855818(0x7f1189ca, float:1.934535E38)
            java.lang.String r0 = r7.getString(r0, r1)
            goto L24
        L56:
            if (r4 > r6) goto L69
            r0 = 19
            if (r6 >= r0) goto L69
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1[r3] = r0
            java.lang.String r0 = r7.getString(r2, r1)
            goto L24
        L69:
            android.content.res.Resources r1 = r7.getResources()
            r0 = 2131855808(0x7f1189c0, float:1.934533E38)
            java.lang.String r0 = r1.getString(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractActivityC1514205pZ.j4():java.lang.String");
    }

    public final void Z3(int i) {
        if (i != 1) {
            if (i == 2) {
                if (this.f != 2) {
                    this.s = 1;
                }
                this.f = 2;
            }
        } else {
            if (this.f != 1) {
                this.s = 1;
            }
            this.f = 1;
        }
        V4(i);
        c4();
    }

    public final void P4(boolean z) {
        int iF4;
        String[] strArr;
        if (z) {
            if (this.a || (iF4 = F4()) == 0) {
                return;
            }
            this.a = true;
            this.n = new ArrayList<>();
            int i = this.j;
            int i2 = i - 20;
            if (i2 <= i) {
                while (true) {
                    if (i2 == this.j - 20) {
                        ArrayList<String> arrayList = this.n;
                        if (arrayList != null) {
                            arrayList.add(getString(R.string.__res_0x7f1189d0, Integer.valueOf(i2 + 1)));
                        }
                    } else {
                        ArrayList<String> arrayList2 = this.n;
                        if (arrayList2 != null) {
                            arrayList2.add(getString(R.string.__res_0x7f1189cf, Integer.valueOf(i2)));
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            NonRecurrNumberPicker nonRecurrNumberPickerH4 = H4();
            int currentNumber = nonRecurrNumberPickerH4.getCurrentNumber();
            ArrayList<String> arrayList3 = this.n;
            if (arrayList3 != null) {
                strArr = (String[]) arrayList3.toArray(new String[0]);
            } else {
                strArr = null;
            }
            nonRecurrNumberPickerH4.T = strArr;
            nonRecurrNumberPickerH4.LJIIIIZZ();
            nonRecurrNumberPickerH4.invalidate();
            nonRecurrNumberPickerH4.LJII(this.j - 20);
            nonRecurrNumberPickerH4.LJI(this.j);
            U4(currentNumber, iF4, true);
            return;
        }
        if (this.b || E4() == 0) {
            return;
        }
        this.b = true;
        W4(F4());
    }

    public final void W4(int i) {
        boolean z;
        ArrayList<String> arrayList;
        int i2;
        int i3;
        ArrayList<String> arrayList2;
        if (!this.c && !this.b) {
            z = true;
        } else {
            z = false;
        }
        String[] strArr = null;
        int i4 = 12;
        if (i == this.j && (i2 = this.g) != 12) {
            if (z) {
                i2++;
            }
            if (this.f1192m != i2) {
                this.f1192m = i2;
                this.o = new ArrayList<>();
                int i5 = this.g;
                if (1 <= i5) {
                    int i6 = 1;
                    while (true) {
                        ArrayList<String> arrayList3 = this.o;
                        if (arrayList3 != null) {
                            arrayList3.add(getString(R.string.__res_0x7f1189cd, Integer.valueOf(i6)));
                        }
                        if (i6 == this.g && z && (arrayList2 = this.o) != null) {
                            arrayList2.add(getResources().getString(R.string.__res_0x7f1189c3));
                        }
                        if (i6 == i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
                int i7 = this.i;
                int i8 = this.g;
                if (i7 > i8 && !z) {
                    this.i = i8;
                }
                NonRecurrNumberPicker nonRecurrNumberPickerW4 = w4();
                int currentNumber = nonRecurrNumberPickerW4.getCurrentNumber();
                ArrayList<String> arrayList4 = this.o;
                if (arrayList4 != null) {
                    strArr = (String[]) arrayList4.toArray(new String[0]);
                }
                nonRecurrNumberPickerW4.T = strArr;
                nonRecurrNumberPickerW4.LJIIIIZZ();
                nonRecurrNumberPickerW4.invalidate();
                nonRecurrNumberPickerW4.LJII(1);
                nonRecurrNumberPickerW4.LJI(i2);
                if (z) {
                    i3 = this.g + 1;
                } else {
                    i3 = this.i;
                }
                U4(currentNumber, i3, false);
                nonRecurrNumberPickerW4.requestLayout();
                return;
            }
            return;
        }
        if (z) {
            i4 = 13;
        }
        if (this.f1192m != i4) {
            int iE4 = E4();
            this.f1192m = i4;
            ArrayList<String> arrayList5 = this.o;
            if (arrayList5 != null) {
                arrayList5.clear();
            }
            int i9 = 1;
            do {
                ArrayList<String> arrayList6 = this.o;
                if (arrayList6 != null) {
                    arrayList6.add(getString(R.string.__res_0x7f1189cd, Integer.valueOf(i9)));
                }
                if (i9 == 6 && z && (arrayList = this.o) != null) {
                    arrayList.add(getResources().getString(R.string.__res_0x7f1189c3));
                }
                i9++;
            } while (i9 < 13);
            NonRecurrNumberPicker nonRecurrNumberPickerW42 = w4();
            int currentNumber2 = nonRecurrNumberPickerW42.getCurrentNumber();
            ArrayList<String> arrayList7 = this.o;
            if (arrayList7 != null) {
                strArr = (String[]) arrayList7.toArray(new String[0]);
            }
            nonRecurrNumberPickerW42.T = strArr;
            nonRecurrNumberPickerW42.LJIIIIZZ();
            nonRecurrNumberPickerW42.invalidate();
            if (iE4 == -1) {
                iE4 = E4();
            }
            nonRecurrNumberPickerW42.LJII(1);
            nonRecurrNumberPickerW42.LJI(i4);
            if (z) {
                iE4 = 7;
            }
            U4(currentNumber2, iE4, false);
            nonRecurrNumberPickerW42.requestLayout();
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        boolean booleanExtra;
        String[] strArr;
        int i;
        ArrayList<String> arrayList;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, getLayout());
        this.p = Integer.valueOf(B4());
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        this.q = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            booleanExtra = intent2.getBooleanExtra("from_umbrella", false);
        } else {
            booleanExtra = false;
        }
        this.r = booleanExtra;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", B4());
        eventMapBuilderNewBuilder.appendParam("enter_from", this.q);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_profile_collection_popup", mapBuilder);
        if (this.r) {
            Map<String, String> mapBuilder2 = EventMapBuilder.newBuilder().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1298460jmj.onEvent("teen_age_setting_umbrella_popup", mapBuilder2);
        }
        String str = new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA).format(new Date(C384100Euz.LIZ(true)));
        if (!TextUtils.isEmpty(str) && str.length() == 14) {
            Intrinsics.checkNotNull(str);
            String strSubstring = str.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.j = Integer.parseInt(strSubstring);
            String strSubstring2 = str.substring(4, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            this.g = Integer.parseInt(strSubstring2);
        }
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (c1305620jyH.hasLogin()) {
            String second = c1305620jyH.getGenderAndBirthday().getSecond();
            if (Intrinsics.areEqual(second, "")) {
                J4(second, false);
            } else {
                J4(second, true);
            }
            this.f = c1305620jyH.getGenderAndBirthday().getFirst().intValue();
        } else {
            String second2 = c1305620jyH.getGenderAndBirthday().getSecond();
            if (Intrinsics.areEqual(second2, "")) {
                J4(second2, false);
            } else {
                J4(second2, true);
            }
            this.f = c1305620jyH.getGenderAndBirthday().getFirst().intValue();
        }
        Z3(this.f);
        this.n = new ArrayList<>();
        this.o = new ArrayList<>();
        int i2 = this.j;
        int i3 = i2 - 20;
        if (i3 <= i2) {
            while (true) {
                if (i3 == this.j - 20) {
                    ArrayList<String> arrayList2 = this.n;
                    if (arrayList2 != null) {
                        arrayList2.add(getString(R.string.__res_0x7f1189d0, Integer.valueOf(i3 + 1)));
                    }
                } else {
                    ArrayList<String> arrayList3 = this.n;
                    if (arrayList3 != null) {
                        arrayList3.add(getString(R.string.__res_0x7f1189cf, Integer.valueOf(i3)));
                    }
                    if (i3 == (this.j - 6) - 1 && !this.c && (arrayList = this.n) != null) {
                        arrayList.add(getResources().getString(R.string.__res_0x7f1189c3));
                    }
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        NonRecurrNumberPicker nonRecurrNumberPickerH4 = H4();
        int currentNumber = nonRecurrNumberPickerH4.getCurrentNumber();
        ArrayList<String> arrayList4 = this.n;
        if (arrayList4 != null) {
            strArr = (String[]) arrayList4.toArray(new String[0]);
        } else {
            strArr = null;
        }
        nonRecurrNumberPickerH4.T = strArr;
        nonRecurrNumberPickerH4.LJIIIIZZ();
        nonRecurrNumberPickerH4.invalidate();
        nonRecurrNumberPickerH4.LJII(this.j - 20);
        if (!this.c) {
            i = this.j + 1;
        } else {
            i = this.j;
        }
        nonRecurrNumberPickerH4.LJI(i);
        U4(currentNumber, this.l, true);
        W4(F4());
        if (this.d) {
            Y3();
        }
        View viewT4 = t4();
        if (viewT4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewT4, new ACListenerS40S0100000_2(this, 4552));
        }
        View viewQ4 = q4();
        if (viewQ4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewQ4, new ACListenerS40S0100000_2(this, 4553));
        }
        H4().P = new C0X4M() { // from class: X.05pe
            @Override // X.C0X4M
            public final void LIZ(NumberPicker numberPicker, int i4, int i5) {
                this.a.u.LIZ(numberPicker, i4, i5);
            }
        };
        w4().P = new C0X4M() { // from class: X.05pf
            @Override // X.C0X4M
            public final void LIZ(NumberPicker numberPicker, int i4, int i5) {
                this.a.f1193t.LIZ(numberPicker, i4, i5);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(k4(), new ACListenerS40S0100000_2(this, 4554));
        L4();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J4(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            int r0 = r6.j
            int r0 = r0 + (-6)
            r6.l = r0
            r0 = 7
            r6.i = r0
            if (r8 != 0) goto Lc
            return
        Lc:
            r2 = 1
            kotlin.text.Regex r0 = X.AbstractActivityC1514205pZ.v     // Catch: java.lang.Throwable -> L4a
            r4 = 0
            kotlin.text.MatchResult r0 = r0.find(r7, r4)     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L47
            java.util.List r3 = r0.getGroupValues()     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto L48
            java.lang.Object r0 = r3.get(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L48
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L4a
        L28:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto L3b
            r0 = 2
            java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L3b
            int r4 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L4a
        L3b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L4a
            kotlin.Pair r3 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> L4a
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L4a
            goto L5d
        L47:
            r3 = 0
        L48:
            r0 = 0
            goto L28
        L4a:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.pr.edi2.ba.tee15"
            java.lang.String r0 = "incurofbir"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r3)
        L5d:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r3)
            if (r0 == 0) goto L7e
            r1 = r3
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r6.l = r0
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r6.i = r0
        L7e:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r0 == 0) goto L87
            r0.getMessage()
        L87:
            int r1 = r6.l
            int r0 = r6.j
            if (r1 <= r0) goto L90
            int r0 = r0 - r2
            r6.l = r0
        L90:
            int r1 = r6.i
            r0 = 12
            if (r1 <= r0) goto L98
            r6.i = r2
        L98:
            r6.d = r2
            r6.c = r2
            int r0 = r6.l
            r6.k = r0
            int r0 = r6.i
            r6.h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractActivityC1514205pZ.J4(java.lang.String, boolean):void");
    }

    public final void U4(int i, int i2, boolean z) {
        if (z) {
            NonRecurrNumberPicker nonRecurrNumberPickerH4 = H4();
            if (i != i2) {
                nonRecurrNumberPickerH4.LJFF(i2);
                this.u.LIZ(nonRecurrNumberPickerH4, i, i2);
                return;
            }
            return;
        }
        NonRecurrNumberPicker nonRecurrNumberPickerW4 = w4();
        if (i == i2) {
            return;
        }
        nonRecurrNumberPickerW4.LJFF(i2);
        this.f1193t.LIZ(nonRecurrNumberPickerW4, i, i2);
    }
}
