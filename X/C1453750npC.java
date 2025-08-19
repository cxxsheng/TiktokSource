package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0npC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453750npC implements InterfaceC638250Otw {
    public final /* synthetic */ C1453610noy a;

    @Override // X.InterfaceC638250Otw
    public final void Q1() {
        this.a.LIZ();
        final C1453610noy c1453610noy = this.a;
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0npg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1453610noy.LIZIZ(true);
            }
        });
    }

    @Override // X.InterfaceC638250Otw
    public final InterfaceC639450Ovs getLiveStream() {
        return this.a.d.getLiveStream();
    }

    @Override // X.InterfaceC638250Otw
    public final HSImageView y0() {
        C1453030no2 c1453030no2LJFF = this.a.a.LJFF();
        if (c1453030no2LJFF != null) {
            return (HSImageView) c1453030no2LJFF.findViewById(R.id.y_o);
        }
        return null;
    }

    public C1453750npC(C1453610noy c1453610noy) {
        this.a = c1453610noy;
    }

    @Override // X.InterfaceC638250Otw
    public final void xG(Map<String, String> map) {
        C1453030no2 c1453030no2LJFF = this.a.a.LJFF();
        if ((c1453030no2LJFF instanceof C1453030no2) && c1453030no2LJFF != null) {
            c1453030no2LJFF.LJI(map);
        }
    }
}
