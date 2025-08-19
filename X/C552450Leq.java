package X;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Leq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552450Leq extends LinearLayout {
    private final ViewGroup getLabelStartContainer() {
        throw null;
    }

    private final DmtTextView getMEndTextView() {
        throw null;
    }

    private final SmartImageView getMStartImageView() {
        throw null;
    }

    public final GroupedAvatars getGroupedAvatars() {
        throw null;
    }

    public final void setTextColor(int i) {
        getMEndTextView().setTextColor(i);
    }

    public final void LIZ(Drawable drawable) {
        getMEndTextView().setCompoundDrawables(null, null, drawable, null);
    }

    public final void setText(String str) {
        if (str == null) {
            return;
        }
        getMEndTextView().setText(str);
    }

    public final void setTextBold(boolean z) {
        ViewExtensionFunctionsKt.setBold(getMEndTextView(), z, false);
    }

    public final void setTextSize(float f) {
        getMEndTextView().setTextSize(1, f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.RelationLabelScopeView", "com_ss_android_ugc_aweme_base_ui_RelationLabelScopeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAvatars(final List<? extends UrlModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getLabelStartContainer());
        getLabelStartContainer().setVisibility(0);
        TimonTransmit.android_view_View_post(getGroupedAvatars(), new Runnable() { // from class: X.0Ler
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GroupedAvatars groupedAvatars = this.a.getGroupedAvatars();
                List<UrlModel> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (final UrlModel urlModel : list2) {
                    arrayList.add(new InterfaceC552480Let() { // from class: X.0Les
                        @Override // X.InterfaceC552480Let
                        public final UrlModel getAvatar() {
                            return urlModel;
                        }
                    });
                }
                groupedAvatars.LIZIZ(arrayList);
            }
        });
        getLabelStartContainer().addView(getGroupedAvatars());
    }

    public final void LIZIZ(Boolean bool, Integer num) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getLabelStartContainer());
        getLabelStartContainer().setVisibility(0);
        if (num == null) {
            getMStartImageView().setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            getMStartImageView().setImageResource(num.intValue());
        } else {
            getMStartImageView().setActualImageResource(num.intValue());
        }
        getMStartImageView().setVisibility(0);
        getLabelStartContainer().addView(getMStartImageView());
    }
}
