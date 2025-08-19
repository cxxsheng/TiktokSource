package com.bytedance.android.ec.window.base.view;

import X.C0XNL;
import X.InterfaceC613480Nv5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECWindowVideoView extends FrameLayout {
    public final AttributeSet a;
    public InterfaceC613480Nv5 b;
    public final SimpleDraweeView c;

    public abstract SimpleDraweeView getCoverView();

    public abstract View getVideoView();

    public abstract void setCoverUrl(String str);

    public abstract void setScaleType(ScaleType scaleType);

    public final AttributeSet getAttrs() {
        return this.a;
    }

    public final InterfaceC613480Nv5 getAwemeVideoListener() {
        return this.b;
    }

    public final SimpleDraweeView getPlayNotificationView() {
        return this.c;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScaleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScaleType[] $VALUES;
        public static final ScaleType CENTER_CROP;
        public static final ScaleType FIT_CENTER;

        public static EnumEntries<ScaleType> getEntries() {
            return $ENTRIES;
        }

        public static ScaleType[] values() {
            return (ScaleType[]) $VALUES.clone();
        }

        static {
            ScaleType scaleType = new ScaleType("FIT_CENTER", 0);
            FIT_CENTER = scaleType;
            ScaleType scaleType2 = new ScaleType("CENTER_CROP", 1);
            CENTER_CROP = scaleType2;
            ScaleType[] scaleTypeArr = {scaleType, scaleType2};
            $VALUES = scaleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scaleTypeArr);
        }

        public static ScaleType valueOf(String str) {
            return (ScaleType) Enum.valueOf(ScaleType.class, str);
        }

        public ScaleType(String str, int i) {
        }
    }

    public final void setAwemeVideoListener(InterfaceC613480Nv5 interfaceC613480Nv5) {
        this.b = interfaceC613480Nv5;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowVideoView", "com_bytedance_android_ec_window_base_view_ECWindowVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = attrs;
        this.c = new SimpleDraweeView(context);
    }
}
