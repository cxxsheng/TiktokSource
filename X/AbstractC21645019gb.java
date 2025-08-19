package X;

import X.C0ZR5;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21645019gb implements InterfaceC1303530juu {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC1303530juu
    public View LIZ(FragmentActivity fragmentActivity) {
        return C1302850jto.LIZ(fragmentActivity);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0147  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1303530juu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List LIZIZ(int r10, androidx.fragment.app.FragmentActivity r11) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21645019gb.LIZIZ(int, androidx.fragment.app.FragmentActivity):java.util.List");
    }

    public static C0ZP2 LIZLLL(final int i, final View view, final boolean z) {
        View view2;
        final int measuredHeight;
        if (view == null) {
            return null;
        }
        Object parent = view.getParent();
        if (!(parent instanceof ViewGroup) || (view2 = (View) parent) == null || (measuredHeight = view2.getMeasuredHeight()) == 0) {
            return null;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        final Rect clipBounds = view.getClipBounds();
        if (clipBounds == null) {
            clipBounds = new Rect(0, 0, measuredWidth, measuredHeight2);
        }
        if (clipBounds.isEmpty()) {
            return null;
        }
        final float fWidth = clipBounds.width() / clipBounds.height();
        Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.BaseFeedViewExtractor$playerViewAction$action$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iHeight;
                float fIntValue = num.intValue();
                float f = 2;
                if (fWidth >= fIntValue / (measuredHeight + (view.getTranslationY() * f))) {
                    iHeight = clipBounds.width();
                } else {
                    fIntValue = measuredHeight + (f * view.getTranslationY());
                    iHeight = clipBounds.height();
                }
                float f2 = fIntValue / iHeight;
                view.setScaleX(f2);
                view.setScaleY(f2);
                if (z) {
                    view.setTranslationX((r1 - i) / 2.0f);
                }
                return Unit.INSTANCE;
            }
        };
        final Rect rect = clipBounds;
        return new C0ZP2(view, function1, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.BaseFeedViewExtractor$playerViewAction$reset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iHeight;
                int iIntValue = num.intValue();
                if (iIntValue == -1) {
                    iIntValue = i;
                }
                float translationY = iIntValue;
                float f = 2;
                if (fWidth >= translationY / (measuredHeight + (view.getTranslationY() * f))) {
                    iHeight = rect.width();
                } else {
                    translationY = measuredHeight + (f * view.getTranslationY());
                    iHeight = rect.height();
                }
                float f2 = translationY / iHeight;
                view.setScaleX(f2);
                view.setScaleY(f2);
                view.setTranslationX(0.0f);
                View view3 = view;
                if (view3 instanceof C0ZR5) {
                    SurfaceHolder holder = ((SurfaceView) view3).getHolder();
                    final View view4 = view;
                    SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0ZQg
                        public AsyncContext _async_context;

                        @Override // android.view.SurfaceHolder.Callback
                        public final void surfaceDestroyed(SurfaceHolder holder2) {
                            Intrinsics.checkNotNullParameter(holder2, "holder");
                        }

                        @Override // android.view.SurfaceHolder.Callback
                        public final void surfaceCreated(SurfaceHolder holder2) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                Intrinsics.checkNotNullParameter(holder2, "holder");
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        @Override // android.view.SurfaceHolder.Callback
                        public final void surfaceChanged(final SurfaceHolder holder2, int i2, int i3, int i4) throws NoSuchMethodException, SecurityException {
                            Intrinsics.checkNotNullParameter(holder2, "holder");
                            ((C0ZR5) view4).LIZLLL();
                            TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0ZQh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    holder2.removeCallback(this);
                                }
                            });
                        }
                    };
                    CallbackContextCarrier.captureAndSet(callback);
                    holder.addCallback(callback);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
