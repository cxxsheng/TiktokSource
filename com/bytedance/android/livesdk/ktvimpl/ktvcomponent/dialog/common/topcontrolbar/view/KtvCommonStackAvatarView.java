package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view;

import X.C0XNL;
import X.C655860PhF;
import X.InterfaceC289650BGu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvCommonStackAvatarView extends RecyclerView {
    public final Lazy a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvCommonStackAvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final C655860PhF getKtvCommonStackAvatarAdapter() {
        return (C655860PhF) this.a.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.KtvCommonStackAvatarView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_KtvCommonStackAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvCommonStackAvatarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(175));
        setLayoutManager(new SSLinearLayoutManager(context, 0));
        setAdapter(getKtvCommonStackAvatarAdapter());
        setChildDrawingOrderCallback(new InterfaceC289650BGu() { // from class: X.0PhH
            @Override // X.InterfaceC289650BGu
            public final int LIZ(int i2, int i3) {
                return i2 > 0 ? (i2 - i3) - 1 : i3;
            }
        });
    }

    public /* synthetic */ KtvCommonStackAvatarView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public final void LJIJJLI(String totalCountStr, int i, int i2, String scene, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(totalCountStr, "totalCountStr");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C655860PhF ktvCommonStackAvatarAdapter = getKtvCommonStackAvatarAdapter();
        ktvCommonStackAvatarAdapter.getClass();
        ((ArrayList) ktvCommonStackAvatarAdapter.c).clear();
        ((ArrayList) ktvCommonStackAvatarAdapter.c).addAll(CollectionsKt___CollectionsKt.take(data, i2));
        ktvCommonStackAvatarAdapter.d = i;
        ktvCommonStackAvatarAdapter.e = totalCountStr;
        ktvCommonStackAvatarAdapter.f = i2;
        ktvCommonStackAvatarAdapter.a = scene;
        ktvCommonStackAvatarAdapter.notifyDataSetChanged();
    }
}
