package X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454620nqb {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(Object obj, String ruleTag) {
        Intrinsics.checkNotNullParameter(ruleTag, "ruleTag");
        switch (ruleTag.hashCode()) {
            case -2023801003:
                if (ruleTag.equals("rule_tag_live_activity_destroy") && obj != null && (obj instanceof Activity)) {
                    new AbstractC1454680nqh<Activity>() { // from class: X.0nqf
                        public final String LIZ = "rule_tag_live_activity_destroy";

                        @Override // X.AbstractC1454680nqh
                        public final String LIZLLL() {
                            return this.LIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final /* bridge */ /* synthetic */ boolean LJ(Activity activity) {
                            return true;
                        }
                    }.LIZJ(obj);
                    break;
                }
                break;
            case -1621407045:
                if (ruleTag.equals("rule_tag_app_enter_background")) {
                    new AbstractC1454680nqh<Object>() { // from class: X.0nqa
                        public final String LIZ = "rule_tag_app_enter_background";

                        @Override // X.AbstractC1454680nqh
                        public final String LIZLLL() {
                            return this.LIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final boolean LJ(Object obj2) {
                            IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService;
                            if (new SSettingKey<Boolean>() { // from class: X.0Or1
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue().booleanValue() && (iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class)) != null && iMiddlewareLiveMiniAppService.getMiniAppActivityState()) {
                                ALogger.i("AudioAndVideoPrivacy", "mini app,wont detect");
                                return false;
                            }
                            return true;
                        }
                    }.LIZJ(null);
                    break;
                }
                break;
            case -1434403906:
                if (ruleTag.equals("rule_tag_new_activity_appear") && obj != null && (obj instanceof Activity)) {
                    new AbstractC1454680nqh<Activity>() { // from class: X.0nqZ
                        public final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("com.ss.android.ugc.aweme.live.LiveDummyActivity", "com.ss.android.ugc.aweme.crossplatform.activity.CrossPlatformActivity");
                        public final String LIZIZ = "rule_tag_new_activity_appear";
                        public boolean LIZJ;

                        @Override // X.AbstractC1454680nqh
                        public final String LIZLLL() {
                            return this.LIZIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final Map LIZIZ(Activity activity) {
                            Intent intent;
                            String stringExtra;
                            Activity activity2 = activity;
                            Map<String, String> mapLIZIZ = super.LIZIZ(activity2);
                            if (activity2 != null && (intent = activity2.getIntent()) != null && (stringExtra = intent.getStringExtra("url")) != null) {
                                String path = Uri.parse(stringExtra).getPath();
                                if (path != null) {
                                    stringExtra = path;
                                }
                                mapLIZIZ.put("url", stringExtra);
                            }
                            return mapLIZIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final boolean LJ(Activity activity) {
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                            View viewFindViewById;
                            Window window;
                            Window window2;
                            Activity activity2 = activity;
                            try {
                                ActivityUtil.LIZ.getClass();
                                Activity activityLIZIZ = ActivityUtil.LIZIZ();
                                if (activityLIZIZ != null && (window2 = activityLIZIZ.getWindow()) != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                                }
                                if (activity2 == null || (window = activity2.getWindow()) == null) {
                                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                                    if (activity2 == null) {
                                        viewFindViewById = null;
                                    }
                                    if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null || viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 == null || viewFindViewById == null) {
                                        return false;
                                    }
                                    boolean zLIZIZ = C617770O4u.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, viewFindViewById);
                                    this.LIZJ = zLIZIZ;
                                    if (!zLIZIZ) {
                                        int i = C1454590nqY.LIZ;
                                        String strLIZLLL = C1454590nqY.LIZLLL(this.LIZIZ);
                                        if (activity2 == null || !StringsKt__StringsKt.contains$default((CharSequence) activity2.getClass().getName(), (CharSequence) "RelationSelectActivity", false, 2, (Object) null)) {
                                            return false;
                                        }
                                        if (!Intrinsics.areEqual("audienceLink", strLIZLLL) && !Intrinsics.areEqual("videoTalkRoom", strLIZLLL)) {
                                            if (!Intrinsics.areEqual("audioKtv", strLIZLLL)) {
                                                return false;
                                            }
                                        }
                                    }
                                    return true;
                                }
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                                viewFindViewById = activity2.findViewById(R.id.content);
                                return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null ? false : false;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.rul2.new86", "meedet1rul", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return false;
                            }
                        }

                        @Override // X.AbstractC1454680nqh
                        public final C1454630nqc LIZ(Object obj2, String ruleTag2) {
                            Intrinsics.checkNotNullParameter(ruleTag2, "ruleTag");
                            C1454630nqc c1454630nqcLIZ = super.LIZ(obj2, ruleTag2);
                            if (obj2 != null && StringsKt__StringsKt.contains$default((CharSequence) obj2.getClass().getName(), (CharSequence) "RelationSelectActivity", false, 2, (Object) null) && !this.LIZJ && ((Intrinsics.areEqual(C1454590nqY.LIZLLL(ruleTag2), "videoTalkRoom") && !C1454590nqY.LJ()) || (C1454590nqY.LJ() && Intrinsics.areEqual(C1454590nqY.LIZLLL(ruleTag2), "audioKtv")))) {
                                c1454630nqcLIZ.LIZ = true;
                                c1454630nqcLIZ.LIZIZ = false;
                            }
                            return c1454630nqcLIZ;
                        }
                    }.LIZJ(obj);
                    break;
                }
                break;
            case -844766084:
                if (ruleTag.equals("rule_tag_app_enter_front")) {
                    new AbstractC1454680nqh<Object>() { // from class: X.0nqd
                        public final String LIZ = "rule_tag_app_enter_front";

                        @Override // X.AbstractC1454680nqh
                        public final String LIZLLL() {
                            return this.LIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final boolean LJ(Object obj2) {
                            if (C1454590nqY.LIZIZ() == LiveMode.AUDIO) {
                                return true;
                            }
                            return false;
                        }
                    }.LIZJ(null);
                    break;
                }
                break;
            case 1450922333:
                if (ruleTag.equals("rule_tag_new_fragment_appear") && obj != null && (obj instanceof DialogFragment)) {
                    new AbstractC1454680nqh<DialogFragment>() { // from class: X.0OCl
                        public final String LIZ = "rule_tag_new_fragment_appear";

                        @Override // X.AbstractC1454680nqh
                        public final String LIZLLL() {
                            return this.LIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final Map LIZIZ(DialogFragment dialogFragment) {
                            Bundle arguments;
                            String string;
                            DialogFragment dialogFragment2 = dialogFragment;
                            Map<String, String> mapLIZIZ = super.LIZIZ(dialogFragment2);
                            if (dialogFragment2 != null && (arguments = dialogFragment2.getArguments()) != null && (string = arguments.getString("url")) != null) {
                                String path = Uri.parse(string).getPath();
                                if (path != null) {
                                    string = path;
                                }
                                mapLIZIZ.put("url", string);
                            }
                            return mapLIZIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final boolean LJ(DialogFragment dialogFragment) {
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                            View view;
                            Window window;
                            DialogFragment dialogFragment2 = dialogFragment;
                            try {
                                if (LJFF(dialogFragment2)) {
                                    return true;
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                                if (dialogFragment2 != null) {
                                    FragmentActivity activity = dialogFragment2.getActivity();
                                    Dialog dialog = dialogFragment2.getDialog();
                                    if (dialog != null && (window = dialog.getWindow()) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                                        if (dialogFragment2 == null) {
                                            view = null;
                                        }
                                        if (activity == null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && view != null) {
                                            Window window2 = activity.getWindow();
                                            if (window2 != null) {
                                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                                            }
                                            return C617770O4u.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, view);
                                        }
                                        return false;
                                    }
                                    view = dialogFragment2.getView();
                                    return activity == null ? false : false;
                                }
                                return false;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.rul2.fra12", "meedet1rul", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return false;
                            }
                        }

                        public static boolean LJFF(DialogFragment dialogFragment) {
                            String name;
                            boolean z;
                            C457101jS c457101jS;
                            List<? extends String> value;
                            C457101jS c457101jS2;
                            List<? extends String> value2;
                            if (dialogFragment != null) {
                                name = dialogFragment.getClass().getName();
                            } else {
                                name = null;
                            }
                            if (name != null && !StringsKt__StringsKt.isBlank(name)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z && (c457101jS2 = new SSettingKey<List<? extends String>>() { // from class: X.01jS
                                {
                                    new ArrayList();
                                    new ArrayList();
                                }
                            }) != null && (value2 = c457101jS2.getValue()) != null) {
                                for (String str : value2) {
                                    if (str != null && !StringsKt__StringsKt.isBlank(str) && StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) str, false, 2, (Object) null)) {
                                        return true;
                                    }
                                }
                            }
                            if (dialogFragment != null) {
                                try {
                                    String tag = dialogFragment.getTag();
                                    if (tag != null && !StringsKt__StringsKt.isBlank(tag) && (c457101jS = new SSettingKey<List<? extends String>>() { // from class: X.01jS
                                        {
                                            new ArrayList();
                                            new ArrayList();
                                        }
                                    }) != null && (value = c457101jS.getValue()) != null) {
                                        for (String str2 : value) {
                                            if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && StringsKt__StringsKt.contains$default((CharSequence) tag, (CharSequence) str2, false, 2, (Object) null)) {
                                                return true;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.rul2.fra12", "chisspefr", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return false;
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return false;
                        }
                    }.LIZJ(obj);
                    break;
                }
                break;
            case 1881740722:
                if (ruleTag.equals("rule_tag_live_end_broadcast") && obj != null && (obj instanceof Fragment)) {
                    new AbstractC1454680nqh<Fragment>() { // from class: X.0nqe
                        public final String LIZ = "rule_tag_live_end_broadcast";

                        @Override // X.AbstractC1454680nqh
                        public final String LIZLLL() {
                            return this.LIZ;
                        }

                        @Override // X.AbstractC1454680nqh
                        public final boolean LJ(Fragment fragment) {
                            if (fragment != null && (fragment instanceof C1450030njC)) {
                                return true;
                            }
                            return false;
                        }
                    }.LIZJ(obj);
                    break;
                }
                break;
        }
    }
}
