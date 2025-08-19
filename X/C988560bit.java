package X;

import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988560bit extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public NearbyPageType a;
    public C519201tT b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        String key = C979750bUg.LJIIJ(this.a);
        Intrinsics.checkNotNullParameter(key, "key");
        C519301tU.LIZ.remove(key);
    }

    public final HashMap<String, Object> al1(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C519201tT c519201tT = this.b;
        if (c519201tT != null) {
            return c519201tT.getCommonParams(sessionId);
        }
        return null;
    }

    public final HashMap<String, Object> bl1(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C519201tT c519201tT = this.b;
        if (c519201tT != null) {
            return c519201tT.getExtraParams(sessionId);
        }
        return null;
    }

    public final HashMap<String, Object> cl1(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C519201tT c519201tT = this.b;
        if (c519201tT != null) {
            return c519201tT.LIZJ(sessionId);
        }
        return null;
    }

    public final HashMap<String, Object> dl1(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C519201tT c519201tT = this.b;
        if (c519201tT != null) {
            return c519201tT.LJ(sessionId);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.01tT] */
    public final void el1(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = pageType;
        final String strLJIIJ = C979750bUg.LJIIJ(pageType);
        this.b = new C988570biu(strLJIIJ) { // from class: X.01tT
            @Override // X.C988570biu
            public final Map<String, Object> LJIIIZ() {
                return MapsKt__MapsKt.emptyMap();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strLJIIJ);
                Intrinsics.checkNotNullParameter(strLJIIJ, "sessionId");
            }
        };
        String key = C979750bUg.LJIIJ(pageType);
        Intrinsics.checkNotNullParameter(key, "key");
        C519301tU.LIZ.put(key, this);
    }

    public final Object Zk1(String sessionId, String key) {
        InterfaceC988760bjD interfaceC988760bjDLJI;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(key, "key");
        C519201tT c519201tT = this.b;
        if (c519201tT != null && (interfaceC988760bjDLJI = c519201tT.LJI(sessionId)) != null) {
            return interfaceC988760bjDLJI.get(key);
        }
        return null;
    }

    public final boolean Yk1(C988570biu session, String str) {
        InterfaceC988760bjD interfaceC988760bjDLJI;
        Intrinsics.checkNotNullParameter(session, "session");
        C519201tT c519201tT = this.b;
        if (c519201tT != null && (interfaceC988760bjDLJI = c519201tT.LJI(session.LIZ)) != null && !TextUtils.isEmpty(str) && !TextUtils.equals(str, interfaceC988760bjDLJI.getParentSessionId())) {
            C519201tT c519201tT2 = this.b;
            if (c519201tT2 != null) {
                c519201tT2.LJIIIIZZ(session.LIZ);
            }
            C519201tT c519201tT3 = this.b;
            if (c519201tT3 != null) {
                interfaceC988760bjDLJI.LIZ(str);
                return c519201tT3.LJFF(interfaceC988760bjDLJI);
            }
            return false;
        }
        C519201tT c519201tT4 = this.b;
        if (c519201tT4 != null) {
            session.LIZIZ = str;
            return c519201tT4.LJFF(session);
        }
        return false;
    }

    public final void gl1(String sessionId, HashMap<String, Object> params, SessionParamsType type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(type, "type");
        C519201tT c519201tT = this.b;
        if (c519201tT != null) {
            c519201tT.LJII(sessionId, params, type);
        }
    }

    public final void fl1(String sessionId, String key, Object value, SessionParamsType type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        C519201tT c519201tT = this.b;
        if (c519201tT != null) {
            c519201tT.LIZLLL(sessionId, key, value, type);
        }
    }
}
