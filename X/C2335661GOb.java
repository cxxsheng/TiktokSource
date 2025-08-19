package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.1GOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335661GOb extends AbstractC2335801GOp<C20318014Vj> {
    public final C2335671GOc LIZ;
    public C20318014Vj LIZIZ;
    public C2335781GOn LIZJ;
    public C1GOS LIZLLL;

    @Override // X.AbstractC2335801GOp
    public final void LIZIZ() {
    }

    @Override // X.AbstractC2335801GOp
    public final void LJFF() {
    }

    @Override // X.AbstractC2335801GOp
    public final void LIZJ() throws JSONException {
        LJII(false);
    }

    @Override // X.AbstractC2335801GOp
    public final void LIZLLL() throws JSONException {
        LJII(true);
    }

    @Override // X.AbstractC2335801GOp
    public final boolean LIZ() {
        C20318014Vj c20318014Vj = this.LIZIZ;
        if (c20318014Vj == null) {
            return false;
        }
        return c20318014Vj.LJI;
    }

    @Override // X.AbstractC2335801GOp
    public final void LJ() {
        C20318114Vk c20318114Vk = new C20318114Vk();
        C2335671GOc c2335671GOc = this.LIZ;
        c20318114Vk.LIZ = c2335671GOc.LIZ;
        c20318114Vk.LIZIZ = c2335671GOc.LIZIZ;
        this.LIZIZ = new C20318014Vj(c20318114Vk);
        this.LIZLLL = new C1GOS(this, this.LIZ.LIZJ);
        this.LIZJ = new C2335781GOn(this);
    }

    public C2335661GOb(C2335671GOc c2335671GOc) {
        this.LIZ = c2335671GOc;
    }

    public final void LJII(boolean z) throws JSONException {
        List<C2STrackEvent> listLIZLLL;
        if (this.LIZIZ.LIZ && (listLIZLLL = this.LIZJ.LIZLLL()) != null && !listLIZLLL.isEmpty()) {
            C1GOY.LIZIZ().getClass();
            C21719919sg.LIZLLL.LIZ();
            C1GOZ.LIZ();
            boolean z2 = false;
            for (C2STrackEvent c2STrackEvent : listLIZLLL) {
                if (!z || c2STrackEvent.LJIILIIL) {
                    if (!z2 && C21719919sg.LIZLLL.LIZJ()) {
                        LJI(c2STrackEvent, true);
                    } else {
                        c2STrackEvent.LJIIIZ++;
                        this.LIZJ.LJFF(c2STrackEvent);
                        z2 = true;
                    }
                }
            }
        }
    }

    public final void LJI(C2STrackEvent c2STrackEvent, boolean z) throws JSONException {
        c2STrackEvent.toString();
        List<String> list = c2STrackEvent.LJFF;
        if (z || (c2STrackEvent.LJIILJJIL > 0 && (System.currentTimeMillis() - c2STrackEvent.LJIIIIZZ) / 1000 > c2STrackEvent.LJIILJJIL)) {
            this.LIZJ.LIZ(c2STrackEvent);
        }
        if (c2STrackEvent.LJIILJJIL > 0 && (System.currentTimeMillis() - c2STrackEvent.LJIIIIZZ) / 1000 > c2STrackEvent.LJIILJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event expired:");
            sb.append(c2STrackEvent.toString());
            StringBuilderCache.release(sb);
            C2335691GOe.onEventExpired(c2STrackEvent);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            long jUptimeMillis = SystemClock.uptimeMillis();
            C2335721GOh.LJIIJJI().getClass();
            C1GOS c1gos = this.LIZLLL;
            c1gos.getClass();
            C1GOV c1gov = new C1GOV();
            c1gov.LIZ = str;
            c1gov.LIZIZ = "GET";
            c1gov.LIZLLL = c2STrackEvent;
            C1GNM c1gnmLIZ = c1gos.LIZIZ.LIZ(new C1GOU(c1gov));
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            int i2 = this.LIZIZ.LJIIIIZZ;
            if (c1gnmLIZ != null && i2 > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cost:");
                sb2.append(jUptimeMillis2);
                sb2.append(" code:");
                sb2.append(c1gnmLIZ.LIZ);
                sb2.append(" msg:");
                sb2.append(c1gnmLIZ.LIZIZ);
                StringBuilderCache.release(sb2);
            }
            C2335721GOh.LJIIJJI().getClass();
        }
    }

    @Override // X.AbstractC2335801GOp, X.InterfaceC2335851GOu
    public void onTrackEvent(View view, AbstractC2335681GOd abstractC2335681GOd) throws JSONException {
        C2STrackEvent c2STrackEvent;
        List<String> list;
        String name;
        if (!(abstractC2335681GOd instanceof C2STrackEvent)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("incompatible event type: ");
            if (abstractC2335681GOd != null) {
                name = abstractC2335681GOd.getClass().getName();
            } else {
                name = "null";
            }
            sb.append(name);
            StringBuilderCache.release(sb);
            return;
        }
        if (this.LIZIZ.LIZ && (list = (c2STrackEvent = (C2STrackEvent) abstractC2335681GOd).LJFF) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (TextUtils.isEmpty(str) || (!str.startsWith("http://") && !str.startsWith("https://"))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not a valid http url:");
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                    arrayList.add(str);
                }
            }
            list.removeAll(arrayList);
            if (!list.isEmpty()) {
                c2STrackEvent.LJFF = list;
                C1GOY.LIZIZ().getClass();
                C21719919sg.LIZLLL.LIZ();
                C1GOZ.LIZ();
                if (!C21719919sg.LIZLLL.LIZJ()) {
                    if (this.LIZIZ.LIZIZ) {
                        c2STrackEvent.LJIIIZ++;
                        this.LIZJ.LJ(c2STrackEvent);
                        return;
                    }
                    return;
                }
                LJI(c2STrackEvent, false);
            }
        }
    }
}
