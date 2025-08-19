package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import X.C0XNL;
import X.C1019180cWH;
import X.C1019210cWK;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class OGCFixedInputSectionBoard extends InputSectionBoard {
    public String f;

    @Override // com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3fcc;
    }

    public final String getTitleColorStr() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard
    public final C1019210cWK LIZIZ() {
        return new C1019180cWH(getSelectionRecycleView(), this.f, getSelections());
    }

    public void setTitleColor(String str) {
        if (str != null) {
            this.f = str;
        }
    }

    public final void setTitleColorStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.OGCFixedInputSectionBoard", "com_bytedance_android_livesdk_interactivity_comment_newinput_framework_OGCFixedInputSectionBoard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OGCFixedInputSectionBoard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "#161823";
    }
}
