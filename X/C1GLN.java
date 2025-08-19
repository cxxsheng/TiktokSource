package X;

import com.bytedance.android.ec.yata.chain.event.EventContext;

/* renamed from: X.1GLN, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GLN {
    public static final void LIZ(C363660E7l c363660E7l, EventContext eventContext) {
        c363660E7l.LJIIJ(eventContext.LIZ);
        String strValueOf = String.valueOf(eventContext.LIZIZ);
        c363660E7l.LIZJ = strValueOf;
        c363660E7l.LJIIIIZZ("event", strValueOf);
        String str = eventContext.LJIIIZ.LIZLLL.LIZ.LJ;
        c363660E7l.LJIIIIZZ("chain_start_source", str);
        c363660E7l.LJIIIIZZ("trigger_start_source", str);
        c363660E7l.LJIIIIZZ("event_input_build_tag", eventContext.LJIIIZ.LIZ);
        eventContext.LJII.LJIIIIZZ.LIZJ(c363660E7l, eventContext);
    }
}
