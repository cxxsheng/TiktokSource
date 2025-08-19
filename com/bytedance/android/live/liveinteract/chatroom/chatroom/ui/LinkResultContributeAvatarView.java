package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.C0XNL;
import X.C652210PbM;
import android.content.Context;
import android.graphics.Path;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkResultContributeAvatarView extends ConstraintLayout {
    public Map<Integer, View> a;
    public final List<ClipImageView> b;

    public final List<ClipImageView> getAvatarViewList() {
        return this.b;
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.ui.LinkResultContributeAvatarView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_ui_LinkResultContributeAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAvatarList(List<? extends IImageModel> avatarList) {
        Intrinsics.checkNotNullParameter(avatarList, "avatarList");
        int i = 0;
        for (ClipImageView clipImageView : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ClipImageView clipImageView2 = clipImageView;
            if (i < avatarList.size()) {
                UtilityKotlinExtentionsKt.LJIL(clipImageView2);
                ImageUtil.LJIIL(clipImageView2, avatarList.get(i));
            } else {
                UtilityKotlinExtentionsKt.LJIJI(clipImageView2);
                clipImageView2.setImageURI((Uri) null);
            }
            i = i2;
        }
    }

    public final void setDebugAvatarList(List<Integer> avatarList) {
        Intrinsics.checkNotNullParameter(avatarList, "avatarList");
        int i = 0;
        for (ClipImageView clipImageView : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ClipImageView clipImageView2 = clipImageView;
            if (i < avatarList.size()) {
                clipImageView2.setActualImageResource(avatarList.get(i).intValue());
            } else {
                Intrinsics.checkNotNull(null, "null cannot be cast to non-null type android.net.Uri");
                clipImageView2.setImageURI((Uri) null);
            }
            i = i2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkResultContributeAvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkResultContributeAvatarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3efa, this);
        arrayList.add(D1(R.id.ms4));
        arrayList.add(D1(R.id.ms5));
        arrayList.add(D1(R.id.ms6));
        Path path = new Path();
        path.addCircle(C652210PbM.LIZ(-4.0f), C652210PbM.LIZ(8.0f), C652210PbM.LIZ(10.0f), Path.Direction.CCW);
        ((ClipImageView) D1(R.id.ms5)).setMClipPath(path);
        new Path();
        path.addCircle(C652210PbM.LIZ(-4.0f), C652210PbM.LIZ(8.0f), C652210PbM.LIZ(10.0f), Path.Direction.CCW);
        ((ClipImageView) D1(R.id.ms6)).setMClipPath(path);
    }
}
