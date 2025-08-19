package X;

import android.app.Activity;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontHotSwitchExp;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20643815jV {
    public static final ILargeFontModeService LIZ = LargeFontModeService.LIZ();
    public static final C1564430qhi LIZIZ = C1564430qhi.LIZ;
    public static WeakReference<Activity> LIZJ;
    public static boolean LIZLLL;

    public static void LIZ() {
        Activity activity;
        if (!LIZLLL) {
            return;
        }
        LIZLLL = false;
        Activity[] activityStack = ActivityStack.getActivityStack();
        int iIntValue = ((Number) LargeFontHotSwitchExp.LIZ.getValue()).intValue();
        if (iIntValue != 1 && iIntValue != 2) {
            if (iIntValue == 3) {
                WeakReference<Activity> weakReference = LIZJ;
                if (weakReference != null && (activity = weakReference.get()) != null && (!activity.isFinishing())) {
                    activity.finish();
                }
                LIZJ = null;
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(activityStack);
        ArrayList arrayList = new ArrayList();
        for (Activity activity2 : activityStack) {
            if (!(activity2 instanceof IMainActivity) && !activity2.isFinishing()) {
                arrayList.add(activity2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
    }

    public static void LIZIZ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("systemFontHotSwitch", i);
        ApmAgent.monitorEvent("LargeModeLogger", jSONObject, null, null);
        ILargeFontModeService iLargeFontModeService = LIZ;
        FontMode fontMode = iLargeFontModeService.getFontMode();
        boolean zIsElderModeEnable = iLargeFontModeService.isElderModeEnable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportFontInfoByHotSwitch, isElderMode ");
        sb.append(zIsElderModeEnable ? 1 : 0);
        sb.append(", fontInfo ");
        sb.append(fontMode);
        C20643715jU.LIZ(StringBuilderCache.release(sb));
        int i2 = C20643915jW.LIZ;
        C20643915jW.LIZIZ(fontMode, zIsElderModeEnable ? 1 : 0, "hot_change");
    }
}
