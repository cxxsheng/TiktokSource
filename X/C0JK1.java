package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.view.LiveMessageRecyclerView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JK1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JK1 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public final LiveMessageRecyclerView a;
    public final C0JK0 b;
    public final LinearLayoutManager c;
    public final int d;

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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.liv7.v.CastFloatTextMessageView", "com_minigame_merge_miniapp_livecast_view_CastFloatTextMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JK1(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 10;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2543, this);
        LiveMessageRecyclerView liveMessageRecyclerView = (LiveMessageRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qtg);
        this.a = liveMessageRecyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        this.c = linearLayoutManager;
        C0JK0 c0jk0 = new C0JK0(context);
        this.b = c0jk0;
        if (liveMessageRecyclerView != null) {
            liveMessageRecyclerView.setLayoutManager(linearLayoutManager);
            liveMessageRecyclerView.setAdapter(c0jk0);
            final int iLIZJ = (int) C496360JRv.LIZJ(3.0f);
            liveMessageRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ) { // from class: X.05Uz
                public final int b;
                public final int a = 1;
                public final boolean c = false;

                {
                    this.b = iLIZJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    int i = this.a;
                    if (i == 0) {
                        if (childAdapterPosition != 0) {
                            outRect.left = this.b;
                        }
                    } else {
                        if (1 != i) {
                            return;
                        }
                        if (this.c) {
                            if (childAdapterPosition == 0) {
                                return;
                            }
                            outRect.top = this.b;
                            return;
                        }
                        outRect.top = this.b;
                    }
                }
            });
        }
        ArrayList arrayList = (ArrayList) MiniGameLiveCastController.LIZJ;
        if (!arrayList.isEmpty()) {
            List<C488370Iym> list = c0jk0.b;
            if (list != null) {
                ((ArrayList) list).addAll(arrayList);
            }
            c0jk0.notifyDataSetChanged();
            linearLayoutManager.scrollToPosition(c0jk0.b != null ? ((ArrayList) r0).size() - 1 : 0);
        }
    }
}
