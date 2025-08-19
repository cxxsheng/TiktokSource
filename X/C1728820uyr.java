package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ABIMChatLongClickOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728820uyr extends GestureDetector {
    public final TransmitHandler LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public float LJ;
    public float LJFF;
    public long LJI;
    public MotionEvent LJII;
    public final RunnableC1728750uyk LJIIIIZZ;
    public boolean LJIIIZ;
    public final /* synthetic */ ChatListUI LJIIJ;

    @Override // android.view.GestureDetector
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        boolean z = true;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3 || actionMasked == 5) {
                        IMLog iMLog = IMLog.LIZ;
                        QmiHandler.removeCallbacks2(this.LIZ, this.LJIIIIZZ);
                    }
                } else if (Math.abs(ev.getRawX() - this.LJ) > this.LIZIZ || Math.abs(ev.getRawY() - this.LJFF) > this.LIZIZ) {
                    IMLog iMLog2 = IMLog.LIZ;
                    QmiHandler.removeCallbacks2(this.LIZ, this.LJIIIIZZ);
                }
            } else {
                this.LJI = ev.getEventTime();
                IMLog iMLog3 = IMLog.LIZ;
                QmiHandler.removeCallbacks2(this.LIZ, this.LJIIIIZZ);
            }
        } else {
            MotionEvent motionEvent = this.LJII;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            this.LJII = MotionEvent.obtain(ev);
            if (ev.getDownTime() - this.LJI > this.LIZLLL) {
                IMLog iMLog4 = IMLog.LIZ;
                this.LJ = ev.getRawX();
                this.LJFF = ev.getRawY();
                if (this.LJIIJ.getMRecyclerView().getScrollState() == 0) {
                    z = false;
                }
                this.LJIIIZ = z;
                this.LIZ.postDelayed(this.LJIIIIZZ, this.LIZJ);
            } else {
                IMLog iMLog5 = IMLog.LIZ;
            }
        }
        return super.onTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0uyk] */
    public C1728820uyr(final ChatListUI chatListUI, Context context, C1728670uyc c1728670uyc, TransmitHandler transmitHandler) {
        super(context, c1728670uyc, transmitHandler);
        this.LJIIJ = chatListUI;
        TransmitHandler transmitHandler2 = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler2, "ChatListUI$mRecyclerViewGestureDetector$2$1_<init>_handler");
        this.LIZ = transmitHandler2;
        this.LIZIZ = ViewConfiguration.get(chatListUI.getMRecyclerView().getContext()).getScaledTouchSlop();
        Lazy lazy = ABIMChatLongClickOptSetting.LIZIZ;
        this.LIZJ = ((C1728830uys) lazy.getValue()).LIZJ();
        this.LIZLLL = ((C1728830uys) lazy.getValue()).LIZ();
        this.LJIIIIZZ = new Runnable() { // from class: X.0uyk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJIIIZ) {
                    IMLog iMLog = IMLog.LIZ;
                } else {
                    chatListUI.onLongClick();
                }
            }
        };
    }
}
