package com.bytedance.android.livesdk.chatroom.tabliveguide;

import X.C0B20;
import X.C0B21;
import X.C0B22;
import X.C0BZ4;
import X.C0XNL;
import X.C276950AmY;
import X.C285800B1z;
import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class InnerCardTabliveGuideView extends C285800B1z {
    public final C0BZ4 n;

    public final LiveInnerTabGuideManager getManager() {
        return LiveInnerTabGuideManager.Companion.LIZ();
    }

    @Override // X.C285800B1z
    public final void LIZIZ() {
        LiveInnerTabGuideManager manager = getManager();
        if (manager != null) {
            manager.el1();
        }
    }

    @Override // X.C285800B1z
    public final void LJI() {
        int childCount;
        RecyclerView.LayoutManager layoutManager;
        C0BZ4 c0bz4 = this.n;
        if (c0bz4 != null) {
            RecyclerView skylightRecyclerView = getSkylightRecyclerView();
            if (skylightRecyclerView != null && (layoutManager = skylightRecyclerView.getLayoutManager()) != null) {
                childCount = layoutManager.getChildCount();
            } else {
                childCount = 0;
            }
            c0bz4.LLLLIL(childCount, getCommonMobParams());
        }
    }

    @Override // X.C285800B1z
    public final void LJII() {
        LiveInnerTabGuideManager manager = getManager();
        if (manager != null) {
            Disposable disposable = manager.e;
            if (disposable != null) {
                disposable.dispose();
            }
            manager.e = null;
        }
    }

    @Override // X.C285800B1z
    public String getTabLiveGuideAnchorIds() {
        int childCount;
        List listTake;
        String strJoinToString$default;
        RecyclerView.LayoutManager layoutManager;
        String string = getViewParams().LJIIIZ.getString("tablive_guide_anchor_id", "");
        RecyclerView skylightRecyclerView = getSkylightRecyclerView();
        if (skylightRecyclerView != null && (layoutManager = skylightRecyclerView.getLayoutManager()) != null) {
            childCount = layoutManager.getChildCount();
        } else {
            childCount = 0;
        }
        Intrinsics.checkNotNull(string);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > childCount && (listTake = CollectionsKt___CollectionsKt.take(listSplit$default, childCount)) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listTake, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            return strJoinToString$default;
        }
        return string;
    }

    @Override // X.C285800B1z, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tabliveguide.InnerCardTabliveGuideView", "com_bytedance_android_livesdk_chatroom_tabliveguide_InnerCardTabliveGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerCardTabliveGuideView(Context context, C0B20 viewParams, Room firstRoom) {
        C0B22 c0b22;
        C0B21 c0b21LIZ;
        String strLIZ;
        C0B22 c0b222;
        C0B21 c0b21LIZ2;
        C0B22 c0b223;
        C0B21 c0b21LIZ3;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        super(context, viewParams, firstRoom);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewParams, "viewParams");
        Intrinsics.checkNotNullParameter(firstRoom, "firstRoom");
        LIZLLL();
        RecyclerView skylightRecyclerView = getSkylightRecyclerView();
        if (skylightRecyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.bytedance.android.livesdk.chatroom.tabliveguide.InnerCardTabliveGuideView.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }
            };
            linearLayoutManager.setOrientation(0);
            skylightRecyclerView.setLayoutManager(linearLayoutManager);
        }
        LiveInnerTabGuideManager manager = getManager();
        if (manager != null && (c0b223 = manager.p) != null && (c0b21LIZ3 = c0b223.LIZ()) != null && (c276950AmYLIZJ = c0b21LIZ3.LIZJ()) != null && (listLIZ = c276950AmYLIZJ.LIZ()) != null) {
            C0BZ4 c0bz4 = new C0BZ4(listLIZ, new ALambdaS943S0100000_6(this, 10));
            this.n = c0bz4;
            RecyclerView skylightRecyclerView2 = getSkylightRecyclerView();
            if (skylightRecyclerView2 != null) {
                skylightRecyclerView2.setAdapter(c0bz4);
            }
        }
        RecyclerView skylightRecyclerView3 = getSkylightRecyclerView();
        if (skylightRecyclerView3 != null) {
            skylightRecyclerView3.setAdapter(this.n);
        }
        LiveInnerTabGuideManager manager2 = getManager();
        String str = "";
        String strLIZIZ = (manager2 == null || (c0b222 = manager2.p) == null || (c0b21LIZ2 = c0b222.LIZ()) == null || (strLIZIZ = c0b21LIZ2.LIZIZ()) == null) ? "" : strLIZIZ;
        LiveInnerTabGuideManager manager3 = getManager();
        if (manager3 != null && (c0b22 = manager3.p) != null && (c0b21LIZ = c0b22.LIZ()) != null && (strLIZ = c0b21LIZ.LIZ()) != null) {
            str = strLIZ;
        }
        LIZ(strLIZIZ, str);
    }
}
