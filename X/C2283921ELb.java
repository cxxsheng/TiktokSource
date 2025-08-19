package X;

import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1ELb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283921ELb {
    public static final /* synthetic */ int LJII = 0;
    public IRoom LIZ;
    public HybridCard LIZIZ;
    public ViewGroup LIZJ;
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;
    public Function0<Unit> LJFF;
    public Function0<Unit> LJI;

    public final void LIZ(String str) {
        if (this.LIZIZ != null) {
            Function0<Unit> function0 = this.LIZLLL;
            if (function0 != null) {
                function0.invoke();
            }
            String queryParameter = Uri.parse(str).getQueryParameter("url");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load-");
            sb.append(queryParameter);
            ALogger.i("HybridManagerForVsEnd", StringBuilderCache.release(sb));
            HybridCard hybridCard = this.LIZIZ;
            if (hybridCard != null) {
                hybridCard.load(queryParameter, null);
            }
        }
    }
}
