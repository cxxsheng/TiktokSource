package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0ocG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484170ocG {
    public final Context LIZ;
    public final Activity LIZIZ;
    public final C1585380rFV LIZJ;
    public final ShareParams LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final String LJII;
    public final Map<String, Object> LJIIIIZZ;
    public final Function1<String, Unit> LJIIIZ;
    public final String LJIIJ;

    public final String toString() {
        return "LiveShareParams(context=" + this.LIZ + ", activity=" + this.LIZIZ + ", contactUser=" + this.LIZJ + ", shareParams=" + this.LIZLLL + ", fansGroupIdList=" + this.LJ + ", videoFilePathList=" + this.LJFF + ", conversationId=" + this.LJI + ", text=" + this.LJII + ", activityParams=" + this.LJIIIIZZ + ", callback=" + this.LJIIIZ + ", reportType=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1484170ocG(Context context, Activity activity, C1585380rFV c1585380rFV, ShareParams shareParams, List<String> list, List<String> list2, String str, String str2, Map<String, Object> map, Function1<? super String, Unit> function1, String str3) {
        this.LIZ = context;
        this.LIZIZ = activity;
        this.LIZJ = c1585380rFV;
        this.LIZLLL = shareParams;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = map;
        this.LJIIIZ = function1;
        this.LJIIJ = str3;
    }
}
