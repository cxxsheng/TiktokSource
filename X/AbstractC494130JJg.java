package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.view.ViewCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.report.timeline.MpPoint;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0JJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC494130JJg implements Handler.Callback {
    public final BdpAppContext a;
    public final String b;
    public final AtomicInteger c;
    public final BdpHandler d;
    public final LinkedList<MpPoint> e;
    public final LinkedList<String> f;
    public int g;

    public abstract boolean LIZJ();

    public abstract boolean LIZLLL();

    public abstract boolean LJ();

    public abstract boolean LJFF();

    public abstract void LJI(IAppInfo iAppInfo);

    public abstract void LJII(String str);

    public abstract void LJIIIIZZ(JSONArray jSONArray);

    public final void LIZIZ() {
        this.d.post(new Runnable() { // from class: X.0JJr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJJI();
                this.a.LJIIJ();
            }
        });
    }

    public final void LJIIJJI() {
        if (!LJ()) {
            return;
        }
        Iterator<String> it = this.f.iterator();
        while (it.hasNext()) {
            String p = it.next();
            Intrinsics.checkNotNullExpressionValue(p, "p");
            LJII(p);
        }
        this.f.clear();
    }

    public final void LJIIJ() {
        if (!LJ() || this.e.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<MpPoint> it = this.e.iterator();
        while (it.hasNext()) {
            MpPoint next = it.next();
            if ((next.LIZIZ & this.g) > 0) {
                jSONArray.put(next.LIZ());
            } else {
                AppBrandLogger.d(getClass().getName(), "dropPoint", next.LIZ());
            }
        }
        this.e.clear();
        LJIIIIZZ(jSONArray);
    }

    public final void LIZ(final MpPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.d.post(new Runnable() { // from class: X.0JJl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZLLL()) {
                    this.a.e.add(point);
                    if (this.a.LJFF()) {
                        this.a.LJIIJ();
                    }
                }
            }
        });
    }

    public final void LJIIIZ(final String points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.d.post(new Runnable() { // from class: X.0JJj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZJ()) {
                    AppBrandLogger.d(this.a.getClass().getName(), "MSG_ADD_RAW_AND_FLUSH");
                    this.a.f.add(points);
                    this.a.LJIIJJI();
                }
            }
        });
    }

    public final void LJIIL(final IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.d.post(new Runnable() { // from class: X.0JJm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC494130JJg abstractC494130JJg = this.a;
                SchemaInfo schemeInfo = appInfo.getSchemeInfo();
                int i = 1;
                if (schemeInfo != null && schemeInfo.isGame()) {
                    i = 2;
                }
                abstractC494130JJg.g = i;
                this.a.LJI(appInfo);
            }
        });
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public AbstractC494130JJg(BdpAppContext appContext, Looper looper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.a = appContext;
        this.b = appContext.getUniqueId();
        this.c = new AtomicInteger(0);
        BdpHandler bdpHandler = new BdpHandler(looper, this);
        QmiHandler.setName2(bdpHandler, "AbsTimeLineSender_<init>");
        this.d = bdpHandler;
        this.e = new LinkedList<>();
        this.f = new LinkedList<>();
        this.g = ViewCompat.MEASURED_SIZE_MASK;
    }
}
