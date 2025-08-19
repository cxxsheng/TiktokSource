package Y;

import X.C08C9;
import X.C345220DYn;
import X.C345260DYr;
import X.C345270DYs;
import android.content.DialogInterface;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ACListenerS243S0200000_7 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS243S0200000_7(com.bytedance.android.ec.model.third.ThirdParam r2, com.bytedance.android.ec.model.third.ThirdParam r3, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r4) {
        /*
            r1 = this;
            r1.$t = r4
            if (r4 == 0) goto Ld
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        L9:
            r0.<init>()
            return
        Ld:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS243S0200000_7.<init>(com.bytedance.android.ec.model.third.ThirdParam, kotlin.jvm.functions.Function1, int):void");
    }

    public static final void onClick$1(ACListenerS243S0200000_7 aCListenerS243S0200000_7, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS243S0200000_7.l0).invoke(Boolean.FALSE);
        dialogInterface.dismiss();
        C345220DYn.LIZ(((ThirdParam) aCListenerS243S0200000_7.l1).getTrackParam(), false);
    }

    public static final void onClick$0(ACListenerS243S0200000_7 aCListenerS243S0200000_7, DialogInterface dialogInterface, int i) {
        String strLIZ;
        long promotionSource = ((ThirdParam) aCListenerS243S0200000_7.l0).getPromotionSource();
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            HashMap mapLIZ = C08C9.LIZ();
            C345260DYr c345260DYrLIZ = C345270DYs.LIZ(promotionSource);
            if (c345260DYrLIZ == null || (strLIZ = c345260DYrLIZ.LIZ()) == null) {
                strLIZ = "unknown_type";
            }
            mapLIZ.put(strLIZ, str);
            String json = new Gson().toJson(mapLIZ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            ECSPService.INSTANCE.putString("jump_2_third_permission_date_map", json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.thi2.thi3", "pulaspeda", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "ThirdPermissionPrefHelper");
        }
        ((Function1) aCListenerS243S0200000_7.l1).invoke(Boolean.TRUE);
        dialogInterface.dismiss();
        C345220DYn.LIZ(((ThirdParam) aCListenerS243S0200000_7.l0).getTrackParam(), true);
    }
}
