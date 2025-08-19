package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ER, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ER<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ int a;

    public C13ER(int i) {
        this.a = i;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer numIl0;
        boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
        C13ES c13es = C13ES.a;
        if (C13ES.LIZ()) {
            if (!zIsAppBackground) {
                int i = this.a;
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_my_tab_preload");
                if (service != null && service.enable()) {
                    int iIntValue = 0;
                    SmartInputData smartInputData = new SmartInputData(0, 1, null);
                    C13ES.c++;
                    Map<String, Object> mapImportantMap = smartInputData.importantMap();
                    mapImportantMap.put("smart_run_times", Integer.valueOf(C13ES.c));
                    mapImportantMap.put("trigger_run_type", Integer.valueOf(i));
                    ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
                    if (mainActivity instanceof LifecycleOwner) {
                        C788130Up6.LIZ.getClass();
                        C13EV c13ev = (C13EV) C788130Up6.LJFF(C13EV.class, (LifecycleOwner) mainActivity);
                        if (c13ev != null) {
                            boolValueOf = Boolean.valueOf(c13ev.bT("USER"));
                        } else {
                            boolValueOf = null;
                        }
                        if (C098S.LIZIZ(boolValueOf)) {
                            mapImportantMap.put("has_red_dot", Boolean.TRUE);
                            if (c13ev != null && (numIl0 = c13ev.il0("USER")) != null) {
                                iIntValue = numIl0.intValue();
                            }
                            mapImportantMap.put("red_dot_num", Integer.valueOf(iIntValue));
                        } else {
                            if (c13ev != null) {
                                boolValueOf2 = Boolean.valueOf(c13ev.Mi1("USER"));
                            } else {
                                boolValueOf2 = null;
                            }
                            if (C098S.LIZIZ(boolValueOf2)) {
                                mapImportantMap.put("has_red_dot", Boolean.TRUE);
                            } else {
                                mapImportantMap.put("has_red_dot", Boolean.FALSE);
                            }
                        }
                    }
                    C13ES.b = true;
                    service.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.13ET
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                            float fFloatValue;
                            float fFloatValue2;
                            boolean z;
                            Float f;
                            boolean z2 = false;
                            C13ES.b = false;
                            if (!C13ES.LIZIZ() && smartOutputData != null && smartOutputData.success()) {
                                Float value = smartOutputData.getValue();
                                if (value != null) {
                                    fFloatValue = value.floatValue();
                                } else {
                                    fFloatValue = -1.0f;
                                }
                                Object extData = smartOutputData.getExtData("threshold");
                                FragmentActivity fragmentActivity = null;
                                if ((extData instanceof Float) && (f = (Float) extData) != null) {
                                    fFloatValue2 = f.floatValue();
                                } else {
                                    fFloatValue2 = 0.5f;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("triggerPredict result preloadReal:");
                                if (fFloatValue >= fFloatValue2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                sb.append(" score:");
                                sb.append(fFloatValue);
                                sb.append(" threshold:");
                                sb.append(fFloatValue2);
                                StringBuilderCache.release(sb);
                                if (fFloatValue >= fFloatValue2) {
                                    Activity mainActivity2 = ActivityStack.getMainActivity();
                                    Activity topActivity = ActivityStack.getTopActivity();
                                    boolean zIsAppBackground2 = AppMonitor.INSTANCE.isAppBackground();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("triggerPredict in real:");
                                    if (Intrinsics.areEqual(mainActivity2, topActivity) && !zIsAppBackground2) {
                                        z2 = true;
                                    }
                                    sb2.append(z2);
                                    sb2.append(" isInBackground:");
                                    sb2.append(zIsAppBackground2);
                                    sb2.append(" mainActivity:");
                                    sb2.append(mainActivity2);
                                    sb2.append(" topActivity:");
                                    sb2.append(topActivity);
                                    StringBuilderCache.release(sb2);
                                    if (Intrinsics.areEqual(mainActivity2, topActivity) && !zIsAppBackground2) {
                                        C13ES.d = true;
                                        IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
                                        if (mainActivity2 instanceof FragmentActivity) {
                                            fragmentActivity = (FragmentActivity) mainActivity2;
                                        }
                                        iProfileServiceLIZ.preloadMyProfile(fragmentActivity);
                                    }
                                }
                            }
                            if (C13ES.LIZ()) {
                                Task.delay(C13EU.LIZIZ).continueWith(new C13ER(2));
                            }
                        }
                    });
                }
                return null;
            }
            SmartServiceManager.Companion.instance().LIZ("app_background", c13es);
            return null;
        }
        SmartServiceManager.Companion.instance().LIZLLL("app_background", c13es);
        return null;
    }
}
