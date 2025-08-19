package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.intelligentpopup.ConcentrationScoreExperiment;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114140ezR {
    public final Map<String, InterfaceC1114190ezW> LIZ;

    public C1114140ezR() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        linkedHashMap.put("cold_launch", new C1103240ehr());
        linkedHashMap.put("feed_panel", new InterfaceC1114190ezW() { // from class: X.0ezS
            public DialogShowingManager LIZ;

            @Override // X.InterfaceC1114190ezW
            public final boolean shouldShow() {
                Boolean boolValueOf;
                Activity currentActivity;
                if (this.LIZ == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                    this.LIZ = DialogShowingManager.Companion.getInstance(currentActivity);
                }
                DialogShowingManager dialogShowingManager = this.LIZ;
                Boolean boolValueOf2 = null;
                if (dialogShowingManager != null) {
                    boolValueOf = Boolean.valueOf(dialogShowingManager.isCommentPanelShowing(true));
                } else {
                    boolValueOf = null;
                }
                DialogShowingManager dialogShowingManager2 = this.LIZ;
                if (dialogShowingManager2 != null) {
                    boolValueOf2 = Boolean.valueOf(dialogShowingManager2.isSharePanelShowing(true));
                }
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool)) {
                    return true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IntelligentRule_");
                sb.append("feed_panel");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("should not show, commentPanelShowing:");
                sb2.append(boolValueOf);
                sb2.append(", sharePanelShowing:");
                sb2.append(boolValueOf2);
                C779860Ubl.LIZJ(strRelease, StringBuilderCache.release(sb2));
                return false;
            }
        });
        linkedHashMap.put("concentration", new InterfaceC1114190ezW() { // from class: X.0eza
            @Override // X.InterfaceC1114190ezW
            public final boolean shouldShow() {
                SmartOutputData smartOutputDataLJII;
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_show_time_strategy");
                if (service != null && (smartOutputDataLJII = service.LJII()) != null && smartOutputDataLJII.success()) {
                    Float value = smartOutputDataLJII.getValue();
                    float fFloatValue = ((Number) ConcentrationScoreExperiment.LIZ.getValue()).floatValue();
                    if (value != null) {
                        value.floatValue();
                        if (value.floatValue() > fFloatValue) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
    }
}
