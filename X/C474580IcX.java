package X;

import android.graphics.Bitmap;
import com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.tt.miniapp.base.MiniAppContext;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0IcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474580IcX implements TaskResultCallback {
    public final /* synthetic */ Ref.ObjectRef<String> LIZ;
    public final /* synthetic */ JSONObject LIZIZ;
    public final /* synthetic */ Ref.ObjectRef<JSONObject> LIZJ;
    public final /* synthetic */ JSONObject LIZLLL;
    public final /* synthetic */ long LJ;
    public final /* synthetic */ TaskConfig LJFF;
    public final /* synthetic */ MiniAppContext LJI;
    public final /* synthetic */ JSONObject LJII;
    public final /* synthetic */ PageConsistencyCheck LJIIIIZZ;
    public final /* synthetic */ Bitmap LJIIIZ;
    public final /* synthetic */ String LJIIJ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResult(final boolean r41, final com.bytedance.bdp.appbase.strategy.StrategyError r42, org.json.JSONObject r43, org.json.JSONObject r44, final com.bytedance.bdp.appbase.strategy.PitayaPackageInfo r45) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C474580IcX.onResult(boolean, com.bytedance.bdp.appbase.strategy.StrategyError, org.json.JSONObject, org.json.JSONObject, com.bytedance.bdp.appbase.strategy.PitayaPackageInfo):void");
    }

    public C474580IcX(Ref.ObjectRef<String> objectRef, JSONObject jSONObject, Ref.ObjectRef<JSONObject> objectRef2, JSONObject jSONObject2, long j, TaskConfig taskConfig, MiniAppContext miniAppContext, JSONObject jSONObject3, PageConsistencyCheck pageConsistencyCheck, Bitmap bitmap, String str) {
        this.LIZ = objectRef;
        this.LIZIZ = jSONObject;
        this.LIZJ = objectRef2;
        this.LIZLLL = jSONObject2;
        this.LJ = j;
        this.LJFF = taskConfig;
        this.LJI = miniAppContext;
        this.LJII = jSONObject3;
        this.LJIIIIZZ = pageConsistencyCheck;
        this.LJIIIZ = bitmap;
        this.LJIIJ = str;
    }
}
