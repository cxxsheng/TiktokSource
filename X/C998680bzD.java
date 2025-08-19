package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998680bzD {
    public static final C998680bzD LIZ = new C998680bzD();

    public static void LIZ(View view, Activity activity, final Aweme aweme, final C1907590zdC c1907590zdC, final String str, final String str2) {
        if (activity != null && view != null) {
            c1907590zdC.LIZ(new FmpCallback() { // from class: X.0byN
                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final boolean canStartCalculate() {
                    return FmpCallback.DefaultImpls.canStartCalculate(this);
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final String getViewGroupName(View view2) {
                    return FmpCallback.DefaultImpls.getViewGroupName(this, view2);
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                public final boolean isViewValid(View view2) {
                    return FmpCallback.DefaultImpls.isViewValid(this, view2);
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final boolean needCalculateCardFmp(View view2) {
                    return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view2);
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) throws JSONException {
                    JSONObject jSONObject;
                    AnchorInfo anchorInfo;
                    String logExtra;
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(metrics, "metrics");
                    FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                    Aweme aweme2 = aweme;
                    String aid = null;
                    if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
                        try {
                            jSONObject = new JSONObject(logExtra);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.AnchorFmpUtils$mobFmp$1", "ofmres", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else {
                        jSONObject = null;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String str3 = str2;
                    Aweme aweme3 = aweme;
                    String str4 = str;
                    jSONObject2.put("module", str3);
                    jSONObject2.put("render_duration", Float.valueOf(j));
                    jSONObject2.put("fmp_result", String.valueOf(type.ordinal()));
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    }
                    jSONObject2.put("item_id", aid);
                    jSONObject2.put("enter_from", str4);
                    if (jSONObject != null) {
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject.optString(next));
                        }
                    }
                    C1002310c54.LIZLLL("local_life_anchor_render_time", jSONObject2);
                    C1907590zdC c1907590zdC2 = c1907590zdC;
                    if (c1907590zdC2 != null) {
                        c1907590zdC2.LIZJ();
                    }
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final void onCardStateChange(View view2, boolean z, boolean z2, long j, long j2) {
                    FmpCallback.DefaultImpls.onCardStateChange(this, view2, z, z2, j, j2);
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                    FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                }

                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                    FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                }
            });
            c1907590zdC.LIZIZ();
        }
    }
}
