package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617600O4d extends LinearLayout implements InterfaceC622950OOs {
    public List<String> a;
    public StringBuilder b;

    @Override // X.InterfaceC622950OOs
    public String getType() {
        return "flash_material_info";
    }

    @Override // X.InterfaceC622950OOs
    public final void release() {
    }

    @Override // X.InterfaceC622950OOs
    public final boolean LIZ() {
        return C617580O4b.LIZIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public InterfaceC623140OPl getParentContainer() {
        return C617580O4b.LIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public String getCurrentContentDescription() {
        StringBuilder sb = this.b;
        if (sb != null) {
            return String.valueOf(sb);
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617600O4d(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(8388611);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECFlashMaterialWidget", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECFlashMaterialWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC622950OOs
    public final void LIZIZ(C621580OJl data) {
        List<ECRitTag> list;
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, List<ECRitTag>> ritTag = data.a.getRitTag();
        if (ritTag != null && (list = ritTag.get("live_info_under_title")) != null && (!list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String firstText = ((ECRitTag) it.next()).getFirstText();
                if (firstText != null) {
                    arrayList.add(firstText);
                }
            }
            setFlashMaterialInfo(arrayList);
        }
    }

    private final void setFlashMaterialInfo(List<String> list) {
        if (!Intrinsics.areEqual(this.a, list)) {
            this.a = list;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            this.b = new StringBuilder();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i == 0) {
                    addView(LIZJ(0, str));
                } else {
                    View view = new View(getContext());
                    view.setTag("divider");
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    view.setBackgroundColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a28));
                    setGravity(16);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(0.5f)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(8.0f)));
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f));
                    layoutParams.topMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(1.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    addView(view);
                    addView(LIZJ(i, str));
                }
                i = i2;
            }
        }
    }

    public final TextView LIZJ(int i, String str) {
        TextView textView = new TextView(getContext());
        StringBuilder sb = this.b;
        if (sb != null) {
            sb.append(str);
        }
        textView.setTag("text");
        textView.setText(str);
        textView.setMaxLines(1);
        textView.setTextSize(1, 12.0f);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a4e));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (i > 0) {
            layoutParams.leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        return textView;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                if (childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    childAt.layout(i, i2, i, i4);
                } else {
                    if (Intrinsics.areEqual(childAt.getTag(), "divider")) {
                        childAt.layout(i, i2, i, i4);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
