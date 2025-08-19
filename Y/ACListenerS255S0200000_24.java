package Y;

import X.C08C8;
import X.C1042500d7t;
import X.C1042530d7w;
import X.C1042550d7y;
import X.C1042590d82;
import X.C1067750dmc;
import X.C16EO;
import X.C2255381D9h;
import X.InterfaceC1042510d7u;
import android.content.DialogInterface;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS255S0200000_24 implements DialogInterface.OnClickListener {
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
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS255S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$1(ACListenerS255S0200000_24 aCListenerS255S0200000_24, DialogInterface dialogInterface, int i) {
        ((CommentListOnDeleteListener) aCListenerS255S0200000_24.l0).LJJIIZ((Comment) aCListenerS255S0200000_24.l1);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS255S0200000_24(X.C1042500d7t r2, X.C1042500d7t r3, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 3 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS255S0200000_24.<init>(X.0d7t, kotlin.jvm.functions.Function1, int):void");
    }

    public static final void onClick$4(ACListenerS255S0200000_24 aCListenerS255S0200000_24, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS255S0200000_24.l0).invoke(Boolean.FALSE);
        dialogInterface.dismiss();
        C1042530d7w.LIZ(((C1042500d7t) aCListenerS255S0200000_24.l1).LJI, false);
    }

    public static final void onClick$2(ACListenerS255S0200000_24 aCListenerS255S0200000_24, DialogInterface dialogInterface, int i) {
        C2255381D9h c2255381D9h = (C2255381D9h) aCListenerS255S0200000_24.l0;
        if (c2255381D9h != null) {
            c2255381D9h.sendRequest(C16EO.LIZIZ((Aweme) aCListenerS255S0200000_24.l1), 2, null, null, null);
        }
    }

    public static final void onClick$0(ACListenerS255S0200000_24 aCListenerS255S0200000_24, DialogInterface dialogInterface, int i) {
        C2255381D9h c2255381D9h = ((CommentInputFragment) aCListenerS255S0200000_24.l0).w;
        if (c2255381D9h != null) {
            c2255381D9h.sendRequest(((Aweme) aCListenerS255S0200000_24.l1).getAid(), 1, null, null, null);
        }
        MobClick mobClick = new MobClick();
        mobClick.setEventName("private_permission");
        mobClick.setLabelName("confirm");
        mobClick.setValue(((Aweme) aCListenerS255S0200000_24.l1).getAid());
        MobClickHelper.onEvent(mobClick);
    }

    public static final void onClick$3(ACListenerS255S0200000_24 aCListenerS255S0200000_24, DialogInterface dialogInterface, int i) {
        String strLIZ;
        long j = ((C1042500d7t) aCListenerS255S0200000_24.l0).LIZ;
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            HashMap mapLIZ = C08C8.LIZ();
            C1042550d7y c1042550d7yLIZ = C1042590d82.LIZ(j);
            if (c1042550d7yLIZ == null || (strLIZ = c1042550d7yLIZ.LIZ()) == null) {
                strLIZ = "unknown_type";
            }
            mapLIZ.put(strLIZ, str);
            InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (interfaceC1042510d7uLIZ != null) {
                String json = new Gson().toJson(mapLIZ);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                interfaceC1042510d7uLIZ.LJ(json);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.thi2.thi3", "pulaspeda", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("ThirdPermissionPrefHelper" + e);
        }
        ((Function1) aCListenerS255S0200000_24.l1).invoke(Boolean.TRUE);
        dialogInterface.dismiss();
        C1042530d7w.LIZ(((C1042500d7t) aCListenerS255S0200000_24.l0).LJI, true);
    }
}
