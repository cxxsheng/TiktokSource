package Y;

import X.C19VF;
import X.C21348518Zs;
import X.InterfaceC21348918Zw;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.highlight.VisualSpeechHighlightPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ATListenerS458S0200000_44 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS458S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$1(ATListenerS458S0200000_44 aTListenerS458S0200000_44, View view, MotionEvent motionEvent) {
        C19VF c19vf;
        MutableLiveData<Boolean> mutableLiveData;
        if ((motionEvent.getAction() == 3 || motionEvent.getAction() == 1) && (c19vf = ((VisualSpeechHighlightPresenter) aTListenerS458S0200000_44.l0).i) != null && (mutableLiveData = c19vf.c) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        return ((GestureDetectorCompat) aTListenerS458S0200000_44.l1).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$0(ATListenerS458S0200000_44 aTListenerS458S0200000_44, View view, MotionEvent motionEvent) {
        InterfaceC21348918Zw interfaceC21348918Zw;
        C21348518Zs this$0 = (C21348518Zs) aTListenerS458S0200000_44.l0;
        RelativeLayout guideView = (RelativeLayout) aTListenerS458S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(guideView, "$guideView");
        if (motionEvent.getAction() == 1) {
            this$0.getClass();
            float right = (guideView.getRight() - guideView.getLeft()) / 2;
            if (((float) Math.hypot(Math.abs((guideView.getX() + right) - motionEvent.getX()), Math.abs((guideView.getY() + right) - motionEvent.getY()))) <= r6 + this$0.a.LJI && (interfaceC21348918Zw = this$0.n) != null) {
                interfaceC21348918Zw.LIZLLL(motionEvent.getX(), motionEvent.getY());
            }
        }
        return true;
    }
}
