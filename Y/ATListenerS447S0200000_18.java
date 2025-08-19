package Y;

import X.C0U0M;
import X.C739860StR;
import X.C766180Tun;
import X.InterfaceC766300Tuz;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.NewChooseVideoCoverView;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.CoverFrameSelectorView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ATListenerS447S0200000_18 implements View.OnTouchListener {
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

    public ATListenerS447S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS447S0200000_18 aTListenerS447S0200000_18, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZLLL(1.0f);
                    }
                } else {
                    float fLIZ = ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZ(motionEvent.getX());
                    ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).getClass();
                    ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZJ(fLIZ, false);
                    NewChooseVideoCoverView newChooseVideoCoverView = (NewChooseVideoCoverView) aTListenerS447S0200000_18.l0;
                    C0U0M c0u0m = newChooseVideoCoverView.k;
                    if (c0u0m != null) {
                        c0u0m.LJ(newChooseVideoCoverView.LIZIZ(fLIZ));
                        return true;
                    }
                }
            } else {
                ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZLLL(1.0f);
                float fLIZ2 = ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZ(motionEvent.getX());
                ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).getClass();
                ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZJ(fLIZ2, false);
                if (((Ref.FloatRef) aTListenerS447S0200000_18.l1).element > 0.0f && Math.abs(((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZIZ(fLIZ2) - ((Ref.FloatRef) aTListenerS447S0200000_18.l1).element) < 0.01f) {
                    z = true;
                }
                NewChooseVideoCoverView newChooseVideoCoverView2 = (NewChooseVideoCoverView) aTListenerS447S0200000_18.l0;
                C0U0M c0u0m2 = newChooseVideoCoverView2.k;
                if (c0u0m2 != null) {
                    c0u0m2.LJJLI(newChooseVideoCoverView2.LIZIZ(fLIZ2), z);
                }
                ((Ref.FloatRef) aTListenerS447S0200000_18.l1).element = -1.0f;
                return true;
            }
        } else {
            ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZLLL(1.2f);
            float fLIZ3 = ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZ(motionEvent.getX());
            ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZJ(fLIZ3, false);
            ((Ref.FloatRef) aTListenerS447S0200000_18.l1).element = ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).LIZIZ(fLIZ3);
            C0U0M c0u0m3 = ((NewChooseVideoCoverView) aTListenerS447S0200000_18.l0).k;
            if (c0u0m3 != null) {
                c0u0m3.LJII(((Ref.FloatRef) aTListenerS447S0200000_18.l1).element);
                return true;
            }
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS447S0200000_18 aTListenerS447S0200000_18, View view, MotionEvent motionEvent) {
        boolean z;
        Pair pair;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float fLIZ = ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0).LIZ(motionEvent.getX());
                    CoverFrameSelectorView.LIZJ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0, fLIZ);
                    CoverFrameSelectorView coverFrameSelectorView = (CoverFrameSelectorView) aTListenerS447S0200000_18.l0;
                    InterfaceC766300Tuz interfaceC766300Tuz = coverFrameSelectorView.i;
                    if (interfaceC766300Tuz != null) {
                        interfaceC766300Tuz.LJ(coverFrameSelectorView.LIZIZ(fLIZ));
                    }
                }
            } else {
                float fLIZ2 = ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0).LIZ(motionEvent.getX());
                CoverFrameSelectorView.LIZJ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0, fLIZ2);
                if (((Ref.FloatRef) aTListenerS447S0200000_18.l1).element >= 0.0f && Math.abs(((CoverFrameSelectorView) aTListenerS447S0200000_18.l0).LIZIZ(fLIZ2) - ((Ref.FloatRef) aTListenerS447S0200000_18.l1).element) < 0.01f) {
                    z = true;
                } else {
                    z = false;
                }
                CoverFrameSelectorView coverFrameSelectorView2 = (CoverFrameSelectorView) aTListenerS447S0200000_18.l0;
                Iterator it = ((ArrayList) coverFrameSelectorView2.a).iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C766180Tun c766180Tun = (C766180Tun) next;
                        float measuredWidth = (coverFrameSelectorView2.getMeasuredWidth() - coverFrameSelectorView2.getOneThumbWidth()) * c766180Tun.LIZJ;
                        float f = 2;
                        float oneThumbWidth = measuredWidth - (coverFrameSelectorView2.getOneThumbWidth() / f);
                        float oneThumbWidth2 = measuredWidth + (coverFrameSelectorView2.getOneThumbWidth() / f);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CoverFrameSelectorView  getRecommendCoverFrameViewInfo >>> adapterX = ");
                        sb.append(fLIZ2);
                        sb.append(" , start = ");
                        sb.append(oneThumbWidth);
                        sb.append(" , end = ");
                        sb.append(oneThumbWidth2);
                        C739860StR.LIZ(StringBuilderCache.release(sb));
                        if (oneThumbWidth <= fLIZ2 && fLIZ2 <= oneThumbWidth2) {
                            pair = new Pair(Integer.valueOf(i), c766180Tun);
                            break;
                        }
                        i = i2;
                    } else {
                        pair = null;
                        break;
                    }
                }
                if (z && pair != null) {
                    CoverFrameSelectorView coverFrameSelectorView3 = (CoverFrameSelectorView) aTListenerS447S0200000_18.l0;
                    coverFrameSelectorView3.LJFF();
                    InterfaceC766300Tuz interfaceC766300Tuz2 = coverFrameSelectorView3.i;
                    if (interfaceC766300Tuz2 != null) {
                        interfaceC766300Tuz2.LLILLJJLI(((C766180Tun) pair.getSecond()).LIZJ, ((Number) pair.getFirst()).intValue(), ((C766180Tun) pair.getSecond()).LIZ);
                    }
                } else {
                    CoverFrameSelectorView coverFrameSelectorView4 = (CoverFrameSelectorView) aTListenerS447S0200000_18.l0;
                    InterfaceC766300Tuz interfaceC766300Tuz3 = coverFrameSelectorView4.i;
                    if (interfaceC766300Tuz3 != null) {
                        interfaceC766300Tuz3.LJJLJLI(coverFrameSelectorView4.LIZIZ(fLIZ2), z);
                    }
                }
                ((Ref.FloatRef) aTListenerS447S0200000_18.l1).element = -1.0f;
                return true;
            }
        } else {
            float fLIZ3 = ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0).LIZ(motionEvent.getX());
            CoverFrameSelectorView.LIZJ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0, fLIZ3);
            ((Ref.FloatRef) aTListenerS447S0200000_18.l1).element = ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0).LIZIZ(fLIZ3);
            InterfaceC766300Tuz interfaceC766300Tuz4 = ((CoverFrameSelectorView) aTListenerS447S0200000_18.l0).i;
            if (interfaceC766300Tuz4 != null) {
                interfaceC766300Tuz4.LJII(((Ref.FloatRef) aTListenerS447S0200000_18.l1).element);
                return true;
            }
        }
        return true;
    }
}
