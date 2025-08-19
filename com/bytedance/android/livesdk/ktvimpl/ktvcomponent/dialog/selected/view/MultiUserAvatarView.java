package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.selected.view;

import X.C0XNL;
import X.C289600BGp;
import X.InterfaceC289650BGu;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiUserAvatarView extends FrameLayout {
    public final C289600BGp a;
    public List<IImageModel> b;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.selected.v.MultiUserAvatarView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_selected_view_MultiUserAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, List avatarImageMode) {
        Intrinsics.checkNotNullParameter(avatarImageMode, "avatarImageMode");
        this.b = avatarImageMode;
        C289600BGp c289600BGp = this.a;
        if (c289600BGp != null) {
            c289600BGp.c = avatarImageMode;
        }
        C289600BGp c289600BGp2 = this.a;
        if (c289600BGp2 != null) {
            c289600BGp2.b = i;
            c289600BGp2.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiUserAvatarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3fa1, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bf1);
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setChildDrawingOrderCallback(new InterfaceC289650BGu() { // from class: X.0BGr
                @Override // X.InterfaceC289650BGu
                public final int LIZ(int i, int i2) {
                    return i > 0 ? (i - 1) - i2 : i2;
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Tt
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) != 0) {
                        outRect.left = -C1621630sBy.LIZJ(4.0f);
                    }
                }
            });
        }
        C289600BGp c289600BGp = new C289600BGp(context);
        this.a = c289600BGp;
        c289600BGp.d = 4;
        if (recyclerView != null) {
            recyclerView.setAdapter(c289600BGp);
        }
    }
}
