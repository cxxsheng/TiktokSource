package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import t.TimonTransmit;

/* renamed from: X.0XMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC851640XMh extends AbstractC1902630zVC {
    @Override // X.AbstractC1902630zVC, X.InterfaceC1902640zVD
    public final void LJIJ() {
        RecyclerView.Adapter originAdapter = getOriginAdapter();
        if (originAdapter instanceof C851590XMc) {
            final C851590XMc c851590XMc = (C851590XMc) originAdapter;
            ArrayList arrayList = new ArrayList();
            c851590XMc.j.clear();
            c851590XMc.j.addAll(arrayList);
            RecyclerView recyclerView = c851590XMc.a;
            if (recyclerView != null && recyclerView.isComputingLayout()) {
                TimonTransmit.android_view_View_post(c851590XMc.a, new Runnable() { // from class: X.0XMi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            c851590XMc.notifyDataSetChanged();
                        } catch (IllegalStateException e) {
                            Logger.throwException(e);
                        }
                    }
                });
            } else {
                c851590XMc.notifyDataSetChanged();
            }
        }
        super.LJIJ();
    }

    @Override // X.AbstractC1902630zVC, com.ixigua.commonui.view.recyclerview.ExtendRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC851640XMh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
