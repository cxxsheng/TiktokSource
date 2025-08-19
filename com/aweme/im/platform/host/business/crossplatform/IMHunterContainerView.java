package com.aweme.im.platform.host.business.crossplatform;

import X.C0XNL;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class IMHunterContainerView extends HunterContainerView {
    public final IIMHunterContainerViewDelegate v;

    @Override // com.bytedance.ies.hunter.base.HunterContainerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.cro1.IMHunterContainerView", "com_aweme_im_platform_host_business_crossplatform_IMHunterContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMHunterContainerView(Context context, AttributeSet attributeSet) {
        IIMHunterContainerViewDelegate iIMHunterContainerViewDelegateLIZJ;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMHunterContainerViewDelegate.class, false);
        if (serviceFromMap != null) {
            iIMHunterContainerViewDelegateLIZJ = (IIMHunterContainerViewDelegate) serviceFromMap;
        } else {
            iIMHunterContainerViewDelegateLIZJ = IMHunterContainerViewDelegate.LIZJ();
        }
        this.v = iIMHunterContainerViewDelegateLIZJ;
    }

    public static void LJJ(IMHunterContainerView iMHunterContainerView, Conversation conversation, String str, String str2, JSONObject jSONObject, int i) {
        JSONObject jSONObject2 = jSONObject;
        String str3 = str2;
        String str4 = str;
        if ((i & 2) != 0) {
            str4 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            jSONObject2 = null;
        }
        iMHunterContainerView.v.LIZIZ(iMHunterContainerView, conversation, str4, null, str3, jSONObject2, null);
    }

    public static void LJIL(IMHunterContainerView iMHunterContainerView, Uri uri, Conversation conversation, String str, String str2, JSONObject jSONObject, int i) {
        String str3 = str2;
        String str4 = str;
        JSONObject jSONObject2 = null;
        if ((i & 4) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) == 0) {
            jSONObject2 = jSONObject;
        }
        Intrinsics.checkNotNullParameter(uri, "uri");
        iMHunterContainerView.v.LIZ(iMHunterContainerView, uri, conversation, str4, null, str3, jSONObject2, null);
    }
}
